package defpackage;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class xn9 {
    public final nl9 a;
    public final int b;
    public final int c;
    public final mo9 d;
    public final TL_iv.RichText e;
    public final yn9 f;

    public xn9(yn9 yn9Var, nl9 nl9Var, int i, int i2, mo9 mo9Var) {
        TL_iv.textButton textbutton;
        this.f = yn9Var;
        this.a = nl9Var;
        this.b = i;
        this.c = i2;
        this.d = mo9Var;
        if (mo9Var != null && (textbutton = mo9Var.a) != null) {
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
        if (mo9.c(inlineButtonType) && (text = (nl9Var = this.a).getText()) != null && (i = this.b) >= 0) {
            int length = text.length();
            int i2 = this.c;
            if (i2 <= length && i < i2) {
                yn9 yn9Var = this.f;
                lm9 lm9Var = yn9Var.R3;
                if (lm9Var != null) {
                    lm9Var.d();
                }
                mn9 mn9Var = yn9Var.v3;
                if (mn9Var != null) {
                    mn9Var.e(false);
                }
                nl9Var.setLocked(false);
                for (mo9 mo9Var : (mo9[]) text.getSpans(i, i2, mo9.class)) {
                    text.removeSpan(mo9Var);
                }
                wr9.n(text, i, i2);
                wr9.m(text, i, i2);
                mo9 mo9Var2 = this.d;
                if (mo9Var2 == null || (textbutton = mo9Var2.a) == null) {
                    textbutton = new TL_iv.textButton();
                }
                textbutton.text = this.e;
                textbutton.type = inlineButtonType;
                if (textbutton.style == null) {
                    textbutton.style = new TL_keyboard.RichButtonStyle();
                }
                mo9 mo9Var3 = new mo9(textbutton);
                mo9Var3.a(yn9Var.n3, yn9Var.o3, nl9Var);
                text.setSpan(mo9Var3, i, i2, 33);
                mo9Var3.d(text);
                nl9Var.setSelection(Math.min(i2, nl9Var.length()));
                yn9Var.Q3 = true;
                try {
                    xv3 xv3Var = nl9Var.U1;
                    if (xv3Var != null) {
                        xv3Var.o();
                    }
                    nl9Var.w2 = true;
                    nl9Var.invalidate();
                    nl9Var.requestLayout();
                    nl9Var.f();
                    yn9Var.Q3 = false;
                    lm9 lm9Var2 = yn9Var.R3;
                    if (lm9Var2 != null) {
                        lm9Var2.h();
                    }
                    yn9Var.p3.onContentChanged();
                } catch (Throwable th) {
                    yn9Var.Q3 = false;
                    throw th;
                }
            }
        }
    }
}
