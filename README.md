
# 🧪 UI Automation Testing – Inventory & Cart Functionality

## 📌 Project Overview
This project automates test cases for the **Inventory Page**, **Cart Functionality**, and **Checkout Flow** of the demo application.  
The framework is implemented using **Java, Selenium WebDriver, and TestNG**.  

---

## ⚙️ Setup Instructions
### 1. Prerequisites
- Install **Java JDK 11+**
- Install **Maven** (for dependency management)
- IDE: IntelliJ IDEA / Eclipse  
- Browser: Chrome (latest)  
- ChromeDriver (ensure compatibility with Chrome version)  

### 2. Clone or Download
```bash
git clone https://github.com/TamTran1982/LinksInternational.git
cd TamTran1982/LinksInternational
```
Or unzip the provided project zip file.  

### 3. Install dependencies
```bash
mvn clean install
```

### 4. Run Tests
Run all tests via Maven:
```bash
mvn test
```
---

## ✅ Test Cases Implemented
### Inventory Page
- Verify all products are listed correctly  
- Assert product names, prices, and images are visible  

### Cart Functionality
- Add multiple items to cart  
- Assert cart badge updates correctly  
- Navigate to cart page and verify item details  
- Remove items and assert cart updates  

### Checkout Flow
- Assert navigation through checkout steps  

### Error Handling
- Capture screenshots/logs when UI glitches occur  

---

## 🧩 Test Strategy
- **Page Object Model (POM)** used for better maintainability and reusability.  
- **Locators** chosen with preference:  
  1. `id` or `name` → most stable  
  2. `cssSelector` → clean and readable  
  3. `xpath` → for dynamic or complex elements  
- **Assertions** validate element visibility, text correctness, and functional behavior.  
- **Screenshots** automatically captured on test.  

---

## 📸 Reports & Screenshots
- Test execution results available in `target/surefire-reports`  
- Screenshots saved in `/MyScreenShot/` folder   

---

