package pe.training.bank;

import java.math.BigDecimal;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        //Pregunta 1
        BigDecimal a = new BigDecimal("100.0");
        BigDecimal b = new BigDecimal("100.00");

        System.out.println(a.equals(b));
        System.out.println(a.compareTo(b));
        /**
         *
         * equals: son diferentes porque compara las escala
         * compareTo: ignora la escala compara el valor numerico
         *
         * si tiene relacion ya que al comparar el record con equals retornara diferente su los amount tiene 100.0 y 100.00
         *
         */

        //Pregunta 2
        /***
         *
         * ¿Este Record es completamente inmutable? ¿Es posible modificar el contenido de accounts después de construir el objeto? ¿Cómo evitarías ese problema?
         *
         * No es inmutable, solo impide cambiar la referencia, si se paso una lista al constructor y esta es modificada es decir es mutable.
         * Consulta la solucion para evitar el problema usando List.copyOf()
         *
         */

        //Pregunta 3
        /***
         *
         * fase: representa una etapa del ciclo de vida contruccion
         * goal: es una tarea puntual
         *
         */

        //PArte C
        //pregunta 4
        /***
         * utilizaria BigDecimal para dinero por la escala y la perdida en el redondeo, y tener montos mas exactos
         * BigDecimal:  es la precision, la verbosidad de las operaciones y el rendimiento de memoria
         */

        //pregunta 5
        /***
         *
         * empezar por proyecto con java en lugar de spring es para tener las reglas de negocio separadas
         */

        //pregunta 6
        /***
         * Identifique un error de un test en la cual esperaba otro exception, lo que solucione fue cambiarle la excepcion indicada en los log de la consola
         */

        //Parte E
        /***
         *
         * Eligio la opcion de Conservar para almacenar el importe con mayor precision, la define las persona de negocio
         *
         */

        //commits:
        /***
         * commit 630619d3e5c9c9d5bc11b451c47b327bff95a2d8 (HEAD -> master, origin/master, origin/HEAD)
         * Author: Roberto Herrera <robert_hc_95@hotmail.com>
         * Date:   Tue Dec 8 18:57:33 2026 -0500
         *
         *     feat: correcciones domain
         *
         * commit d67bac5dbf239a350abd325e717ad6e245f0ac47
         * Author: Roberto Herrera <robert_hc_95@hotmail.com>
         * Date:   Tue Dec 8 14:11:20 2026 -0500
         *
         *     commit inicial
         */
    }
}
