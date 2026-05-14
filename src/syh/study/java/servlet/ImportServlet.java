package syh.study.java.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import syh.study.java.dao.factory.DaoFactory;
import syh.study.java.dao.pojo.Product;

@WebServlet("/import")
@MultipartConfig(maxFileSize = 16177215) // 设置上传文件的最大大小（15MB），根据需要调整
public class ImportServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 检查是否有文件上传
        Part filePart = request.getPart("excelFile");
        if (filePart == null || filePart.getSize() == 0) {
            request.setAttribute("error", "请选择要上传的Excel文件！");
            request.getRequestDispatcher("error.jsp").forward(request, response);
            return;
        }

        // 获取上传文件的输入流
        InputStream fileInputStream = filePart.getInputStream();

        // 使用POI解析Excel文件
        List<Product> productList = parseExcel(fileInputStream);

        // 将数据保存到数据库
        saveToDatabase(productList);

        // 重定向到成功页面或其他合适的页面
        response.sendRedirect("list.jsp");
    }

    private List<Product> parseExcel(InputStream inputStream) throws IOException {
        List<Product> productList = new ArrayList<>();

        try (Workbook workbook = new XSSFWorkbook(inputStream)) {
            Sheet sheet = workbook.getSheetAt(0); // 假设只处理第一个工作表

            for (Row row : sheet) {
                if (row.getRowNum() == 0) {
                    // 跳过标题行
                    continue;
                }

                Product product = new Product();
                Cell cell0 = row.getCell(0);
                if (cell0!= null) {
                    product.setPid(cell0.getStringCellValue());
                }
                Cell cell1 = row.getCell(1);
                if (cell1!= null) {
                    product.setPname(cell1.getStringCellValue());
                }
                // 根据Excel文件中的列顺序和数据类型，依次获取并设置Product对象的其他属性

                productList.add(product);
            }
        }

        return productList;
    }

    private void saveToDatabase(List<Product> productList) {
        for (Product product : productList) {
            DaoFactory.getProductDao().add(product);
        }
    }
}
