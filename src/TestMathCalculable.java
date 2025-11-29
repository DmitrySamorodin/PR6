public class TestMathCalculable {
    public static void main(String[] args) {
        MathCalculable mathCalc = new MathFunc();

        System.out.println("Возведение 2 в степень 3: " + mathCalc.power(2, 3));
        System.out.println("Модуль комплексного числа 3 + 4i: " + mathCalc.complexModulus(3, 4));

        MathFunc mathFunc = new MathFunc();
        double radius = 5.0;
        System.out.println("Длина окружности с радиусом " + radius + ": " + mathFunc.calculateCircleLength(radius));
        System.out.println("Площадь круга с радиусом " + radius + ": " + mathFunc.calculateCircleArea(radius));

        System.out.println("Число PI из интерфейса: " + MathCalculable.PI);
    }
}
