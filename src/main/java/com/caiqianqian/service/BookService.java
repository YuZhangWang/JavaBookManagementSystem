/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:36:16
 * @link: https://yuzhang.wang/
 */

package com.caiqianqian.service;

import com.caiqianqian.mapper.BookMapper;
import com.caiqianqian.pojo.Book;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service public class BookService
{
    @Resource BookMapper bookMapper;

    public List<Book> getAllBooks()
    {
        return bookMapper.getAllBooks();
    }

    public Book getBookById(int Id)
    {
        return bookMapper.getBookById(Id);
    }

    public int add(Book Entity) throws Exception
    {
        if (Entity.getTitle() == null || Entity.getTitle().equals(""))
        {
            throw new Exception("书名必须不为空");
        }
        return bookMapper.add(Entity);
    }

    @Transactional public int add(Book Entity1, Book EntityBak)
    {
        int Rows = 0;
        Rows = bookMapper.add(Entity1);
        Rows = bookMapper.add(EntityBak);
        return Rows;
    }

    public int Delete(int Id)
    {
        return bookMapper.DeleteById(Id);
    }

    /***
     * 多删除
     */
    public int Delete(String[] Ids)
    {
        int Rows = 0;
        for (String IdString : Ids)
        {
            int Id = Integer.parseInt(IdString);
            Rows += Delete(Id);
        }
        return Rows;
    }

    public int update(Book BookValue)
    {
        return bookMapper.update(BookValue);
    }
}
