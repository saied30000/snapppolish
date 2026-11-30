package com.example.snappdemo;

import android.app.Activity;
import android.os.Bundle;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int green = Color.rgb(0, 166, 80);
    private final int darkGreen = Color.rgb(0, 132, 64);
    private final int ink = Color.rgb(48, 52, 58);
    private final int muted = Color.rgb(133, 139, 146);
    private final int pale = Color.rgb(246, 248, 247);
    private LinearLayout root;
    private SharedPreferences prefs;
    private EditText firstNameInput, lastNameInput, phoneInput;
    private String currentPage = "home";

    @Override public void onCreate(Bundle saved) {
        super.onCreate(saved);
        prefs = getSharedPreferences("snapp_demo_user", MODE_PRIVATE);
        getWindow().setStatusBarColor(Color.WHITE);
        getWindow().setNavigationBarColor(Color.WHITE);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
        if (prefs.getBoolean("registered", false)) showHome(); else showRegistration();
    }

    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable(); d.setColor(color); d.setCornerRadius(dp(radius)); return d;
    }
    private GradientDrawable outline(int color, int radius, int stroke) {
        GradientDrawable d = shape(color, radius); d.setStroke(dp(1), stroke); return d;
    }
    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(value); t.setTextSize(size); t.setTextColor(color);
        t.setGravity(Gravity.CENTER_VERTICAL); t.setTypeface(Typeface.create("sans-serif", bold ? Typeface.BOLD : Typeface.NORMAL));
        t.setIncludeFontPadding(true); return t;
    }
    private LinearLayout row() { LinearLayout l = new LinearLayout(this); l.setOrientation(LinearLayout.HORIZONTAL); l.setGravity(Gravity.CENTER_VERTICAL); l.setLayoutDirection(View.LAYOUT_DIRECTION_RTL); return l; }
    private LinearLayout col() { LinearLayout l = new LinearLayout(this); l.setOrientation(LinearLayout.VERTICAL); l.setLayoutDirection(View.LAYOUT_DIRECTION_RTL); return l; }
    private LinearLayout.LayoutParams lp(int w, int h) { return new LinearLayout.LayoutParams(w < 0 ? w : dp(w), h < 0 ? h : dp(h)); }
    private void base(boolean scrollable) {
        root = col(); root.setBackgroundColor(Color.WHITE); setContentView(root);
        if (scrollable) {
            ScrollView scroll = new ScrollView(this); scroll.setFillViewport(true);
            root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));
            content = col(); content.setPadding(dp(18), dp(14), dp(18), dp(22)); scroll.addView(content);
        } else {
            content = col(); content.setPadding(dp(18), dp(14), dp(18), dp(22));
            root.addView(content, new LinearLayout.LayoutParams(-1, 0, 1));
        }
    }
    private LinearLayout content;
    private void addSpace(LinearLayout parent, int height) { parent.addView(new View(this), lp(1, height)); }
    private TextView button(String label, boolean primary, Runnable action) {
        TextView b = text(label, 16, primary ? Color.WHITE : green, true); b.setGravity(Gravity.CENTER);
        b.setBackground(primary ? shape(green, 13) : outline(Color.WHITE, 13, green));
        b.setPadding(dp(14), 0, dp(14), 0); b.setClickable(true); b.setFocusable(true); b.setOnClickListener(v -> action.run());
        return b;
    }
    private void header(String title, boolean back) {
        LinearLayout h = row();
        if (back) {
            TextView b = text("‹", 32, ink, false); b.setGravity(Gravity.CENTER); h.addView(b, lp(42, 48));
            b.setOnClickListener(v -> showHome());
        }
        TextView t = text(title, 22, ink, true); t.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        h.addView(t, new LinearLayout.LayoutParams(0, dp(50), 1)); content.addView(h, lp(-1, 52));
    }
    private void brand(LinearLayout parent) {
        LinearLayout r = row(); r.setGravity(Gravity.CENTER_VERTICAL);
        TextView logo = text("اسنپ", 27, green, true); logo.setGravity(Gravity.CENTER);
        logo.setBackground(shape(Color.rgb(235, 249, 241), 12)); r.addView(logo, lp(84, 48));
        LinearLayout info = col(); info.setPadding(dp(10), 0, 0, 0);
        TextView title = text("سامانه درخواست خودرو", 12, muted, false); info.addView(title, lp(-1, 22));
        TextView sub = text("سفر شهری", 11, muted, false); info.addView(sub, lp(-1, 20));
        r.addView(info, lp(-2, 44)); parent.addView(r, lp(-1, 56));
    }
    private EditText field(String hint, int inputType) {
        EditText e = new EditText(this); e.setSingleLine(true); e.setTextSize(15); e.setTextColor(ink); e.setHintTextColor(muted);
        e.setHint(hint); e.setInputType(inputType); e.setPadding(dp(14), 0, dp(14), 0); e.setBackground(outline(Color.WHITE, 12, Color.rgb(225, 230, 227)));
        e.setLayoutDirection(View.LAYOUT_DIRECTION_RTL); return e;
    }
    private void showRegistration() {
        currentPage = "register"; base(true); brand(content); addSpace(content, 26);
        TextView title = text("به اسنپ خوش آمدید", 24, ink, true); content.addView(title, lp(-1, 42));
        TextView desc = text("برای ساخت حساب نمایشی، اطلاعات زیر را وارد کنید.", 14, muted, false); content.addView(desc, lp(-1, 34));
        addSpace(content, 18);
        label("نام"); firstNameInput = field("نام خود را وارد کنید", InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_WORDS); content.addView(firstNameInput, lp(-1, 54));
        addSpace(content, 14);
        label("نام خانوادگی"); lastNameInput = field("نام خانوادگی خود را وارد کنید", InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_WORDS); content.addView(lastNameInput, lp(-1, 54));
        addSpace(content, 14);
        label("شماره موبایل"); phoneInput = field("مثلاً ۰۹۱۲۱۲۳۴۵۶۷", InputType.TYPE_CLASS_PHONE); content.addView(phoneInput, lp(-1, 54));
        addSpace(content, 24);
        TextView submit = button("ثبت‌نام و ورود", true, this::register); content.addView(submit, lp(-1, 54));
        addSpace(content, 18);
        TextView note = text("اطلاعات حساب فقط روی همین گوشی ذخیره می‌شود و به سرور ارسال نخواهد شد.", 12, muted, false);
        note.setGravity(Gravity.CENTER); note.setPadding(dp(10), dp(8), dp(10), dp(8)); note.setBackground(shape(pale, 12)); content.addView(note, lp(-1, 76));
    }
    private void label(String s) { TextView t = text(s, 14, ink, true); content.addView(t, lp(-1, 30)); }
    private String latinDigits(String s) {
        StringBuilder out = new StringBuilder();
        for (int i=0; i<s.length(); i++) { char c=s.charAt(i); if (c >= '۰' && c <= '۹') c=(char)('0'+(c-'۰')); else if (c >= '٠' && c <= '٩') c=(char)('0'+(c-'٠')); out.append(c); }
        return out.toString();
    }
    private void register() {
        String first = firstNameInput.getText().toString().trim();
        String last = lastNameInput.getText().toString().trim();
        String phone = phoneInput.getText().toString().trim();
        String normalized = latinDigits(phone).replaceAll("[^0-9]", "");
        if (first.isEmpty() || last.isEmpty()) { toast("لطفاً نام و نام خانوادگی را وارد کنید."); return; }
        if (normalized.length() != 11 || !normalized.startsWith("09")) { toast("شماره موبایل باید ۱۱ رقم و با ۰۹ شروع شود."); return; }
        prefs.edit().putBoolean("registered", true).putString("first", first).putString("last", last).putString("phone", phone).apply();
        ((InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE)).hideSoftInputFromWindow(phoneInput.getWindowToken(), 0);
        showHome();
    }
    private void toast(String s) { Toast.makeText(this, s, Toast.LENGTH_SHORT).show(); }
    private String fullName() { return prefs.getString("first", "") + " " + prefs.getString("last", ""); }
    private String phone() { return prefs.getString("phone", ""); }
    private void showHome() {
        if (!prefs.getBoolean("registered", false)) { showRegistration(); return; }
        currentPage = "home"; base(true); brand(content); addSpace(content, 12);
        TextView greeting = text("سلام " + prefs.getString("first", "") + " عزیز", 21, ink, true); content.addView(greeting, lp(-1, 42));
        TextView prompt = text("امروز کجا می‌خواهید بروید؟", 15, muted, false); content.addView(prompt, lp(-1, 30)); addSpace(content, 16);
        LinearLayout map = col(); map.setPadding(dp(16), dp(16), dp(16), dp(16)); map.setBackground(shape(Color.rgb(239, 245, 241), 18));
        TextView pin = text("⌖", 42, green, true); pin.setGravity(Gravity.CENTER); map.addView(pin, lp(-1, 70));
        TextView mapTitle = text("نقشه در نسخه نمایشی", 16, ink, true); mapTitle.setGravity(Gravity.CENTER); map.addView(mapTitle, lp(-1, 30));
        TextView mapSub = text("برای این نمونه، نقشه و موقعیت‌یابی واقعی فعال نیست.", 12, muted, false); mapSub.setGravity(Gravity.CENTER); map.addView(mapSub, lp(-1, 28));
        content.addView(map, lp(-1, 154)); addSpace(content, 16);
        TextView dest = text("⌕   انتخاب مبدأ و مقصد", 16, ink, true); dest.setPadding(dp(14), 0, dp(14), 0); dest.setBackground(outline(Color.WHITE, 13, Color.rgb(225,230,227))); content.addView(dest, lp(-1, 56));
        dest.setOnClickListener(v -> showPage("درخواست خودرو")); addSpace(content, 22);
        TextView servicesTitle = text("سرویس‌های اسنپ", 18, ink, true); content.addView(servicesTitle, lp(-1, 36));
        LinearLayout grid1 = row(); grid1.addView(service("🚕", "خودرو"), new LinearLayout.LayoutParams(0, dp(112), 1)); grid1.addView(service("🏍", "موتور"), new LinearLayout.LayoutParams(0, dp(112), 1)); grid1.addView(service("📦", "ارسال بسته"), new LinearLayout.LayoutParams(0, dp(112), 1)); content.addView(grid1, lp(-1, 112));
        LinearLayout grid2 = row(); grid2.addView(service("🛍", "خرید"), new LinearLayout.LayoutParams(0, dp(112), 1)); grid2.addView(service("🍔", "غذا"), new LinearLayout.LayoutParams(0, dp(112), 1)); grid2.addView(service("⋯", "بیشتر"), new LinearLayout.LayoutParams(0, dp(112), 1)); content.addView(grid2, lp(-1, 112));
        addSpace(content, 12);
        TextView profile = button("حساب کاربری و سوابق سفر", false, () -> showPage("اسنپ من")); content.addView(profile, lp(-1, 50));
        bottomNav("home");
    }
    private View service(String icon, String name) {
        LinearLayout item = col(); item.setGravity(Gravity.CENTER); item.setPadding(dp(5), dp(8), dp(5), dp(8));
        TextView i = text(icon, 30, ink, false); i.setGravity(Gravity.CENTER); item.addView(i, lp(-1, 54));
        TextView n = text(name, 13, ink, true); n.setGravity(Gravity.CENTER); item.addView(n, lp(-1, 30));
        item.setOnClickListener(v -> showPage(name)); return item;
    }
    private void bottomNav(String selected) {
        LinearLayout nav = row(); nav.setBackgroundColor(Color.WHITE); nav.setElevation(dp(8)); nav.setPadding(dp(5), dp(4), dp(5), dp(6));
        nav.addView(navButton("⌂", "خانه", selected.equals("home"), this::showHome), new LinearLayout.LayoutParams(0, dp(58), 1));
        nav.addView(navButton("▦", "سرویس‌ها", selected.equals("services"), () -> showPage("سرویس‌ها")), new LinearLayout.LayoutParams(0, dp(58), 1));
        nav.addView(navButton("◷", "سفرها", selected.equals("history"), () -> showPage("سوابق سفر")), new LinearLayout.LayoutParams(0, dp(58), 1));
        nav.addView(navButton("☻", "اسنپ من", selected.equals("me"), () -> showPage("اسنپ من")), new LinearLayout.LayoutParams(0, dp(58), 1));
        root.addView(nav, lp(-1, 66));
    }
    private View navButton(String icon, String title, boolean selected, Runnable action) {
        LinearLayout item = col(); item.setGravity(Gravity.CENTER); TextView i = text(icon, 23, selected ? green : muted, true); i.setGravity(Gravity.CENTER); item.addView(i, lp(-1, 32));
        TextView t = text(title, 10, selected ? green : muted, selected); t.setGravity(Gravity.CENTER); item.addView(t, lp(-1, 20)); item.setOnClickListener(v -> action.run()); return item;
    }
    private void showPage(String page) {
        currentPage = page; base(true); header(page, true);
        if (page.equals("اسنپ من") || page.equals("حساب کاربری")) {
            LinearLayout card = row(); card.setPadding(dp(14), dp(12), dp(14), dp(12)); card.setBackground(shape(pale, 15));
            TextView avatar = text("👤", 30, green, false); avatar.setGravity(Gravity.CENTER); card.addView(avatar, lp(58,58));
            LinearLayout details = col(); details.setPadding(dp(12),0,0,0); TextView n=text(fullName(),17,ink,true); details.addView(n,lp(-1,30)); TextView p=text(phone(),13,muted,false); details.addView(p,lp(-1,25)); card.addView(details,new LinearLayout.LayoutParams(0,dp(58),1)); content.addView(card,lp(-1,84)); addSpace(content,18);
            menu("◷", "سوابق سفر", "", () -> showPage("سوابق سفر")); menu("✉", "پیام‌ها", "", () -> showPage("پیام‌ها")); menu("▣", "کیف پول", "", () -> showPage("کیف پول")); menu("♧", "دعوت از دوستان", "", () -> showPage("دعوت از دوستان")); menu("⚙", "تنظیمات", "", () -> showPage("تنظیمات")); menu("؟", "پشتیبانی", "", () -> showPage("پشتیبانی"));
            addSpace(content, 18); TextView logout = button("خروج از حساب نمایشی", false, this::logout); content.addView(logout,lp(-1,50));
        } else if (page.equals("سوابق سفر")) {
            emptyState("◷", "هنوز سفری ثبت نکرده‌اید", "پس از انجام سفر، سوابق شما در این قسمت نمایش داده می‌شود.");
        } else if (page.equals("پیام‌ها")) {
            emptyState("✉", "پیامی ندارید", "در حال حاضر پیام جدیدی برای نمایش وجود ندارد.");
        } else if (page.equals("کیف پول")) {
            emptyState("▣", "کیف پول خالی است", "در این نسخه نمایشی، پرداخت و تراکنش واقعی انجام نمی‌شود.");
        } else if (page.equals("پشتیبانی")) {
            emptyState("؟", "مرکز پشتیبانی", "این بخش در نمونه آموزشی صرفاً نمایشی است.");
        } else if (page.equals("تنظیمات")) {
            menu("👤", "اطلاعات حساب", "", () -> showPage("حساب کاربری"));
            menu("ℹ", "درباره برنامه", "این برنامه به سرویس‌های رسمی اسنپ متصل نیست و درخواست سفر واقعی ثبت نمی‌کند.", () -> showPage("درباره برنامه"));
        } else if (page.equals("درخواست خودرو")) {
            emptyState("⌖", "درخواست سفر نمایشی", "انتخاب مبدأ، مقصد، محاسبه هزینه و ثبت سفر در این نسخه به سرور متصل نیست.");
            TextView back = button("بازگشت به صفحه اصلی", true, this::showHome); content.addView(back,lp(-1,52));
        } else if (page.equals("سرویس‌ها") || page.equals("بیشتر")) {
            menu("🚕", "خودرو", "", () -> showPage("درخواست خودرو")); menu("🏍", "موتور", "", () -> showPage("موتور")); menu("📦", "ارسال بسته", "", () -> showPage("ارسال بسته")); menu("🍔", "غذا", "", () -> showPage("غذا"));
        } else {
            emptyState("✦", page, "این بخش در نسخه نمایشی برای آشنایی با ظاهر برنامه قرار داده شده است.");
        }
        if (!page.equals("اسنپ من") && !page.equals("حساب کاربری")) bottomNav(page.equals("سوابق سفر") ? "history" : "");
    }
    private void emptyState(String icon, String title, String detail) {
        addSpace(content, 72); TextView i=text(icon,48,green,true); i.setGravity(Gravity.CENTER); content.addView(i,lp(-1,74));
        TextView t=text(title,18,ink,true); t.setGravity(Gravity.CENTER); content.addView(t,lp(-1,42));
        TextView d=text(detail,14,muted,false); d.setGravity(Gravity.CENTER); d.setPadding(dp(16),0,dp(16),0); content.addView(d,lp(-1,70));
    }
    private void menu(String icon, String title, String trailing, Runnable action) {
        LinearLayout r=row(); r.setPadding(dp(8),0,dp(8),0); TextView i=text(icon,23,green,false); i.setGravity(Gravity.CENTER); r.addView(i,lp(42,58));
        TextView n=text(title,15,ink,false); n.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL); r.addView(n,new LinearLayout.LayoutParams(0,dp(58),1));
        TextView extra=text(trailing + "   ‹",12,muted,false); extra.setGravity(Gravity.LEFT|Gravity.CENTER_VERTICAL); r.addView(extra,lp(-2,58));
        r.setOnClickListener(v -> action.run()); content.addView(r,lp(-1,60)); View line=new View(this); line.setBackgroundColor(Color.rgb(241,243,242)); content.addView(line,lp(-1,1));
    }
    private void logout() { prefs.edit().clear().apply(); showRegistration(); }
    @Override public void onBackPressed() {
        if (!prefs.getBoolean("registered", false)) { super.onBackPressed(); return; }
        if (!currentPage.equals("home")) showHome(); else super.onBackPressed();
    }
}
