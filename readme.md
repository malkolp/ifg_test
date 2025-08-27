# Test Result
Programming Language: Java 17;<br>
Framework: Quarkus;<br>
Dataset: Bebas;<br>
Database: MySQL;<br>

## Outer Service
Port 8080. <br>
Upload file **ifg_test_csv_1_created_new.csv** ke `host:8080/api/person/upload` Media-type Multipart form-data.
Upload lagi file **ifg_test_csv_2_updated_existing.csv** ke `host:8080/api/person/upload`.<br>
format column csv. `ID(LONG), NAME(STRING), REGISTRATION(STRING)`. Jika `ID` null maka buat baru else update existing.

## Inner Service
Port 8081

## Diagram
![diagram](diagram.png)