package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class vy4 implements Runnable {
    public final byte a;
    public final wy4 b;
    public final yy4 c;

    public vy4(wy4 wy4Var, yy4 yy4Var, byte b) {
        this.a = b;
        this.b = wy4Var;
        this.c = yy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yy4 yy4Var = this.c;
        wy4 wy4Var = this.b;
        switch (b) {
            case 0:
                ov ovVar = wy4Var.c.d;
                ovVar.getClass();
                int U = RecyclerView.U(yy4Var);
                if (U != -1) {
                    ye9 ye9Var = ovVar.X0;
                    if (ye9Var != null) {
                        ye9Var.f(U, yy4Var);
                        return;
                    }
                    ze9 ze9Var = ovVar.Y0;
                    if (ze9Var != null) {
                        ze9Var.e(0.0f, 0.0f, U, yy4Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                ov ovVar2 = wy4Var.c.d;
                ovVar2.getClass();
                int U2 = RecyclerView.U(yy4Var);
                if (U2 != -1) {
                    af9 af9Var = ovVar2.Z0;
                    if (af9Var != null) {
                        af9Var.f(U2, yy4Var);
                        return;
                    }
                    bf9 bf9Var = ovVar2.a1;
                    if (bf9Var != null) {
                        bf9Var.mo11e(0.0f, 0.0f, U2, yy4Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
