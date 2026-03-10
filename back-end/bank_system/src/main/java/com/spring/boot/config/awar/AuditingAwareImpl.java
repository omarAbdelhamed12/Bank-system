package com.spring.boot.config.awar;

import com.spring.boot.dto.UserDto;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;
@Component
public class AuditingAwareImpl  implements AuditorAware<String> {

    @Override
    public Optional<String> getCurrentAuditor() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String  currentAuditor = "";
        try {
            UserDto userDto = (UserDto) authentication.getPrincipal();
            currentAuditor = userDto.getUserName();

        }catch (Exception exception){
            currentAuditor= (String) authentication.getPrincipal();
        }

        return Optional.of(currentAuditor);
    }
}
