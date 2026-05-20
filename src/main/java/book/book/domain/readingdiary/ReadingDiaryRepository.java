package book.book.domain.readingdiary;

import book.book.domain.readingdiary.entity.ReadingDiary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReadingDiaryRepository extends JpaRepository<ReadingDiary, Long> {
}
