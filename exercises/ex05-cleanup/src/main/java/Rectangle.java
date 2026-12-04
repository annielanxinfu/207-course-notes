/**
 * A triangle with width and height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Create a Rectangle with the given dimensions.
   *
   * @param w the initial width
   * @param h the initial height
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Return the area of this triangle.
   *
   * @return the width multiplied by the height
   */
  public double area() {
    return width * height;
  }

  /**
   * Multiply both the dimensions by the given factor.
   *
   * @param factor the multiplier to apply to the width and height
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Return true if the other rectangle area is larger than this rectangle area.
   *
   * @param other the rectangle to comapare with
   * @return whether this triangle's area is larger than the other's area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
