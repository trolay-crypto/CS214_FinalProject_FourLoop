package model;

/** A snack priced per piece, sold in a pack of several pieces. */
public class Snack extends MenuItem {

    private int pieces = 1;

    /**
     * Creates a one-piece snack.
     * @param id unique ID
     * @param name snack name
     * @param basePrice price per piece
     */
    public Snack(String id, String name, double basePrice) {
        super(id, name, basePrice);
    }

    /** @return number of pieces in one serving */
    public int getPieces() { return pieces; }

    /**
     * Changes the number of pieces after validating it.
     * @param pieces a number from 1 to 20
     */
    public void setPieces(int pieces) {
        if (pieces < 1 || pieces > 20) {
            throw new IllegalArgumentException("Pieces must be a whole number from 1 to 20.");
        }
        this.pieces = pieces;
    }

    @Override
    public double computePrice() { return getBasePrice() * pieces; }

    @Override
    public String getType() { return "Snack"; }

    @Override
    public String getExtra() { return String.valueOf(pieces); }

    @Override
    public void setExtra(String text) {
        try {
            setPieces(Integer.parseInt(text == null ? "" : text.trim()));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Pieces must be a whole number from 1 to 20.");
        }
    }

    @Override
    public String getExtraHint() { return "Pieces per serving (1-20)"; }
}
