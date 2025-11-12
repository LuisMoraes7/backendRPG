package com.example.demo.service;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

     public void criarusuario(Usuario usuario){
        usuarioRepository.save(usuario);
    }

    public List<Usuario> buscarTodosusuarios(){
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> buscarUsuarioPorId(Long id){
        usuarioRepository.findById(id);
        return Optional.empty();
    }

    public void deletarUsuarioPorId(Long id){
        usuarioRepository.deleteById(id);
    }

    public void atualizarUsuario(Long id, Usuario usuarioAtualizado){
        Optional<Usuario> usuarioDoBancoDeDados = buscarUsuarioPorId(id);
        if (usuarioDoBancoDeDados.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "usuario não encontrando no banco de dados");
        }
        Usuario usuarioParaEditar = usuarioDoBancoDeDados.get();
        usuarioParaEditar.setEmail(usuarioAtualizado.getEmail());
        usuarioParaEditar.setSenha(usuarioAtualizado.getSenha());
        usuarioParaEditar.setNome(usuarioAtualizado.getNome());
        
        usuarioRepository.save(usuarioParaEditar);
    }
}
