import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class NewspaperLayout extends JFrame {

    // ── Palette ──────────────────────────────────────────────────────────────
    private static final Color PAPER      = new Color(245, 240, 232);
    private static final Color INK        = new Color(26,  20,   8);
    private static final Color RULE_LIGHT = new Color(170, 160, 140);
    private static final Color MUTED      = new Color(80,  70,  55);
    private static final Color IMAGE_BG   = new Color(200, 191, 168);

    // ── Fonts ─────────────────────────────────────────────────────────────────
    private static final Font MASTHEAD  = new Font("Serif",  Font.BOLD,  36);
    private static final Font TAGLINE   = new Font("Serif",  Font.ITALIC, 10);
    private static final Font DATELINE  = new Font("SansSerif", Font.PLAIN, 10);
    private static final Font HEADLINE  = new Font("Serif",  Font.BOLD,  20);
    private static final Font SUBHEAD   = new Font("Serif",  Font.ITALIC, 12);
    private static final Font BYLINE    = new Font("SansSerif", Font.ITALIC, 9);
    private static final Font BODY      = new Font("Serif",  Font.PLAIN, 11);
    private static final Font KICKER    = new Font("SansSerif", Font.PLAIN, 9);
    private static final Font COLHEAD   = new Font("Serif",  Font.BOLD,  13);
    private static final Font CAPTION   = new Font("SansSerif", Font.ITALIC, 9);

    public NewspaperLayout() {
        setTitle("The Morning Gazette");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setBackground(PAPER);

        JScrollPane scroll = new JScrollPane(buildPage());
        scroll.setBorder(null);
        scroll.getViewport().setBackground(new Color(210, 200, 180));
        add(scroll);

        setSize(900, 820);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ── Page assembly ─────────────────────────────────────────────────────────
    private JPanel buildPage() {
        JPanel page = new JPanel();
        page.setLayout(new BoxLayout(page, BoxLayout.Y_AXIS));
        page.setBackground(PAPER);
        page.setBorder(new EmptyBorder(20, 28, 20, 28));

        page.add(buildHeader());
        page.add(buildDateline());
        page.add(Box.createVerticalStrut(8));
        page.add(buildLeadStory());
        page.add(buildHRule(2));
        page.add(Box.createVerticalStrut(6));
        page.add(buildThreeColumnSection());
        page.add(Box.createVerticalStrut(8));
        page.add(buildHRule(1));
        page.add(buildFooter());

        return page;
    }

    // ── Header / masthead ──────────────────────────────────────────────────────
    private JPanel buildHeader() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(PAPER);
        p.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(3, 0, 3, 0, INK),
            new EmptyBorder(6, 0, 6, 0)
        ));

        p.add(label("The Independent Voice of the Republic", TAGLINE, MUTED, CENTER));
        p.add(Box.createVerticalStrut(2));
        p.add(label("The Morning Gazette", MASTHEAD, INK, CENTER));
        p.add(Box.createVerticalStrut(2));
        p.add(label("Est. 1847  ·  Printed Daily Except Sunday", TAGLINE, MUTED, CENTER));
        return p;
    }

    // ── Dateline bar ──────────────────────────────────────────────────────────
    private JPanel buildDateline() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(PAPER);
        p.setBorder(new MatteBorder(0, 0, 1, 0, INK));

        p.add(label("Monday, June 2, 2026", DATELINE, MUTED, LEFT),   BorderLayout.WEST);
        p.add(label("Vol. CLXXIX · No. 44", DATELINE, MUTED, CENTER), BorderLayout.CENTER);
        p.add(label("Price: Rs. 10",         DATELINE, MUTED, RIGHT),  BorderLayout.EAST);
        return p;
    }

    // ── Lead story (two-column) ───────────────────────────────────────────────
    private JPanel buildLeadStory() {
        JPanel p = new JPanel(new GridLayout(1, 2, 16, 0));
        p.setBackground(PAPER);
        p.setBorder(new EmptyBorder(8, 0, 8, 0));

        // Left: text
        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBackground(PAPER);
        left.add(label("BREAKING NEWS", KICKER, MUTED, LEFT));
        left.add(Box.createVerticalStrut(2));
        left.add(multilineLabel(
            "Parliament Passes Historic Climate Reform Bill in Landmark Vote",
            HEADLINE, INK, 420));
        left.add(Box.createVerticalStrut(3));
        left.add(multilineLabel(
            "Sweeping legislation marks the most significant environmental policy shift in three decades",
            SUBHEAD, MUTED, 420));
        left.add(Box.createVerticalStrut(2));
        left.add(label("By Margaret Holloway, Chief Political Correspondent", BYLINE, MUTED, LEFT));
        left.add(Box.createVerticalStrut(4));
        left.add(multilineLabel(
            "In an extraordinary session that extended well past midnight, members of parliament cast " +
            "votes that will reshape the nation's environmental commitments for generations. The bill " +
            "passed by a narrow but decisive margin of 312 to 289, ending weeks of fractious debate. " +
            "Prime Minister Chen hailed the result as a turning point for the nation.",
            BODY, INK, 420));

        // Right: photo + caption + continuation
        JPanel right = new JPanel();
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setBackground(PAPER);
        right.add(photoPlaceholder("[Photo: Parliament Chamber]", 380, 110));
        right.add(Box.createVerticalStrut(2));
        right.add(multilineLabel(
            "Members of parliament filing out after the historic overnight vote. Photo: Gazette",
            CAPTION, MUTED, 380));
        right.add(Box.createVerticalStrut(6));
        right.add(multilineLabel(
            "The legislation mandates a 60% reduction in carbon emissions by 2040 and establishes " +
            "a new national green energy fund. Opposition leaders have vowed to challenge key " +
            "provisions in the courts. Full coverage on pages A4, A7.",
            BODY, INK, 380));

        p.add(left);
        p.add(right);
        return p;
    }

    // ── Three-column lower section ────────────────────────────────────────────
    private JPanel buildThreeColumnSection() {
        JPanel p = new JPanel(new GridLayout(1, 3, 0, 0));
        p.setBackground(PAPER);

        p.add(columnPanel(new Object[]{
            "col-head", "Markets Surge on Trade Deal Hopes",
            "byline",   "By Finance Desk",
            "body",     "Equity indices climbed sharply Monday as negotiators signalled a breakthrough " +
                        "in stalled bilateral trade talks. The benchmark index gained 2.3 percent, the " +
                        "largest single-day advance this quarter.",
            "rule",     null,
            "col-head", "Arts & Culture",
            "body",     "The National Museum unveiled its most ambitious exhibition to date, drawing " +
                        "record opening-day crowds despite heavy monsoon rains across the valley."
        }, true, false));

        p.add(columnPanel(new Object[]{
            "col-head", "City & Region",
            "byline",   "By Local Desk",
            "photo",    "[City Photo]",
            "caption",  "Ring Road works entered week three.",
            "body",     "Municipal officials announced a revised completion date for the Ring Road " +
                        "expansion after engineering assessments revealed subsurface complications. " +
                        "Commuters should expect delays through July."
        }, true, true));

        p.add(columnPanel(new Object[]{
            "col-head", "Opinion",
            "body",     "\"Reform is never comfortable. But the alternative — inaction — carries " +
                        "costs far steeper than any short-term disruption to industry.\"",
            "byline",   "— Editorial Board",
            "rule",     null,
            "col-head", "Weather",
            "body",     "Partly cloudy with afternoon showers likely. High 24 °C, Low 17 °C. " +
                        "Monsoon season continues through August."
        }, false, false));

        return p;
    }

    // Builds one vertical column panel from a simple instruction list
    private JPanel columnPanel(Object[] items, boolean borderRight, boolean borderLeft) {
        JPanel col = new JPanel();
        col.setLayout(new BoxLayout(col, BoxLayout.Y_AXIS));
        col.setBackground(PAPER);

        int leftPx  = borderLeft  ? 10 : 0;
        int rightPx = borderRight ? 10 : 0;
        col.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(0, borderLeft ? 1 : 0, 0, borderRight ? 1 : 0, RULE_LIGHT),
            new EmptyBorder(0, leftPx, 0, rightPx)
        ));

        for (int i = 0; i < items.length; i += 2) {
            String type = (String) items[i];
            String text = (String) items[i + 1];
            switch (type) {
                case "col-head" -> {
                    col.add(Box.createVerticalStrut(6));
                    col.add(multilineLabel(text, COLHEAD, INK, 260));
                    col.add(new JSeparator());
                    col.add(Box.createVerticalStrut(2));
                }
                case "byline"   -> { col.add(label(text, BYLINE, MUTED, LEFT)); col.add(Box.createVerticalStrut(2)); }
                case "body"     -> { col.add(multilineLabel(text, BODY, INK, 260)); col.add(Box.createVerticalStrut(4)); }
                case "caption"  -> { col.add(multilineLabel(text, CAPTION, MUTED, 260)); col.add(Box.createVerticalStrut(2)); }
                case "rule"     -> col.add(new JSeparator());
                case "photo"    -> { col.add(Box.createVerticalStrut(4)); col.add(photoPlaceholder(text, 260, 70)); col.add(Box.createVerticalStrut(2)); }
            }
        }
        col.add(Box.createVerticalGlue());
        return col;
    }

    // ── Footer ────────────────────────────────────────────────────────────────
    private JPanel buildFooter() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(PAPER);
        p.setBorder(new EmptyBorder(4, 0, 0, 0));
        p.add(label("Continued on Pages A4, A7, B1", DATELINE, MUTED, LEFT),      BorderLayout.WEST);
        p.add(label("gazette.np | subscribe@gazette.np", DATELINE, MUTED, CENTER), BorderLayout.CENTER);
        p.add(label("© 2026 The Morning Gazette",        DATELINE, MUTED, RIGHT),  BorderLayout.EAST);
        return p;
    }

    // ── Helpers ───────────────────────────────────────────────────────────────
    private static final int LEFT   = SwingConstants.LEFT;
    private static final int CENTER = SwingConstants.CENTER;
    private static final int RIGHT  = SwingConstants.RIGHT;

    private JLabel label(String text, Font font, Color color, int align) {
        JLabel l = new JLabel(text, align);
        l.setFont(font);
        l.setForeground(color);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        l.setMaximumSize(new Dimension(Integer.MAX_VALUE, l.getPreferredSize().height));
        return l;
    }

    /** Wrapping multi-line text area styled to look like a JLabel */
    private JTextArea multilineLabel(String text, Font font, Color fg, int wrapWidth) {
        JTextArea ta = new JTextArea(text);
        ta.setFont(font);
        ta.setForeground(fg);
        ta.setBackground(PAPER);
        ta.setEditable(false);
        ta.setFocusable(false);
        ta.setLineWrap(true);
        ta.setWrapStyleWord(true);
        ta.setOpaque(true);
        ta.setAlignmentX(Component.LEFT_ALIGNMENT);
        ta.setMaximumSize(new Dimension(wrapWidth, Integer.MAX_VALUE));
        return ta;
    }

    /** Grey box simulating a photo */
    private JPanel photoPlaceholder(String caption, int w, int h) {
        JPanel ph = new JPanel(new BorderLayout());
        ph.setBackground(IMAGE_BG);
        ph.setPreferredSize(new Dimension(w, h));
        ph.setMaximumSize(new Dimension(w, h));
        ph.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel lbl = new JLabel(caption, SwingConstants.CENTER);
        lbl.setFont(CAPTION);
        lbl.setForeground(MUTED);
        ph.add(lbl, BorderLayout.CENTER);
        return ph;
    }

    private JSeparator buildHRule(int thickness) {
        JSeparator sep = new JSeparator();
        sep.setForeground(INK);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, thickness));
        sep.setPreferredSize(new Dimension(0, thickness));
        return sep;
    }

    // ── Entry point ───────────────────────────────────────────────────────────
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception ignored) {}
            new NewspaperLayout();
        });
    }
}