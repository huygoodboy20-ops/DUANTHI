# Runtime Validation Report

**Generated**: 2026-12-10T07:42:50+07:00
**Target**: d:\JAV203\PN00365_10-12-2026-Bai2

## Summary

| Step | Status | Exit Code | Details |
|------|--------|-----------|---------|
| Maven JUnit 5 Tests | PASS | 0 | 10 tests, 0 failures, 0 errors, 0 skipped |

**Overall**: PASS

## Test Evidence

- Command: `mvn clean test`
- Surefire report: `target/surefire-reports/poly.service.SanPhamServiceTest.txt`

## Test Case Mapping

| Test | Technique | Covered Case |
|------|-----------|--------------|
| TC01 | Boundary Value Analysis | Số lượng 1 |
| TC02 | Boundary Value Analysis | Số lượng 100 |
| TC03 | Equivalence Partitioning | Số lượng hợp lệ 50 |
| TC04 | Boundary Value Analysis | Số lượng 0 |
| TC05 | Boundary Value Analysis | Số lượng 101 |
| TC06 | Equivalence Partitioning | Số lượng nhỏ hơn 1 (-1) |
| TC07 | Equivalence Partitioning | Mã sản phẩm trùng |
| TC08 | Equivalence Partitioning | Hai mã sản phẩm khác nhau |
| TC09 | Equivalence Partitioning | Kiểm tra mã chưa/tồn tại |
| TC10 | Equivalence Partitioning | Mã trùng không tăng danh sách |
