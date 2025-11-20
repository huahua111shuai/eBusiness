package com.ch.ebusiness.entity;

public class Goods {
    private Integer id;         // 商品ID
    private String name;        // 商品名称
    private Double originalPrice;       // 原价
    private String img;         // 商品图片
    private Integer stock;      // 库存
    private Integer typeId;     // 类型ID（外键，关联type表的id）
    private Integer status;     // 状态（1：在售，0：下架）
    private String typeName;    // 类型名称（关联查询自type表的name）
    private Double discountPrice; // 折扣价（如有）

    // 无参构造
    public Goods() {}

    // getter和setter（移除了不存在的price属性相关方法）
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getOriginalPrice() {
        return originalPrice;
    }

    public void setOriginalPrice(Double originalPrice) {
        this.originalPrice = originalPrice;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Integer getTypeId() {
        return typeId;
    }

    public void setTypeId(Integer typeId) {
        this.typeId = typeId;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public Double getDiscountPrice() {
        return discountPrice;
    }

    public void setDiscountPrice(Double discountPrice) {
        this.discountPrice = discountPrice;
    }

    @Override
    public String toString() {
        return "Goods{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", originalPrice=" + originalPrice +
                ", img='" + img + '\'' +
                ", stock=" + stock +
                ", typeId=" + typeId +
                ", status=" + status +
                ", typeName='" + typeName + '\'' +
                ", discountPrice=" + discountPrice +
                '}';
    }
}