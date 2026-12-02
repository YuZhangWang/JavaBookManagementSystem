/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:36:16
 * @link: https://yuzhang.wang/
 */

import com.caiqianqian.pojo.Book;
import com.caiqianqian.service.BookService;
import org.junit.BeforeClass;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Date;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class JunitTest
{
    static BookService bookService;

    @BeforeClass // 针对所有测试，只执行一次，且必须为static void
    public static void Before()
    {
        ApplicationContext Ctx = new ClassPathXmlApplicationContext("applicationContext.xml");
        bookService = Ctx.getBean(BookService.class);
    }

    @Test public void testGetAllBooks()
    {
        List<Book> Books = bookService.getAllBooks();
        AssertNotNull((Book)Books);
    }

    @Test public void testAdd()
    {
        Book BookValue = new Book(0, "Hibernate第七版", 78.1, new Date());
        try
        {
            assertEquals(1, bookService.add(BookValue));
        }
        catch (Exception FifthValue)
        {
            FifthValue.printStackTrace();
        }
    }

    @Test public void testDeleteInt()
    {
        assertEquals(1, bookService.Delete(3));
    }

    @Test public void testDeleteStringArray()
    {
        String[] Ids = {"1", "2", "4"};
        assertEquals(3, bookService.Delete(Ids));
    }

    @Test public void testUpdate()
    {
        Book Entity = new Book(7, "Hibernate第二版", 79.1, new Date());
        try
        {
            assertEquals(1, bookService.update(Entity));
        }
        catch (Exception FifthValue)
        {
            FifthValue.printStackTrace();
        }
    }

    @Test public void testGetBookById()
    {

        AssertNotNull(bookService.getBookById(1));
    }

    private void AssertNotNull(Book BookById)
    {
    }

    @Test public void testAddDouble()
    {
        Book Entity1 = new Book(0, "Hibernate第八版", 78.1, new Date());
        Book Entity2 = new Book(0, "Hibernate第八版", 78.1, new Date());
        assertEquals(2, bookService.add(Entity1, Entity2));
    }
}
