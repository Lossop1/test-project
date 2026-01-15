<%@ page contentType="text/html"%>
<%@ page pageEncoding="utf-8"%>
<%@ page import="java.util.Iterator"%>
<%@ taglib tagdir="/WEB-INF/tags/practicel"prefix="getWords"%>
<HTML><body bgcolor=#CCCCFF>
<%String str="How are you,are you student?Where are you from?";
%>
<getWords:backWords okString="<%=str%>"/>
<p style="font-style:宋体;font-size:26">
<%=str%><br>
<%
    Iterator<String>ite=words.iterator();
    out.print("使用了"+words.size()+"个单词:<br>");
    while(ite.hasNext())
    {
        out.print(""+ite.next());
    }
%>
</p></body></HTML>
<%@ tag import="java.util.HashSet"%>
<%@ tag import="java.util.regex.Pattern"%>
<%@ tag import="java.util.regex.Matcher"%>
<%@ attrebute name="okString"required="true"type="java.lang.String"%>
<%@ variable name-given="words"varible-class="java.util.HashSet"
    scope="AT_BEGIN"%>
<%
    HashSet<String> set=new HashSet<String>();
    Pattern pattern;
    Matcher matcher;
    String regex="[a-zA-Z]+";
    pattern=Pattern.compile(regex);
    matcher=pattern.matcher(okString);
    while(matcher.find())
    {
        String str=matcher.group();
        set.add(str);
    }
    jspContext.setAttribute("words",set);
%>
