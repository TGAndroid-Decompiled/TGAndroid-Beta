package defpackage;

import android.view.View;
public final class wq0 implements View.OnClickListener {
    public final byte a;
    public final gr0 b;

    public wq0(gr0 gr0Var, byte b) {
        this.a = b;
        this.b = gr0Var;
    }

    @Override
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        gr0 gr0Var = this.b;
        switch (b) {
            case 0:
                vja vjaVar = gr0Var.a0;
                m9b m9bVar = gr0Var.a;
                if (m9bVar == null) {
                    str = "";
                } else {
                    str = m9bVar.E;
                }
                vjaVar.a(str);
                return;
            default:
                gr0Var.a0.b(gr0Var.a.E);
                return;
        }
    }
}
