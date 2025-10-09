package util;

import javax.swing.*;
import java.time.LocalDate;
import java.time.Month;
import java.time.Year;
import java.util.Objects;

public class SimpleDateCombo {

    private final JComboBox<Integer> cbYear;
    private final JComboBox<Integer> cbMonth;
    private final JComboBox<Integer> cbDay;

    public SimpleDateCombo() {
        int y = Year.now().getValue();
        Integer[] years  = new Integer[]{2020,2021,2022,2023,2024,2025,2026};
        Integer[] months = new Integer[]{ 1,2,3,4,5,6,7,8,9,10,11,12 };

        this.cbYear  = new JComboBox<>(years);
        this.cbMonth = new JComboBox<>(months);
        this.cbDay   = new JComboBox<>();

        // Preselección: hoy
        cbYear.setSelectedItem(y);
        cbMonth.setSelectedItem(LocalDate.now().getMonthValue());
        refillDays(getYear(), getMonth());

        cbYear.addActionListener(e -> refillDays(getYear(), getMonth()));
        cbMonth.addActionListener(e -> refillDays(getYear(), getMonth()));
    }

    // Fill the days combo according to year and month
    private void refillDays(int year, int month) {
        Integer keep = cbDay.getSelectedItem() instanceof Integer ? (Integer) cbDay.getSelectedItem() : 1;
        cbDay.removeAllItems();
        // Days in month, considering leap years for February
        int length = Month.of(month).length(Year.isLeap(year));
        for (int d = 1; d <= length; d++) cbDay.addItem(d);
        if (keep <= length) cbDay.setSelectedItem(keep);
    }

    private int getYear()  { return (Integer) Objects.requireNonNull(cbYear.getSelectedItem()); }
    private int getMonth() { return (Integer) Objects.requireNonNull(cbMonth.getSelectedItem()); }
    private int getDay()   { return (Integer) Objects.requireNonNull(cbDay.getSelectedItem()); }

    // Show dialog and return selected date or null if cancelled
    public LocalDate askDate(String title) {
        Object[] msg = {
                "Year:",  cbYear,
                "Month:",  cbMonth,
                "Day:",  cbDay
        };
        int r = JOptionPane.showConfirmDialog(null, msg, title,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r != JOptionPane.OK_OPTION) return null;
        try {
            return LocalDate.of(getYear(), getMonth(), getDay());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Invalid date selected.");
            System.out.println("Invalid date selected: " + ex.getMessage());
            return askDate(title);
        }
    }
}