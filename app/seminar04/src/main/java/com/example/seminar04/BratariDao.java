package com.example.seminar04;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface BratariDao {
    // 1. inserare - intoarce id ul generat
    @Insert
    long insert(Bratara bratara);

    // 2. selectia tuturor inregistrarilor
    @Query("SELECT * FROM bratari")
    List<Bratara> getAll();

    // 3. selectie dupa criteriu:

    // marca (cautare partiala, fara diferenta de majuscule)
    @Query("SELECT * FROM bratari WHERE marca LIKE '%' || :marca || '%'")
    List<Bratara> getByMarca(String marca);

    // rating minim
    @Query("SELECT * FROM bratari WHERE rating >= :ratingMinim ORDER BY rating desc")
    List<Bratara> getByRatingMinim(float ratingMinim);

    // 4. alte metode

    // un singur obiect dupa id
    @Query("SELECT * FROM bratari WHERE id = :id")
    Bratara getById(long id);

    // modificare
    @Update
    int update(Bratara bratara);

    // stergere
    @Delete
    int delete(Bratara bratara);

    // stergerea tuturor inregistrarilor
    @Query("DELETE FROM bratari")
    void deleteAll();

    // nr de inregistrari
    @Query("SELECT COUNT(*) FROM bratari")
    int count();
}
