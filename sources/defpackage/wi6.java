package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class wi6 implements TextWatcher {
    public final byte a;
    public final aj6 b;

    public wi6(aj6 aj6Var, byte b) {
        this.a = b;
        this.b = aj6Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        aj6 aj6Var = this.b;
        switch (b) {
            case 0:
                if (!aj6Var.R) {
                    if (editable.toString().equals("0")) {
                        aj6Var.J.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            aj6Var.j0();
                            return;
                        } else {
                            aj6Var.i0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        aj6Var.j0();
                        return;
                    }
                }
                return;
            default:
                s24.l(editable, aj6Var.O.getPaint().getFontMetricsInt(), false);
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
