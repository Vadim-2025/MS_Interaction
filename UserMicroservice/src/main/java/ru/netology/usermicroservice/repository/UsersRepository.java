package ru.netology.usermicroservice.repository;

import org.springframework.stereotype.Repository;
import ru.netology.usermicroservice.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UsersRepository {
    private final Map<Integer, User> userRepository = new ConcurrentHashMap<>();

    public UsersRepository() {
        repoInit();
    }

    public Optional<User> getUserById(int id) {
        return Optional.ofNullable(userRepository.get(id));
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(userRepository.values());
    }

    private void repoInit() {
        User user1 = new User(1, "Вадим", "Алексеев", "г.Энгельс, ул. Ленина 145", "+79553688976", "v.alekseev@internet.ru");
        User user2 = new User(2, "Наташа", "Ростова", "г.Санкт-Петербург, ул. Толстого 22", "+79772496784", "n.rostova@internet.ru");
        User user3 = new User(3, "Пьер", "Безухов", "г.Санкт-Петербург, ул. Толстого 23", "+79772496785", "p.bezuhov@internet.ru");
        User user4 = new User(4, "Андрей", "Волконский", "г.Ростов, ул. Толстого 166", "+79672496786", "a.volkonskiy@internet.ru");
        userRepository.put(1, user1);
        userRepository.put(2, user2);
        userRepository.put(3, user3);
        userRepository.put(4, user4);
    }
}
