package sn.isi.iage.gestionproduit.services;

import sn.isi.iage.gestionproduit.entities.User;

import java.util.List;

public interface IUser {
     boolean addUser(User user);
     boolean updateUser(User user);
     boolean deleteUser(int idUser);
     User getUserById(int idUser);
     User getUserByUsername(String username);
     List<User> getAllUsers();
}
