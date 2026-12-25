package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class z25 implements Runnable {
    public final byte a;
    public final a35 b;
    public final c35 c;

    public z25(a35 a35Var, c35 c35Var, byte b) {
        this.a = b;
        this.b = a35Var;
        this.c = c35Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c35 c35Var = this.c;
        a35 a35Var = this.b;
        switch (b) {
            case 0:
                ew ewVar = a35Var.c.d;
                ewVar.getClass();
                int U = RecyclerView.U(c35Var);
                if (U != -1) {
                    in9 in9Var = ewVar.X0;
                    if (in9Var != null) {
                        in9Var.d(U, c35Var);
                        return;
                    }
                    jn9 jn9Var = ewVar.Y0;
                    if (jn9Var != null) {
                        jn9Var.f(0.0f, 0.0f, U, c35Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                ew ewVar2 = a35Var.c.d;
                ewVar2.getClass();
                int U2 = RecyclerView.U(c35Var);
                if (U2 != -1) {
                    kn9 kn9Var = ewVar2.Z0;
                    if (kn9Var != null) {
                        kn9Var.d(U2, c35Var);
                        return;
                    }
                    ln9 ln9Var = ewVar2.a1;
                    if (ln9Var != null) {
                        ln9Var.mo10f(0.0f, 0.0f, U2, c35Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
