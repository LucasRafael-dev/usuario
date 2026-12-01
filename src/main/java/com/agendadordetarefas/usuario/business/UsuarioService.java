package com.agendadordetarefas.usuario.business;

import com.agendadordetarefas.usuario.business.converter.UsuarioConverter;
import com.agendadordetarefas.usuario.business.dto.UsuarioDTO;
import com.agendadordetarefas.usuario.infraestructure.entity.Usuario;
import com.agendadordetarefas.usuario.infraestructure.exceptions.ConflitExceptions;
import com.agendadordetarefas.usuario.infraestructure.exceptions.ResourceNotFoundException;
import com.agendadordetarefas.usuario.infraestructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioConverter usuarioConverter;
    private final PasswordEncoder passwordEncoder;

    public UsuarioDTO salvarUsuario (UsuarioDTO usuarioDTO){
        emailExiste(usuarioDTO.getEmail());
        usuarioDTO.setSenha(passwordEncoder.encode(usuarioDTO.getSenha()));
        Usuario usuario = usuarioConverter.paraUsuario(usuarioDTO);
        usuario = usuarioRepository.save(usuario);
        return usuarioConverter.paraUsuarioDTO(usuario);
    }

    public void emailExiste(String email){
        try{
            boolean existe = verificarEmailExistente(email);
            if(existe){
                throw new ConflitExceptions("Email já cadastrado" + email);
            }
        }catch (ConflitExceptions e){
            throw new ConflitExceptions("Email já cadastrado", e.getCause());
        }
    }

    public boolean verificarEmailExistente (String email){
        return usuarioRepository.existsByEmail(email);
    }

    public Usuario buscarUsuarioPorEmail(String email){
        return usuarioRepository.findByEmail(email).orElseThrow(
                ()-> new ResourceNotFoundException("Email não encontrado" + email));
    }

    public void deletaUsuarioPorEmail(String email){
        usuarioRepository.deleteByEmail(email);
    }

}
