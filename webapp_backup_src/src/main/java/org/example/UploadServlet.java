package org.example;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Collection;

@MultipartConfig
@WebServlet(urlPatterns = "/upload")
public class UploadServlet extends HttpServlet {

    private static final String UPLOAD_DIR = "/usr/local/tomcat/webapps/ROOT/uploads";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Collection<Part> parts = req.getParts();
        File uploadDir = new File(UPLOAD_DIR);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        for (Part part : parts) {
            String submitted = part.getSubmittedFileName();
            if (submitted == null) continue;
            // sanitize basicmente il file name
            String fileName = Path.of(submitted).getFileName().toString();
            Path target = uploadDir.toPath().resolve(fileName);
            Files.copy(part.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
        }
        resp.getWriter().println("OK");
    }
}
