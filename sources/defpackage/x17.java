package defpackage;

import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class x17 extends i27 {
    public final byte E = 0;
    public final Object F;

    public x17(qu0 qu0Var, qu0 qu0Var2, FrameLayout frameLayout, long j) {
        super(qu0Var2, frameLayout, j, true);
        this.F = qu0Var;
    }

    @Override
    public final void f(String str, boolean z, boolean z2) {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (z2) {
                    qu0.X((qu0) obj).setSearchFieldText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
            default:
                qz1 qz1Var = (qz1) obj;
                o5b o5bVar = qz1Var.Q1;
                if (this.e.isEmpty()) {
                    if (o5bVar.getVisibility() != 4) {
                        o5bVar.setVisibility(4);
                        return;
                    }
                    return;
                } else if (z2) {
                    qz1Var.v1.L.setText("");
                    return;
                } else {
                    super.f(str, z, z2);
                    return;
                }
        }
    }

    public x17(qz1 qz1Var, e eVar, ex0 ex0Var, long j) {
        super(eVar, ex0Var, j, false);
        this.F = qz1Var;
    }
}
