package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
public final class wi4 {
    public int a;
    public CharSequence b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final aj4 h;

    public wi4(aj4 aj4Var, int i, CharSequence charSequence, boolean z) {
        this.h = aj4Var;
        this.a = i;
        this.b = charSequence;
        this.g = z;
    }

    public final int a(boolean z) {
        int i;
        int i2;
        CharSequence charSequence = this.b;
        aj4 aj4Var = this.h;
        int ceil = (int) Math.ceil(fk5.h(charSequence, aj4Var.b));
        this.c = ceil;
        int i3 = 0;
        if (z) {
            i = aj4Var.K.u(this.a);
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
            i2 = ol.M(-2.0f) + ol.M(10.0f) + Math.max(ol.M(7.333f), (int) Math.ceil(aj4Var.c.measureText(String.format("%d", Integer.valueOf(i)))));
        } else {
            if (!this.e && aj4Var.n) {
                i3 = ol.M(12.333f);
            }
            i2 = i3;
        }
        return Math.max(ol.M(16.0f), ceil + i2);
    }

    public final void b(String str) {
        TextPaint textPaint = this.h.b;
        if (TextUtils.equals(this.b, str)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        this.b = spannableStringBuilder;
        CharSequence m = sx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.b = m;
        this.b = t87.B5(m, null, textPaint.getFontMetricsInt(), false);
        this.g = false;
    }
}
