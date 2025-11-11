/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author phida
 */
public class Model {
        private int modelId;
    private String brand;
    private String modelName;
    private String type;
    private String year;

    public Model() {}

    public Model(int modelId, String brand, String modelName, String type, String year) {
        this.modelId = modelId;
        this.brand = brand;
        this.modelName = modelName;
        this.type = type;
        this.year = year;
    }
    
        public Model(String brand, String modelName, String type, String year) {
        this.modelId = modelId;
        this.brand = brand;
        this.modelName = modelName;
        this.type = type;
        this.year = year;
    }


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }



    public int getModelId() { return modelId; }
    public void setModelId(int modelId) { this.modelId = modelId; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getModelName() { return modelName; }
    public void setModelName(String modelName) { this.modelName = modelName; }
    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }
}
