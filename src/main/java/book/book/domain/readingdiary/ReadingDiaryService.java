package book.book.domain.readingdiary;

import book.book.common.YN;
import book.book.domain.readingdiary.dto.BookSaveDto;
import book.book.domain.readingdiary.dto.CalendarEventDto;
import book.book.domain.readingdiary.entity.ReadingDiary;
import book.book.domain.uploadfile.UploadFileService;
import book.book.domain.uploadfile.dto.UploadFileDto;
import book.book.exception.ApiNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ReadingDiaryService {

    private final ReadingDiaryRepository repository;
    private final ReadingDiaryQueryRepository queryRepository;
    private final UploadFileService uploadFileService;

    public ReadingDiary save(BookSaveDto dto) {
        List<UploadFileDto> attachments = uploadFileService.findAllUploadFileDtoByUUID(dto.getAttachmentUuids());

        ReadingDiary diary = new ReadingDiary();
        diary.setTitle(dto.getTitle());
        diary.setAuthor(dto.getAuthor());
        diary.setReadDate(dto.getReadDate());
        diary.setRating(dto.getRating());
        diary.setOneLine(dto.getOneLine());
        diary.setContent(dto.getContent());
        diary.setAttachmentJson(attachments.isEmpty() ? null : attachments);

        return repository.save(diary);

    }

    @Transactional(readOnly = true)
    public Page<ReadingDiary> findList(Pageable pageable) {
        return queryRepository.findList(pageable);
    }

    @Transactional(readOnly = true)
    public ReadingDiary findById(Long id) {
        return repository.findById(id)
                .filter(d -> d.getDelYn() == YN.N)
                .orElseThrow(() -> new ApiNotFoundException("독후감", "id", String.valueOf(id)));
    }

    public void delete(Long id) {
        ReadingDiary diary = findById(id);
        diary.setDelYn(YN.Y);
    }

    @Transactional(readOnly = true)
    public List<CalendarEventDto> findCalendarEvents() {
        return queryRepository.findCalendarEvents();
    }
}
