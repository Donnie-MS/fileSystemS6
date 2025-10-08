package ar.edu.unahur.obj2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Carpeta implements IElemento{
    private String nombre;
    private List<IElemento> elementos = new ArrayList<>();

    public Carpeta(String nombre) {
        this.nombre = nombre;
    }

    public void agregarElemento(IElemento unIElemento) {
        elementos.add(unIElemento);
    }

    @Override
    public String nombre() {
        return this.nombre;
    }

    @Override
    public Integer tamanio() {
        return elementos.stream().mapToInt(elemento -> elemento.tamanio()).sum();
    }

    @Override
    public IElemento archivoMasPesado() {
        return elementos.stream()
                .map(IElemento::archivoMasPesado)
                .max(Comparator.comparingInt(IElemento::tamanio))
                .orElseThrow(() -> new RuntimeException("No hay archivos o carpetas"));
    }

    @Override
    public void mostrar(Integer identacion) {
        System.out.println(" ".repeat(identacion) + "└ " + nombre + " (" + this.tamanio() + "-Bytes)");
        elementos.stream().forEach(e -> e.mostrar(identacion + 3));
    }
}
