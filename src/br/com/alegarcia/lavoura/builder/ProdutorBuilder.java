package br.com.alegarcia.lavoura.builder;

import br.com.alegarcia.lavoura.decorator.Ferramenta;
import br.com.alegarcia.lavoura.decorator.FerramentaBasica;
import br.com.alegarcia.lavoura.modelo.Produtor;

/**
 * PADRÃO BUILDER
 * Monta o Produtor por etapas em vez de um construtor com 7 parâmetros.
 *
 *   new ProdutorBuilder().nome("Ana").agronomo().construir();
 *   new ProdutorBuilder().nome("Zé").saude(120).ferramenta("Roçadeira", 9).construir();
 */
public class ProdutorBuilder {
    private String nome = "Produtor(a)";
    private String perfil = "Pequeno Produtor";
    private int forca = 10;
    private int conhecimento = 10;
    private int saude = 80;
    private int insumos = 40;
    private Ferramenta ferramenta = new FerramentaBasica("Facão", 6);

    public ProdutorBuilder nome(String nome) {
        this.nome = nome;
        return this;
    }

    public ProdutorBuilder perfil(String perfil) {
        this.perfil = perfil;
        return this;
    }

    public ProdutorBuilder atributos(int forca, int conhecimento) {
        this.forca = forca;
        this.conhecimento = conhecimento;
        return this;
    }

    public ProdutorBuilder saude(int saude) {
        this.saude = saude;
        return this;
    }

    public ProdutorBuilder insumos(int insumos) {
        this.insumos = insumos;
        return this;
    }

    public ProdutorBuilder ferramenta(String nome, int eficacia) {
        this.ferramenta = new FerramentaBasica(nome, eficacia);
        return this;
    }

    // ----- perfis prontos -----

    public ProdutorBuilder agricultorTradicional() {
        return perfil("Agricultor Tradicional").atributos(14, 6).saude(100).insumos(20)
                .ferramenta("Enxada", 10);
    }

    public ProdutorBuilder agronomo() {
        return perfil("Agrônomo").atributos(5, 16).saude(65).insumos(80)
                .ferramenta("Pulverizador Costal", 5);
    }

    public ProdutorBuilder tecnicoAgricola() {
        return perfil("Técnico Agrícola").atributos(11, 10).saude(85).insumos(40)
                .ferramenta("Trator com Grade", 8);
    }

    public ProdutorBuilder pilotoDeDrone() {
        return perfil("Piloto de Drone").atributos(9, 12).saude(80).insumos(50)
                .ferramenta("Drone de Pulverização", 9);
    }

    public ProdutorBuilder perfilPorOpcao(int opcao) {
        return switch (opcao) {
            case 1 -> agricultorTradicional();
            case 2 -> agronomo();
            case 3 -> tecnicoAgricola();
            case 4 -> pilotoDeDrone();
            default -> this;
        };
    }

    public Produtor construir() {
        if (nome == null || nome.isBlank()) {
            throw new IllegalStateException("Informe o nome do produtor.");
        }
        if (saude <= 0) {
            throw new IllegalStateException("A saúde da lavoura precisa ser positiva.");
        }
        return new Produtor(nome, perfil, forca, conhecimento, saude, insumos, ferramenta);
    }
}
