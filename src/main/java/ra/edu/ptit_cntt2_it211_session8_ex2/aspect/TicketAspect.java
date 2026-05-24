package ra.edu.ptit_cntt2_it211_session8_ex2.aspect;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import ra.edu.ptit_cntt2_it211_session8_ex2.model.entity.ErrorLog;
import ra.edu.ptit_cntt2_it211_session8_ex2.repository.ErrorLogRepository;
import ra.edu.ptit_cntt2_it211_session8_ex2.repository.TicketRepository;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class TicketAspect {

    private final TicketRepository ticketRepository;
    private final ErrorLogRepository errorLogRepository;

    @Around(" execution(* ra.edu.ptit_cntt2_it211_session8_ex2.service.TicketService.bookTicket(..))")
    public Object sanitizePassengerName(ProceedingJoinPoint joinPoint) throws Throwable {

        Object[] args = joinPoint.getArgs();

        String passengerName = (String) args[1];

        passengerName = passengerName.trim().toUpperCase();

        args[1] = passengerName;

        return joinPoint.proceed(args);
    }

    @Before("execution(* ra.edu.ptit_cntt2_it211_session8_ex2.service.TicketService.cancelTicket(..)) " + "&& args(ticketId)")
    public void checkCancelTime(Long ticketId) {

        LocalDateTime limitTime = LocalDateTime.now().plusHours(24);

        Boolean isLessThan24Hours =
                ticketRepository.isCancelTooLate(ticketId, limitTime);

        if (isLessThan24Hours) {
            throw new RuntimeException("Không được hủy vé trong vòng 24 giờ trước giờ bay");
        }
    }

    @AfterThrowing(
            pointcut = "execution(* ra.edu.ptit_cntt2_it211_session8_ex2.service.TicketService.*(..))",
            throwing = "ex"
    )
    public void logError(JoinPoint joinPoint, Exception ex) {

        ErrorLog errorLog = ErrorLog.builder()
                .timestamp(LocalDateTime.now())
                .methodName(joinPoint.getSignature().getName())
                .exceptionMessage(ex.getMessage())
                .build();

        errorLogRepository.save(errorLog);
    }
}
