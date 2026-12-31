package defpackage;

import android.view.View;
import org.telegram.ui.Components.Switch;
public final class xca implements View.OnClickListener {
    public final byte a;
    public final cz1 b;
    public final ykb c;
    public final jb1 d;

    public xca(jb1 jb1Var, cz1 cz1Var, ykb ykbVar, byte b) {
        this.a = b;
        this.d = jb1Var;
        this.b = cz1Var;
        this.c = ykbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        jb1 jb1Var = this.d;
        ykb ykbVar = this.c;
        cz1 cz1Var = this.b;
        switch (b) {
            case 0:
                Switch r3 = (Switch) cz1Var.f;
                r3.c(!r3.h, true);
                ykbVar.encrypted_requests_disabled = !r3.h;
                jb1Var.z0();
                return;
            default:
                Switch r32 = (Switch) cz1Var.f;
                r32.c(!r32.h, true);
                ykbVar.call_requests_disabled = !r32.h;
                jb1Var.z0();
                return;
        }
    }
}
