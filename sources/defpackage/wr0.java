package defpackage;

import android.view.View;
public final class wr0 implements View.OnClickListener {
    public final byte a;
    public final gs0 b;

    public wr0(gs0 gs0Var, byte b) {
        this.a = b;
        this.b = gs0Var;
    }

    @Override
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        gs0 gs0Var = this.b;
        switch (b) {
            case 0:
                wia wiaVar = gs0Var.a0;
                m8b m8bVar = gs0Var.a;
                if (m8bVar == null) {
                    str = "";
                } else {
                    str = m8bVar.E;
                }
                wiaVar.a(str);
                return;
            default:
                gs0Var.a0.b(gs0Var.a.E);
                return;
        }
    }
}
