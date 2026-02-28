package com.lanka.smartmart.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String TAG = "DatabaseHelper";

    // Database Info
    private static final String DATABASE_NAME = "LankaSmartMart.db";
    private static final int DATABASE_VERSION = 1;

    // Table Names
    private static final String TABLE_USERS = "users";
    private static final String TABLE_PRODUCTS = "products";
    private static final String TABLE_CART = "cart";
    private static final String TABLE_ORDERS = "orders";
    private static final String TABLE_ORDER_ITEMS = "order_items";
    private static final String TABLE_ADDRESSES = "addresses";

    // Users Table Columns
    private static final String KEY_ID = "id";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_CONTACT = "contact";
    private static final String KEY_PASSWORD = "password";
    private static final String KEY_CREATED_AT = "created_at";

    // Products Table Columns
    private static final String KEY_PRODUCT_ID = "product_id";
    private static final String KEY_PRODUCT_NAME = "product_name";
    private static final String KEY_PRODUCT_DESC = "product_description";
    private static final String KEY_PRODUCT_PRICE = "product_price";
    private static final String KEY_PRODUCT_CATEGORY = "product_category";
    private static final String KEY_PRODUCT_IMAGE = "product_image";
    private static final String KEY_PRODUCT_STOCK = "product_stock";
    private static final String KEY_PRODUCT_RATING = "product_rating";

    // Cart Table Columns
    private static final String KEY_CART_ID = "cart_id";
    private static final String KEY_CART_USER_EMAIL = "user_email";
    private static final String KEY_CART_PRODUCT_ID = "product_id";
    private static final String KEY_CART_QUANTITY = "quantity";
    private static final String KEY_CART_ADDED_AT = "added_at";

    // Orders Table Columns
    private static final String KEY_ORDER_ID = "order_id";
    private static final String KEY_ORDER_NUMBER = "order_number";
    private static final String KEY_ORDER_USER_EMAIL = "user_email";
    private static final String KEY_ORDER_DATE = "order_date";
    private static final String KEY_ORDER_DELIVERY_ADDRESS = "delivery_address";
    private static final String KEY_ORDER_DELIVERY_CONTACT = "delivery_contact";
    private static final String KEY_ORDER_PAYMENT_METHOD = "payment_method";
    private static final String KEY_ORDER_SUBTOTAL = "subtotal";
    private static final String KEY_ORDER_DELIVERY_CHARGE = "delivery_charge";
    private static final String KEY_ORDER_DISCOUNT = "discount";
    private static final String KEY_ORDER_TOTAL = "total_amount";
    private static final String KEY_ORDER_STATUS = "order_status";
    private static final String KEY_ORDER_INSTRUCTIONS = "special_instructions";
    private static final String KEY_ORDER_ESTIMATED_DELIVERY = "estimated_delivery";

    // Order Items Table Columns
    private static final String KEY_ORDER_ITEM_ID = "order_item_id";
    private static final String KEY_ORDER_ITEM_ORDER_ID = "order_id";
    private static final String KEY_ORDER_ITEM_PRODUCT_ID = "product_id";
    private static final String KEY_ORDER_ITEM_PRODUCT_NAME = "product_name";
    private static final String KEY_ORDER_ITEM_PRODUCT_PRICE = "product_price";
    private static final String KEY_ORDER_ITEM_QUANTITY = "quantity";
    private static final String KEY_ORDER_ITEM_TOTAL = "item_total";

    // Addresses Table Columns
    private static final String KEY_ADDRESS_ID = "address_id";
    private static final String KEY_ADDRESS_USER_EMAIL = "user_email";
    private static final String KEY_ADDRESS_TYPE = "address_type";
    private static final String KEY_ADDRESS_RECIPIENT_NAME = "recipient_name";
    private static final String KEY_ADDRESS_PHONE = "phone_number";
    private static final String KEY_ADDRESS_LINE1 = "address_line1";
    private static final String KEY_ADDRESS_LINE2 = "address_line2";
    private static final String KEY_ADDRESS_CITY = "city";
    private static final String KEY_ADDRESS_POSTAL_CODE = "postal_code";
    private static final String KEY_ADDRESS_IS_DEFAULT = "is_default";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        Log.d(TAG, "Creating database tables");

        // Create Users Table
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_USERNAME + " TEXT,"
                + KEY_EMAIL + " TEXT UNIQUE,"
                + KEY_CONTACT + " TEXT,"
                + KEY_PASSWORD + " TEXT,"
                + KEY_CREATED_AT + " TEXT"
                + ")";
        db.execSQL(CREATE_USERS_TABLE);

        // Create Products Table
        String CREATE_PRODUCTS_TABLE = "CREATE TABLE " + TABLE_PRODUCTS + "("
                + KEY_PRODUCT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_PRODUCT_NAME + " TEXT,"
                + KEY_PRODUCT_DESC + " TEXT,"
                + KEY_PRODUCT_PRICE + " REAL,"
                + KEY_PRODUCT_CATEGORY + " TEXT,"
                + KEY_PRODUCT_IMAGE + " TEXT,"
                + KEY_PRODUCT_STOCK + " INTEGER DEFAULT 0,"
                + KEY_PRODUCT_RATING + " REAL DEFAULT 0"
                + ")";
        db.execSQL(CREATE_PRODUCTS_TABLE);

        // Create Cart Table
        String CREATE_CART_TABLE = "CREATE TABLE " + TABLE_CART + "("
                + KEY_CART_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_CART_USER_EMAIL + " TEXT,"
                + KEY_CART_PRODUCT_ID + " INTEGER,"
                + KEY_CART_QUANTITY + " INTEGER,"
                + KEY_CART_ADDED_AT + " TEXT"
                + ")";
        db.execSQL(CREATE_CART_TABLE);

        // Create Orders Table
        String CREATE_ORDERS_TABLE = "CREATE TABLE " + TABLE_ORDERS + "("
                + KEY_ORDER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_ORDER_NUMBER + " TEXT UNIQUE,"
                + KEY_ORDER_USER_EMAIL + " TEXT,"
                + KEY_ORDER_DATE + " TEXT,"
                + KEY_ORDER_DELIVERY_ADDRESS + " TEXT,"
                + KEY_ORDER_DELIVERY_CONTACT + " TEXT,"
                + KEY_ORDER_PAYMENT_METHOD + " TEXT,"
                + KEY_ORDER_SUBTOTAL + " REAL,"
                + KEY_ORDER_DELIVERY_CHARGE + " REAL,"
                + KEY_ORDER_DISCOUNT + " REAL,"
                + KEY_ORDER_TOTAL + " REAL,"
                + KEY_ORDER_STATUS + " TEXT,"
                + KEY_ORDER_INSTRUCTIONS + " TEXT,"
                + KEY_ORDER_ESTIMATED_DELIVERY + " TEXT"
                + ")";
        db.execSQL(CREATE_ORDERS_TABLE);

        // Create Order Items Table
        String CREATE_ORDER_ITEMS_TABLE = "CREATE TABLE " + TABLE_ORDER_ITEMS + "("
                + KEY_ORDER_ITEM_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_ORDER_ITEM_ORDER_ID + " INTEGER,"
                + KEY_ORDER_ITEM_PRODUCT_ID + " INTEGER,"
                + KEY_ORDER_ITEM_PRODUCT_NAME + " TEXT,"
                + KEY_ORDER_ITEM_PRODUCT_PRICE + " REAL,"
                + KEY_ORDER_ITEM_QUANTITY + " INTEGER,"
                + KEY_ORDER_ITEM_TOTAL + " REAL"
                + ")";
        db.execSQL(CREATE_ORDER_ITEMS_TABLE);

        // Create Addresses Table
        String CREATE_ADDRESSES_TABLE = "CREATE TABLE " + TABLE_ADDRESSES + "("
                + KEY_ADDRESS_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_ADDRESS_USER_EMAIL + " TEXT,"
                + KEY_ADDRESS_TYPE + " TEXT,"
                + KEY_ADDRESS_RECIPIENT_NAME + " TEXT,"
                + KEY_ADDRESS_PHONE + " TEXT,"
                + KEY_ADDRESS_LINE1 + " TEXT,"
                + KEY_ADDRESS_LINE2 + " TEXT,"
                + KEY_ADDRESS_CITY + " TEXT,"
                + KEY_ADDRESS_POSTAL_CODE + " TEXT,"
                + KEY_ADDRESS_IS_DEFAULT + " INTEGER DEFAULT 0"
                + ")";
        db.execSQL(CREATE_ADDRESSES_TABLE);

        Log.d(TAG, "Database tables created successfully");

        // Insert sample products
        insertSampleProducts(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Log.d(TAG, "Upgrading database from version " + oldVersion + " to " + newVersion);

        // Drop older tables if exists
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CART);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDER_ITEMS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ADDRESSES);

        // Create tables again
        onCreate(db);
    }

    // ==================== USER METHODS ====================

    public boolean insertUser(String username, String email, String contact, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(KEY_USERNAME, username);
        values.put(KEY_EMAIL, email);
        values.put(KEY_CONTACT, contact);
        values.put(KEY_PASSWORD, password);
        values.put(KEY_CREATED_AT, getCurrentDateTime());

        long result = db.insert(TABLE_USERS, null, values);
        Log.d(TAG, "insertUser() - Email: " + email + ", Result: " + (result != -1));

        return result != -1;
    }

    public boolean checkUser(String email) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(
                TABLE_USERS,
                new String[]{KEY_EMAIL},
                KEY_EMAIL + "=?",
                new String[]{email},
                null, null, null
        );

        boolean exists = cursor.getCount() > 0;
        cursor.close();

        return exists;
    }

    public boolean checkUserCredentials(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(
                TABLE_USERS,
                new String[]{KEY_EMAIL},
                KEY_EMAIL + "=? AND " + KEY_PASSWORD + "=?",
                new String[]{email, password},
                null, null, null
        );

        boolean isValid = cursor.getCount() > 0;
        cursor.close();

        return isValid;
    }

    public String getUsername(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        String username = "";

        Cursor cursor = db.query(
                TABLE_USERS,
                new String[]{KEY_USERNAME},
                KEY_EMAIL + "=?",
                new String[]{email},
                null, null, null
        );

        if (cursor != null && cursor.moveToFirst()) {
            username = cursor.getString(cursor.getColumnIndexOrThrow(KEY_USERNAME));
            cursor.close();
        }

        return username;
    }

    public Cursor getUserDetails(String email) {
        SQLiteDatabase db = this.getReadableDatabase();

        return db.query(
                TABLE_USERS,
                null,
                KEY_EMAIL + "=?",
                new String[]{email},
                null, null, null
        );
    }

    public boolean updateUser(String email, String username, String contact) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(KEY_USERNAME, username);
        values.put(KEY_CONTACT, contact);

        int result = db.update(
                TABLE_USERS,
                values,
                KEY_EMAIL + "=?",
                new String[]{email}
        );

        return result > 0;
    }

    public boolean updatePassword(String email, String newPassword) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(KEY_PASSWORD, newPassword);

        int result = db.update(
                TABLE_USERS,
                values,
                KEY_EMAIL + "=?",
                new String[]{email}
        );

        return result > 0;
    }

    // ==================== PRODUCT METHODS ====================

    public boolean insertProduct(String name, String description, double price,
                                 String category, String image, int stock, double rating) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(KEY_PRODUCT_NAME, name);
        values.put(KEY_PRODUCT_DESC, description);
        values.put(KEY_PRODUCT_PRICE, price);
        values.put(KEY_PRODUCT_CATEGORY, category);
        values.put(KEY_PRODUCT_IMAGE, image);
        values.put(KEY_PRODUCT_STOCK, stock);
        values.put(KEY_PRODUCT_RATING, rating);

        long result = db.insert(TABLE_PRODUCTS, null, values);

        return result != -1;
    }

    public Cursor getAllProducts() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_PRODUCTS, null);
    }

    public Cursor getProductsByCategory(String category) {
        SQLiteDatabase db = this.getReadableDatabase();

        return db.query(
                TABLE_PRODUCTS,
                null,
                KEY_PRODUCT_CATEGORY + "=?",
                new String[]{category},
                null, null, null
        );
    }

    public Cursor getProductById(int productId) {
        SQLiteDatabase db = this.getReadableDatabase();

        return db.query(
                TABLE_PRODUCTS,
                null,
                KEY_PRODUCT_ID + "=?",
                new String[]{String.valueOf(productId)},
                null, null, null
        );
    }

    public Cursor searchProducts(String searchQuery) {
        SQLiteDatabase db = this.getReadableDatabase();

        return db.query(
                TABLE_PRODUCTS,
                null,
                KEY_PRODUCT_NAME + " LIKE ?",
                new String[]{"%" + searchQuery + "%"},
                null, null, null
        );
    }

    // ==================== CART METHODS ====================

    public boolean addToCart(String userEmail, int productId, int quantity) {
        SQLiteDatabase db = this.getWritableDatabase();

        // Check if item already in cart
        Cursor cursor = db.query(
                TABLE_CART,
                null,
                KEY_CART_USER_EMAIL + "=? AND " + KEY_CART_PRODUCT_ID + "=?",
                new String[]{userEmail, String.valueOf(productId)},
                null, null, null
        );

        if (cursor.getCount() > 0) {
            // Item exists, update quantity
            cursor.moveToFirst();
            int existingQty = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_CART_QUANTITY));
            int newQty = existingQty + quantity;

            ContentValues values = new ContentValues();
            values.put(KEY_CART_QUANTITY, newQty);

            int result = db.update(
                    TABLE_CART,
                    values,
                    KEY_CART_USER_EMAIL + "=? AND " + KEY_CART_PRODUCT_ID + "=?",
                    new String[]{userEmail, String.valueOf(productId)}
            );

            cursor.close();
            return result > 0;
        } else {
            // Item doesn't exist, insert new
            ContentValues values = new ContentValues();
            values.put(KEY_CART_USER_EMAIL, userEmail);
            values.put(KEY_CART_PRODUCT_ID, productId);
            values.put(KEY_CART_QUANTITY, quantity);
            values.put(KEY_CART_ADDED_AT, getCurrentDateTime());

            long result = db.insert(TABLE_CART, null, values);
            cursor.close();
            return result != -1;
        }
    }

    public Cursor getCartItems(String userEmail) {
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT c.*, p.* FROM " + TABLE_CART + " c " +
                "INNER JOIN " + TABLE_PRODUCTS + " p " +
                "ON c." + KEY_CART_PRODUCT_ID + " = p." + KEY_PRODUCT_ID + " " +
                "WHERE c." + KEY_CART_USER_EMAIL + " = ?";

        return db.rawQuery(query, new String[]{userEmail});
    }

    public boolean updateCartQuantity(String userEmail, int productId, int quantity) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(KEY_CART_QUANTITY, quantity);

        int result = db.update(
                TABLE_CART,
                values,
                KEY_CART_USER_EMAIL + "=? AND " + KEY_CART_PRODUCT_ID + "=?",
                new String[]{userEmail, String.valueOf(productId)}
        );

        return result > 0;
    }

    public boolean removeFromCart(String userEmail, int productId) {
        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                TABLE_CART,
                KEY_CART_USER_EMAIL + "=? AND " + KEY_CART_PRODUCT_ID + "=?",
                new String[]{userEmail, String.valueOf(productId)}
        );

        return result > 0;
    }

    public boolean clearCart(String userEmail) {
        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                TABLE_CART,
                KEY_CART_USER_EMAIL + "=?",
                new String[]{userEmail}
        );

        return result > 0;
    }

    public double getCartTotal(String userEmail) {
        SQLiteDatabase db = this.getReadableDatabase();
        double total = 0.0;

        String query = "SELECT SUM(p." + KEY_PRODUCT_PRICE + " * c." + KEY_CART_QUANTITY + ") as total " +
                "FROM " + TABLE_CART + " c " +
                "INNER JOIN " + TABLE_PRODUCTS + " p " +
                "ON c." + KEY_CART_PRODUCT_ID + " = p." + KEY_PRODUCT_ID + " " +
                "WHERE c." + KEY_CART_USER_EMAIL + " = ?";

        Cursor cursor = db.rawQuery(query, new String[]{userEmail});

        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0);
        }
        cursor.close();

        return total;
    }

    public int getCartItemCount(String userEmail) {
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT SUM(" + KEY_CART_QUANTITY + ") FROM " + TABLE_CART +
                " WHERE " + KEY_CART_USER_EMAIL + " = ?";

        Cursor cursor = db.rawQuery(query, new String[]{userEmail});

        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();

        return count;
    }

    // ==================== ORDER METHODS ====================

    public long createOrder(String userEmail, String deliveryAddress, String deliveryContact,
                            String paymentMethod, double subtotal, double deliveryCharge,
                            double discount, double totalAmount, String specialInstructions) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        String orderNumber = generateOrderNumber();
        String orderDate = getCurrentDateTime();
        String estimatedDelivery = getEstimatedDeliveryDate(3); // 3 days from now

        values.put(KEY_ORDER_NUMBER, orderNumber);
        values.put(KEY_ORDER_USER_EMAIL, userEmail);
        values.put(KEY_ORDER_DATE, orderDate);
        values.put(KEY_ORDER_DELIVERY_ADDRESS, deliveryAddress);
        values.put(KEY_ORDER_DELIVERY_CONTACT, deliveryContact);
        values.put(KEY_ORDER_PAYMENT_METHOD, paymentMethod);
        values.put(KEY_ORDER_SUBTOTAL, subtotal);
        values.put(KEY_ORDER_DELIVERY_CHARGE, deliveryCharge);
        values.put(KEY_ORDER_DISCOUNT, discount);
        values.put(KEY_ORDER_TOTAL, totalAmount);
        values.put(KEY_ORDER_STATUS, "Pending");
        values.put(KEY_ORDER_INSTRUCTIONS, specialInstructions);
        values.put(KEY_ORDER_ESTIMATED_DELIVERY, estimatedDelivery);

        long orderId = db.insert(TABLE_ORDERS, null, values);

        Log.d(TAG, "Order created - ID: " + orderId + ", Number: " + orderNumber);

        return orderId;
    }

    public boolean insertOrderItems(long orderId, Cursor cartItems) {
        SQLiteDatabase db = this.getWritableDatabase();
        boolean success = true;

        if (cartItems.moveToFirst()) {
            do {
                int productId = cartItems.getInt(cartItems.getColumnIndexOrThrow(KEY_CART_PRODUCT_ID));
                String productName = cartItems.getString(cartItems.getColumnIndexOrThrow(KEY_PRODUCT_NAME));
                double productPrice = cartItems.getDouble(cartItems.getColumnIndexOrThrow(KEY_PRODUCT_PRICE));
                int quantity = cartItems.getInt(cartItems.getColumnIndexOrThrow(KEY_CART_QUANTITY));
                double itemTotal = productPrice * quantity;

                ContentValues values = new ContentValues();
                values.put(KEY_ORDER_ITEM_ORDER_ID, orderId);
                values.put(KEY_ORDER_ITEM_PRODUCT_ID, productId);
                values.put(KEY_ORDER_ITEM_PRODUCT_NAME, productName);
                values.put(KEY_ORDER_ITEM_PRODUCT_PRICE, productPrice);
                values.put(KEY_ORDER_ITEM_QUANTITY, quantity);
                values.put(KEY_ORDER_ITEM_TOTAL, itemTotal);

                long result = db.insert(TABLE_ORDER_ITEMS, null, values);
                if (result == -1) {
                    success = false;
                }
            } while (cartItems.moveToNext());
        }

        return success;
    }

    public Cursor getUserOrders(String userEmail) {
        SQLiteDatabase db = this.getReadableDatabase();

        return db.query(
                TABLE_ORDERS,
                null,
                KEY_ORDER_USER_EMAIL + "=?",
                new String[]{userEmail},
                null, null,
                KEY_ORDER_DATE + " DESC"
        );
    }

    public Cursor getOrderDetails(long orderId) {
        SQLiteDatabase db = this.getReadableDatabase();

        return db.query(
                TABLE_ORDERS,
                null,
                KEY_ORDER_ID + "=?",
                new String[]{String.valueOf(orderId)},
                null, null, null
        );
    }

    public Cursor getOrderItems(long orderId) {
        SQLiteDatabase db = this.getReadableDatabase();

        return db.query(
                TABLE_ORDER_ITEMS,
                null,
                KEY_ORDER_ITEM_ORDER_ID + "=?",
                new String[]{String.valueOf(orderId)},
                null, null, null
        );
    }

    public boolean updateOrderStatus(long orderId, String newStatus) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(KEY_ORDER_STATUS, newStatus);

        int result = db.update(
                TABLE_ORDERS,
                values,
                KEY_ORDER_ID + "=?",
                new String[]{String.valueOf(orderId)}
        );

        return result > 0;
    }

    // ==================== ADDRESS METHODS ====================

    public boolean insertAddress(String userEmail, String addressType, String recipientName,
                                 String phone, String line1, String line2, String city,
                                 String postalCode, boolean isDefault) {
        SQLiteDatabase db = this.getWritableDatabase();

        // If this is default, unset other defaults
        if (isDefault) {
            ContentValues updateValues = new ContentValues();
            updateValues.put(KEY_ADDRESS_IS_DEFAULT, 0);
            db.update(TABLE_ADDRESSES, updateValues,
                    KEY_ADDRESS_USER_EMAIL + "=?", new String[]{userEmail});
        }

        ContentValues values = new ContentValues();
        values.put(KEY_ADDRESS_USER_EMAIL, userEmail);
        values.put(KEY_ADDRESS_TYPE, addressType);
        values.put(KEY_ADDRESS_RECIPIENT_NAME, recipientName);
        values.put(KEY_ADDRESS_PHONE, phone);
        values.put(KEY_ADDRESS_LINE1, line1);
        values.put(KEY_ADDRESS_LINE2, line2);
        values.put(KEY_ADDRESS_CITY, city);
        values.put(KEY_ADDRESS_POSTAL_CODE, postalCode);
        values.put(KEY_ADDRESS_IS_DEFAULT, isDefault ? 1 : 0);

        long result = db.insert(TABLE_ADDRESSES, null, values);

        return result != -1;
    }

    public Cursor getUserAddresses(String userEmail) {
        SQLiteDatabase db = this.getReadableDatabase();

        return db.query(
                TABLE_ADDRESSES,
                null,
                KEY_ADDRESS_USER_EMAIL + "=?",
                new String[]{userEmail},
                null, null,
                KEY_ADDRESS_IS_DEFAULT + " DESC"
        );
    }

    public Cursor getDefaultAddress(String userEmail) {
        SQLiteDatabase db = this.getReadableDatabase();

        return db.query(
                TABLE_ADDRESSES,
                null,
                KEY_ADDRESS_USER_EMAIL + "=? AND " + KEY_ADDRESS_IS_DEFAULT + "=1",
                new String[]{userEmail},
                null, null, null
        );
    }

    // ==================== HELPER METHODS ====================

    private String getCurrentDateTime() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        return dateFormat.format(new Date());
    }

    private String generateOrderNumber() {
        return "LM" + System.currentTimeMillis();
    }

    private String getEstimatedDeliveryDate(int daysToAdd) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        Date date = new Date();
        date.setTime(date.getTime() + (daysToAdd * 24 * 60 * 60 * 1000));
        return dateFormat.format(date);
    }

    private void insertSampleProducts(SQLiteDatabase db) {
        // Sample HouseHold Products
        insertSampleProduct(db, "Sunlight Soap", "Multi-purpose cleaning soap", 250.00,
                "HouseHold", "sunlight_soap.jpg", 50, 4.5);
        insertSampleProduct(db, "Vim Dishwash", "Lemon scented dishwashing liquid", 180.00,
                "HouseHold", "vim_dishwash.jpg", 40, 4.3);

        // Sample Groceries
        insertSampleProduct(db, "Basmati Rice 5kg", "Premium quality basmati rice", 1500.00,
                "Groceries", "rice.jpg", 30, 4.7);
        insertSampleProduct(db, "Red Onions 1kg", "Fresh red onions", 150.00,
                "Groceries", "onions.jpg", 100, 4.0);

        // Sample Personal Care
        insertSampleProduct(db, "Dove Soap", "Moisturizing beauty bar", 200.00,
                "PersonalCare", "dove_soap.jpg", 60, 4.6);
        insertSampleProduct(db, "Colgate Toothpaste", "Fresh breath protection", 280.00,
                "PersonalCare", "colgate.jpg", 80, 4.4);

        // Sample Stationeries
        insertSampleProduct(db, "A4 Paper Pack", "500 sheets premium quality", 650.00,
                "Stationeries", "a4_paper.jpg", 25, 4.5);
        insertSampleProduct(db, "Ballpoint Pen Set", "10 blue pens", 150.00,
                "Stationeries", "pens.jpg", 200, 4.2);
    }

    private void insertSampleProduct(SQLiteDatabase db, String name, String description,
                                     double price, String category, String image,
                                     int stock, double rating) {
        ContentValues values = new ContentValues();
        values.put(KEY_PRODUCT_NAME, name);
        values.put(KEY_PRODUCT_DESC, description);
        values.put(KEY_PRODUCT_PRICE, price);
        values.put(KEY_PRODUCT_CATEGORY, category);
        values.put(KEY_PRODUCT_IMAGE, image);
        values.put(KEY_PRODUCT_STOCK, stock);
        values.put(KEY_PRODUCT_RATING, rating);

        db.insert(TABLE_PRODUCTS, null, values);
    }
}