package Unit_1.Graphics;
import java.awt.*;
public class FontLists {
    public static void main(String[] args){
        String[] fontNames = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
        for(String fontName : fontNames){
            System.out.println(fontName);
        }
    }
}
