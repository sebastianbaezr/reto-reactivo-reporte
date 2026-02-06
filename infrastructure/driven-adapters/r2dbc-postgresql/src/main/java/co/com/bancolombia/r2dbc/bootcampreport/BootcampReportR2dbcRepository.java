package co.com.bancolombia.r2dbc.bootcampreport;

import org.springframework.data.r2dbc.repository.Modifying;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface BootcampReportR2dbcRepository extends ReactiveCrudRepository<BootcampReportData, Long> {

    @Modifying
    @Query("""
        INSERT INTO bootcamp_reports (bootcamp_id, capacity_count, technology_count, registered_people, created_at, updated_at)
        VALUES (:#{#report.bootcampId}, COALESCE(:#{#report.capacityCount}, 0), COALESCE(:#{#report.technologyCount}, 0), COALESCE(:#{#report.registeredPeople}, 0), CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)
        ON CONFLICT (bootcamp_id) DO UPDATE SET
            capacity_count = COALESCE(:#{#report.capacityCount}, bootcamp_reports.capacity_count),
            technology_count = COALESCE(:#{#report.technologyCount}, bootcamp_reports.technology_count),
            registered_people = COALESCE(:#{#report.registeredPeople}, bootcamp_reports.registered_people),
            updated_at = CURRENT_TIMESTAMP
        """)
    Mono<Integer> upsert(@Param("report") BootcampReportData report);

    @Modifying
    @Query("""
        UPDATE bootcamp_reports
        SET registered_people = registered_people + 1, updated_at = CURRENT_TIMESTAMP
        WHERE bootcamp_id = :bootcampId
        """)
    Mono<Integer> incrementRegisteredPeople(@Param("bootcampId") Long bootcampId);

    @Modifying
    @Query("""
        UPDATE bootcamp_reports
        SET registered_people = registered_people + 1, updated_at = CURRENT_TIMESTAMP
        WHERE bootcamp_id = ANY(:bootcampIds)
        """)
    Mono<Integer> incrementRegisteredPeopleByIds(@Param("bootcampIds") Long[] bootcampIds);
}
