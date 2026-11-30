package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class wk9 {
    public final mi9 a;
    public final int b;
    public final int c;
    public final ll9 d;
    public final TL_iv.RichText e;
    public final xk9 f;

    public wk9(xk9 xk9Var, mi9 mi9Var, int i, int i2, ll9 ll9Var) {
        TL_iv.textButton textbutton;
        this.f = xk9Var;
        this.a = mi9Var;
        this.b = i;
        this.c = i2;
        this.d = ll9Var;
        if (ll9Var != null && (textbutton = ll9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = uo9.f(new SpannableStringBuilder(mi9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        mi9 mi9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (ll9.c(inlineButtonType) && (text = (mi9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                xk9 xk9Var = this.f;
                kj9 kj9Var = xk9Var.R3;
                if (kj9Var != null) {
                    kj9Var.d();
                }
                lk9 lk9Var = xk9Var.v3;
                if (lk9Var != null) {
                    lk9Var.e(false);
                }
                mi9Var.setLocked(false);
                for (ll9 ll9Var : (ll9[]) text.getSpans(i, i2, ll9.class)) {
                    text.removeSpan(ll9Var);
                }
                uo9.n(text, i, i2);
                uo9.m(text, i, i2);
                ll9 ll9Var2 = this.d;
                if (ll9Var2 == null || (textbutton = ll9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                ll9 ll9Var3 = new ll9(textbutton);
                ll9Var3.a(xk9Var.n3, xk9Var.o3, mi9Var);
                text.setSpan(ll9Var3, i, i2, 33);
                ll9Var3.d(text);
                mi9Var.setSelection(Math.min(i2, mi9Var.length()));
                xk9Var.Q3 = true;
                try {
                    fu3 fu3Var = mi9Var.U1;
                    if (fu3Var != null) {
                        fu3Var.c();
                    }
                    mi9Var.w2 = true;
                    mi9Var.invalidate();
                    mi9Var.requestLayout();
                    mi9Var.f();
                    xk9Var.Q3 = false;
                    kj9 kj9Var2 = xk9Var.R3;
                    if (kj9Var2 != null) {
                        kj9Var2.h();
                    }
                    xk9Var.p3.onContentChanged();
                } catch (Throwable th) {
                    xk9Var.Q3 = false;
                    throw th;
                }
            }
        }
    }
}
