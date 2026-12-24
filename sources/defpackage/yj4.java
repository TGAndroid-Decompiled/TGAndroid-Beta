package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
public final class yj4 {
    public int a;
    public CharSequence b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final ck4 h;

    public yj4(ck4 ck4Var, int i, CharSequence charSequence, boolean z) {
        this.h = ck4Var;
        this.a = i;
        this.b = charSequence;
        this.g = z;
    }

    public final int a(boolean z) {
        int i;
        int i2;
        CharSequence charSequence = this.b;
        ck4 ck4Var = this.h;
        int ceil = (int) Math.ceil(in5.h(charSequence, ck4Var.b));
        this.c = ceil;
        int i3 = 0;
        if (z) {
            i = ck4Var.K.c0(this.a);
            if (i < 0) {
                i = 0;
            }
            if (z) {
                this.d = i;
            }
        } else {
            i = this.d;
        }
        if (i > 0) {
            i2 = bm.M(-2.0f) + bm.M(10.0f) + Math.max(bm.M(7.333f), (int) Math.ceil(ck4Var.c.measureText(String.format("%d", Integer.valueOf(i)))));
        } else {
            if (!this.e && ck4Var.n) {
                i3 = bm.M(12.333f);
            }
            i2 = i3;
        }
        return Math.max(bm.M(16.0f), ceil + i2);
    }

    public final void b(String str) {
        TextPaint textPaint = this.h.b;
        if (TextUtils.equals(this.b, str)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        this.b = spannableStringBuilder;
        CharSequence m = sy3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.b = m;
        this.b = fc7.M5(m, null, textPaint.getFontMetricsInt(), false);
        this.g = false;
    }
}
