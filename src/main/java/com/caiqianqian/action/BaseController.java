/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:36:16
 * @link: https://yuzhang.wang/
 */

package com.caiqianqian.action;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.Method;

public class BaseController extends HttpServlet
{
    private static final long serialVersion = 1L;

    protected void service(HttpServletRequest Request, HttpServletResponse Response)
        throws ServletException, IOException
    {
        Request.setCharacterEncoding("UTF-8");
        Response.setCharacterEncoding("UTF-8");
        Response.setContentType("text/html;charset=utf-8");

        // 获得要执行的方法名
        String Act = Request.getParameter("act");

        // 如果用户没有提供方法名
        if (Act == null || Act.equals(""))
        {
            // 默认方法
            Act = "execute";
        }
        Method MethodValue;
        // 根据方法名获得方法信息
        try
        {
            // 在对象中获得类型信息，在类型中获得方法通过方法名，与参与类型
            MethodValue = this.getClass().getMethod(Act, HttpServletRequest.class, HttpServletResponse.class);
            // 调用方法，在当前对象中调用，传递参数request与response，获得返回结果
            String TargetUri = MethodValue.invoke(this, Request, Response) + "";
            // 如果返回的url是以redirect开始，则是重定向
            if (TargetUri.startsWith("redirect:"))
            {
                Response.sendRedirect(TargetUri.substring(9, TargetUri.length()));
            }
            else
            {
                // 转发
                Request.getRequestDispatcher(TargetUri).forward(Request, Response);
            }
        }
        catch (Exception FifthValue)
        {
            Response.sendError(400, FifthValue.getMessage());
            FifthValue.printStackTrace();
        }
    }

    public void execute(HttpServletRequest Request, HttpServletResponse Response) throws IOException
    {
        Response.sendError(400, "请使用参数sct指定您要访问的方法");
    }
}
