package ca.hccis.panini.bo;

import ca.hccis.panini.dao.PaniniOrderReportDAO;
import ca.hccis.panini.jpa.entity.PaniniOrder;
import ca.hccis.panini.util.CisUtilityFile;

import java.time.LocalDate;
import java.util.ArrayList;

public class PaniniOrderReportBO {

    public ArrayList<PaniniOrder> processSelectByDateRange(
            LocalDate startDate, LocalDate endDate) {

        PaniniOrderReportDAO dao = new PaniniOrderReportDAO();

        ArrayList<PaniniOrder> orders =
                dao.selectByDateRange(startDate, endDate);

        CisUtilityFile.writeReportToFile("PaniniSalesReport", orders);

        return orders;
    }
}