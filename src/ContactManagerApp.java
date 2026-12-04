import ui.ContactManagerFrame;

import javax.swing.SwingUtilities;

public class ContactManagerApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ContactManagerFrame().setVisible(true));
    }
}
