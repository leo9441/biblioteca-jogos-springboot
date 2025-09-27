package br.com.bibliotecajogos.config;

import br.com.bibliotecajogos.entity.Categoria;
import br.com.bibliotecajogos.entity.Jogo;
import br.com.bibliotecajogos.enums.Dificuldade;
import br.com.bibliotecajogos.repository.CategoriaRepository;
import br.com.bibliotecajogos.repository.JogoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;

@Component
@Profile("dev")
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private JogoRepository jogoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Override
    public void run(String... args) throws Exception {
        // A lógica agora verifica o repositório de Jogos, que é mais central.
        if (jogoRepository.count() == 0) {
            System.out.println(">>> Populando banco de dados de desenvolvimento com dados detalhados...");

            // Criar Categorias com mais detalhes
            Categoria rpg = new Categoria();
            rpg.setNome("RPG");
            rpg.setDescricao("Role-Playing Games, focados em narrativa e progressão de personagem.");

            Categoria acao = new Categoria();
            acao.setNome("Ação");
            acao.setDescricao("Jogos focados em reflexos, coordenação e tempo de reação.");

            Categoria estrategia = new Categoria();
            estrategia.setNome("Estratégia");
            estrategia.setDescricao("Jogos que exigem planejamento cuidadoso e táticas para vencer.");

            Categoria aventura = new Categoria();
            aventura.setNome("Aventura");
            aventura.setDescricao("Foco em exploração, quebra-cabeças e narrativa interativa.");

            categoriaRepository.saveAll(Arrays.asList(rpg, acao, estrategia, aventura));

            // Criar Jogos com todos os novos campos
            Jogo jogo1 = new Jogo();
            jogo1.setTitulo("The Witcher 3: Wild Hunt");
            jogo1.setAutor("CD Projekt Red");
            jogo1.setAnoPublicacao(2015);
            jogo1.setGenero("RPG de Ação");
            jogo1.setDescricao("Um caçador de monstros profissional busca por sua filha adotiva em um vasto mundo aberto.");
            jogo1.setPlataforma("PC, PS4, Xbox One, Switch");
            jogo1.setTempoEstimado(100);
            jogo1.setDataLancamento(LocalDate.of(2015, 5, 19));
            jogo1.setNota(9.8);
            jogo1.setDificuldade(Dificuldade.DIFÍCIL);
            jogo1.setMultiplayer(false);
            jogo1.setPreco(new BigDecimal("79.90"));
            jogo1.setLojaUrl("https://store.steampowered.com/app/292030/The_Witcher_3_Wild_Hunt/");
            jogo1.setUrlCapa("https://upload.wikimedia.org/wikipedia/pt/thumb/0/06/TW3_Wild_Hunt.png/270px-TW3_Wild_Hunt.png");
            jogo1.setFinalizado(true);
            jogo1.setDataAdicionado(LocalDate.now());
            jogo1.setDataFinalizacao(LocalDate.of(2021, 10, 15));
            jogo1.setCategoria(rpg);

            Jogo jogo2 = new Jogo();
            jogo2.setTitulo("Red Dead Redemption 2");
            jogo2.setAutor("Rockstar Games");
            jogo2.setAnoPublicacao(2018);
            jogo2.setGenero("Ação-Aventura");
            jogo2.setDescricao("A história de Arthur Morgan, um fora da lei em uma gangue no final da era do Velho Oeste americano.");
            jogo2.setPlataforma("PC, PS4, Xbox One");
            jogo2.setTempoEstimado(60);
            jogo2.setDataLancamento(LocalDate.of(2018, 10, 26));
            jogo2.setNota(9.9);
            jogo2.setDificuldade(Dificuldade.MÉDIO);
            jogo2.setMultiplayer(true);
            jogo2.setPreco(new BigDecimal("119.00"));
            jogo2.setLojaUrl("https://store.steampowered.com/app/1174180/Red_Dead_Redemption_2/");
            jogo2.setUrlCapa("https://upload.wikimedia.org/wikipedia/pt/e/e7/Red_Dead_Redemption_2.png");
            jogo2.setFinalizado(true);
            jogo2.setDataAdicionado(LocalDate.now().minusMonths(6));
            jogo2.setDataFinalizacao(LocalDate.of(2022, 3, 20));
            jogo2.setCategoria(acao);

            Jogo jogo3 = new Jogo();
            jogo3.setTitulo("Baldur's Gate 3");
            jogo3.setAutor("Larian Studios");
            jogo3.setAnoPublicacao(2023);
            jogo3.setGenero("RPG");
            jogo3.setDescricao("Um RPG da nova geração situado no universo de Dungeons and Dragons.");
            jogo3.setPlataforma("PC, PS5");
            jogo3.setTempoEstimado(150);
            jogo3.setDataLancamento(LocalDate.of(2023, 8, 3));
            jogo3.setNota(10.0);
            jogo3.setDificuldade(Dificuldade.DIFÍCIL);
            jogo3.setMultiplayer(true);
            jogo3.setPreco(new BigDecimal("199.99"));
            jogo3.setLojaUrl("https://store.steampowered.com/app/1086940/Baldurs_Gate_3/");
            jogo3.setUrlCapa("https://upload.wikimedia.org/wikipedia/pt/1/18/Baldur%27s_Gate_III_Larian_Studios_key_art.png");
            jogo3.setFinalizado(false);
            jogo3.setDataAdicionado(LocalDate.now().minusDays(10));
            jogo3.setDataFinalizacao(null); // Jogo não finalizado
            jogo3.setCategoria(rpg);

            jogoRepository.saveAll(Arrays.asList(jogo1, jogo2, jogo3));

            System.out.println(">>> Banco de dados populado com sucesso!");
        } else {
            System.out.println(">>> O banco de dados já está populado. Nenhuma ação foi tomada.");
        }
    }
}