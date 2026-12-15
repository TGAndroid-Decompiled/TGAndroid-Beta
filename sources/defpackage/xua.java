package defpackage;

import android.view.View;
public final class xua implements View.OnClickListener {
    public final byte a;
    public final cva b;

    public xua(cva cvaVar, byte b) {
        this.a = b;
        this.b = cvaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cva cvaVar = this.b;
        switch (b) {
            case 0:
                if (!cvaVar.O && cvaVar.N) {
                    cvaVar.x(true);
                    return;
                }
                d6 d6Var = cvaVar.k0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (cvaVar.s.length() != 0) {
                    cvaVar.s.setText("");
                } else if (cvaVar.K()) {
                    while (cvaVar.K()) {
                        cvaVar.V();
                    }
                } else if (cvaVar.P()) {
                    cvaVar.t();
                }
                cvaVar.s.requestFocus();
                bm.H3(cvaVar.s);
                return;
            default:
                if (cvaVar.s.length() != 0) {
                    cvaVar.s.setText("");
                    return;
                } else if (cvaVar.P()) {
                    cvaVar.t();
                    return;
                } else {
                    cvaVar.x(true);
                    return;
                }
        }
    }
}
