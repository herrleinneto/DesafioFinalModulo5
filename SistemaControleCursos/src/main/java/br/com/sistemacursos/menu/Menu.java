package br.com.sistemacursos.menu;

import br.com.sistemacursos.model.Aluno;
import br.com.sistemacursos.model.Curso;
import br.com.sistemacursos.model.Matricula;
import br.com.sistemacursos.service.AlunoService;
import br.com.sistemacursos.service.CursoService;
import br.com.sistemacursos.service.MatriculaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

@Component
public class Menu implements CommandLineRunner {

    private final AlunoService alunoService;
    private final CursoService cursoService;
    private final MatriculaService matriculaService;
    private final Scanner scanner = new Scanner(System.in);
    private final DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Menu(AlunoService alunoService, CursoService cursoService,
                MatriculaService matriculaService) {
        this.alunoService = alunoService;
        this.cursoService = cursoService;
        this.matriculaService = matriculaService;
    }

    @Override
    public void run(String... args) {
        int opcao = -1;

        while (opcao != 0) {
            mostrarMenu();

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1 -> cadastrarAluno();
                    case 2 -> listarAlunos();
                    case 3 -> buscarAluno();
                    case 4 -> cadastrarCurso();
                    case 5 -> listarCursos();
                    case 6 -> buscarCurso();
                    case 7 -> realizarMatricula();
                    case 8 -> listarMatriculas();
                    case 0 -> System.out.println("Sistema encerrado.");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Não foi possível realizar a operação: " + e.getMessage());
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("\n===== SISTEMA DE CONTROLE DE CURSOS =====");
        System.out.println("1 - Cadastrar aluno");
        System.out.println("2 - Listar alunos");
        System.out.println("3 - Buscar aluno por e-mail");
        System.out.println("4 - Cadastrar curso");
        System.out.println("5 - Listar cursos");
        System.out.println("6 - Buscar curso por nome");
        System.out.println("7 - Realizar matrícula");
        System.out.println("8 - Listar matrículas");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private void cadastrarAluno() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("E-mail: ");
        String email = scanner.nextLine();

        System.out.print("Data de nascimento (dd/MM/aaaa): ");
        LocalDate dataNascimento = LocalDate.parse(scanner.nextLine(), formatoData);

        alunoService.cadastrar(new Aluno(nome, email, dataNascimento));
        System.out.println("Aluno cadastrado com sucesso!");
    }

    private void listarAlunos() {
        var alunos = alunoService.listar();

        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        for (Aluno aluno : alunos) {
            System.out.println(aluno.getId() + " - " + aluno.getNome()
                    + " | " + aluno.getEmail()
                    + " | Nascimento: " + aluno.getDataNascimento().format(formatoData));
        }
    }

    private void buscarAluno() {
        System.out.print("Digite o e-mail do aluno: ");
        String email = scanner.nextLine();

        var resultado = alunoService.buscarPorEmail(email);

        if (resultado.isPresent()) {
            Aluno aluno = resultado.get();
            System.out.println(aluno.getId() + " - " + aluno.getNome()
                    + " | " + aluno.getEmail()
                    + " | Nascimento: " + aluno.getDataNascimento().format(formatoData));
        } else {
            System.out.println("Aluno não encontrado.");
        }
    }

    private void cadastrarCurso() {
        System.out.print("Nome do curso: ");
        String nome = scanner.nextLine();

        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        System.out.print("Carga horária: ");
        int cargaHoraria = Integer.parseInt(scanner.nextLine());

        cursoService.cadastrar(new Curso(nome, descricao, cargaHoraria));
        System.out.println("Curso cadastrado com sucesso!");
    }

    private void listarCursos() {
        var cursos = cursoService.listar();

        if (cursos.isEmpty()) {
            System.out.println("Nenhum curso cadastrado.");
            return;
        }

        for (Curso curso : cursos) {
            System.out.println(curso.getId() + " - " + curso.getNome()
                    + " | " + curso.getDescricao()
                    + " | " + curso.getCargaHoraria() + " horas");
        }
    }

    private void buscarCurso() {
        System.out.print("Digite o nome ou parte do nome do curso: ");
        String nome = scanner.nextLine();

        var cursos = cursoService.buscarPorNome(nome);

        if (cursos.isEmpty()) {
            System.out.println("Nenhum curso encontrado.");
            return;
        }

        for (Curso curso : cursos) {
            System.out.println(curso.getId() + " - " + curso.getNome()
                    + " | " + curso.getDescricao()
                    + " | " + curso.getCargaHoraria() + " horas");
        }
    }

    private void realizarMatricula() {
        System.out.print("ID do aluno: ");
        Long alunoId = Long.parseLong(scanner.nextLine());

        System.out.print("ID do curso: ");
        Long cursoId = Long.parseLong(scanner.nextLine());

        matriculaService.matricular(alunoId, cursoId);
        System.out.println("Matrícula realizada com sucesso!");
    }

    private void listarMatriculas() {
        var matriculas = matriculaService.listar();

        if (matriculas.isEmpty()) {
            System.out.println("Nenhuma matrícula cadastrada.");
            return;
        }

        for (Matricula matricula : matriculas) {
            System.out.println("Matrícula " + matricula.getId()
                    + " | Aluno: " + matricula.getAluno().getNome()
                    + " | Curso: " + matricula.getCurso().getNome()
                    + " | Data: " + matricula.getDataMatricula().format(formatoData));
        }
    }
}
