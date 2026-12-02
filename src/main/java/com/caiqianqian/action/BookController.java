/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:36:16
 * @link: https://yuzhang.wang/
 */

package com.caiqianqian.action;

import com.caiqianqian.pojo.Book;
import com.caiqianqian.service.BookService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.SimpleTimeZone;

@WebServlet("/BookController.do") public class BookController extends BaseController
{
    private static final long serialVersionUID = 1L;

    BookService bookService;

    @Override public void init() throws ServletException
    {
        super.init();
        bookService = CtxUtil.getBean(BookService.class);
    }

    // 图书列表Action
    public String ListBook(HttpServletRequest Request, HttpServletResponse Response)
    {
        Request.setAttribute("books", bookService.getAllBooks());
        return "ListBook.jsp";
    }

    // 删除图书Action
    public String Delete(HttpServletRequest Request, HttpServletResponse Response)
    {
        int Id = Integer.parseInt(Request.getParameter("id"));
        Request.setAttribute("message", bookService.Delete(Id) > 0 ? "删除成功" : "删除失败");
        Request.setAttribute("books", bookService.getAllBooks());
        return "ListBook.jsp";
    }

    // 多删除图书Action
    public String Deletes(HttpServletRequest Request, HttpServletResponse Response)
    {
        String[] Ids = Request.getParameterValues("ids");
        if (Ids != null && Ids.length > 0)
        {
            Request.setAttribute("message", bookService.Delete(Ids) > 0 ? "删除成功！" : "删除失败！");
        }
        else
        {
            Request.setAttribute("message", "请选择删除项！");
        }
        Request.setAttribute("books", bookService.getAllBooks());
        return "ListBook.jsp";
    }

    // 添加图书Action
    public String AddBook(HttpServletRequest Request, HttpServletResponse Response)
    {
        return "AddBook.jsp";
    }

    // 保存添加图书Action
    public String AddBookPost(HttpServletRequest Request, HttpServletResponse Response)
    {
        try
        {
            String Title = Request.getParameter("title");
            double Price = Double.parseDouble(Request.getParameter("price"));
            SimpleDateFormat SimpleDateFormatValue = new SimpleDateFormat("yyyy-MM-dd");
            Date PublishDate = SimpleDateFormatValue.parse(Request.getParameter("publishDate"));
            Book Entity = new Book(0, Title, Price, PublishDate);
            if (bookService.add(Entity) > 0)
            {
                Request.setAttribute("model", new Book());
                Request.setAttribute("message", "添加成功！");
            }
            else
            {
                Request.setAttribute("model", Entity);
                Request.setAttribute("message", "添加失败！");
            }
        }
        catch (Exception Exp)
        {
            Request.setAttribute("message", Exp.getMessage());
        }
        return "AddBook.jsp";
    }

    // 编辑图书Actin
    public String EditBook(HttpServletRequest Request, HttpServletResponse Response)
    {
        int Id = Integer.parseInt(Request.getParameter("id"));
        Book Model = bookService.getBookById(Id);
        Request.setAttribute("model", Model);
        return "EditBook.jsp";
    }

    // 保存图书Action
    public String EditBookPost(HttpServletRequest Request, HttpServletResponse Response)
    {
        try
        {
            int Id = Integer.parseInt(Request.getParameter("id"));
            String Title = Request.getParameter("title");
            double Price = Double.parseDouble(Request.getParameter("price"));

            SimpleDateFormat SimpleDateFormatValue = new SimpleDateFormat("yyyy-MM-dd");
            Date PublishDate = SimpleDateFormatValue.parse(Request.getParameter("publishDate"));

            Book Entity = new Book(Id, Title, Price, PublishDate);
            Request.setAttribute("message", bookService.update(Entity) > 0 ? "更新成功！" : "更新失败！");
            Request.setAttribute("model", Entity);
        }
        catch (Exception Exp)
        {
            Request.setAttribute("message", Exp.getMessage());
            Exp.printStackTrace();
        }
        return "EditBook.jsp";
    }
}
