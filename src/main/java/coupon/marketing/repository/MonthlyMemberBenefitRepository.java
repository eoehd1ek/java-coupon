package coupon.marketing.repository;

import coupon.marketing.domain.MonthlyMemberBenefit;
import jakarta.persistence.LockModeType;
import java.time.Month;
import java.time.Year;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Repository;

@Repository
public interface MonthlyMemberBenefitRepository extends JpaRepository<MonthlyMemberBenefit, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<MonthlyMemberBenefit> findByMemberIdAndYearAndMonth(Long memberId, Year year, Month month);

    Optional<MonthlyMemberBenefit> findTopByYearAndMonthOrderByCouponDiscountAmountDesc(Year year, Month month);
}
