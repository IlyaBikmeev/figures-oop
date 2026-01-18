package ru.bikmeev.shape;

public record Point(double x, double y) {
    // смещение точки на dx, dy
    public Point move(double dx, double dy) {
        return new Point(x + dx, y + dy);
    }

    // поворот точки вокруг другой точки (cx, cy) на угол angle в градусах относительно center
    public Point rotate(Point center, double angle) {
        double radians = Math.toRadians(angle);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double nx = cos * (x - center.x) - sin * (y - center.y) + center.x;
        double ny = sin * (x - center.x) + cos * (y - center.y) + center.y;
        return new Point(nx, ny);
    }

    // расстояние до другой точки
    public double distance(Point other) {
        double dx = x - other.x;
        double dy = y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    // масштабирование относительно центра
    public Point scale(Point center, double factor) {
        double nx = center.x + (x - center.x) * factor;
        double ny = center.y + (y - center.y) * factor;
        return new Point(nx, ny);
    }

}
