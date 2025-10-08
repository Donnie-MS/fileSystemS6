package ar.edu.unahur.obj2;

import java.util.ArrayList;
import java.util.List;

public class FileSystem {
    private List<IElemento> elementos = new ArrayList<>();

    public void agregarElemento(IElemento unIElemento) {
        elementos.add(unIElemento);
    }
    
    public void listar() {
        elementos.stream().forEach(
                e -> {
                    e.mostrar(0);
                });
    }
}
