package book.book.web.book.api;

import book.book.constants.BookConstants;
import book.book.domain.readingdiary.ReadingDiaryService;
import book.book.domain.readingdiary.dto.BookSaveDto;
import book.book.domain.readingdiary.dto.CalendarEventDto;
import book.book.domain.readingdiary.entity.ReadingDiary;
import book.book.exception.ResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class BookRestController {

    private final ReadingDiaryService readingDiaryService;

    @PostMapping(
            value = "/book/api/save",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDto<Long>> saveBook(@Valid @ModelAttribute BookSaveDto bookSaveDto) {
        ReadingDiary saved = readingDiaryService.save(bookSaveDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto<>(BookConstants.STATUS_201, BookConstants.MESSAGE_201, saved.getDiaryId()));
    }

    @DeleteMapping(value = "/book/api/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseDto<Void>> deleteBook(@PathVariable Long id) {
        readingDiaryService.delete(id);
        return ResponseEntity.ok(new ResponseDto<>(BookConstants.STATUS_200, BookConstants.MESSAGE_200));
    }

    @GetMapping(value = "/api/calendar", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<CalendarEventDto>> getCalendarEvents() {
        return ResponseEntity.ok(readingDiaryService.findCalendarEvents());
    }
}
