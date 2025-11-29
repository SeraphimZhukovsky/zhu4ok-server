package ru.zhukovskytechnologies.zhu4ok.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TrackerLocationRequest {
  @NotBlank(message = "Device ID is required")
  private String deviceId;

  @NotBlank(message = "Signature is required")
  private String signature;

  @NotNull(message = "Latitude is required")
  @DecimalMin(value = "-90.0", message = "Latitude must be between -90 and 90")
  @DecimalMax(value = "90.0", message = "Latitude must be between -90 and 90")
  private Double latitude;

  @NotNull(message = "Longitude is required")
  @DecimalMin(value = "-180.0", message = "Longitude must be between -180 and 180")
  @DecimalMax(value = "180.0", message = "Longitude must be between -180 and 180")
  private Double longitude;

  @NotNull(message = "Accuracy is required")
  @DecimalMin(value = "0.0", message = "Accuracy must be positive")
  private Double accuracy;

  // Геттеры и сеттеры
  public String getDeviceId() { return deviceId; }
  public void setDeviceId(String deviceId) { this.deviceId = deviceId; }

  public String getSignature() { return signature; }
  public void setSignature(String signature) { this.signature = signature; }

  public Double getLatitude() { return latitude; }
  public void setLatitude(Double latitude) { this.latitude = latitude; }

  public Double getLongitude() { return longitude; }
  public void setLongitude(Double longitude) { this.longitude = longitude; }

  public Double getAccuracy() { return accuracy; }
  public void setAccuracy(Double accuracy) { this.accuracy = accuracy; }
}