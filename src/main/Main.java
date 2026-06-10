package main;

import domain.ListagemUsuarios;
import domain.Usuario;
import service.AcessoService;
import service.UsuarioService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        UsuarioService usuarioService = new UsuarioService();
        AcessoService acessoService = new AcessoService();

        // cadastro
        usuarioService.cadastrarFuncionario("Carlos", "75365421689", 1001);
        usuarioService.cadastrarGerente("Ana", "56842179851", 2001);
        usuarioService.cadastrarAdministrador("Roberto", "58955794201", 3001);

        // buscando usuarios
        Usuario carlos  = usuarioService.procurarUsuario(1001);
        Usuario ana     = usuarioService.procurarUsuario(2001);
        Usuario roberto = usuarioService.procurarUsuario(3001);

        // listagem
        System.out.println("=== usuarios cadastrados ===");
        for (Usuario u : usuarioService.listarUsuarios()) {
            System.out.println(u);
        }

        // login
        acessoService.acessarSistema(carlos, LocalDate.now(), LocalTime.now());
        acessoService.acessarSistema(ana, LocalDate.now(), LocalTime.now());
        acessoService.acessarSistema(roberto, LocalDate.now(), LocalTime.now());
        System.out.println("\nCarlos, Ana e Roberto logados.");

        // permissoes
        System.out.println("\n=== testando permissoes ===");

        try {
            acessoService.exibirUsuariosLogados(carlos);
        } catch (Exception e) {
            System.out.println("Carlos tentou exibir usuarios logados: " + e.getMessage());
        }

        List<ListagemUsuarios> logados = acessoService.exibirUsuariosLogados(ana);
        System.out.println("Ana exibiu usuarios logados:");
        for (ListagemUsuarios u : logados) {
            System.out.println("  - " + u.getNome() + " | matricula: " + u.getMatricula() + " | entrada: " + u.getEntrada());
        }

        try {
            usuarioService.removerUsuario(1001, 2001);
        } catch (Exception e) {
            System.out.println("Carlos tentou remover Ana: " + e.getMessage());
        }

        try {
            usuarioService.removerUsuario(2001, 1001);
        } catch (Exception e) {
            System.out.println("Ana tentou remover Carlos: " + e.getMessage());
        }

        usuarioService.removerUsuario(3001, 1001);
        System.out.println("Roberto removeu Carlos.");

        // historico de acessos
        System.out.println("\n=== historico de acessos ===");
        for (ListagemUsuarios a : acessoService.exibirAcessos(roberto)) {
            System.out.println("  - " + a.getNome() + " | " + a.getData() + " | entrada: " + a.getEntrada() + " | saida: " + a.getSaida());
        }

        // logout
        acessoService.desconectarSistema(ana);
        acessoService.desconectarSistema(roberto);
        System.out.println("\nAna e Roberto desconectados.");
    }
}