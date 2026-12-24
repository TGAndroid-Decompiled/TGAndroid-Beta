package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
public final class xo4 {
    public int a;
    public CharSequence b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final bp4 h;

    public xo4(bp4 bp4Var, int i, CharSequence charSequence, boolean z) {
        this.h = bp4Var;
        this.a = i;
        this.b = charSequence;
        this.g = z;
    }

    public final int a(boolean z) {
        int i;
        int i2;
        CharSequence charSequence = this.b;
        bp4 bp4Var = this.h;
        int ceil = (int) Math.ceil(ws5.h(charSequence, bp4Var.b));
        this.c = ceil;
        int i3 = 0;
        if (z) {
            i = bp4Var.N.o(this.a);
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
            i2 = cn.M(-2.0f) + cn.M(10.0f) + Math.max(cn.M(7.333f), (int) Math.ceil(bp4Var.c.measureText(String.format("%d", Integer.valueOf(i)))));
        } else {
            if (!this.e && bp4Var.n) {
                i3 = cn.M(12.333f);
            }
            i2 = i3;
        }
        return Math.max(cn.M(16.0f), ceil + i2);
    }

    public final void b(String str) {
        TextPaint textPaint = this.h.b;
        if (TextUtils.equals(this.b, str)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        this.b = spannableStringBuilder;
        CharSequence m = u24.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.b = m;
        this.b = fi7.O5(m, null, textPaint.getFontMetricsInt(), false);
        this.g = false;
    }
}
