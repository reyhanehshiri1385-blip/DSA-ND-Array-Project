package org.reyhanehshiri;
import java.util.Arrays;
/**
 * پروژه NDArray ساختمان داده و الگوریتم ها
 * ریحانه شیری / شماره دانشجویی : 4042023016
 * پیاده‌سازی آرایه N بعدی با استفاده از یک آرایه خطی (یک‌بعدی)
 * در واقع هر چند بعدی کاربر انتخاب کند در نهایت مقادیر این آرایه باید در یک آرایه خطی یا همان یک بعدی ذخیره شود.
 *@param <T> نوع داده ذخیره شده در آرایه
 *          به این منظور که کاربر هر نوع داده ای را بتواند برای ذخیره در نظر بگیرد.
 */
public class NDArray<T> {

    // نگهداری اندازه هر بعد (مثلا[1,2,3])
    // ابعاد را به ترتیب در آرایه ذخیره میکنیم
    private final int[] dimensions;

    // آرایه یک‌بعدی اصلی برای نگهداری داده‌ها در حافظه
    private final Object[] data;

    // تعداد کل عناصر آرایه N بعدی ما
    private final int totalSize;

    /**
     * سازنده کلاس (constructor): ابعاد آرایه را دریافت کرده و حافظه مورد نیاز را تخصیص می‌دهد.
     *
     * @param dimensions ابعاد آرایه (حداقل یک بعد)
     */
    public NDArray(int... dimensions) {
        // بررسی ورودی ابعاد
        if (dimensions == null || dimensions.length == 0) {
            throw new IllegalArgumentException("You must at least define 1 dimension to Array");
        }
        // ابعاد را به ترتیب در آرایه ذخیره میکنیم
        this.dimensions = Arrays.copyOf(dimensions, dimensions.length);

        // محاسبه سایز کل و بررسی نامعتبر نبودن ابعاد (باید بزرگتر از صفر باشند)
        long calculatedSize = 1;
        for (int dim : this.dimensions) {
            if (dim <= 0) {
                throw new IllegalArgumentException("the length of 1 dimension must be bigger than 0 !");
            }
            // محاسبه تعداد کل عناصر آرایه N بعدی ما
            calculatedSize *= dim;
        }

        // جلوگیری از سرریز حافظه آرایه جاوا
        if (calculatedSize > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("the total size of the array is beyond the permissible limit of the array in Java!");
        }
        // ست کردن و ذخیره کردن تعداد کل عناصر آرایه N بعدی ما
        this.totalSize = (int) calculatedSize;
        // آرایه یک بعدی برای نگهداری این تعداد عناصر میسازیم
        this.data = new Object[totalSize];
    }

    /**
     * متد محاسبه آفست (Offset):
     * ایندکس‌های چندبعدی را به یک ایندکس یک‌بعدی تبدیل می‌کند.
     * در واقع این متد ایندکسی از عنصر مورد نظر مارا می دهد که ایندکس ذخیره آن عنصر در آرایه یک بعدی data هستش
     * فرمول: offset = (...((i0 * D1 + i1) * D2 + i2) ... ) * Dn-1 + in-1
     * در واقع برای Offset به این نتیجه می رسیم که
     * offset = (offset * dimLimit) + index;
     */
    private int calculateOffset(int... indices) {
        // بررسی null بودن یا ناهماهنگ بودن تعداد ایندکس‌ها با تعداد ابعاد
        if (indices == null || indices.length != dimensions.length) {
            throw new IllegalArgumentException(
                    String.format("the number of entrance indexes (%d) does not match with length of dimensions (%d) .",
                            (indices == null ? 0 : indices.length), dimensions.length)
            );
        }

        int offset = 0;

        //  پیمایش روی ابعاد و اعمال فرمول طلایی که برای محاسبه آفست در بالا گفته شد
        for (int i = 0; i < dimensions.length; i++) {
            int index = indices[i];
            // حد بالای آن بعد در آرایه N بعدی
            int dimLimit = dimensions[i];

            // بررسی محدوده ایندکس (0 <= index < dimLimit)
            if (index < 0 || index >= dimLimit) {
                // ایندکس نامعتبر در بعد شماره %d: مقدار ورودی %d است ولی بازه مجاز [0, %d) می‌باشد.یعنی
                throw new IndexOutOfBoundsException(
                        String.format("invalid index in dimension %d: the value is %d but valid values are in [0,%d).",
                                i, index, dimLimit)
                );
            }
            // محاسبه آفست و استفاده از فرمول بالا
            offset = (offset * dimLimit) + index;
        }

        return offset;
    }

    /**
     * متد assign:
     * مقدار داده شده را در مختصات مشخص شده ذخیره می‌کند.
     * یعنی ما ایندکس ذخیره آن عنصر مورد نظر در آرایه یک بعدی را با استفاده از محاسبه آفست پیدا می کنیم
     * سپس مقدار را در آن ایندکس ذخیره می کنیم .
     * @param value   مقداری که می‌خواهیم قرار دهیم
     * @param indices ایندکس‌های چندبعدی مقصد
     */
    public void assign(T value, int... indices) {
        // ایندکس ذخیره آن عنصر در آرایه یک بعدی data را می یابیم.
        int offset = calculateOffset(indices);
        // ذخیره مقدار داده شده
        data[offset] = value;
    }

    /**
     * متد read:
     * مقدار موجود در مختصات داده شده را بازیابی می‌کند.
     * در واقع مقدار داده شده را این بار می خوانیم.
     * @param indices ایندکس‌های چندبعدی
     * @return مقدار ذخیره شده در خانه مورد نظر
     */
    public T read(int... indices) {
        int offset = calculateOffset(indices);
        return (T) data[offset];
    }

    /**
     * دریافت تعداد کل خانه‌های آرایه
     */
    public int getTotalSize() {
        return totalSize;
    }

    /**
     * دریافت تعداد ابعاد
     */
    public int getDimensionsCount() {
        return dimensions.length;
    }
}
