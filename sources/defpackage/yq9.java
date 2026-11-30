package defpackage;

import android.os.Handler;
public final class yq9 implements Runnable {
    public final byte a;
    public final gr9 b;
    public final jr9 c;

    public yq9(gr9 gr9Var, jr9 jr9Var, byte b) {
        this.a = b;
        this.b = gr9Var;
        this.c = jr9Var;
    }

    @Override
    public final void run() {
        pr9 pr9Var;
        switch (this.a) {
            case 0:
                gr9 gr9Var = this.b;
                yq9 yq9Var = new yq9(gr9Var, this.c, (byte) 3);
                Handler handler = gr9Var.n;
                if (handler != null) {
                    handler.post(yq9Var);
                    return;
                }
                return;
            case 1:
                gr9 gr9Var2 = this.b;
                yq9 yq9Var2 = new yq9(gr9Var2, this.c, (byte) 2);
                Handler handler2 = gr9Var2.n;
                if (handler2 != null) {
                    handler2.post(yq9Var2);
                    return;
                }
                return;
            case 2:
                gr9 gr9Var3 = this.b;
                jr9 jr9Var = this.c;
                if (gr9Var3.U && !gr9Var3.Y && gr9Var3.w == jr9Var) {
                    gr9Var3.f();
                    if (gr9Var3.f0 == 0) {
                        gr9Var3.f0 = jr9Var.e;
                    }
                    kr9 kr9Var = gr9Var3.j;
                    kr9Var.b("common A/V start completed: segmentElapsedMs=" + gr9.x(gr9Var3.C0));
                    at9 at9Var = (at9) gr9Var3.k.b;
                    at9Var.i.post(new ls9(at9Var, (byte) 2));
                    return;
                }
                return;
            default:
                gr9 gr9Var4 = this.b;
                jr9 jr9Var2 = this.c;
                if (gr9Var4.U && !gr9Var4.Y && gr9Var4.w == jr9Var2 && gr9Var4.z != null && (pr9Var = gr9Var4.v) != null) {
                    try {
                        long j = jr9Var2.F;
                        if (j > 0) {
                            pr9Var.p = j;
                            pr9Var.Q = -1L;
                            pr9Var.R = 0L;
                            pr9Var.S = -1L;
                            pr9Var.q = Long.MAX_VALUE;
                            pr9Var.t0 = true;
                            kr9 kr9Var2 = gr9Var4.j;
                            kr9Var2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + gr9.x(gr9Var4.C0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        gr9Var4.f();
                        gr9Var4.M(e);
                        return;
                    }
                }
                return;
        }
    }
}
