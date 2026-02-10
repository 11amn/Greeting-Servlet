import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class Greet extends HttpServlet {
    public void service(HttpServletRequest request, HttpServletResponse response) {
        try {
            response.sendRedirect("/index.jsp");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
