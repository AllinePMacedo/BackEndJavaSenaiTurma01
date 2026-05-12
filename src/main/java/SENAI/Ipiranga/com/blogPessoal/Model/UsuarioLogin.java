package SENAI.Ipiranga.com.blogPessoal.Model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
//referenciando a classe
//tabela do banco
@Entity
//permite dar nome para a tabela
@Table (name="usuarioLogin")

public class UsuarioLogin {
//referencia aos atributos
	@Id//proximo chave primaria
	@GeneratedValue(strategy=GenerationType.IDENTITY)// atributo que vier será preenchimento auto preenchimento
	private long id;//passam a ser campos
	private String nome;
	private String usuario;
	private String senha;
	private String token;
	private String foto;
	private String tipo;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getSenha() {
		return senha;
	}
	public void setSenha(String senha) {
		this.senha = senha;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getFoto() {
		return foto;
	}
	public void setFoto(String foto) {
		this.foto = foto;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
	

}
