# La casa del papel - Calculadora Geométrica (Java Swing)

Aplicación de escritorio desarrollada en **Java 21** con **Swing** y **JUnit 4** para el cálculo del volumen y la superficie de productos geométricos comercializados por la tienda *La casa del papel* (Caja, Cilindro y Esfera).

## Estructura del proyecto (Eclipse)

- `src/cl/lacasadelpapel/modelo/`
  - `FiguraGeometrica.java`: clase base abstracta con validación de dimensiones positivas.
  - `Caja.java`: cálculo de volumen ($l \cdot w \cdot h$) y superficie ($2(lw + lh + wh)$).
  - `Cilindro.java`: cálculo de volumen ($\pi r^2 h$) y superficie ($2\pi r(r + h)$).
  - `Esfera.java`: cálculo de volumen ($\frac{4}{3}\pi r^3$) y superficie ($4\pi r^2$).
- `src/cl/lacasadelpapel/vista/`
  - `VentanaCalculadora.java`: ventana principal (`JFrame`) con `BorderLayout`, `CardLayout`, `GridBagLayout`, `FlowLayout`, `JPanel`, `JButton` y manejo de `ActionEvent`, `ItemEvent`, `FocusEvent` y `KeyEvent`.
- `src/cl/lacasadelpapel/app/`
  - `Main.java`: punto de entrada con `SwingUtilities.invokeLater`.
- `test/`
  - `FigurasGeometricasTest.java` y `VentanaCalculadoraTest.java`: pruebas automatizadas con JUnit 4.

## Compilación y ejecución desde terminal

```bash
javac -encoding UTF-8 -d bin -cp "lib/*" $(find src test -name "*.java")
java -cp bin cl.lacasadelpapel.app.Main
```

## Ejecución de pruebas JUnit 4

```bash
java -cp "bin:lib/*" org.junit.runner.JUnitCore \
  cl.lacasadelpapel.modelo.FigurasGeometricasTest \
  cl.lacasadelpapel.vista.VentanaCalculadoraTest
```
