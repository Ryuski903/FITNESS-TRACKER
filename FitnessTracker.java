public class FitnessTracker {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new FitnessDashboard().setVisible(true);
            }
        });
    }
}


