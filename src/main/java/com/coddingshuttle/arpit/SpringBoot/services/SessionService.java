package com.coddingshuttle.arpit.SpringBoot.services;

import com.coddingshuttle.arpit.SpringBoot.entities.SessionEntity;
import com.coddingshuttle.arpit.SpringBoot.entities.UserEntity;
import com.coddingshuttle.arpit.SpringBoot.repositories.SessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;
import org.springframework.stereotype.Service;

import java.io.Serial;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SessionService {

    private final SessionRepository sessionRepository;
    private final int SESSION_LIMIT=2;

    public void generateNewSession(UserEntity user , String refreshToken)
    {
        List<SessionEntity> userSession=sessionRepository.findByUser(user);
        if(userSession.size()==SESSION_LIMIT)
        {
            Collections.sort(userSession,(a,b)->a.getLastUsedAt().compareTo(b.getLastUsedAt()));
            SessionEntity leastRecentlyUse=userSession.get(0);
            sessionRepository.delete(leastRecentlyUse);

        }

        SessionEntity newSession=SessionEntity.builder()
                .user(user)
                .refreshToken(refreshToken)
                .build();

        sessionRepository.save(newSession);

    }

    public void validateSession(String refreshToken)
    {
       SessionEntity session=
               sessionRepository.findByRefreshToken(refreshToken).orElseThrow(()->new SessionAuthenticationException(
                       "Session no found for refresh token"));
       session.setLastUsedAt(LocalDateTime.now());
       sessionRepository.save(session);
//       return true;
    }

}
