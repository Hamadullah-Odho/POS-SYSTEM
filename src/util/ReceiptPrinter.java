package util;

import java.awt.*;
import java.awt.print.*;
import java.util.ArrayList;
import java.util.List;
import model.SaleItem;

public class ReceiptPrinter implements Printable {

    private List<SaleItem> cartItems;
    private String userName;
    private String shopName = "Shop and Save";
    private String footer = "Thank you for shopping!";
    private String address = "Main Market - Hyderabad";
    private String dateAndTime;

    private static final int LINE_WIDTH = 32;  // 58mm printer width
    private static final int NAME_WIDTH = 18;  // product name column width

    public ReceiptPrinter(List<SaleItem> cartItems, String userName, String dateAndTime) {
        this.cartItems = cartItems;
        this.userName = userName;
        this.dateAndTime = dateAndTime;
    }

    @Override
    public int print(Graphics g, PageFormat pf, int pageIndex) throws PrinterException {
        if (pageIndex > 0) return NO_SUCH_PAGE;

        Graphics2D g2d = (Graphics2D) g;
        g2d.translate(pf.getImageableX(), pf.getImageableY());
        g.setFont(new Font("Monospaced", Font.PLAIN, 8));

        int y = 20;

        // ===== Header =====
        g.drawString(centerText(shopName, LINE_WIDTH), 0, y);
        y += 15;
        g.drawString(centerText("RECEIPT", LINE_WIDTH), 0, y);
        y += 10;
        g.drawString("=".repeat(LINE_WIDTH), 0, y);
        y += 15;

        // ===== Details Section =====
        g.drawString(String.format("%-9s: %s", "User", userName), 0, y);
        y += 12;
        g.drawString(String.format("%-9s: %s", "Date", dateAndTime), 0, y);
        y += 12;
        g.drawString("-".repeat(LINE_WIDTH), 0, y);
        y += 15;

        // ===== Item Table Header =====
        g.drawString(String.format("%-18s %4s %8s", "Item", "Qty", "Total"), 0, y);
        y += 10;
        g.drawString("-".repeat(LINE_WIDTH), 0, y);
        y += 12;

        double grandTotal = 0;

        // ===== Item Rows =====
        for (SaleItem item : cartItems) {
            String name = item.getProduct().getName();
            int qty = item.getQuantity();
            double price = item.getProduct().getSellPrice();
            double total = qty * price;
            grandTotal += total;

            List<String> wrapped = wrapTextByWord(name, NAME_WIDTH);

            // First line
            g.drawString(String.format("%-18s %4d %8.2f", wrapped.get(0), qty, total), 0, y);
            y += 12;

            // Additional name lines
            for (int j = 1; j < wrapped.size(); j++) {
                g.drawString("  " + wrapped.get(j), 0, y);
                y += 12;
            }

            // Price line
            g.drawString(String.format("   x %.2f each", price), 0, y);
            y += 15;
        }

        // ===== Totals =====
        g.drawString("-".repeat(LINE_WIDTH), 0, y);
        y += 15;
        g.drawString(String.format("%-18s %12.2f", "Grand Total:", grandTotal), 0, y);
        y += 20;

        // ===== Footer =====
        g.drawString("=".repeat(LINE_WIDTH), 0, y);
        y += 15;
        g.drawString(centerText(footer, LINE_WIDTH), 0, y);
        y += 15;
        g.drawString(centerText(address, LINE_WIDTH), 0, y);
        y += 10;

        return PAGE_EXISTS;
    }

    // ===== Helpers =====
    private String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        return " ".repeat(Math.max(0, padding)) + text;
    }

    private List<String> wrapTextByWord(String text, int maxWidth) {
        List<String> lines = new ArrayList<>();
        String[] words = text.split(" ");
        StringBuilder line = new StringBuilder();

        for (String word : words) {
            if (line.length() + word.length() + 1 > maxWidth) {
                lines.add(line.toString());
                line = new StringBuilder(word);
            } else {
                if (line.length() > 0) line.append(" ");
                line.append(word);
            }
        }
        if (line.length() > 0) lines.add(line.toString());
        return lines;
    }
}
