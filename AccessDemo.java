
public class AccessDemo {
public String publicText = "Public member";
private String privateText = "Private member";
protected String protectedText = "Protected member";
String defaultText = "Default member";
public void showPrivate() {
System.out.println(privateText);
}
public static void main(String[] args) {
AccessDemo demo = new AccessDemo();
System.out.println(demo.publicText);
demo.showPrivate();
System.out.println(demo.protectedText);
System.out.println(demo.defaultText);
}
}