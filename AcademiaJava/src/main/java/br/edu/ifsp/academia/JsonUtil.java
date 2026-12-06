package br.edu.ifsp.academia;

import java.util.Locale;

public class JsonUtil {
    private JsonUtil() { }

    public static String alunoParaJson(Aluno aluno) {
        return String.format(Locale.US,
            "{\n" +
            "  \"nome\": \"%s\",\n" +
            "  \"idade\": %d,\n" +
            "  \"peso\": %.2f,\n" +
            "  \"altura\": %.2f,\n" +
            "  \"objetivo\": \"%s\"\n" +
            "}",
            escaparJson(aluno.getNome()), aluno.getIdade(), aluno.getPeso(),
            aluno.getAltura(), escaparJson(aluno.getObjetivo()));
    }

    private static String escaparJson(String valor) {
        return valor.replace("\\", "\\\\").replace("\"", "\\\"")
                    .replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
    }
}