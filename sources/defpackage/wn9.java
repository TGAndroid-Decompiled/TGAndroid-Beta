package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class wn9 {
    public final nl9 a;
    public final int b;
    public final int c;
    public final lo9 d;
    public final TL_iv.RichText e;
    public final xn9 f;

    public wn9(xn9 xn9Var, nl9 nl9Var, int i, int i2, lo9 lo9Var) {
        TL_iv.textButton textbutton;
        this.f = xn9Var;
        this.a = nl9Var;
        this.b = i;
        this.c = i2;
        this.d = lo9Var;
        if (lo9Var != null && (textbutton = lo9Var.a) != null) {
            this.e = textbutton.text;
        } else {
            this.e = wr9.f(new SpannableStringBuilder(nl9Var.getText().subSequence(i, i2)));
        }
    }

    public final void a(TL_keyboard.InlineButtonType inlineButtonType) {
        nl9 nl9Var;
        Editable text;
        int i;
        TL_iv.textButton textbutton;
        if (lo9.c(inlineButtonType) && (text = (nl9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                xn9 xn9Var = this.f;
                lm9 lm9Var = xn9Var.R3;
                if (lm9Var != null) {
                    lm9Var.d();
                }
                ln9 ln9Var = xn9Var.v3;
                if (ln9Var != null) {
                    ln9Var.e(false);
                }
                nl9Var.setLocked(false);
                for (lo9 lo9Var : (lo9[]) text.getSpans(i, i2, lo9.class)) {
                    text.removeSpan(lo9Var);
                }
                wr9.n(text, i, i2);
                wr9.m(text, i, i2);
                lo9 lo9Var2 = this.d;
                if (lo9Var2 == null || (textbutton = lo9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                lo9 lo9Var3 = new lo9(textbutton);
                lo9Var3.a(xn9Var.n3, xn9Var.o3, nl9Var);
                text.setSpan(lo9Var3, i, i2, 33);
                lo9Var3.d(text);
                nl9Var.setSelection(Math.min(i2, nl9Var.length()));
                xn9Var.Q3 = true;
                try {
                    yv3 yv3Var = nl9Var.U1;
                    if (yv3Var != null) {
                        yv3Var.o();
                    }
                    nl9Var.w2 = true;
                    nl9Var.invalidate();
                    nl9Var.requestLayout();
                    nl9Var.f();
                    xn9Var.Q3 = false;
                    lm9 lm9Var2 = xn9Var.R3;
                    if (lm9Var2 != null) {
                        lm9Var2.h();
                    }
                    xn9Var.p3.onContentChanged();
                } catch (Throwable th) {
                    xn9Var.Q3 = false;
                    throw th;
                }
            }
        }
    }
}
