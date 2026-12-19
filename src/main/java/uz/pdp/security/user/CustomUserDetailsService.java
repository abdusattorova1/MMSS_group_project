package uz.pdp.security.user;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import uz.pdp.repository.UserRepository;

/**
 * Foydalanuvchini username bo'yicha yuklaydi. Principal sifatida {@link uz.pdp.entity.User}
 * entity'sining o'zi qaytariladi (u UserDetails'ni amalga oshiradi), shuning uchun controller va
 * service'larda joriy foydalanuvchi ID'sini to'g'ridan-to'g'ri olish mumkin.
 */
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        return userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found: " + username)
                );
    }
}
