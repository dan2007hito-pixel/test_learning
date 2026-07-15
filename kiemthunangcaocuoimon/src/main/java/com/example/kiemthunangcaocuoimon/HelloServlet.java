package com.example.kiemthunangcaocuoimon;

import java.io.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {
    private String message;

    public void init() {
        message = "Hello World!";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        // Hello
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>" + message + "</h1>");
        out.println("</body></html>");
    }

    public void destroy() {
    }

//    mkdir -p .github/workflows
//    notepad .github/workflows/ci.ymlon:
//    push:
//    branches: [ main ]
//    pull_request:
//    branches: [ main ]
//
//    jobs:
//    build_and_test:
//    runs-on: ubuntu-latest
//
//    steps:
//            - name: Checkout projecct code
//    uses: actions/checkout@v4
//
//      - name: Set up on JDK 17
//    uses: actions/setup-java@v4
//    with:
//    java-version: '17'
//    distribution: 'temurin'
//    cache: 'maven'
//
//            - name: Run Build and Tests
//    run: mvn -B package --file pom.xmlgit add .
//    git commit -m"feat: Add Github Actions CI workflow for Java"
//    git push origin main
}