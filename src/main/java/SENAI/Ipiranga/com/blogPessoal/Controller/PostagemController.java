package SENAI.Ipiranga.com.blogPessoal.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import SENAI.Ipiranga.com.blogPessoal.Model.Postagem;
import SENAI.Ipiranga.com.blogPessoal.Repository.PostagemRepository;

@RestController
@RequestMapping("/postagem")//endereçamento
@CrossOrigin(origins="*", allowedHeaders="*")//permissões


//no controller tem o CRUDE, buscar, 
public class PostagemController { //classe
	@Autowired
	private PostagemRepository repository;
	
	@GetMapping//metodo get do http...get são as buscas
	public ResponseEntity<List<Postagem>> getAll(){
		return ResponseEntity.ok(repository.findAll());
	}
	@GetMapping("/{id}")//chamar a postagem pelo id do http
	public ResponseEntity<Postagem> getById(@PathVariable long id){//long minu primitivo sempre recebe id//long maiusc permite nulo é classe
		return repository.findById(id).map(resp->ResponseEntity.ok(resp)).orElse(ResponseEntity.notFound().build());
	}
	@GetMapping("/titulo/{titulo}")//entre parenteses sem chaves endereço, entre as chaves são os dados
	public ResponseEntity<List<Postagem>> getByTitulo(@PathVariable String titulo){
		return ResponseEntity.ok(repository.findByTituloContainingIgnoreCase(titulo));
	}
	@PostMapping//criando novo registro
	public ResponseEntity<Postagem> post(@RequestBody Postagem postagem){//post metodo pode ser qualquer nome
		return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(postagem));
		
	}
	@PutMapping//alterar
	public ResponseEntity<Postagem> put(@RequestBody Postagem postagem){
		return ResponseEntity.status(HttpStatus.OK).body(repository.save(postagem));		
	}
	@DeleteMapping("/{id}")
		public void delete(@PathVariable long id) {
			repository.deleteById(id);
	}
	
}
