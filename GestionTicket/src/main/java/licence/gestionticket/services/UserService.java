package licence.gestionticket.services;

import licence.gestionticket.entities.Etat;
import licence.gestionticket.entities.User;
import licence.gestionticket.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService
{
    @Autowired
    private UserRepository userRepository;

    public User findByLoginUser(String login, String password)
    {
        Optional<User> user =  userRepository.findByLoginUser(login, password);
        if (user.isPresent())
        {
            return user.get();
        }
        else
        {
            return null;
        }
    }

    public List<User> findAll()
    {
        return userRepository.findAll();
    }

    public Optional<User> findById(int id)
    {
        System.out.println("id user = " +id);
        Optional<User> user = userRepository.findById((int)id);
        return user;
    }
}
