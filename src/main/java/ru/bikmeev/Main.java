package ru.bikmeev;

import ru.bikmeev.shape.Point;
import ru.bikmeev.shape.Shape;
import ru.bikmeev.shape.ShapePanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();

        // По умолчанию фигура для создания
        String[] shapeType = {"Circle"}; // массив, чтобы можно было менять из лямбды

        // Панель для рисования
        ShapePanel shapePanel = new ShapePanel(shapes);
        shapePanel.setPreferredSize(new Dimension(500, 500));

        // Панель кнопок
        JPanel buttonPanel = new JPanel();
        JButton circleBtn = new JButton("Circle");
        JButton rectBtn = new JButton("Rectangle");
        JButton squareBtn = new JButton("Square");

        circleBtn.addActionListener(e -> shapeType[0] = "Circle");
        rectBtn.addActionListener(e -> shapeType[0] = "Rectangle");
        squareBtn.addActionListener(e -> shapeType[0] = "Square");

        buttonPanel.add(circleBtn);
        buttonPanel.add(rectBtn);
        buttonPanel.add(squareBtn);

        // Добавляем MouseListener для спавна фигур по клику
        shapePanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Point clickPoint = new Point(e.getX(), e.getY());
                switch (shapeType[0]) {
                    //Раскомментить после реализации классов
//                    case "Circle" -> shapes.add(new Circle(clickPoint, 40));
//                    case "Rectangle" -> shapes.add(new Rectangle(clickPoint, 80, 50));
//                    case "Square" -> shapes.add(new Square(clickPoint, 60));
                }
                shapePanel.repaint();
            }
        });

        // Главное окно
        JFrame frame = new JFrame("Interactive Shapes Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.add(shapePanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.pack();
        frame.setVisible(true);
    }
}
