package defpackage;

import android.view.View;
public final class zua implements View.OnClickListener {
    public final byte a;
    public final eva b;

    public zua(eva evaVar, byte b) {
        this.a = b;
        this.b = evaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        eva evaVar = this.b;
        switch (b) {
            case 0:
                if (!evaVar.O && evaVar.N) {
                    evaVar.x(true);
                    return;
                }
                d6 d6Var = evaVar.k0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (evaVar.s.length() != 0) {
                    evaVar.s.setText("");
                } else if (evaVar.K()) {
                    while (evaVar.K()) {
                        evaVar.V();
                    }
                } else if (evaVar.P()) {
                    evaVar.t();
                }
                evaVar.s.requestFocus();
                bm.H3(evaVar.s);
                return;
            default:
                if (evaVar.s.length() != 0) {
                    evaVar.s.setText("");
                    return;
                } else if (evaVar.P()) {
                    evaVar.t();
                    return;
                } else {
                    evaVar.x(true);
                    return;
                }
        }
    }
}
