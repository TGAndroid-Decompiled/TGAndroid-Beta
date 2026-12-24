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
public abstract class x8d {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, k0c k0cVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = p0c.A6;
        r1c.s(imageView, i2, k0cVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, o6f.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, o6f.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        vu8.w(textView, 1, 15.0f);
        r1c.X(textView, i2, k0cVar);
        textView.setText(str);
        TextView j = nu9.j(linearLayout, textView, o6f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        j.setTextSize(1, 14.0f);
        r1c.X(j, p0c.s6, k0cVar);
        j.setText(str2);
        linearLayout.addView(j, o6f.o(-1, -2));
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
            return c.r("Grams", wi6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749179);
        }
        return c.y(j, false);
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
        String u;
        long abs = Math.abs(j);
        if (abs >= 10000000) {
            u = d(abs);
        } else {
            u = c.u(abs, false);
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            return o40.j("−", u);
        }
        if (z && i > 0) {
            return o40.j("+", u);
        }
        return u;
    }

    public static SpannableStringBuilder f(String str, boolean z) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        if (z) {
            i = 2131231968;
        } else {
            i = 2131232858;
        }
        gp2 gp2Var = new gp2(i, 2);
        gp2Var.d = z;
        gp2Var.c(bm.M(16.0f));
        spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView g(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231130);
        imageView.setColorFilter(-1);
        imageView.setBackground(p0c.J(bm.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout h(int i, k0c k0cVar, Context context) {
        LinearLayout i2 = nu9.i(context, 1);
        i2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        i2.addView(new y5d(110, context, false), o6f.t(110, 110, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        xu2.r(textView, 1, 24.0f);
        vu8.y(textView, p0c.A6, k0cVar, null, i);
        i2.addView(textView, o6f.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return i2;
    }

    public static void i(Context context, int i, k0c k0cVar, Runnable runnable) {
        CharSequence k2;
        ry0 g = nu9.g(1, k0cVar, context, false);
        TL_wallet.walletStakingInfo d = u95.e(i).d();
        LinearLayout h = h(2131742405, k0cVar, context);
        if (d != null) {
            h.addView(a(context, 2131232512, wi6.M0(2131742430, null), wi6.a0(null, null, 2131742429, b(d.apr)), k0cVar), o6f.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        }
        h.addView(a(context, 2131231836, wi6.M0(2131742428, null), wi6.M0(2131742427, null), k0cVar), o6f.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        l61 i2 = m0c.i(24, k0cVar, context, true);
        if (runnable != null) {
            k2 = wi6.M0(2131742431, null);
        } else {
            k2 = o6b.k2(wi6.M0(2131743365, null));
        }
        i2.i(k2, false, true);
        i2.setOnClickListener(new ar9(g, runnable, (byte) 2));
        h.addView(i2, o6f.t(-1, 48, 55, 8, 24, 8, 12));
        g.N = h;
        g.show();
    }

    public static SpannableStringBuilder j(int i, SpannableStringBuilder spannableStringBuilder, long j, boolean z, k0c k0cVar) {
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        CharSequence s = c.F(i).s(Math.abs(j), z);
        if (!TextUtils.isEmpty(s)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append(s);
            spannableStringBuilder2.setSpan(new fs4(p0c.t6, k0cVar), length, spannableStringBuilder2.length(), 33);
        }
        return spannableStringBuilder2;
    }

    public static SpannableStringBuilder k(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S");
        gp2 gp2Var = new gp2(2, new w8d(i, z));
        gp2Var.d = false;
        gp2Var.c(bm.M(18.0f));
        gp2Var.F = bm.M(23.67f);
        spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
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
