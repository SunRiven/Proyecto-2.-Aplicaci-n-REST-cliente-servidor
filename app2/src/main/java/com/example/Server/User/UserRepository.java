package com.example.Server.User;

import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Integer> {
}
/*
esto en resumidas cuentas significa lo siguiente:
- UserRepository es una interfaz que extiende CrudRepository, lo que le proporciona métodos predefinidos para realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) en la entidad User.
- CrudRepository es una interfaz de Spring Data que proporciona métodos genéricos para interactuar con la base de datos,ç
 como save(), findById(), findAll(), deleteById(), entre otros.
- Al extender CrudRepository, UserRepository hereda estos métodos y puede utilizarlos para gestionar los 
usuarios en la base de datos sin necesidad de escribir código adicional para las operaciones básicas. 
Spring Data se encargará de implementar automáticamente estos métodos en tiempo de ejecución, 
lo que facilita el desarrollo de aplicaciones que interactúan con bases de datos.
*/