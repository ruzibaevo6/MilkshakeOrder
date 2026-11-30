// Contract for anything that can be ordered as a milkshake
public interface Milkshake {
    String getDescription();

    // Price in so'm
    int getPrice();

    // True if a sauce has already been added
    boolean hasSauce();
}
