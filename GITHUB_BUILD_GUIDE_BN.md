# ইলম লাইব্রেরি — GitHub থেকে APK তৈরি

## গুরুত্বপূর্ণ
এটি একটি প্রাথমিক Android prototype। এতে প্রাথমিক বিভাগ এবং ফোন থেকে PDF বেছে নিয়ে পড়ার সুবিধা আছে। এটি এখনো পূর্ণাঙ্গ লাইব্রেরি নয়: বইয়ের PDF সংগ্রহ, PDF-এর ভেতরের পূর্ণ-টেক্সট সার্চ, বুকমার্ক/নোট সংরক্ষণ এবং যাচাইকৃত পাঠ্যক্রমের তালিকা পরে যোগ করতে হবে।

## ফোন থেকে আপলোড
1. ZIP ফাইল Extract করুন।
2. Extract করা `IlmLibrary_Android_MobileBuild` ফোল্ডার খুলুন।
3. ওই ফোল্ডারের ভেতরের সব ফাইল ও ফোল্ডার GitHub repository-র মূল পাতায় Upload files দিয়ে দিন; ZIP-টিকে একক ফাইল হিসেবে আপলোড করবেন না।
4. `.github/workflows/android-apk.yml` লুকানো ফোল্ডার হওয়ায় আপলোড না হলে GitHub-এ Add file → Create new file দিয়ে ওই path তৈরি করে এই ZIP-এর একই ফাইলের লেখা পেস্ট করুন।
5. Commit changes করুন।
6. Actions ট্যাবে Build Ilm Library APK workflow খুলে Run workflow চাপুন। সফল হলে artifact `Ilm-Library-debug-APK` ডাউনলোড করে ZIP extract করুন।

## সীমাবদ্ধতা
এই প্রকল্পটি GitHub Actions-এ build করার জন্য প্রস্তুত starter। APK এখনো এখানে compile বা device-এ test করা হয়নি। কপিরাইট অনুমতি ছাড়া বইয়ের PDF অ্যাপে যুক্ত করবেন না।
