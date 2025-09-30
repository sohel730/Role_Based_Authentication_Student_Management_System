//package com.example.Student_LMS_one.Security;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//
//@Configuration
//public class Userdetail  {
//
//    @Bean
//    public BCryptPasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
//
//    @Bean
//    public InMemoryUserDetailsManager userDetailsService(BCryptPasswordEncoder encoder) {
//    	
//    	
//    	
//        UserDetails admin = User.builder()
//                .username("admin")
//                .password(encoder.encode("admin123"))
//                .roles("ADMIN")
//                .build();
//
//        UserDetails teacher = User.builder()
//                .username("teacher")
//                .password(encoder.encode("teacher123"))
//                .roles("TEACHER")
//                .build();
//
//        UserDetails student = User.builder()
//                .username("student")
//                .password(encoder.encode("student123"))
//                .roles("STUDENT")
//                .build();
//
//        return new InMemoryUserDetailsManager(admin, teacher, student);
//    }
//}
