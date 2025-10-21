<%@ page import="java.util.*" %>
<%
  session.setAttribute("user","tester");
  out.println("Session created. ID=" + session.getId());
%>
