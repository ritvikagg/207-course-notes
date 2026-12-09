/** represents a rectangle with width and height. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * constructs a rectangle.
   *
   * @param w the width
   * @param h the height
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * calculates the area of the rectangle.
   *
   * @return the area
   */
  public double area() {
    return width * height;
  }

  /**
   * scales the rectangle.
   *
   * @param factor
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * compares the area with another rectangle.
   *
   * @param other the rectangle to compare with
   * @return whether this rectangle has a larger area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}