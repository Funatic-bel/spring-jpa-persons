package com.example.demo.repository;

import com.example.demo.entity.Person;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class PersonRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Person> getPersonsByCity(String city) {
        List<Person> persons = entityManager
                .createQuery("SELECT p FROM Person p", Person.class)
                .getResultList();

        return persons.stream()
                .filter(p -> p.getCityOfLiving().equalsIgnoreCase(city))
                .collect(Collectors.toList());
    }
}