package defpackage;

import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
public final class zn9 implements TextWatcher {
    public final do9 a;

    public zn9(do9 do9Var) {
        this.a = do9Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        Editable editable2;
        do9 do9Var = this.a;
        if (!do9Var.m2 && do9Var.i2 != null) {
            if (do9Var.u2 && editable.length() > 0) {
                editable2 = editable;
                ju9.o(editable2, 0, editable.length(), 1, true, do9Var.B2);
            } else {
                editable2 = editable;
            }
            if (!do9Var.r2 && !do9Var.n2 && !do9Var.o2) {
                do9Var.m2 = true;
                boolean z = false;
                for (int length = editable2.length() - 1; length >= 0; length--) {
                    if (editable2.charAt(length) == '\n') {
                        editable2.delete(length, length + 1);
                        z = true;
                    }
                }
                do9Var.m2 = false;
                co9 co9Var = do9Var.i2;
                if (z) {
                    co9Var.w1(do9Var);
                    return;
                } else {
                    co9Var.h1(editable2);
                    return;
                }
            }
            do9Var.i2.h1(editable2);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        co9 co9Var;
        do9 do9Var = this.a;
        if (!do9Var.m2 && (co9Var = do9Var.i2) != null) {
            co9Var.x(i2, i3);
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        do9 do9Var = this.a;
        if (i2 > 0 && i3 == 0) {
            do9Var.C2 = SystemClock.uptimeMillis();
        }
        boolean z = true;
        do9Var.z2 = true;
        do9Var.O();
        if (do9Var.length() != 0) {
            z = false;
        }
        do9Var.setLongClickable(z);
    }
}
