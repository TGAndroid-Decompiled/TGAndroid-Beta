package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class yi6 implements TextWatcher {
    public final byte a;
    public final cj6 b;

    public yi6(cj6 cj6Var, byte b) {
        this.a = b;
        this.b = cj6Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        cj6 cj6Var = this.b;
        switch (b) {
            case 0:
                if (!cj6Var.R) {
                    if (editable.toString().equals("0")) {
                        cj6Var.J.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            cj6Var.j0();
                            return;
                        } else {
                            cj6Var.i0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        cj6Var.j0();
                        return;
                    }
                }
                return;
            default:
                u24.l(editable, cj6Var.O.getPaint().getFontMetricsInt(), false);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
