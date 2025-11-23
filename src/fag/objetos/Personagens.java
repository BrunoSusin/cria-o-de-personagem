package fag.objetos;

public class Personagens {

	private int id;
	private String nome;
	private String classe;
	private int nivel;
	private boolean vivo;
	
	public Personagens() {
	}
	
	public Personagens(int id, String nome, String classe, int nivel, boolean vivo) {
		super();
		this.id = id;
		this.nome = nome;
		this.classe = classe;
		this.nivel = nivel;
		this.vivo = vivo;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		if(id > 0)
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if (nome != null && !nome.isBlank())
		this.nome = nome;
	}

	public String getClasse() {
		return classe;
	}

	public void setClasse(String classe) {
		if (classe != null && !classe.isBlank())
		this.classe = classe;
	}

	public int getNivel() {
		return nivel;
	}

	public void setNivel(int nivel) {
		if ( nivel < 0)
		this.nivel = nivel;
	}

	public boolean isVivo() {
		return vivo;
	}

	public void setVivo(boolean vivo) {
		this.vivo = vivo;
	}

	public void mostrarResumo () {
		System.out.printf("ID : %d | Nome : %s | Classe : %s | Nivel : %d \n", id, nome, classe, nivel);
	}
	
	@Override
	public String toString() {
		return "Livro [id=" + id + ", nome=" + nome + ", classe=" + classe + ", nivel=" + nivel + "]";
	}
	
}
