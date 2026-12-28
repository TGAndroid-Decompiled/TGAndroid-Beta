package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
public final class wk4 {
    public int a;
    public CharSequence b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final bl4 h;

    public wk4(bl4 bl4Var, int i, CharSequence charSequence, boolean z) {
        this.h = bl4Var;
        this.a = i;
        this.b = charSequence;
        this.g = z;
    }

    public final int a(boolean z) {
        int i;
        int i2;
        CharSequence charSequence = this.b;
        bl4 bl4Var = this.h;
        int ceil = (int) Math.ceil(ym5.h(charSequence, bl4Var.b));
        this.c = ceil;
        int i3 = 0;
        if (z) {
            i = bl4Var.N.l(this.a);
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
            i2 = nm.M(-2.0f) + nm.M(10.0f) + Math.max(nm.M(7.333f), (int) Math.ceil(bl4Var.c.measureText(String.format("%d", Integer.valueOf(i)))));
        } else {
            if (!this.e && bl4Var.n) {
                i3 = nm.M(12.333f);
            }
            i2 = i3;
        }
        return Math.max(nm.M(16.0f), ceil + i2);
    }

    public final void b(String str) {
        TextPaint textPaint = this.h.b;
        if (TextUtils.equals(this.b, str)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        this.b = spannableStringBuilder;
        CharSequence m = nz3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.b = m;
        this.b = xa7.P5(m, null, textPaint.getFontMetricsInt(), false);
        this.g = false;
    }
}
