package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class x15 implements Runnable {
    public final byte a;
    public final y15 b;
    public final a25 c;

    public x15(y15 y15Var, a25 a25Var, byte b) {
        this.a = b;
        this.b = y15Var;
        this.c = a25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a25 a25Var = this.c;
        y15 y15Var = this.b;
        switch (b) {
            case 0:
                ev evVar = y15Var.c.d;
                evVar.getClass();
                int U = RecyclerView.U(a25Var);
                if (U != -1) {
                    pm9 pm9Var = evVar.X0;
                    if (pm9Var != null) {
                        pm9Var.d(U, a25Var);
                        return;
                    }
                    qm9 qm9Var = evVar.Y0;
                    if (qm9Var != null) {
                        qm9Var.f(0.0f, 0.0f, U, a25Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                ev evVar2 = y15Var.c.d;
                evVar2.getClass();
                int U2 = RecyclerView.U(a25Var);
                if (U2 != -1) {
                    rm9 rm9Var = evVar2.Z0;
                    if (rm9Var != null) {
                        rm9Var.d(U2, a25Var);
                        return;
                    }
                    sm9 sm9Var = evVar2.a1;
                    if (sm9Var != null) {
                        sm9Var.mo9f(0.0f, 0.0f, U2, a25Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
