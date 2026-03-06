package Streams;

import java.util.Date;

class Laptop {
    private int RAM;
    private int graphicCardCapacity;
    private String model;
    private int hardDiskSize;
    private Date manufacturingDate;

    Laptop(int RAM, int graphicCardCapacity, String model, int hardDiskSize, Date manufacturingDate) {
        this.RAM = RAM;
        this.graphicCardCapacity = graphicCardCapacity;
        this.model = model;
        this.hardDiskSize = hardDiskSize;
        this.manufacturingDate = manufacturingDate;
    }

    public int getRAM() {
        return RAM;
    }

    public int getGraphicCardCapacity() {
        return graphicCardCapacity;
    }

    public String getModel() {
        return model;
    }

    public int getHardDiskSize() {
        return hardDiskSize;
    }

    public Date getManufacturingDate() {
        return manufacturingDate;
    }

    // Setters
    public void setRAM(int RAM) {
        this.RAM = RAM;
    }

    public void setGraphicCardCapacity(int graphicCardCapacity) {
        this.graphicCardCapacity = graphicCardCapacity;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setHardDiskSize(int hardDiskSize) {
        this.hardDiskSize = hardDiskSize;
    }

    public void setManufacturingDate(Date manufacturingDate) {
        this.manufacturingDate = manufacturingDate;
    }
}
