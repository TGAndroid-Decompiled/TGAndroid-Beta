package defpackage;

import android.view.View;
public final class wua implements View.OnClickListener {
    public final byte a;
    public final bva b;

    public wua(bva bvaVar, byte b) {
        this.a = b;
        this.b = bvaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bva bvaVar = this.b;
        switch (b) {
            case 0:
                if (!bvaVar.O && bvaVar.N) {
                    bvaVar.x(true);
                    return;
                }
                d6 d6Var = bvaVar.k0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (bvaVar.s.length() != 0) {
                    bvaVar.s.setText("");
                } else if (bvaVar.K()) {
                    while (bvaVar.K()) {
                        bvaVar.V();
                    }
                } else if (bvaVar.P()) {
                    bvaVar.t();
                }
                bvaVar.s.requestFocus();
                bm.H3(bvaVar.s);
                return;
            default:
                if (bvaVar.s.length() != 0) {
                    bvaVar.s.setText("");
                    return;
                } else if (bvaVar.P()) {
                    bvaVar.t();
                    return;
                } else {
                    bvaVar.x(true);
                    return;
                }
        }
    }
}
