/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:36:17
 * @link: https://yuzhang.wang/
 */

package com.caiqianqian.pojo;

import java.util.Date;

public class Book
{
    /**
     * 编号
     */
    private int id;
    /**
     * 书名
     */
    private String title;
    /**
     * 价格
     */
    private double price;

    /**
     * 出版时间
     */
    private Date publishDate;

    public Book()
    {
    }

    public Book(int id, String title, double price, Date publishDate)
    {
        this.id = id;
        this.title = title;
        this.price = price;
        this.publishDate = publishDate;
    }

    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public double getPrice()
    {
        return price;
    }

    public void setPrice(double price)
    {
        this.price = price;
    }

    public Date getPublishDate()
    {
        return publishDate;
    }

    public void setPublishDate(Date publishDate)
    {
        this.publishDate = publishDate;
    }
}
