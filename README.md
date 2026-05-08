# CMS EHR Incentive Program Data App

This Java application fetches and processes data from the CMS EHR Incentive Program API, printing the percentage of eligible and critical access hospitals that demonstrated Meaningful Use of CEHRT in 2014, by state (descending order).

## How to Build and Run

1. **Build the JAR:**
   ```sh
   mvn clean package
   ```
2. **Copy dependencies:**
   ```sh
   mvn dependency:copy-dependencies
   ```
3. **Run the app:**
   ```sh
   java -cp "target/cms-ehr-incentive-app-1.0-SNAPSHOT.jar;target/dependency/*" com.example.Main
   ```

## Docker

1. **Build the Docker image:**
   ```sh
   docker build -t <your-dockerhub-username>/cms-ehr-incentive-app .
   ```
2. **Run the Docker container:**
   ```sh
   docker run --rm <your-dockerhub-username>/cms-ehr-incentive-app
   ```

3. **Publish to Docker Hub:**
   ```sh
   docker push <your-dockerhub-username>/cms-ehr-incentive-app
   ```

---
**In case i wnated to push the image to dockerhub, i would do this**

1. Log in to Docker Hub from the terminal:
   ```sh
   docker login
   ```
2. Tag the image with my Docker Hub username (if not already tagged):
   ```sh
   docker tag cms-ehr-incentive-app:latest <my-dockerhub-username>/cms-ehr-incentive-app:latest
   ```
3. Push the image to Docker Hub:
   ```sh
   docker push <my-dockerhub-username>/cms-ehr-incentive-app:latest
   ```
4. The image will then be available in my Docker Hub repository for others to pull and run.

## Notes
- HTTP: OkHttp
- JSON: Jackson
- Containerization: Docker (Dockerfile provided)
- **API Endpoint**: https://www.healthit.gov/data/open-api?source=Meaningful-Use-Acceleration-Scorecard.csv
- **Data Field**: `pct_hospitals_mu` (Percentage of Eligible and Critical Access Hospitals that have Demonstrated Meaningful Use of CEHRT)
- **Year Filtered**: 2014
- **Output**: State-by-state percentage in descending order

## Expected Output Sample
```
State                               % Demonstrated MU   
----------------------------------------------
District Of Columbia                1.00                
Vermont                             1.00                
Wyoming                             1.00                
...
Hawaii                              0.74                
```
