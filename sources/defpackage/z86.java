package defpackage;

import java.util.ArrayList;
public final class z86 implements qk, te, eqa {
    public final byte a;
    public final i96 b;

    public z86(i96 i96Var, byte b) {
        this.a = b;
        this.b = i96Var;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        this.b.f0(i);
    }

    @Override
    public final void m(int i) {
        byte b = this.a;
        i96 i96Var = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList = i96Var.S;
                if (i < arrayList.size()) {
                    i96Var.x.setText(rf6.s(i96Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList.get(i)).intValue(), false));
                    return;
                }
                i96Var.x.setText("");
                return;
            default:
                i96Var.J.clearFocus();
                i96Var.R = true;
                ArrayList arrayList2 = i96Var.U;
                int size = arrayList2.size();
                e96 e96Var = i96Var.J;
                if (i < size) {
                    e96Var.setText(((Integer) arrayList2.get(i)).toString());
                } else {
                    e96Var.setText("");
                }
                i96Var.R = false;
                return;
        }
    }

    @Override
    public final void p() {
        byte b = this.a;
    }

    @Override
    public final void q(bf bfVar, int i) {
        i96 i96Var = this.b;
        ej4 ej4Var = i96Var.W;
        kxb kxbVar = i96Var.e;
        switch (ej4Var.a) {
            case 10:
                break;
            default:
                ((zn6) ej4Var.b).q0(kxbVar);
                break;
        }
        i96Var.finishFragment();
    }

    private final void a() {
    }

    private final void b() {
    }
}
