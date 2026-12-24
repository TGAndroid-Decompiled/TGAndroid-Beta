package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class xc6 implements TextWatcher {
    public final byte a;
    public final bd6 b;

    public xc6(bd6 bd6Var, byte b) {
        this.a = b;
        this.b = bd6Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        bd6 bd6Var = this.b;
        switch (b) {
            case 0:
                if (!bd6Var.O) {
                    if (editable.toString().equals("0")) {
                        bd6Var.G.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            bd6Var.c0();
                            return;
                        } else {
                            bd6Var.b0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        bd6Var.c0();
                        return;
                    }
                }
                return;
            default:
                sy3.l(editable, bd6Var.L.getPaint().getFontMetricsInt(), false);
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
