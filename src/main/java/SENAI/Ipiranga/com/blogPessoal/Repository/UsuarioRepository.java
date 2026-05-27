package SENAI.Ipiranga.com.blogPessoal.Repository;
//trabalhar no repositorio com metodos..salvar..alterar..
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SENAI.Ipiranga.com.blogPessoal.Model.Usuario;

@Repository //faz uma ligacao da model com o banco de dados...ela é representante do bdd

public interface UsuarioRepository  extends JpaRepository<Usuario,Long> { //usuari...filha do jpa..long é a chave primaria..interface só herda metodos
	public List<Usuario> findAllByNomeContainingIgnoreCase(String nome);
	public Optional<Usuario> findByUsuarioAndSenha(String usuario, String senha);
	public Optional<Usuario> findByUsuario(String Usuario);
	

}
