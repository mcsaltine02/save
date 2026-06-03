package by.mcsaltine.dorohin_is44;

public class Tovar {
    Integer id;
    String articul;
    String name;
    String ie;
    Double price;
    String postavsik;
    String proizvoditel;
    String categori;
    Integer sale;
    Integer count;
    String description;
    String photo;

    public Tovar(Integer id, String articul, String name, String ie, Double price, String postavsik, String proizvoditel, String categori, Integer sale, Integer count, String description, String photo) {
        this.id = id;
        this.articul = articul;
        this.name = name;
        this.ie = ie;
        this.price = price;
        this.postavsik = postavsik;
        this.proizvoditel = proizvoditel;
        this.categori = categori;
        this.sale = sale;
        this.count = count;
        this.description = description;
        this.photo = photo;
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getArticul() {
        return articul;
    }

    public void setArticul(String articul) {
        this.articul = articul;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIe() {
        return ie;
    }

    public void setIe(String ie) {
        this.ie = ie;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getPostavsik() {
        return postavsik;
    }

    public void setPostavsik(String postavsik) {
        this.postavsik = postavsik;
    }

    public String getProizvoditel() {
        return proizvoditel;
    }

    public void setProizvoditel(String proizvoditel) {
        this.proizvoditel = proizvoditel;
    }

    public String getCategori() {
        return categori;
    }

    public void setCategori(String categori) {
        this.categori = categori;
    }

    public Integer getSale() {
        return sale;
    }

    public void setSale(Integer sale) {
        this.sale = sale;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    @Override
    public String toString() {
        return "Tovar{" +
                "id=" + id +
                ", articul='" + articul + '\'' +
                ", name='" + name + '\'' +
                ", ie='" + ie + '\'' +
                ", price=" + price +
                ", postavsik='" + postavsik + '\'' +
                ", proizvoditel='" + proizvoditel + '\'' +
                ", categori='" + categori + '\'' +
                ", sale=" + sale +
                ", count=" + count +
                ", description='" + description + '\'' +
                ", photo='" + photo + '\'' +
                '}';
    }
}
