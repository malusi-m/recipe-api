package com.malusi.recipelibrary.user.config;
//
// import org.slf4j.LoggerFactory;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.slf4j.Logger;
//
// import com.malusi.recipelibrary.user.repository.UserRepository;
// import org.springframework.boot.CommandLineRunner;
//
// import com.malusi.recipelibrary.user.entity.User;
//
// @Configuration
// public class UserDataLoader {
//   private static final Logger log = LoggerFactory.getLogger(UserDataLoader.class);
//
//   @Bean
//   CommandLineRunner initUserDatabase(UserRepository repository) {
//
//     return args -> {
//       log.info(
//           "Preloading " + repository.save(new User("malusi", "mhlanga", "mmhlanga", "malusi@example.com", "12345")));
//       log.info("Preloading " + repository.save(new User("Thabo", "Skhosana", "TSkhosana", "thabo@test.com", "test")));
//     };
//
//   }
}
