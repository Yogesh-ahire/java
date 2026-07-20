
# firstServletClass


# Java Servlet 
    Java Servlets are the java programs that run on the web server or application server. They are used to handle the request optained from the web server process the request, produce the response, and then send a response back to the web server.

## priperties of java servlet
- Handle the request obtained from the web server
- Process the request
- Produce the responce 
- Send a response back to the web server 

# firstServletClass
## 🌐 1. The Client Layer (index.html)
This is your Frontend. It lives entirely inside the user's browser (Chrome, Edge, etc.).

The DOM (Document Object Model): HTML is just a text file. The browser parses it and builds a tree of objects in memory called the DOM.

The HTTP Protocol: The foundation of the web. HTTP is a stateless, text-based protocol. Browsers and servers talk by sending blocks of text to each other.

The HTTP GET Request: Look at <form action="message">. Because you didn't specify a method attribute, the browser defaults to a GET request. GET is designed to fetch data.

Query Strings (URL Parameters): When a user types "Yogesh" into the <input name="name"> and clicks submit, the browser doesn't send a hidden message. It physically modifies the URL to append the data.

The resulting URL: http://localhost:8080/firstServletClass/message?name=Yogesh

The ? tells the server "data is coming." The name=Yogesh is a Key-Value pair that your Java code will read.

## 🚦 2. The Routing Layer (web.xml)
This is your Deployment Descriptor. Think of it as the "Traffic Cop" of your Apache Tomcat Web Server.

The Concept of a "Web Container": Notice that your Java file doesn't have a public static void main(String[] args) method anymore? That is a massive paradigm shift! In web development, Tomcat has the main method, not you. Tomcat runs continuously, listens for incoming network requests on port 8080, and uses web.xml to decide which of your classes to trigger.

XML (Extensible Markup Language): A strict, tree-like data format used for configuration. (Though in modern Spring Boot, we replaced XML with Java Annotations).

URL Mapping (The Core Logic): Tomcat reads this file backwards when a request arrives:

User requests /message (from the HTML form).

Tomcat checks <servlet-mapping> and sees /message maps to the internal alias <servlet-name>message</servlet-name>.

Tomcat checks <servlet> and sees the alias message is mapped to the physical Java class com.firstServletClass.message.

Tomcat creates an object of that class and hands it the HTTP request.

## ⚙️ 3. The Backend Engine (message.java)
This is where your business logic lives.

Packages (package com.firstServletClass;): Namespace management. It prevents class name collisions. If two developers write a class named message, packages keep them separate in memory.

Inheritance (extends HttpServlet): Core Object-Oriented Programming (OOP). Reading raw HTTP text bytes from a network socket is incredibly difficult. By extending HttpServlet, you inherit thousands of lines of complex networking code written by Sun Microsystems. You get to skip the hard part and just write the business logic.

Method Overriding (public void service(...)): You are overriding the default service method of the parent class. When Tomcat finds your class via web.xml, it specifically looks for and executes this service method.

Object Wrapping (HttpServletRequest & HttpServletResponse):

When Tomcat receives the raw HTTP text from the browser, it converts that messy text into a clean Java Object (req). This allows you to easily grab the query string using req.getParameter("name").

It also gives you an empty container (res) to fill with your answer.

Network I/O Streams (PrintWriter):

res.getWriter() opens a data stream (a pipe) back over the network to the user's browser.

out.print("Hello " + n); pushes characters into that pipe. The browser receives these characters and renders them on the screen.

### Exception Handling (throws ServletException, IOException): 
Network communication is inherently unstable. The client might disconnect, or the stream might break. IOException forces the server to acknowledge that "Input/Output operations over a network might fail," ensuring the server doesn't completely crash if a single user's connection drops.