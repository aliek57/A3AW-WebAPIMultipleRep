package br.edu.utfpr.td.tsi.a3aw.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeParseException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import br.edu.utfpr.td.tsi.a3aw.model.Usuario;
import br.edu.utfpr.td.tsi.a3aw.repository.UsuarioRepository;

@Component
public class UsuarioServiceImpl implements UsuarioService {

	@Autowired
	private UsuarioRepository usuarioRepository;

	private void validarIdade(Usuario usuario) {
        if (usuario.getDataNascimento() == null) {
            throw new RuntimeException("Data de nascimento é obrigatória.");
        }
        
        LocalDate dataNasc;
        try {
            dataNasc = LocalDate.parse(usuario.getDataNascimento());
        } catch (DateTimeParseException e) {
            throw new RuntimeException("Formato válido: AAAA-MM-DD.");
        }
        
        LocalDate hoje = LocalDate.now();
        int idade = Period.between(dataNasc, hoje).getYears();
        
        if (idade < 18) {
            throw new RuntimeException("Usuário menor de 18 anos não é permitido.");
        }
    }
	
	@Override
	public void cadastrar(Usuario usuario) {
		validarIdade(usuario);
		usuario.setId(UUID.randomUUID().toString());
		usuarioRepository.salvar(usuario);
	}

	@Override
	public Usuario localizar(String idUsuario) {
		Optional<Usuario> usuario = usuarioRepository.buscarPorId(idUsuario);
		if (usuario.isPresent()) {
			return usuario.get();
		}
		return null;
	}

	@Override
	public List<Usuario> listarTodos() {
		return usuarioRepository.buscarTodos();
	}

	@Override
	public void atualizar(Usuario usuario) {
		if (usuarioRepository.buscarPorId(usuario.getId()).isEmpty()) {
            throw new RuntimeException("Usuário não encontrado para atualização.");
        }
		validarIdade(usuario);
		usuarioRepository.salvar(usuario);
	}

	@Override
	public void remover(String idUsuario) {
		if (usuarioRepository.buscarPorId(idUsuario).isEmpty()) {
            throw new RuntimeException("Usuário não encontrado para remoção.");
        }
        usuarioRepository.remover(idUsuario);
	}
	
	@Override
    public List<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.buscarPorEmail(email);
    }
}
