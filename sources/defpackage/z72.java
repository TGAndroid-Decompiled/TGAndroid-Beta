package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
public final class z72 implements TextWatcher {
    public final y72 a;
    public final int b;
    public final s30 c;

    public z72(s30 s30Var, y72 y72Var, int i) {
        this.c = s30Var;
        this.a = y72Var;
        this.b = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int i;
        d82 d82Var = (d82) this.c.e;
        y72 y72Var = this.a;
        if (y72Var.getTag() != null) {
            return;
        }
        int i2 = this.b;
        if (i2 == 11) {
            i = d82Var.o0;
        } else {
            i = d82Var.n0;
        }
        xa9 L = d82Var.s.L(i);
        if (L != null && d82Var.y != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            uw3.l(editable, y72Var.getEditField().getPaint().getFontMetricsInt(), false);
            d82Var.y.setDirection(1);
            d82Var.y.setDelegate(y72Var);
            d82Var.y.setTranslationY(L.a.getY());
            d82Var.y.e();
        }
        if (i2 == 11) {
            d82Var.P = editable;
        } else {
            d82Var.O = editable;
        }
        if (L != null) {
            d82Var.i0(i, L.a);
        }
        d82Var.S();
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
