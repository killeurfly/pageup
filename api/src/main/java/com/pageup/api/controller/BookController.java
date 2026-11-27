package com.pageup.api.controller;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.pageup.api.model.Book;

public class BookController {

    private String jdbcUrl = "jdbc:mysql://localhost:3306/pageUp";
    private String username = "root";
    private String password = "password";

    @GetMapping
    public List<Book> getAllLivres() {
        List<Book> livres = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection(jdbcUrl, username, password);
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM livres")) {

            while (rs.next()) {
                Book book = new Book();
                book.id = rs.getInt("id");
                book.nom = rs.getString("nom");
                book.auteur = rs.getString("auteur");
                livres.add(book);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return livres;
    }

    @GetMapping("/search")
    public List<Book> chercher(@RequestParam String q) {
        List<Book> livres = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection(jdbcUrl, username, password);
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM livres WHERE nom LIKE '%" + q + "%'")) {
            while (rs.next()) {
                Book book = new Book();
                book.id = rs.getInt("id");
                book.nom = rs.getString("nom");
                livres.add(book);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return livres;
    }

    @PostMapping
    public void ajouterLivre(@RequestBody Book book) {
        try (Connection connection = DriverManager.getConnection(jdbcUrl, username, password);
             PreparedStatement stmt = connection.prepareStatement("INSERT INTO livres (nom, auteur) VALUES (?, ?)")) {

            stmt.setString(1, book.nom);
            stmt.setString(2, book.auteur);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
