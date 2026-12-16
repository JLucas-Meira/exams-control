package br.com.joaolucas.exams_control.config;

import br.com.joaolucas.exams_control.model.entities.User;
import br.com.joaolucas.exams_control.model.enums.UserRole;
import br.com.joaolucas.exams_control.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

@Configuration
public class AdminUserConfig implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(AdminUserConfig.class);

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Value("${app.admin.username:admin}")
    private String adminUsername;

    @Value("${app.admin.password:123}")
    private String adminPassword;

    public AdminUserConfig(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        userRepository.findByUserName(adminUsername).ifPresentOrElse(
                user -> log.info("Usuário admin '{}' já existe no banco.", user.getUserName()),
                () -> {
                    var user = new User(
                            adminUsername,
                            passwordEncoder.encode(adminPassword),
                            UserRole.ADMIN
                    );
                    userRepository.save(user);
                    log.info("Usuário admin inicial '{}' criado com sucesso.", adminUsername);
                }
        );
    }
}
