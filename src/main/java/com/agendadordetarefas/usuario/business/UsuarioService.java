package com.agendadordetarefas.usuario.business;

import com.agendadordetarefas.usuario.business.converter.UsuarioConverter;
import com.agendadordetarefas.usuario.business.dto.UsuarioDTO;
import com.agendadordetarefas.usuario.infraestructure.entity.Usuario;
import com.agendadordetarefas.usuario.infraestructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioConverter usuarioConverter;

    public UsuarioDTO salvarUsuario (UsuarioDTO usuarioDTO){
        Usuario usuario = usuarioConverter.paraUsuario(usuarioDTO);
        usuario = usuarioRepository.save(usuario);
        return usuarioConverter.paraUsuarioDTO(usuario);
    }

}
