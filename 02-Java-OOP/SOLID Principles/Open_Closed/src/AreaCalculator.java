class AreaCalculator {
    // يمكنها حساب مساحة أي كائن يطبق الواجهة Shape
    public double calculateArea(Shape shape) {
        return shape.calculateArea();
    }
}
/*
// لا نستخدم الواجهات أو التجريد
class AreaCalculator {
    public double calculateArea(Object shape) {
        if (shape instanceof Rectangle) {
            Rectangle rect = (Rectangle) shape;
            return rect.width * rect.height;
        } else if (shape instanceof Circle) {
            Circle circle = (Circle) shape;
            return Math.PI * circle.radius * circle.radius;
        }
        // إذا أضفنا شكلاً جديداً (Triangle)، يجب تعديل هذه الدالة
        return 0;
    }
}
 */