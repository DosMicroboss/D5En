import java.util.*;

/* =====================================
   Report — продукт
   ===================================== */
class Report {
    private String header;
    private String content;
    private String footer;

    public void setHeader(String header) {
        this.header = header;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setFooter(String footer) {
        this.footer = footer;
    }

    public String getHeader() { return header; }
    public String getContent() { return content; }
    public String getFooter() { return footer; }

    public void show() {
        System.out.println(header);
        System.out.println(content);
        System.out.println(footer);
        System.out.println("---------------------------");
    }
}

interface IReportBuilder {
    void setHeader(String header);
    void setContent(String content);
    void setFooter(String footer);
    Report getReport();
}

class TextReportBuilder implements IReportBuilder {
    private Report report;

    public TextReportBuilder() {
        report = new Report();
    }

    public void setHeader(String header) {
        report.setHeader("=== " + header + " ===");
    }

    public void setContent(String content) {
        report.setContent(content);
    }

    public void setFooter(String footer) {
        report.setFooter("--- " + footer + " ---");
    }

    public Report getReport() {
        return report;
    }
}

class HtmlReportBuilder implements IReportBuilder {
    private Report report;

    public HtmlReportBuilder() {
        report = new Report();
    }

    public void setHeader(String header) {
        report.setHeader("<h1>" + header + "</h1>");
    }

    public void setContent(String content) {
        report.setContent("<p>" + content + "</p>");
    }

    public void setFooter(String footer) {
        report.setFooter("<footer>" + footer + "</footer>");
    }

    public Report getReport() {
        return report;
    }
}

class XmlReportBuilder implements IReportBuilder {
    private Report report;

    public XmlReportBuilder() {
        report = new Report();
    }

    public void setHeader(String header) {
        report.setHeader("<header>" + header + "</header>");
    }

    public void setContent(String content) {
        report.setContent("<content>" + content + "</content>");
    }

    public void setFooter(String footer) {
        report.setFooter("<footer>" + footer + "</footer>");
    }

    public Report getReport() {
        return report;
    }
}

class ReportDirector {

    public void constructReport(IReportBuilder builder) {
        builder.setHeader("Отчет продаж");
        builder.setContent("Продано 120 товаров");
        builder.setFooter("2026");
    }

    public void constructCustomReport(IReportBuilder builder,
                                      String header,
                                      String content,
                                      String footer) {
        builder.setHeader(header);
        builder.setContent(content);
        builder.setFooter(footer);
    }
}

public class Main {

    public static void main(String[] args) {

        ReportDirector director = new ReportDirector();

        IReportBuilder textBuilder = new TextReportBuilder();
        director.constructReport(textBuilder);
        Report textReport = textBuilder.getReport();

        System.out.println("TEXT REPORT:");
        textReport.show();

        IReportBuilder htmlBuilder = new HtmlReportBuilder();
        director.constructReport(htmlBuilder);
        Report htmlReport = htmlBuilder.getReport();

        System.out.println("HTML REPORT:");
        htmlReport.show();

        IReportBuilder xmlBuilder = new XmlReportBuilder();
        director.constructCustomReport(
                xmlBuilder,
                "Статистика",
                "Пользователей: 540",
                "Система аналитики"
        );

        Report xmlReport = xmlBuilder.getReport();

        System.out.println("XML REPORT:");
        xmlReport.show();

        System.out.println("Изменяем отчет после создания:");

        xmlReport.setContent("<content>Пользователей: 999</content>");
        xmlReport.show();
    }
}