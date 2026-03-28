import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.Aluno;
import com.example.CadastroAlunos;
import com.example.SituacaoAluno;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CadastroAlunosTest {

    private CadastroAlunos cadastro;

    @BeforeEach
    void prepararCenario() {
        cadastro = new CadastroAlunos();
    }

    @Test
    void deveAdicionarAlunoCorretamente() {
        Aluno aluno = new Aluno("Ana", 8.0, 9.0);

        cadastro.adicionarAluno(aluno);

        assertEquals(1, cadastro.obterQuantidadeAlunos());
    }

    @Test
    void deveRetornarQuantidadeCorretaDeAlunosAposInsercoes() {
        cadastro.adicionarAluno(new Aluno("Ana", 8.0, 9.0));
        cadastro.adicionarAluno(new Aluno("Bruno", 6.0, 7.0));
        cadastro.adicionarAluno(new Aluno("Carla", 5.0, 4.0));

        assertEquals(3, cadastro.obterQuantidadeAlunos());
    }

    @Test
    void deveInformarQueAlunoExisteNoCadastro() {
        cadastro.adicionarAluno(new Aluno("Daniel", 7.0, 8.0));

        assertTrue(cadastro.existeAluno("Daniel"));
    }

    @Test
    void deveInformarQueAlunoNaoExisteNoCadastro() {
        assertFalse(cadastro.existeAluno("Eduarda"));
    }

    @Test
    void deveCalcularMediaCorretamente() {
        cadastro.adicionarAluno(new Aluno("Felipe", 6.0, 8.0));

        assertEquals(7.0, cadastro.obterMediaDoAluno("Felipe"));
    }

    @Test
    void deveRetornarSituacaoAprovado() {
        cadastro.adicionarAluno(new Aluno("Gabi", 8.0, 9.0));

        assertEquals(SituacaoAluno.APROVADO, cadastro.obterSituacaoDoAluno("Gabi"));
    }

    @Test
    void deveRetornarSituacaoRecuperacao() {
        cadastro.adicionarAluno(new Aluno("Hugo", 5.0, 6.0));

        assertEquals(SituacaoAluno.RECUPERACAO, cadastro.obterSituacaoDoAluno("Hugo"));
    }

    @Test
    void deveRetornarSituacaoReprovado() {
        cadastro.adicionarAluno(new Aluno("Iris", 3.0, 4.0));

        assertEquals(SituacaoAluno.REPROVADO, cadastro.obterSituacaoDoAluno("Iris"));
    }

    @Test
    void deveLancarExcecaoAoCriarAlunoComNomeVazio() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Aluno("", 7.0, 8.0);
        });
    }

    @Test
    void deveLancarExcecaoAoCriarAlunoComNotaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Aluno("Joao", 11.0, 5.0);
        });
    }

    @Test
    void deveLancarExcecaoAoConsultarAlunoNaoCadastrado() {
        assertThrows(IllegalArgumentException.class, () -> {
            cadastro.obterMediaDoAluno("Karen");
        });
    }

}