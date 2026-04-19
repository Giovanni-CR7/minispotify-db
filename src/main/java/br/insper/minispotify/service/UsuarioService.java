package br.insper.minispotify.service;

import br.insper.minispotify.model.Usuario;
import br.insper.minispotify.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Usuario criar(Usuario usuario) {
        validarCampos(usuario);
        usuario.setAtivo(true);
        if (usuario.getDataCriacao() == null) {
            usuario.setDataCriacao(LocalDateTime.now());
        }
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> listar() {
        return usuarioRepository.findByAtivoTrue();
    }

    public Usuario buscarAtivo(Long id) {
        return usuarioRepository.findById(id)
                .filter(Usuario::isAtivo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado"));
    }

    public Usuario atualizar(Long id, Usuario novo) {
        Usuario atual = buscarAtivo(id);
        atual.setNome(novo.getNome());
        atual.setEmail(novo.getEmail());
        if (novo.getTipoPlano() != null) {
            atual.setTipoPlano(novo.getTipoPlano());
        }
        validarCampos(atual);
        return usuarioRepository.save(atual);
    }

    public void excluir(Long id) {
        Usuario usuario = buscarAtivo(id);
        usuario.setAtivo(false);
        usuarioRepository.save(usuario);
    }

    private void validarCampos(Usuario usuario) {
        if (usuario.getNome() == null || usuario.getNome().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nome é obrigatório");
        }
        if (usuario.getEmail() == null || usuario.getEmail().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email é obrigatório");
        }
        if (usuario.getTipoPlano() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tipo de plano é obrigatório");
        }
    }
}
