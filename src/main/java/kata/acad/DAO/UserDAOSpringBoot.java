package kata.acad.DAO;

import kata.acad.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDAOSpringBoot extends JpaRepository<User, Long> {

}
