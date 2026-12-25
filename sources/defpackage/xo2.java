package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class xo2 extends CharacterStyle {
    public final String a;
    public final String b;
    public final float c;
    public final boolean d;

    public xo2(String str, String str2, boolean z) {
        int length;
        int i;
        this.d = z;
        this.a = str;
        this.b = str2;
        if (str2 == null) {
            length = 0;
        } else {
            length = str2.length();
        }
        c39 c39Var = ap2.a;
        if (length > 120) {
            i = 5;
        } else if (length > 50) {
            i = 3;
        } else {
            i = 2;
        }
        this.c = i;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        if (this.d) {
            textPaint.setTextSize(cn.M(xwa.S0 - this.c));
        }
        textPaint.setColor(d7c.v0(null, d7c.Pc, false));
        textPaint.setTypeface(Typeface.MONOSPACE);
        textPaint.setUnderlineText(false);
    }
}
