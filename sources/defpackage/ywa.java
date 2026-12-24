package defpackage;

import android.view.View;
public final class ywa implements View.OnClickListener {
    public final byte a;
    public final dxa b;

    public ywa(dxa dxaVar, byte b) {
        this.a = b;
        this.b = dxaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        dxa dxaVar = this.b;
        switch (b) {
            case 0:
                if (!dxaVar.O && dxaVar.N) {
                    dxaVar.w(true);
                    return;
                }
                d6 d6Var = dxaVar.k0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (dxaVar.s.length() != 0) {
                    dxaVar.s.setText("");
                } else if (dxaVar.J()) {
                    while (dxaVar.J()) {
                        dxaVar.U();
                    }
                } else if (dxaVar.O()) {
                    dxaVar.t();
                }
                dxaVar.s.requestFocus();
                bm.I3(dxaVar.s);
                return;
            default:
                if (dxaVar.s.length() != 0) {
                    dxaVar.s.setText("");
                    return;
                } else if (dxaVar.O()) {
                    dxaVar.t();
                    return;
                } else {
                    dxaVar.w(true);
                    return;
                }
        }
    }
}
