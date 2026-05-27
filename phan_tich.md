# Phần 1: Phân tích logic

## Lỗi tính phí theo cân nặng

Trong chương trình hiện tại, phần tính phí cân nặng được viết như sau:

```java
weightFee = 50000 + (Math.floor(weightKg - 1) * 10000);
```

Theo yêu cầu nghiệp vụ, 1kg đầu tiên có giá 50.000 VND và mỗi kg tiếp theo hoặc phần lẻ của kg đều tính thêm 10.000 VND.

Ví dụ với đơn hàng có khối lượng 1.5kg:

- 1kg đầu tiên: 50.000 VND
- 0.5kg còn lại vẫn phải tính thêm như 1kg: 10.000 VND

Phí đúng cần là:

```text
50.000 + 10.000 = 60.000 VND
```

Tuy nhiên chương trình đang sử dụng `Math.floor()` để làm tròn xuống:

```java
Math.floor(1.5 - 1)
Math.floor(0.5)
= 0
```

Kết quả nhận được:

```text
50.000 VND
```

Điều này dẫn đến phần khối lượng lẻ bị bỏ qua hoàn toàn. Nguyên nhân là `Math.floor()` luôn làm tròn xuống số nguyên gần nhất. Trong trường hợp này cần sử dụng `Math.ceil()` để làm tròn lên, vì chỉ cần vượt quá 1kg dù rất ít vẫn phải tính thêm phí.

## Lỗi tính phí khoảng cách tại các giá trị biên

Phần tính phí khoảng cách hiện tại được viết như sau:

```java
if (distanceKm < 10) {
    distanceFee = 0;
} else if (distanceKm < 50) {
    distanceFee = distanceKm * 5000;
} else {
    distanceFee = distanceKm * 4000;
}
```

Theo yêu cầu nghiệp vụ:

- Dưới 10km: miễn phí
- Từ 10km đến dưới 50km: 5.000 VND/km
- Từ 50km trở lên: 4.000 VND/km

Vấn đề xuất hiện ở các điểm biên như 10km hoặc 50km. Khi khoảng cách đạt đúng giá trị ngưỡng, hệ thống chuyển sang nhánh khác để tính phí.

Ví dụ với khoảng cách 50km:

Chương trình hiện tại tính:

```text
50 × 4.000 = 200.000 VND
```