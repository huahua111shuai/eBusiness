package com.ch.ebusiness.entity;

public class Cart {
    private Integer id;
    private Integer userId;
    private Integer goodsId;
    // 数据库字段为num，修正属性名
    private Integer num;
    // 关联商品对象（用于页面展示商品信息）
    private Goods goods;

    // 无参构造
    public Cart() {}

    // getter和setter方法（修正num相关）
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getGoodsId() {
        return goodsId;
    }

    public void setGoodsId(Integer goodsId) {
        this.goodsId = goodsId;
    }

    // 修正quantity为num
    public Integer getNum() {
        return num;
    }

    public void setNum(Integer num) {
        this.num = num;
    }

    public Goods getGoods() {
        return goods;
    }

    public void setGoods(Goods goods) {
        this.goods = goods;
    }

    @Override
    public String toString() {
        return "Cart{" +
                "id=" + id +
                ", userId=" + userId +
                ", goodsId=" + goodsId +
                ", num=" + num +  // 修正quantity为num
                ", goods=" + goods +
                '}';
    }
}