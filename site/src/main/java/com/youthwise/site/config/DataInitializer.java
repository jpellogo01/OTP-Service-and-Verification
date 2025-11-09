package com.youthwise.site.config;

import com.youthwise.site.model.Cause;
import com.youthwise.site.model.Role;
import com.youthwise.site.repository.CauseRepository;
import com.youthwise.site.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(RoleRepository roleRepository, CauseRepository causeRepository) {
        return args -> {

            // ====== DEFAULT CAUSES ======
            if (causeRepository.count() == 0) {
                List<Cause> causes = Arrays.asList(
                        new Cause("Men’s Ministry", true),
                        new Cause("Youth Mentoring-o", true),
                        new Cause("Women’s Ministry", true),
                        new Cause("Recovery", true),
                        new Cause("Youth Mentoring-i", true)
                );

                causeRepository.saveAll(causes);
                System.out.println("✅ Default causes added.");
            }

            // ====== DEFAULT ROLES ======
            if (roleRepository.count() == 0) {
                List<Role> roles = Arrays.asList(
                        new Role("Mentee", "ROLE_MENTEE", "participant", false),
                        new Role("Mentor", "ROLE_MENTOR", "participant", true),
                        new Role("Facilitator", "ROLE_FACILITATOR", "participant", true),
                        new Role("Ambassador", "ROLE_AMBASSADOR", "participant", true),
                        new Role("Intercessor", "ROLE_INTERCESSOR", "participant", true),
                        new Role("Coordinator", "ROLE_COORDINATOR", "leadership", false),
                        new Role("Administrator", "ROLE_ADMINISTRATOR", "leadership", true),
                        new Role("Facilitator", "ROLE_FACILITATOR", "leadership", true)
                );

                roleRepository.saveAll(roles);
                System.out.println("✅ Default roles added.");
            }
        };
    }
}
