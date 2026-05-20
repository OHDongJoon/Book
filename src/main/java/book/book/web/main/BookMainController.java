package book.book.web.main;

import book.book.domain.readingdiary.dto.BookSaveDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
@AllArgsConstructor
public class BookMainController {

    @GetMapping("/")
    public String index() {
        return "main/dashboard";
    }
}
