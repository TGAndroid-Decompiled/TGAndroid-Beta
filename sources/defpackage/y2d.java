package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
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
public abstract class y2d {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, nvb nvbVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = svb.G6;
        qwb.s(imageView, i2, nvbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, n0f.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, n0f.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        er8.v(textView, 1, 15.0f);
        qwb.X(textView, i2, nvbVar);
        textView.setText(str);
        TextView m = er8.m(linearLayout, textView, n0f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        m.setTextSize(1, 14.0f);
        qwb.X(m, svb.y6, nvbVar);
        m.setText(str2);
        linearLayout.addView(m, n0f.o(-1, -2));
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
            return c.p("Grams", fg6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749254);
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

    public static SpannableStringBuilder e(String str, boolean z) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        if (z) {
            i = 2131231962;
        } else {
            i = 2131232851;
        }
        ro2 ro2Var = new ro2(i, 2);
        ro2Var.d = z;
        ro2Var.c(ul.M(16.0f));
        spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView f(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231130);
        imageView.setColorFilter(-1);
        imageView.setBackground(svb.L(ul.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout g(int i, nvb nvbVar, Context context) {
        LinearLayout j = to9.j(context, 1);
        j.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        j.addView(new c0d(110, context, false), n0f.t(110, 110, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        gu2.s(textView, 1, 24.0f);
        er8.x(textView, svb.G6, nvbVar, null, i);
        j.addView(textView, n0f.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return j;
    }

    public static void h(Context context, int i, nvb nvbVar, dxc dxcVar) {
        double d;
        CharSequence f2;
        qy0 h = to9.h(1, nvbVar, context, false);
        TL_wallet.walletStakingInfo b2 = o75.c(i).b();
        if (b2 != null) {
            d = b2.apr;
        } else {
            d = 0.0d;
        }
        String b3 = b(d);
        LinearLayout g = g(2131742531, nvbVar, context);
        g.addView(a(context, 2131232506, fg6.M0(2131742553, null), fg6.a0(null, null, 2131742552, b3), nvbVar), n0f.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        g.addView(a(context, 2131231831, fg6.M0(2131742551, null), fg6.M0(2131742550, null), nvbVar), n0f.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        g61 i2 = pvb.i(24, nvbVar, context, true);
        if (dxcVar != null) {
            f2 = fg6.M0(2131742554, null);
        } else {
            f2 = m2b.f2(fg6.M0(2131743485, null));
        }
        i2.i(f2, false, true);
        i2.setOnClickListener(new vpb(h, dxcVar, (byte) 25));
        g.addView(i2, n0f.t(-1, 48, 55, 8, 24, 8, 12));
        h.N = g;
        h.show();
    }

    public static SpannableStringBuilder i(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S");
        ro2 ro2Var = new ro2(2, new x2d(i, z));
        ro2Var.d = false;
        ro2Var.c(ul.M(18.0f));
        ro2Var.F = ul.M(23.67f);
        spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static long j(double d, long j) {
        if (j <= 0 || d <= 0.0d || Double.isInfinite(d)) {
            return 0L;
        }
        return BigDecimal.valueOf(j).multiply(BigDecimal.valueOf(d)).setScale(0, RoundingMode.HALF_UP).longValue();
    }
}
