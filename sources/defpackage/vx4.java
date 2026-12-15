package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class vx4 implements Runnable {
    public final byte a;
    public final xx4 b;
    public final zx4 c;

    public vx4(xx4 xx4Var, zx4 zx4Var, byte b) {
        this.a = b;
        this.b = xx4Var;
        this.c = zx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zx4 zx4Var = this.c;
        xx4 xx4Var = this.b;
        switch (b) {
            case 0:
                cv cvVar = xx4Var.c.d;
                cvVar.getClass();
                int T = RecyclerView.T(zx4Var);
                if (T != -1) {
                    uf9 uf9Var = cvVar.U0;
                    if (uf9Var != null) {
                        uf9Var.c(T, zx4Var);
                        return;
                    }
                    vf9 vf9Var = cvVar.V0;
                    if (vf9Var != null) {
                        vf9Var.g(0.0f, 0.0f, T, zx4Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                cv cvVar2 = xx4Var.c.d;
                cvVar2.getClass();
                int T2 = RecyclerView.T(zx4Var);
                if (T2 != -1) {
                    wf9 wf9Var = cvVar2.W0;
                    if (wf9Var != null) {
                        wf9Var.c(T2, zx4Var);
                        return;
                    }
                    xf9 xf9Var = cvVar2.X0;
                    if (xf9Var != null) {
                        xf9Var.mo0g(0.0f, 0.0f, T2, zx4Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
