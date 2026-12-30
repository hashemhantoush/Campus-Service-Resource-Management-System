package Project;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

public class CSRMSGUI extends JFrame {

    private RequestManager manager;
    private DefaultTableModel tableModel;
    private JTable requestTable;

    private JLabel totalValue;
    private JLabel roomValue;
    private JLabel equipmentValue;
    private JLabel technicalValue;
    private JLabel pageTitle;

    private JTextField searchField;

    private final Color NAVY = new Color(22, 34, 58);
    private final Color BLUE = new Color(57, 110, 220);
    private final Color TEAL = new Color(20, 164, 151);
    private final Color PURPLE = new Color(133, 92, 190);
    private final Color BG = new Color(244, 247, 252);
    private final Color TEXT = new Color(39, 50, 69);
    private final Color MUTED = new Color(119, 130, 148);

    public CSRMSGUI() {

        manager = new RequestManager();

        setTitle("CSRMS | Campus Service Management");
        setSize(1200, 760);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);

        add(createSidebar(), BorderLayout.WEST);
        add(createMainPanel(), BorderLayout.CENTER);

        displayRequests();
        updateDashboard();
    }

    private JPanel createSidebar() {

        JPanel side = new JPanel(new BorderLayout());
        side.setBackground(NAVY);
        side.setPreferredSize(new Dimension(230, 0));

        JPanel brand = new JPanel();
        brand.setOpaque(false);
        brand.setLayout(new BoxLayout(brand, BoxLayout.Y_AXIS));
        brand.setBorder(BorderFactory.createEmptyBorder(30, 22, 30, 10));

        JLabel logo = new JLabel("CSRMS");
        logo.setFont(new Font("SansSerif", Font.BOLD, 28));
        logo.setForeground(Color.WHITE);

        brand.add(logo);

        JPanel nav = new JPanel();
        nav.setOpaque(false);
        nav.setBorder(BorderFactory.createEmptyBorder(18, 12, 0, 12));
        nav.setLayout(new BoxLayout(nav, BoxLayout.Y_AXIS));

        JLabel label = new JLabel("  WORKSPACE");
        label.setForeground(new Color(137, 153, 181));
        label.setFont(new Font("SansSerif", Font.BOLD, 10));
        label.setBorder(BorderFactory.createEmptyBorder(0, 8, 12, 0));

        nav.add(label);
        nav.add(navButton("Dashboard", true, e -> showDashboard()));
        nav.add(Box.createVerticalStrut(7));
        nav.add(navButton("All Requests", false, e -> {
            pageTitle.setText("All Requests");
            displayRequests();
        }));
        nav.add(Box.createVerticalStrut(7));
        nav.add(navButton("Create Request", false, e -> createRequest()));
        nav.add(Box.createVerticalStrut(7));
        nav.add(navButton("Search Requests", false, e -> searchRequests()));
        nav.add(Box.createVerticalStrut(7));
        nav.add(navButton("Request Summary", false, e -> displaySummary()));

        JPanel footer = new JPanel();
        footer.setOpaque(false);
        footer.setLayout(new BoxLayout(footer, BoxLayout.Y_AXIS));
        footer.setBorder(BorderFactory.createEmptyBorder(15, 20, 25, 10));

        JLabel foot1 = new JLabel("CAMPUS SERVICE SYSTEM");
        foot1.setFont(new Font("SansSerif", Font.BOLD, 9));
        foot1.setForeground(new Color(137, 153, 181));

        JLabel foot2 = new JLabel("Request Management");
        foot2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        foot2.setForeground(new Color(205, 215, 231));

        footer.add(foot1);
        footer.add(Box.createVerticalStrut(6));
        footer.add(foot2);

        side.add(brand, BorderLayout.NORTH);
        side.add(nav, BorderLayout.CENTER);
        side.add(footer, BorderLayout.SOUTH);

        return side;
    }

    private JButton navButton(String text, boolean selected,
                              java.awt.event.ActionListener action) {

        JButton b = new JButton(text);

        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setForeground(selected ? Color.WHITE : new Color(196, 207, 225));
        b.setBackground(selected ? BLUE : NAVY);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setBorder(BorderFactory.createEmptyBorder(13, 16, 13, 10));
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));

        b.addActionListener(action);

        return b;
    }

    private JPanel createMainPanel() {

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BG);
        main.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 22, 0));

        JPanel heading = new JPanel();
        heading.setOpaque(false);
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));

        pageTitle = new JLabel("Dashboard");
        pageTitle.setFont(new Font("SansSerif", Font.BOLD, 27));
        pageTitle.setForeground(TEXT);

        JLabel greeting = new JLabel(
            "Manage campus service requests in one place."
        );

        greeting.setFont(new Font("SansSerif", Font.PLAIN, 13));
        greeting.setForeground(MUTED);
        greeting.setBorder(BorderFactory.createEmptyBorder(5, 1, 0, 0));

        heading.add(pageTitle);
        heading.add(greeting);

        JButton create = new JButton("+  Create New Request");
        styleButton(create, BLUE);
        create.addActionListener(e -> createRequest());

        header.add(heading, BorderLayout.WEST);
        header.add(create, BorderLayout.EAST);

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JPanel stats = new JPanel(new GridLayout(1, 4, 14, 0));
        stats.setOpaque(false);
        stats.setMaximumSize(new Dimension(Integer.MAX_VALUE, 112));

        totalValue = new JLabel("0");
        roomValue = new JLabel("0");
        equipmentValue = new JLabel("0");
        technicalValue = new JLabel("0");

        stats.add(statCard("TOTAL REQUESTS", totalValue,
            BLUE, "All submitted requests"));

        stats.add(statCard("ROOM BOOKINGS", roomValue,
            PURPLE, "Room reservations"));

        stats.add(statCard("EQUIPMENT LOANS", equipmentValue,
            TEAL, "Equipment requests"));

        stats.add(statCard("TECHNICAL SUPPORT", technicalValue,
            new Color(226, 139, 63), "Support requests"));

        content.add(stats);
        content.add(Box.createVerticalStrut(22));
        content.add(createTablePanel());

        main.add(header, BorderLayout.NORTH);
        main.add(content, BorderLayout.CENTER);

        return main;
    }

    private JPanel statCard(String title, JLabel value,
                            Color accent, String note) {

        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(228, 233, 241)),
            BorderFactory.createEmptyBorder(14, 16, 13, 16)
        ));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JLabel name = new JLabel(title);
        name.setForeground(MUTED);
        name.setFont(new Font("SansSerif", Font.BOLD, 10));

        JPanel dot = new JPanel();
        dot.setBackground(accent);
        dot.setPreferredSize(new Dimension(9, 9));

        top.add(name, BorderLayout.WEST);
        top.add(dot, BorderLayout.EAST);

        value.setFont(new Font("SansSerif", Font.BOLD, 27));
        value.setForeground(TEXT);

        JLabel desc = new JLabel(note);
        desc.setForeground(MUTED);
        desc.setFont(new Font("SansSerif", Font.PLAIN, 10));

        card.add(top, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);
        card.add(desc, BorderLayout.SOUTH);

        return card;
    }

    private JPanel createTablePanel() {

        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(Color.WHITE);

        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(228, 233, 241)),
            BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JPanel labels = new JPanel();
        labels.setOpaque(false);
        labels.setLayout(new BoxLayout(labels, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Recent Requests");
        title.setFont(new Font("SansSerif", Font.BOLD, 17));
        title.setForeground(TEXT);

        JLabel hint = new JLabel(
            "View and manage submitted campus requests"
        );

        hint.setFont(new Font("SansSerif", Font.PLAIN, 11));
        hint.setForeground(MUTED);
        hint.setBorder(BorderFactory.createEmptyBorder(4, 0, 0, 0));

        labels.add(title);
        labels.add(hint);

        JPanel tools = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        tools.setOpaque(false);

        searchField = new JTextField(15);
        searchField.setPreferredSize(new Dimension(180, 34));
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 12));

        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 226, 236)),
            BorderFactory.createEmptyBorder(5, 9, 5, 9)
        ));

        JButton search = new JButton("Search");
        styleButton(search, NAVY);
        search.addActionListener(e -> searchFromField());

        JButton refresh = new JButton("Refresh");
        styleOutlineButton(refresh);

        refresh.addActionListener(e -> {
            searchField.setText("");
            displayRequests();
        });

        tools.add(searchField);
        tools.add(search);
        tools.add(refresh);

        top.add(labels, BorderLayout.WEST);
        top.add(tools, BorderLayout.EAST);

        String[] columns = {
            "REQUEST ID", "REQUESTER", "REQUEST TYPE",
            "PRIORITY", "STATUS"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        requestTable = new JTable(tableModel);

        requestTable.setRowHeight(39);
        requestTable.setFont(new Font("SansSerif", Font.PLAIN, 12));
        requestTable.setForeground(TEXT);
        requestTable.setSelectionBackground(new Color(229, 238, 255));
        requestTable.setSelectionForeground(TEXT);
        requestTable.setShowVerticalLines(false);
        requestTable.setGridColor(new Color(238, 241, 246));
        requestTable.setIntercellSpacing(new Dimension(0, 1));
        requestTable.setFillsViewportHeight(true);

        requestTable.getTableHeader().setFont(
            new Font("SansSerif", Font.BOLD, 10)
        );

        requestTable.getTableHeader().setForeground(MUTED);
        requestTable.getTableHeader().setBackground(
            new Color(247, 249, 252)
        );

        requestTable.getTableHeader().setPreferredSize(
            new Dimension(0, 38)
        );

        requestTable.getColumnModel().getColumn(3)
            .setCellRenderer(new PriorityRenderer());

        requestTable.getColumnModel().getColumn(4)
            .setCellRenderer(new StatusRenderer());

        JScrollPane scroll = new JScrollPane(requestTable);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(Color.WHITE);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        actions.setOpaque(false);

        JButton details = new JButton("View Details");
        JButton update = new JButton("Update Status");
        JButton cancel = new JButton("Cancel Request");

        styleOutlineButton(details);
        styleButton(update, BLUE);
        styleOutlineButton(cancel);

        details.addActionListener(e -> displaySelectedDetails());
        update.addActionListener(e -> updateSelectedStatus());
        cancel.addActionListener(e -> cancelSelectedRequest());

        actions.add(details);
        actions.add(update);
        actions.add(cancel);

        panel.add(top, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(actions, BorderLayout.SOUTH);

        return panel;
    }

    private void styleButton(JButton b, Color color) {

        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setForeground(Color.WHITE);
        b.setBackground(color);
        b.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void styleOutlineButton(JButton b) {

        b.setFont(new Font("SansSerif", Font.BOLD, 11));
        b.setForeground(TEXT);
        b.setBackground(Color.WHITE);

        b.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(216, 223, 234)),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));

        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void showDashboard() {

        pageTitle.setText("Dashboard");
        displayRequests();
        updateDashboard();
    }

    private void displayRequests() {

        if (tableModel == null) return;

        tableModel.setRowCount(0);

        for (int i = 0; i < manager.getRequestCount(); i++) {

            ServiceRequest r = manager.getRequestAt(i);

            if (r != null) {
                tableModel.addRow(new Object[] {
                    r.getRequestID(),
                    r.getRequesterName(),
                    r.getRequestType(),
                    r.getPriority(),
                    r.getStatus()
                });
            }
        }

        updateDashboard();
    }

    private void updateDashboard() {

        if (totalValue == null) return;

        int rooms = 0;
        int equipment = 0;
        int technical = 0;

        for (int i = 0; i < manager.getRequestCount(); i++) {

            ServiceRequest r = manager.getRequestAt(i);

            if (r instanceof RoomBookingRequest) {
                rooms++;
            } else if (r instanceof EquipmentLoanRequest) {
                equipment++;
            } else if (r instanceof TechnicalSupportRequest) {
                technical++;
            }
        }

        totalValue.setText(String.valueOf(manager.getRequestCount()));
        roomValue.setText(String.valueOf(rooms));
        equipmentValue.setText(String.valueOf(equipment));
        technicalValue.setText(String.valueOf(technical));
    }

    private void createRequest() {

        String[] types = {
            "Room Booking",
            "Equipment Loan",
            "Technical Support"
        };

        String type = (String) JOptionPane.showInputDialog(
            this, "Select request type:",
            "Create New Request",
            JOptionPane.QUESTION_MESSAGE, null, types, types[0]
        );

        if (type == null) return;

        try {

            String idText = JOptionPane.showInputDialog(
                this, "Enter Request ID:"
            );

            if (idText == null) return;

            int id = Integer.parseInt(idText);

            String name = JOptionPane.showInputDialog(
                this, "Enter requester name:"
            );

            if (name == null || name.trim().equals("")) return;

            String description = JOptionPane.showInputDialog(
                this, "Enter description:"
            );

            if (description == null || description.trim().equals("")) return;

            String submissionDate = JOptionPane.showInputDialog(
                this, "Enter submission date (DD/MM/YYYY):"
            );

            if (submissionDate == null || submissionDate.trim().equals("")) return;

            String[] priorities = {"LOW", "MEDIUM", "HIGH"};

            String priority = (String) JOptionPane.showInputDialog(
                this, "Select priority:",
                "Priority",
                JOptionPane.QUESTION_MESSAGE,
                null, priorities, priorities[1]
            );

            if (priority == null) return;

            ServiceRequest request;

            if (type.equals("Room Booking")) {

                String room = JOptionPane.showInputDialog(
                    this, "Enter room name:"
                );

                if (room == null || room.trim().equals("")) return;

                String date = JOptionPane.showInputDialog(
                    this, "Enter booking date (DD/MM/YYYY):"
                );

                if (date == null || date.trim().equals("")) return;

                String timeText = JOptionPane.showInputDialog(
                    this, "Enter start time (HHMM, e.g. 0900):"
                );

                if (timeText == null) return;

                int startTime = Integer.parseInt(timeText);

                String durationText = JOptionPane.showInputDialog(
                    this, "Enter duration in minutes:"
                );

                if (durationText == null) return;

                int duration = Integer.parseInt(durationText);

                if (duration <= 0 || !isValidTime(startTime)) {
                    showMessage(
                        "Invalid time or duration.",
                        "Invalid Input",
                        JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }

                request = new RoomBookingRequest(
                    id, name, description, submissionDate,
                    priority, room, date, startTime, duration
                );

            } else if (type.equals("Equipment Loan")) {

                String equipment = JOptionPane.showInputDialog(
                    this, "Enter equipment name:"
                );

                if (equipment == null || equipment.trim().equals("")) return;

                String loanDate = JOptionPane.showInputDialog(
                    this, "Enter loan date (DD/MM/YYYY):"
                );

                if (loanDate == null || loanDate.trim().equals("")) return;

                String returnDate = JOptionPane.showInputDialog(
                    this, "Enter return date (DD/MM/YYYY):"
                );

                if (returnDate == null || returnDate.trim().equals("")) return;

                request = new EquipmentLoanRequest(
                    id, name, description, submissionDate,
                    priority, equipment, loanDate, returnDate
                );

            } else {

                String[] urgencyLevels = {
                    "URGENT",
                    "NOT URGENT"
                };

                String urgency = (String) JOptionPane.showInputDialog(
                    this, "Select urgency level:",
                    "Urgency Level",
                    JOptionPane.QUESTION_MESSAGE,
                    null, urgencyLevels, urgencyLevels[0]
                );

                if (urgency == null) return;

                String location = JOptionPane.showInputDialog(
                    this, "Enter location:"
                );

                if (location == null || location.trim().equals("")) return;

                request = new TechnicalSupportRequest(
                    id, name, description, submissionDate,
                    priority, urgency, location
                );
            }

            int oldCount = manager.getRequestCount();

            manager.addRequest(request);

            if (manager.getRequestCount() > oldCount) {
                showMessage(
                    "The request has been created successfully.",
                    "Request Created",
                    JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                showMessage(
                    "The request could not be created. Check the ID or booking availability.",
                    "Request Not Created",
                    JOptionPane.WARNING_MESSAGE
                );
            }

            displayRequests();

        } catch (NumberFormatException e) {

            showMessage(
                "Please enter a valid number.",
                "Invalid Input",
                JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private void displaySelectedDetails() {

        int row = requestTable.getSelectedRow();

        if (row < 0) {
            showMessage(
                "Please select a request from the table first.",
                "No Request Selected",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int id = Integer.parseInt(
            tableModel.getValueAt(row, 0).toString()
        );

        showDetails(id);
    }

    private void showDetails(int id) {

        ServiceRequest r = manager.findRequestByID(id);

        if (r == null) {
            showMessage(
                "Request not found.",
                "Not Found",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String details =
            "Request ID: " + r.getRequestID()
            + System.lineSeparator() + "Requester: " + r.getRequesterName()
            + System.lineSeparator() + "Description: " + r.getDescription()
            + System.lineSeparator() + "Submission Date: " + r.getSubmissionDate()
            + System.lineSeparator() + "Type: " + r.getRequestType()
            + System.lineSeparator() + "Priority: " + r.getPriority()
            + System.lineSeparator() + "Status: " + r.getStatus();

        if (r instanceof RoomBookingRequest) {

            RoomBookingRequest room = (RoomBookingRequest) r;

            details += System.lineSeparator() + "Room: " + room.getRoomName()
                + System.lineSeparator() + "Booking Date: " + room.getBookingDate()
                + System.lineSeparator() + "Start Time: " + room.getStartTime()
                + System.lineSeparator() + "Duration: " + room.getDurationMinutes() + " minutes";

        } else if (r instanceof EquipmentLoanRequest) {

            EquipmentLoanRequest equipment = (EquipmentLoanRequest) r;

            details += System.lineSeparator() + "Equipment: " + equipment.getEquipmentName()
                + System.lineSeparator() + "Loan Date: " + equipment.getLoanDate()
                + System.lineSeparator() + "Return Date: " + equipment.getReturnDate();

        } else if (r instanceof TechnicalSupportRequest) {

            TechnicalSupportRequest technical = (TechnicalSupportRequest) r;

            details += System.lineSeparator() + "Urgency: " + technical.getUrgencyLevel()
                + System.lineSeparator() + "Location: " + technical.getLocation();
        }

        JTextArea area = new JTextArea(details, 13, 35);
        area.setEditable(false);
        area.setFont(new Font("SansSerif", Font.PLAIN, 13));
        area.setBackground(Color.WHITE);
        area.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JOptionPane.showMessageDialog(
            this, area, "Request Details",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void searchRequests() {

        String text = JOptionPane.showInputDialog(
            this, "Enter Request ID, requester name, type, priority or status:"
        );

        if (text != null && !text.trim().equals("")) {
            filterRequests(text.trim());
        }
    }

    private void searchFromField() {

        String text = searchField.getText().trim();

        if (text.equals("")) {
            displayRequests();
        } else {
            filterRequests(text);
        }
    }

    private void filterRequests(String text) {

        tableModel.setRowCount(0);

        for (int i = 0; i < manager.getRequestCount(); i++) {

            ServiceRequest r = manager.getRequestAt(i);

            if (r != null &&
                (String.valueOf(r.getRequestID()).equalsIgnoreCase(text)
                || r.getRequesterName().toLowerCase().contains(text.toLowerCase())
                || r.getRequestType().toLowerCase().contains(text.toLowerCase())
                || r.getPriority().equalsIgnoreCase(text)
                || r.getStatus().equalsIgnoreCase(text))) {

                tableModel.addRow(new Object[] {
                    r.getRequestID(),
                    r.getRequesterName(),
                    r.getRequestType(),
                    r.getPriority(),
                    r.getStatus()
                });
            }
        }

        if (tableModel.getRowCount() == 0) {
            showMessage(
                "No matching requests found.",
                "Search Results",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void updateSelectedStatus() {

        int row = requestTable.getSelectedRow();

        if (row < 0) {
            showMessage(
                "Please select a request from the table first.",
                "No Request Selected",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int id = Integer.parseInt(
            tableModel.getValueAt(row, 0).toString()
        );

        updateStatusForID(id);
    }

    private void updateStatusForID(int id) {

        ServiceRequest r = manager.findRequestByID(id);

        if (r == null) {
            showMessage(
                "Request not found.",
                "Not Found",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String[] statuses = {
            "UNDER_REVIEW",
            "APPROVED",
            "REJECTED",
            "COMPLETED"
        };

        String status = (String) JOptionPane.showInputDialog(
            this, "Select the new status:",
            "Update Request Status",
            JOptionPane.QUESTION_MESSAGE,
            null, statuses, statuses[0]
        );

        if (status == null) return;

        String old = r.getStatus();

        manager.updateRequestStatus(id, status);

        if (!old.equals(r.getStatus())) {
            showMessage(
                "Request status updated successfully.",
                "Status Updated",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            showMessage(
                "Status was not changed. Check the allowed status transitions.",
                "Status Not Changed",
                JOptionPane.WARNING_MESSAGE
            );
        }

        displayRequests();
    }

    private void cancelSelectedRequest() {

        int row = requestTable.getSelectedRow();

        if (row < 0) {
            showMessage(
                "Please select a request from the table first.",
                "No Request Selected",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int id = Integer.parseInt(
            tableModel.getValueAt(row, 0).toString()
        );

        cancelRequestForID(id);
    }

    private void cancelRequestForID(int id) {

        ServiceRequest r = manager.findRequestByID(id);

        if (r == null) {
            showMessage(
                "Request not found.",
                "Not Found",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to cancel request #" + id + "?",
            "Confirm Cancellation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (choice != JOptionPane.YES_OPTION) return;

        manager.cancelRequest(id);

        if (r.getStatus().equals("CANCELLED")) {
            showMessage(
                "Request cancelled successfully.",
                "Request Cancelled",
                JOptionPane.INFORMATION_MESSAGE
            );
        } else {
            showMessage(
                "This request cannot be cancelled.",
                "Cancellation Not Allowed",
                JOptionPane.WARNING_MESSAGE
            );
        }

        displayRequests();
    }

    private void displaySummary() {

        int rooms = 0;
        int equipment = 0;
        int technical = 0;

        int submitted = 0;
        int review = 0;
        int approved = 0;
        int rejected = 0;
        int completed = 0;
        int cancelled = 0;

        for (int i = 0; i < manager.getRequestCount(); i++) {

            ServiceRequest r = manager.getRequestAt(i);

            if (r instanceof RoomBookingRequest) {
                rooms++;
            } else if (r instanceof EquipmentLoanRequest) {
                equipment++;
            } else if (r instanceof TechnicalSupportRequest) {
                technical++;
            }

            if (r.getStatus().equals("SUBMITTED")) {
                submitted++;
            } else if (r.getStatus().equals("UNDER_REVIEW")) {
                review++;
            } else if (r.getStatus().equals("APPROVED")) {
                approved++;
            } else if (r.getStatus().equals("REJECTED")) {
                rejected++;
            } else if (r.getStatus().equals("COMPLETED")) {
                completed++;
            } else if (r.getStatus().equals("CANCELLED")) {
                cancelled++;
            }
        }

        String summary =
            "Total Requests: " + manager.getRequestCount()
            + System.lineSeparator() + "Room Booking: " + rooms
            + System.lineSeparator() + "Equipment Loan: " + equipment
            + System.lineSeparator() + "Technical Support: " + technical
            + System.lineSeparator() + System.lineSeparator() + "Submitted: " + submitted
            + System.lineSeparator() + "Under Review: " + review
            + System.lineSeparator() + "Approved: " + approved
            + System.lineSeparator() + "Rejected: " + rejected
            + System.lineSeparator() + "Completed: " + completed
            + System.lineSeparator() + "Cancelled: " + cancelled;

        JTextArea area = new JTextArea(summary, 14, 25);
        area.setEditable(false);
        area.setFont(new Font("SansSerif", Font.PLAIN, 13));
        area.setBackground(Color.WHITE);
        area.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JOptionPane.showMessageDialog(
            this, area, "Request Summary",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private boolean isValidTime(int time) {

        int hours = time / 100;
        int minutes = time % 100;

        return hours >= 0 && hours <= 23
            && minutes >= 0 && minutes <= 59;
    }

    private void showMessage(String message, String title, int type) {

        JOptionPane.showMessageDialog(
            this, message, title, type
        );
    }

    private class PriorityRenderer extends DefaultTableCellRenderer {

        public Component getTableCellRendererComponent(
            JTable table, Object value,
            boolean selected, boolean focus,
            int row, int column
        ) {

            JLabel label = (JLabel) super.getTableCellRendererComponent(
                table, value, selected, focus, row, column
            );

            label.setHorizontalAlignment(SwingConstants.CENTER);
            label.setFont(new Font("SansSerif", Font.BOLD, 11));

            if (!selected) {

                String p = value == null ? "" : value.toString();

                if (p.equals("HIGH")) {
                    label.setForeground(new Color(190, 65, 75));
                } else if (p.equals("MEDIUM")) {
                    label.setForeground(new Color(190, 126, 35));
                } else {
                    label.setForeground(new Color(34, 145, 112));
                }
            }

            return label;
        }
    }

    private class StatusRenderer extends DefaultTableCellRenderer {

        public Component getTableCellRendererComponent(
            JTable table, Object value,
            boolean selected, boolean focus,
            int row, int column
        ) {

            JLabel label = (JLabel) super.getTableCellRendererComponent(
                table, value, selected, focus, row, column
            );

            label.setHorizontalAlignment(SwingConstants.CENTER);
            label.setFont(new Font("SansSerif", Font.BOLD, 10));

            if (!selected) {

                String s = value == null ? "" : value.toString();

                if (s.equals("APPROVED") || s.equals("COMPLETED")) {
                    label.setForeground(new Color(29, 139, 101));
                } else if (s.equals("REJECTED") || s.equals("CANCELLED")) {
                    label.setForeground(new Color(190, 65, 75));
                } else if (s.equals("UNDER_REVIEW")) {
                    label.setForeground(new Color(73, 112, 190));
                } else {
                    label.setForeground(new Color(190, 126, 35));
                }
            }

            return label;
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            CSRMSGUI gui = new CSRMSGUI();
            gui.setVisible(true);
        });
    }
}
