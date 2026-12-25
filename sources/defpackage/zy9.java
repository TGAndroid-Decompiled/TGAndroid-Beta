package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class zy9 {
    public final pw9 a;
    public final int b;
    public final int c;
    public final oz9 d;
    public final TL_iv.RichText e;
    public final az9 f;

    public zy9(az9 az9Var, pw9 pw9Var, int i, int i2, oz9 oz9Var) {
        TL_iv.textButton textbutton;
        this.f = az9Var;
        this.a = pw9Var;
        this.b = i;
        this.c = i2;
        this.d = oz9Var;
        if (oz9Var != null && (textbutton = oz9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = x2a.f(new SpannableStringBuilder(pw9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        pw9 pw9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (oz9.c(inlineButtonType) && (text = (pw9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                az9 az9Var = this.f;
                ox9 ox9Var = az9Var.U3;
                if (ox9Var != null) {
                    ox9Var.d();
                }
                ny9 ny9Var = az9Var.y3;
                if (ny9Var != null) {
                    ny9Var.e(false);
                }
                pw9Var.setLocked(false);
                for (oz9 oz9Var : (oz9[]) text.getSpans(i, i2, oz9.class)) {
                    text.removeSpan(oz9Var);
                }
                x2a.n(text, i, i2);
                x2a.m(text, i, i2);
                oz9 oz9Var2 = this.d;
                if (oz9Var2 == null || (textbutton = oz9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                oz9 oz9Var3 = new oz9(textbutton);
                oz9Var3.a(az9Var.q3, az9Var.r3, pw9Var);
                text.setSpan(oz9Var3, i, i2, 33);
                oz9Var3.d(text);
                pw9Var.setSelection(Math.min(i2, pw9Var.length()));
                az9Var.T3 = true;
                try {
                    p04 p04Var = pw9Var.X1;
                    if (p04Var != null) {
                        p04Var.u();
                    }
                    pw9Var.z2 = true;
                    pw9Var.invalidate();
                    pw9Var.requestLayout();
                    pw9Var.f();
                    az9Var.T3 = false;
                    ox9 ox9Var2 = az9Var.U3;
                    if (ox9Var2 != null) {
                        ox9Var2.h();
                    }
                    az9Var.s3.onContentChanged();
                } catch (Throwable th) {
                    az9Var.T3 = false;
                    throw th;
                }
            }
        }
    }
}
