package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class vw4 implements Runnable {
    public final byte a;
    public final ww4 b;
    public final yw4 c;

    public vw4(ww4 ww4Var, yw4 yw4Var, byte b) {
        this.a = b;
        this.b = ww4Var;
        this.c = yw4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yw4 yw4Var = this.c;
        ww4 ww4Var = this.b;
        switch (b) {
            case 0:
                su suVar = ww4Var.c.d;
                suVar.getClass();
                int S = RecyclerView.S(yw4Var);
                if (S != -1) {
                    hd9 hd9Var = suVar.U0;
                    if (hd9Var != null) {
                        hd9Var.c(S, yw4Var);
                        return;
                    }
                    id9 id9Var = suVar.V0;
                    if (id9Var != null) {
                        id9Var.f(0.0f, 0.0f, S, yw4Var);
                        return;
                    }
                    return;
                }
                return;
            default:
                su suVar2 = ww4Var.c.d;
                suVar2.getClass();
                int S2 = RecyclerView.S(yw4Var);
                if (S2 != -1) {
                    jd9 jd9Var = suVar2.W0;
                    if (jd9Var != null) {
                        jd9Var.c(S2, yw4Var);
                        return;
                    }
                    kd9 kd9Var = suVar2.X0;
                    if (kd9Var != null) {
                        kd9Var.mo11f(0.0f, 0.0f, S2, yw4Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
