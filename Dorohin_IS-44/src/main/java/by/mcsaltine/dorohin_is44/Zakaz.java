package by.mcsaltine.dorohin_is44;

public class Zakaz {
    private Integer id;
    private String articul;
    private String status;
    private String pvzAddress;
    private String zakazDate;
    private String dostavkaDate;
    private Integer clientId;
    private String clientName;
    private Integer code;

    public Zakaz(Integer id, String articul, String status, String pvzAddress,
                 String zakazDate, String dostavkaDate, Integer clientId, String clientName, Integer code) {
        this.id = id;
        this.articul = articul;
        this.status = status;
        this.pvzAddress = pvzAddress;
        this.zakazDate = zakazDate;
        this.dostavkaDate = dostavkaDate;
        this.clientId = clientId;
        this.clientName = clientName;
        this.code = code;
    }

    // Геттеры и сеттеры
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getArticul() { return articul; }
    public void setArticul(String articul) { this.articul = articul; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPvzAddress() { return pvzAddress; }
    public void setPvzAddress(String pvzAddress) { this.pvzAddress = pvzAddress; }

    public String getZakazDate() { return zakazDate; }
    public void setZakazDate(String zakazDate) { this.zakazDate = zakazDate; }

    public String getDostavkaDate() { return dostavkaDate; }
    public void setDostavkaDate(String dostavkaDate) { this.dostavkaDate = dostavkaDate; }

    public Integer getClientId() { return clientId; }
    public void setClientId(Integer clientId) { this.clientId = clientId; }

    public String getClientName() { return clientName; }
    public void setClientName(String clientName) { this.clientName = clientName; }

    public Integer getCode() { return code; }
    public void setCode(Integer code) { this.code = code; }

    @Override
    public String toString() {
        return "Zakaz{" +
                "id=" + id +
                ", articul='" + articul + '\'' +
                ", status='" + status + '\'' +
                ", pvzAddress='" + pvzAddress + '\'' +
                ", zakazDate='" + zakazDate + '\'' +
                ", dostavkaDate='" + dostavkaDate + '\'' +
                '}';
    }
}