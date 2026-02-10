# Smart Expense Tracker (Android)

## 📱 About the App
This is a native Android application built with Java. It helps users track their daily expenses offline using a Room Database.

## 🛠 Prerequisites
- **Android Studio** (Latest version recommended)
- **Java Development Kit (JDK)** (Bundled with Android Studio)

## 🚀 How to Run the App
Since this is a mobile application, it requires an Emulator or a physical Android device to run. It cannot run directly in a text console or web browser.

### Step 1: Open in Android Studio
1. Launch **Android Studio**.
2. Select **File > Open**.
3. Navigate to and select this folder:  
   `c:\Users\jaysw\OneDrive\Desktop\Java – Android\SmartExpenseTracker`
4. Click **OK**.

### Step 2: Sync Project
1. Android Studio will detect the `build.gradle` files.
2. It will automatically download the required Gradle version and dependencies.
3. Wait for the **Gradle Sync** to finish (look at the bottom status bar).

### Step 3: Run the App
1. Connect your Android phone via USB (enable USB Debugging) OR create an **AVD (Android Virtual Device)** from the Device Manager.
2. Click the green **Run (▶)** button in the toolbar.
3. The app will install and launch on your device/emulator.

## 📂 Project Structure
- **MainActivity.java**: Home screen showing the list of expenses and total.
- **AddExpenseActivity.java**: Screen to add a new expense.
- **Expense.java**: Database entity model.
- **AppDatabase.java**: Room database configuration.
