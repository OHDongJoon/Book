package book.book.web.book;

import book.book.domain.readingdiary.ReadingDiaryService;
import book.book.domain.readingdiary.dto.BookSaveDto;
import book.book.domain.readingdiary.dto.ReadingDiaryListDto;
import book.book.domain.readingdiary.entity.ReadingDiary;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class BookController {

    private final ReadingDiaryService readingDiaryService;

    @GetMapping("/book/list")
    public String list(@RequestParam(defaultValue = "1") int page,
                       @RequestParam(defaultValue = "10") int size,
                       Model model) {
        Page<ReadingDiary> diaryPage = readingDiaryService.findList(PageRequest.of(page - 1, size));
        Page<ReadingDiaryListDto> dtoPage = diaryPage.map(ReadingDiaryListDto::new);

        model.addAttribute("page", dtoPage);
        model.addAttribute("currentPage", page);
        return "main/list";
    }

    @GetMapping("/book/{id}")
    public String detail(@PathVariable Long id, Model model) {
        ReadingDiary diary = readingDiaryService.findById(id);
        model.addAttribute("diary", diary);
        return "main/detail";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "main/dashboard";
    }

    @GetMapping("/register")
    public String register(@ModelAttribute("saveDto") BookSaveDto saveDto) {
        return "main/register";
    }
}
