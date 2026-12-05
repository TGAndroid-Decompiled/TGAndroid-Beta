package defpackage;

import android.os.Handler;
public final class xt9 implements Runnable {
    public final byte a;
    public final fu9 b;
    public final iu9 c;

    public xt9(fu9 fu9Var, iu9 iu9Var, byte b) {
        this.a = b;
        this.b = fu9Var;
        this.c = iu9Var;
    }

    @Override
    public final void run() {
        ou9 ou9Var;
        switch (this.a) {
            case 0:
                fu9 fu9Var = this.b;
                iu9 iu9Var = this.c;
                fu9Var.getClass();
                xt9 xt9Var = new xt9(fu9Var, iu9Var, (byte) 3);
                Handler handler = fu9Var.n;
                if (handler != null) {
                    handler.post(xt9Var);
                    return;
                }
                return;
            case 1:
                fu9 fu9Var2 = this.b;
                iu9 iu9Var2 = this.c;
                fu9Var2.getClass();
                xt9 xt9Var2 = new xt9(fu9Var2, iu9Var2, (byte) 2);
                Handler handler2 = fu9Var2.n;
                if (handler2 != null) {
                    handler2.post(xt9Var2);
                    return;
                }
                return;
            case 2:
                fu9 fu9Var3 = this.b;
                iu9 iu9Var3 = this.c;
                if (fu9Var3.U && !fu9Var3.Y && fu9Var3.w == iu9Var3) {
                    fu9Var3.f();
                    if (fu9Var3.h0 == 0) {
                        fu9Var3.h0 = iu9Var3.e;
                    }
                    ju9 ju9Var = fu9Var3.j;
                    ju9Var.b("common A/V start completed: segmentElapsedMs=" + fu9.y(fu9Var3.E0));
                    yv9 yv9Var = (yv9) fu9Var3.k.b;
                    yv9Var.i.post(new jv9(yv9Var, (byte) 2));
                    return;
                }
                return;
            default:
                fu9 fu9Var4 = this.b;
                iu9 iu9Var4 = this.c;
                if (fu9Var4.U && !fu9Var4.Y && fu9Var4.w == iu9Var4 && fu9Var4.z != null && (ou9Var = fu9Var4.v) != null) {
                    try {
                        long j = iu9Var4.F;
                        if (j > 0) {
                            ou9Var.p = j;
                            ou9Var.Q = -1L;
                            ou9Var.R = 0L;
                            ou9Var.S = -1L;
                            ou9Var.q = Long.MAX_VALUE;
                            ou9Var.t0 = true;
                            ju9 ju9Var2 = fu9Var4.j;
                            ju9Var2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + fu9.y(fu9Var4.E0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        fu9Var4.f();
                        fu9Var4.N(e);
                        return;
                    }
                }
                return;
        }
    }
}
