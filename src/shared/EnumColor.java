package shared;

public enum EnumColor {
  GREEN("\u001B[32m"),
  YELLOW("\u001B[33m"),
  GREY("\u001B[37m"),
  RESET("\u001B[0m");

  public final String color;

  EnumColor(String color) {
    this.color = color;
  }
}
