package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class y76 implements TextWatcher {
    public final byte a;
    public final c86 b;

    public y76(c86 c86Var, byte b) {
        this.a = b;
        this.b = c86Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        c86 c86Var = this.b;
        switch (b) {
            case 0:
                if (!c86Var.O) {
                    if (editable.toString().equals("0")) {
                        c86Var.G.setText("");
                        return;
                    }
                    try {
                        int parseInt = Integer.parseInt(editable.toString());
                        if (parseInt > 100000) {
                            c86Var.b0();
                            return;
                        } else {
                            c86Var.a0(parseInt);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        c86Var.b0();
                        return;
                    }
                }
                return;
            default:
                bw3.l(editable, c86Var.L.getPaint().getFontMetricsInt(), false);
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
