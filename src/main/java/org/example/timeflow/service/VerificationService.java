package org.example.timeflow.service;

import org.example.timeflow.client.EmailServiceClient;
import org.example.timeflow.dto.EmailCodeScene;
import org.example.timeflow.dto.EmailServiceRequest;
import org.example.timeflow.repository.UserRepository;
import org.example.timeflow.utils.RedisUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class VerificationService {

    @Autowired
    private EmailServiceClient emailServiceClient;

    @Autowired
    private RedisUtil redisUtil;

    @Autowired
    private UserRepository userRepository;

    /**
     * 发送邮箱验证码
     */
    public void sendCode(String email, EmailCodeScene scene) {
        // 根据场景进行前置验证
        validateBeforeSend(email, scene);

        // 生成6位随机验证码
        String code = generateRandomCode(6);

        // 存储到Redis，5分钟过期
        String redisKey = buildRedisKey(email, scene);
        redisUtil.storeVerificationCode(redisKey, code);

        // 构建邮件内容
        String emailContent = buildEmailContent(scene, code);

        // 使用新的请求对象
        EmailServiceRequest request = new EmailServiceRequest();
        request.setToAddress(email);  // 匹配邮件服务的字段名
        request.setContent(emailContent);  // 匹配邮件服务的字段名

        emailServiceClient.sendEmail(request);
    }

    /**
     * 验证邮箱验证码
     */
    public boolean verifyCode(String email, EmailCodeScene scene, String code) {
        String redisKey = buildRedisKey(email, scene);
        boolean isValid = redisUtil.validateVerificationCode(redisKey, code);

        if (isValid) {
            // 验证成功后删除验证码，防止重复使用
            redisUtil.deleteVerificationCode(redisKey);
        }

        return isValid;
    }

    private void validateBeforeSend(String email, EmailCodeScene scene) {
        switch (scene) {
            case REGISTER:
                // 注册场景：检查邮箱是否已被注册
                if (userRepository.existsByEmail(email)) {
                    throw new RuntimeException("该邮箱已被注册");
                }
                break;
            case RESET_PASSWORD:
                // 重置密码场景：检查邮箱是否存在
                if (!userRepository.existsByEmail(email)) {
                    throw new RuntimeException("该邮箱未注册");
                }
                break;
            case BIND_EMAIL:
                // 绑定邮箱场景：检查邮箱是否已被其他用户绑定
                if (userRepository.existsByEmail(email)) {
                    throw new RuntimeException("该邮箱已被其他用户绑定");
                }
                break;
        }
    }

    private String generateRandomCode(int length) {
        Random random = new Random();
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < length; i++) {
            code.append(random.nextInt(10));
        }
        return code.toString();
    }

    private String buildRedisKey(String email, EmailCodeScene scene) {
        return scene.name() + ":" + email;
    }

    private String buildEmailContent(EmailCodeScene scene, String code) {
        switch (scene) {
            case REGISTER:
                return "您的注册验证码是：" + code + "，5分钟内有效";
            case RESET_PASSWORD:
                return "您正在重置密码，验证码是：" + code + "，5分钟内有效";
            case BIND_EMAIL:
                return "您正在绑定邮箱，验证码是：" + code + "，5分钟内有效";
            default:
                return "您的验证码是：" + code + "，5分钟内有效";
        }
    }
}