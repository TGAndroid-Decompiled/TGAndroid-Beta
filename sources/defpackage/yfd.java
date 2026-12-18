package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public abstract class yfd {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, f6c f6cVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = j6c.A6;
        m7c.s(imageView, i2, f6cVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, zdf.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, zdf.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        wz8.w(textView, 1, 15.0f);
        m7c.X(textView, i2, f6cVar);
        textView.setText(str);
        TextView m = wz8.m(linearLayout, textView, zdf.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        m.setTextSize(1, 14.0f);
        m7c.X(m, j6c.s6, f6cVar);
        m.setText(str2);
        linearLayout.addView(m, zdf.o(-1, -2));
        return frameLayout;
    }

    public static String b(double d) {
        if (a == null) {
            DecimalFormat decimalFormat = new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.US));
            a = decimalFormat;
            decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        }
        return a.format(Math.max(0.0d, d) * 100.0d) + "%";
    }

    public static SpannableStringBuilder c(long j) {
        if (j >= 1000000000) {
            return c.p("Grams", on6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749192);
        }
        return c.w(j, false);
    }

    public static String d(long j) {
        if (b == null) {
            DecimalFormat decimalFormat = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
            b = decimalFormat;
            decimalFormat.setRoundingMode(RoundingMode.DOWN);
        }
        return b.format(BigDecimal.valueOf(j, 9));
    }

    public static String e(long j, boolean z) {
        String s;
        long abs = Math.abs(j);
        if (abs >= 10000000) {
            s = d(abs);
        } else {
            s = c.s(abs, false);
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            return y40.i("−", s);
        }
        if (z && i > 0) {
            return y40.i("+", s);
        }
        return s;
    }

    public static SpannableStringBuilder f(String str, boolean z) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        if (z) {
            i = 2131231968;
        } else {
            i = 2131232858;
        }
        mq2 mq2Var = new mq2(i, 2);
        mq2Var.d = z;
        mq2Var.c(cm.M(16.0f));
        spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView g(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231130);
        imageView.setColorFilter(-1);
        imageView.setBackground(j6c.I(cm.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout h(int i, f6c f6cVar, Context context) {
        LinearLayout k = le9.k(context, 1);
        k.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        k.addView(new add(110, context, false), zdf.t(110, 110, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        xv2.t(textView, 1, 24.0f);
        wz8.y(textView, j6c.A6, f6cVar, null, i);
        k.addView(textView, zdf.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return k;
    }

    public static void i(Context context, int i, f6c f6cVar, Runnable runnable) {
        double d;
        CharSequence h2;
        jz0 i2 = le9.i(1, f6cVar, context, false);
        TL_wallet.walletStakingInfo b2 = ce5.c(i).b();
        if (b2 != null) {
            d = b2.apr;
        } else {
            d = 0.0d;
        }
        String b3 = b(d);
        LinearLayout h = h(2131742450, f6cVar, context);
        h.addView(a(context, 2131232512, on6.M0(2131742475, null), on6.a0(null, null, 2131742474, b3), f6cVar), zdf.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        h.addView(a(context, 2131231836, on6.M0(2131742473, null), on6.M0(2131742472, null), f6cVar), zdf.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        f71 f = cyb.f(24, f6cVar, context, true);
        if (runnable != null) {
            h2 = on6.M0(2131742476, null);
        } else {
            h2 = pcb.h2(on6.M0(2131743410, null));
        }
        f.i(h2, false, true);
        f.setOnClickListener(new cw9(i2, runnable, (byte) 2));
        h.addView(f, zdf.t(-1, 48, 55, 8, 24, 8, 12));
        i2.Q = h;
        i2.show();
    }

    public static SpannableStringBuilder j(int i, SpannableStringBuilder spannableStringBuilder, long j, boolean z, f6c f6cVar) {
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        CharSequence q = c.D(i).q(Math.abs(j), z);
        if (!TextUtils.isEmpty(q)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append(q);
            spannableStringBuilder2.setSpan(new bw4(j6c.t6, f6cVar), length, spannableStringBuilder2.length(), 33);
        }
        return spannableStringBuilder2;
    }

    public static SpannableStringBuilder k(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S");
        mq2 mq2Var = new mq2(2, new xfd(i, z));
        mq2Var.d = false;
        mq2Var.c(cm.M(18.0f));
        mq2Var.I = cm.M(23.67f);
        spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static long l(double d, long j) {
        if (j <= 0 || d <= 0.0d || Double.isInfinite(d)) {
            return 0L;
        }
        return BigDecimal.valueOf(j).multiply(BigDecimal.valueOf(d)).setScale(0, RoundingMode.HALF_UP).longValue();
    }
}
