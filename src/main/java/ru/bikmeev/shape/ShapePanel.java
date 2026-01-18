package ru.bikmeev.shape;

import javax.swing.*;
import java.util.List;
import java.awt.Graphics;

public class ShapePanel extends JPanel {
    private final List<Shape> shapes;

    public ShapePanel(List<Shape> shapes) {
        this.shapes = shapes;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Shape shape : shapes) {
            shape.draw(g);  //Вызов метода рисования для каждой фигуры
        }
    }

}
