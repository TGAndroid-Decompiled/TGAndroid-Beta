package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
public final class yg4 {
    public int a;
    public CharSequence b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final ch4 h;

    public yg4(ch4 ch4Var, int i, CharSequence charSequence, boolean z) {
        this.h = ch4Var;
        this.a = i;
        this.b = charSequence;
        this.g = z;
    }

    public final int a(boolean z) {
        int i;
        int i2;
        CharSequence charSequence = this.b;
        ch4 ch4Var = this.h;
        int ceil = (int) Math.ceil(jh5.h(charSequence, ch4Var.b));
        this.c = ceil;
        int i3 = 0;
        if (z) {
            i = ch4Var.K.q(this.a);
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
            i2 = gl.M(-2.0f) + gl.M(10.0f) + Math.max(gl.M(7.333f), (int) Math.ceil(ch4Var.c.measureText(String.format("%d", Integer.valueOf(i)))));
        } else {
            if (!this.e && ch4Var.n) {
                i3 = gl.M(12.333f);
            }
            i2 = i3;
        }
        return Math.max(gl.M(16.0f), ceil + i2);
    }

    public final void b(String str) {
        TextPaint textPaint = this.h.b;
        if (TextUtils.equals(this.b, str)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        this.b = spannableStringBuilder;
        CharSequence m = yv3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.b = m;
        this.b = y57.A5(m, null, textPaint.getFontMetricsInt(), false);
        this.g = false;
    }
}
