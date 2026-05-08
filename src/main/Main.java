
package main;

import domain.*;
import service.AcessoService;
import service.UsuarioService;

import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        UsuarioService usuarioService = new UsuarioService();
        AcessoService acessoService = new AcessoService();

        // cadastrando usuarios
        usuarioService.cadastrarFuncionario("Carlos", "75365421689", 1001);
        usuarioService.cadastrarGerente("Ana", "56842179851", 2001);
        usuarioService.cadastrarAdministrador("Roberto", "58955794201", 3001);

        System.out.println("=== usuarios cadastrados ===");
        for (Usuario u : usuarioService.listarUsuarios().values()) {
            System.out.println(u);
        }

        // buscando usuarios
        Usuario carlos = usuarioService.procurarUsuario(1001);
        Usuario ana = usuarioService.procurarUsuario(2001);
        Usuario roberto = usuarioService.procurarUsuario(3001);

        // acessando o sistema
        System.out.println("\n=== acessando o sistema ===");
        acessoService.acessarSistema(carlos, LocalDate.now(), LocalTime.now());
        acessoService.acessarSistema(ana, LocalDate.now(), LocalTime.now());
        acessoService.acessarSistema(roberto, LocalDate.now(), LocalTime.now());
        System.out.println("carlos, ana e roberto logados.");

        // testando permissoes
        System.out.println("\n=== testando permissoes ===");

        // funcionario tenta exibir usuarios logados
        try {
            acessoService.exibirUsuariosLogados(carlos);
        } catch (Exception e) {
            System.out.println("carlos tentou exibir usuarios logados: " + e.getMessage());
        }

        // gerente exibe usuarios logados
        try {
            System.out.println("ana exibiu usuarios logados: " + acessoService.exibirUsuariosLogados(ana));
        } catch (Exception e) {
            System.out.println("ana tentou exibir usuarios logados: " + e.getMessage());
        }

        // funcionario tenta remover usuario
        try {
            usuarioService.removerUsuario(carlos, 2001);
        } catch (Exception e) {
            System.out.println("carlos tentou remover ana: " + e.getMessage());
        }

        // gerente tenta remover usuario
        try {
            usuarioService.removerUsuario(ana, 1001);
        } catch (Exception e) {
            System.out.println("ana tentou remover carlos: " + e.getMessage());
        }

        // administrador remove usuario
        try {
            usuarioService.removerUsuario(roberto, 1001);
            System.out.println("roberto removeu carlos com sucesso.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // exibindo acessos
        System.out.println("\n=== exibindo acessos ===");
        try {
            for (Acesso a : acessoService.exibirAcessos(roberto)) {
                System.out.println(a);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // desconectando
        System.out.println("\n=== desconectando ===");
        acessoService.desconectarSistema(ana, LocalTime.now());
        System.out.println("ana desconectada.");

        acessoService.desconectarSistema(roberto, LocalTime.now());
        System.out.println("roberto desconectado.");
    }
}