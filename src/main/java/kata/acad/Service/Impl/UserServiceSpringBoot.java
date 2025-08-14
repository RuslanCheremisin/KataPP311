package kata.acad.Service.Impl;

import kata.acad.DAO.UserDAO;
import kata.acad.DAO.UserDAOSpringBoot;
import kata.acad.Model.User;
import kata.acad.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityNotFoundException;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Primary
public class UserServiceSpringBoot implements UserService {
    @Autowired
    private UserDAO userDAO;
    @Autowired
    private UserDAOSpringBoot userDAOSpringBoot;

    @Transactional
    @Override
    public void addUser(User user) {
        userDAOSpringBoot.save(user);
    }

    @Transactional
    @Override
    public void updateUser(Long id, User user) {
        User existingUser;
        try {
            existingUser = userDAOSpringBoot.findById(id).get();
        } catch (NoSuchElementException e) {
            throw new EntityNotFoundException("Entity with ID " + id + " not found");
        }

        existingUser.setFirstName(user.getFirstName());
        existingUser.setLastName(user.getLastName());
        existingUser.setAge(user.getAge());
        userDAOSpringBoot.save(existingUser);

    }

    @Transactional(readOnly = true)
    @Override
    public List<User> getAllUsers() {
        return userDAOSpringBoot.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public User getUserById(Long id) {
        try {
        return userDAOSpringBoot.findById(id).get();
        } catch (NoSuchElementException e) {
            throw new EntityNotFoundException("Entity with ID " + id + " not found");
        }
    }

    @Transactional
    @Override
    public void deleteUser(Long id) {
        User existingUser;
        try {
            existingUser = userDAOSpringBoot.findById(id).get();
        } catch (NoSuchElementException e) {
            throw new EntityNotFoundException("Entity with ID " + id + " not found");
        }
        userDAOSpringBoot.delete(existingUser);
    }

    @Transactional
    @Override
    public void deleteAllUsers() {
        userDAOSpringBoot.deleteAll();
    }



}
