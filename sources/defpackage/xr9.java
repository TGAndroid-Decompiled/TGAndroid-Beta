package defpackage;

import android.os.Handler;
public final class xr9 implements Runnable {
    public final byte a;
    public final fs9 b;
    public final is9 c;

    public xr9(fs9 fs9Var, is9 is9Var, byte b) {
        this.a = b;
        this.b = fs9Var;
        this.c = is9Var;
    }

    @Override
    public final void run() {
        ps9 ps9Var;
        switch (this.a) {
            case 0:
                fs9 fs9Var = this.b;
                xr9 xr9Var = new xr9(fs9Var, this.c, (byte) 3);
                Handler handler = fs9Var.n;
                if (handler != null) {
                    handler.post(xr9Var);
                    return;
                }
                return;
            case 1:
                fs9 fs9Var2 = this.b;
                xr9 xr9Var2 = new xr9(fs9Var2, this.c, (byte) 2);
                Handler handler2 = fs9Var2.n;
                if (handler2 != null) {
                    handler2.post(xr9Var2);
                    return;
                }
                return;
            case 2:
                fs9 fs9Var3 = this.b;
                is9 is9Var = this.c;
                if (fs9Var3.U && !fs9Var3.Y && fs9Var3.w == is9Var) {
                    fs9Var3.f();
                    if (fs9Var3.f0 == 0) {
                        fs9Var3.f0 = is9Var.e;
                    }
                    js9 js9Var = fs9Var3.j;
                    js9Var.b("common A/V start completed: segmentElapsedMs=" + fs9.x(fs9Var3.C0));
                    zt9 zt9Var = (zt9) fs9Var3.k.b;
                    zt9Var.i.post(new kt9(zt9Var, (byte) 2));
                    return;
                }
                return;
            default:
                fs9 fs9Var4 = this.b;
                is9 is9Var2 = this.c;
                if (fs9Var4.U && !fs9Var4.Y && fs9Var4.w == is9Var2 && fs9Var4.z != null && (ps9Var = fs9Var4.v) != null) {
                    try {
                        long j = is9Var2.F;
                        if (j > 0) {
                            ps9Var.p = j;
                            ps9Var.Q = -1L;
                            ps9Var.R = 0L;
                            ps9Var.S = -1L;
                            ps9Var.q = Long.MAX_VALUE;
                            ps9Var.t0 = true;
                            js9 js9Var2 = fs9Var4.j;
                            js9Var2.b("common A/V start armed; waiting for next camera frame: segmentElapsedMs=" + fs9.x(fs9Var4.C0));
                            return;
                        }
                        throw new IllegalArgumentException("Invalid recording time origin");
                    } catch (RuntimeException e) {
                        fs9Var4.f();
                        fs9Var4.M(e);
                        return;
                    }
                }
                return;
        }
    }
}
