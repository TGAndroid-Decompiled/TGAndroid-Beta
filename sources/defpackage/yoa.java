package defpackage;

import android.view.View;
public final class yoa implements View.OnClickListener {
    public final byte a;
    public final cpa b;

    public yoa(cpa cpaVar, byte b) {
        this.a = b;
        this.b = cpaVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cpa cpaVar = this.b;
        switch (b) {
            case 0:
                if (!cpaVar.M && cpaVar.L) {
                    cpaVar.o(true);
                    return;
                }
                d6 d6Var = cpaVar.f0;
                if (d6Var != null) {
                    d6Var.b(-1);
                    return;
                }
                return;
            case 1:
                if (cpaVar.s.length() != 0) {
                    cpaVar.s.setText("");
                } else if (cpaVar.C()) {
                    cpaVar.n();
                }
                cpaVar.s.requestFocus();
                hl.F3(cpaVar.s);
                return;
            default:
                if (cpaVar.s.length() != 0) {
                    cpaVar.s.setText("");
                    return;
                } else if (cpaVar.C()) {
                    cpaVar.n();
                    return;
                } else {
                    cpaVar.o(true);
                    return;
                }
        }
    }
}
