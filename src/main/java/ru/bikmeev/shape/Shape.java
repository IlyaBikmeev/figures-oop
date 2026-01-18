package ru.bikmeev.shape;

import java.awt.*;

public abstract class Shape {
    protected Point center;

    public Shape(Point center) {
        this.center = center;
    }

    public abstract void draw(Graphics g);
}
