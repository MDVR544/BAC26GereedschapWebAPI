package nl.novi.bac26gereedschapwebapi.dtos.repair;

import nl.novi.bac26gereedschapwebapi.Enums.RepairType;
import nl.novi.bac26gereedschapwebapi.dtos.tool.ToolResponseDTO;

import java.time.LocalDate;

public class RepairResponseDTO {

    private Long id;
    private RepairType repairType;
    private double price;
    private LocalDate sendDate;
    private LocalDate returnDate;

    public RepairResponseDTO(Long id, RepairType repairType, double price, LocalDate sendDate, LocalDate returnDate) {
        this.id = id;
        this.repairType = repairType;
        this.price = price;
        this.sendDate = sendDate;
        this.returnDate = returnDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public RepairType getRepairType() {
        return repairType;
    }

    public void setRepairType(RepairType repairType) {
        this.repairType = repairType;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public LocalDate getSendDate() {
        return sendDate;
    }

    public void setSendDate(LocalDate sendDate) {
        this.sendDate = sendDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}
