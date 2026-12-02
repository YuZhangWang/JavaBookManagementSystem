/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:36:16
 * @link: https://yuzhang.wang/
 */

package com.caiqianqian.mapper;

import com.caiqianqian.pojo.Book;

import java.util.List;

public interface BookMapper
{
    /**
     * 获得所有图书
     */
    List<Book> getAllBooks();

    /**
     * 根据图书编号获得图书对象
     */
    Book getBookById(int Id);

    /**
     * 添加图书
     */
    int add(Book Entity);

    /**
     * 根据图书编号删除对象
     */
    int DeleteById(int Id);

    /**
     * 更新图书
     */
    int update(Book Entity);
}
