package book.book.domain.readingdiary;

import book.book.common.YN;
import book.book.domain.readingdiary.dto.CalendarEventDto;
import book.book.domain.readingdiary.entity.QReadingDiary;
import book.book.domain.readingdiary.entity.ReadingDiary;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ReadingDiaryQueryRepository {

    private final JPAQueryFactory queryFactory;

    public Page<ReadingDiary> findList(Pageable pageable) {
        QReadingDiary diary = QReadingDiary.readingDiary;

        List<ReadingDiary> content = queryFactory
                .selectFrom(diary)
                .where(diary.delYn.eq(YN.N))
                .orderBy(diary.createdAt.desc())
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();

        Long total = queryFactory
                .select(diary.count())
                .from(diary)
                .where(diary.delYn.eq(YN.N))
                .fetchOne();

        return new PageImpl<>(content, pageable, total != null ? total : 0L);
    }

    public List<CalendarEventDto> findCalendarEvents() {
        QReadingDiary diary = QReadingDiary.readingDiary;

        return queryFactory
                .selectFrom(diary)
                .where(diary.delYn.eq(YN.N))
                .orderBy(diary.readDate.asc())
                .fetch()
                .stream()
                .map(d -> new CalendarEventDto(
                        d.getTitle(),
                        d.getReadDate().toString(),
                        "/book/" + d.getDiaryId()
                ))
                .toList();
    }
}
