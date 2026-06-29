class Square implements Shape {
    private int side;

    public Square(int side) {
        this.side = side;
    }

    public int getArea() {
        return side * side;
    }
}

/*
class Rectangle {
    protected int width;
    protected int height;

    public void setWidth(int width) { this.width = width; }
    public void setHeight(int height) { this.height = height; }
    public int getArea() { return width * height; }
}

class Square extends Rectangle {
    @Override
    public void setWidth(int width) {
        this.width = width;
        this.height = width; // تعديل غير متوقع
    }

    @Override
    public void setHeight(int height) {
        this.width = height;
        this.height = height;
    }
}


Rectangle r = new Square();
r.setWidth(5);
r.setHeight(10);
System.out.println(r.getArea());


المبرمج متوقع:

عرض = 5 ، ارتفاع = 10 → مساحة = 50
لكن Square غيّر القيم وخلاهم متساويين.

 */