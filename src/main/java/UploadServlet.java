import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet("/upload")
@MultipartConfig
public class UploadServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		for (Part part : request.getParts()) {
			System.out.println(part.getName() + ": " + part.getSubmittedFileName());
		}
		
		Part filePart = request.getPart("file");
		try (InputStream in = filePart.getInputStream(); 
				OutputStream os = new FileOutputStream("/tmp/" + "foto1.png")) {
			in.transferTo(os);
		}
		System.out.println("Arquivo salvo");
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("image/png");
		response.setHeader("Content-Disposition", "attachment; filename=\"foto1.png\"");
		
		try (InputStream is = new FileInputStream("/tmp/foto1.png");) {
			is.transferTo(response.getOutputStream());
		}
	}
}	