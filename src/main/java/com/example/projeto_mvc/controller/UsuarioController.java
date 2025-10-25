package com.example.projeto_mvc.controller;

import com.example.projeto_mvc.model.Usuario;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private List<Usuario> usuarios = new ArrayList<>();
    private int ID = 0;

    @PostMapping("/novo")
    public boolean cadastrarUsuario(@RequestBody Usuario usuario) {
        usuario.setID(++ID);
        usuarios.add(usuario);
        System.out.println("Novo usuário cadastrado: " + usuario.getNome());
        return true;
    }

    @GetMapping
    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    @GetMapping("/{id}")
    public Usuario getUsuario(@PathVariable int id) {
        Usuario usuario = usuarios.stream()
                .filter(u -> u.getID() == id)
                .findFirst().
                orElse(null);
        return usuario;
    }

    @GetMapping("/search")
    public List<Usuario> buscaPorNome(@RequestParam String nome) {
        return usuarios.stream()
                .filter(u -> u.getNome().toLowerCase().contains(nome.toLowerCase()))
                .toList();
    }

    @DeleteMapping("/{id}")
    public boolean deletarUsuario(@PathVariable int id) {
        Usuario usuarioRemovido = usuarios.stream()
                .filter(u -> u.getID() == id)
                .findFirst()
                .orElse(null);

        if (usuarioRemovido != null) {
            usuarios.remove(usuarioRemovido);
            System.out.println("Usuario removido: " + usuarioRemovido.getNome());
            return true;
        } else {
            System.out.println("Tentativa de deletar usuário inexistente com ID: " + id);
            return false;
        }
    }
}
