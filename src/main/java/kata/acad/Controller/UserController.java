package kata.acad.Controller;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Positive;

import kata.acad.Model.User;
import kata.acad.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@Controller
@RequestMapping("/users")
@Validated
public class UserController {

    @Autowired
    private UserService userService;


    @GetMapping
    public String getAllUsers(ModelMap model, HttpServletResponse response) {
        response.setContentType("text/html; charset=UTF-8");
        response.setCharacterEncoding("UTF-8");

        List<User> users = userService.getAllUsers();
        users.forEach(u -> System.out.println("User from DB: " + u.getFirstName() + " " + u.getLastName()));
        model.addAttribute("users", users);
        return "users";
    }
    @GetMapping("/add")
    public String showAddForm(Model model) {
        if (model.containsAttribute("errors")) {
            model.addAttribute("errors", new HashMap<>());
        }
        model.addAttribute("user", new User());
        return "add-user";
    }

    @PostMapping(value = "/add", produces = MediaType.TEXT_HTML_VALUE + "; charset=UTF-8")
    public String saveUser(
            @RequestParam @NotBlank @Pattern(regexp = "^[\\p{L}'-]+(?:\\s[\\p{L}'-]+)*$", message = "Можно использовать только буквы и дефисы(для составных имён)!") String firstName,
            @RequestParam @Pattern(regexp = "^[\\p{L}'-]+(?:\\s[\\p{L}'-]+)*$", message = "Можно использовать только буквы и дефисы(для составных фамилий)!") String lastName,
            @RequestParam @Positive @Max(120) int age,
            Model model
    ) {
        User user = new User(firstName, lastName, age);
        model.addAttribute("user", user);
        userService.addUser(user);
            return "redirect:/users";
    }

    @GetMapping("/edit")
    public String showEditForm(@RequestParam @Positive Long id, Model model) {
        if (!model.containsAttribute("errors")) {
            model.addAttribute("errors", new HashMap<>());
        }
        User user = userService.getUserById(id);
        model.addAttribute("user", user);
        return "edit-user";
    }

    @PostMapping(value = "/edit", produces = MediaType.TEXT_HTML_VALUE + "; charset=UTF-8")
    public String updateUser(
            @RequestParam @Positive Long id,
            @RequestParam @NotBlank @Pattern(regexp = "^[\\p{L}'-]+(?:\\s[\\p{L}'-]+)*$", message = "Можно использовать только буквы и дефисы(для составных имён)!") String firstName,
            @RequestParam @Pattern(regexp = "^[\\p{L}'-]+(?:\\s[\\p{L}'-]+)*$", message = "Можно использовать только буквы и дефисы(для составных фамилий)!") String lastName,
            @RequestParam @Positive @Max(120) int age
    ) {
            User user = userService.getUserById(id);
            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setAge(age);
            userService.updateUser(id, user);
            return "redirect:/users";
    }

    @GetMapping("/delete")
    public String deleteUser(@RequestParam @Positive Long id) {
        userService.deleteUser(id);
        return "redirect:/users";
    }

    @GetMapping("/encoding-test")
    @ResponseBody
    public String testEncoding() {
        return """
           <!DOCTYPE html>
           <html>
           <head>
               <meta charset="UTF-8">
               <title>Тест</title>
           </head>
           <body>
               <h1>Тест кодировки: Добавление пользователя</h1>
           </body>
           </html>
           """;
    }
}




