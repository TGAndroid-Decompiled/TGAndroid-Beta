package defpackage;

import android.view.View;
public final class wqa implements View.OnClickListener {
    public final byte a;
    public final bra b;

    public wqa(bra braVar, byte b) {
        this.a = b;
        this.b = braVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bra braVar = this.b;
        switch (b) {
            case 0:
                if (!braVar.O && braVar.N) {
                    braVar.w(true);
                    return;
                }
                d6 d6Var = braVar.k0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (braVar.s.length() != 0) {
                    braVar.s.setText("");
                } else if (braVar.L()) {
                    while (braVar.L()) {
                        braVar.W();
                    }
                } else if (braVar.Q()) {
                    braVar.t();
                }
                braVar.s.requestFocus();
                ol.F3(braVar.s);
                return;
            default:
                if (braVar.s.length() != 0) {
                    braVar.s.setText("");
                    return;
                } else if (braVar.Q()) {
                    braVar.t();
                    return;
                } else {
                    braVar.w(true);
                    return;
                }
        }
    }
}
