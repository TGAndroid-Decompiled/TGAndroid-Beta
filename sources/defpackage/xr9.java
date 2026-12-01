package defpackage;

import android.os.Handler;
public final class xr9 implements Runnable {
    public final byte a;
    public final is9 b;

    public xr9(is9 is9Var, byte b) {
        this.a = b;
        this.b = is9Var;
    }

    @Override
    public final void run() {
        ss9 ss9Var;
        ls9 ls9Var;
        boolean z;
        byte b = this.a;
        is9 is9Var = this.b;
        switch (b) {
            case 0:
                is9Var.U = false;
                is9Var.f();
                ls9 ls9Var2 = is9Var.w;
                if (ls9Var2 != null) {
                    long p = ls9Var2.p();
                    ss9 ss9Var2 = is9Var.v;
                    if (ss9Var2 != null && p != Long.MAX_VALUE) {
                        ss9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = ss9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(ss9Var2.y0);
                        }
                    }
                }
                is9Var.j();
                ls9 ls9Var3 = is9Var.w;
                if (ls9Var3 != null) {
                    ls9Var3.u();
                    is9Var.w = null;
                }
                is9Var.Y = false;
                cu9 cu9Var = (cu9) is9Var.k.b;
                cu9Var.i.post(new nt9(cu9Var, (byte) 3));
                return;
            case 1:
                is9Var.G();
                return;
            case 2:
                is9Var.q();
                return;
            case 3:
                int w = is9Var.w();
                if (w != is9Var.B0 && (ss9Var = is9Var.v) != null) {
                    is9Var.B0 = w;
                    ss9Var.s0 = w;
                    Handler handler2 = ss9Var.u;
                    if (ss9Var.r0 && handler2 != null) {
                        handler2.post(new zh7(ss9Var, w, (byte) 15));
                    }
                    ms9 ms9Var = is9Var.j;
                    ms9Var.b("display rotation applied: degrees=" + w);
                    return;
                }
                return;
            case 4:
                is9Var.a0();
                return;
            case 5:
                Handler handler3 = is9Var.n;
                if (handler3 != null) {
                    handler3.post(new xr9(is9Var, (byte) 6));
                    return;
                }
                return;
            case 6:
                if (is9Var.U && is9Var.z != null && (ls9Var = is9Var.w) != null) {
                    synchronized (ls9Var) {
                        z = ls9Var.E;
                    }
                    if (!z) {
                        try {
                            ls9 ls9Var4 = is9Var.w;
                            is9Var.x = ls9Var4;
                            Handler handler4 = is9Var.n;
                            if (handler4 != null) {
                                handler4.removeCallbacks(is9Var.k1);
                                handler4.postDelayed(is9Var.k1, 3000L);
                            }
                            ls9Var4.t(new as9(is9Var, ls9Var4, (byte) 0), new as9(is9Var, ls9Var4, (byte) 1));
                            ms9 ms9Var2 = is9Var.j;
                            ms9Var2.b("first camera frame received; audio startup requested: segmentElapsedMs=" + is9.x(is9Var.C0));
                            return;
                        } catch (RuntimeException e) {
                            is9Var.f();
                            is9Var.M(e);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 7:
                ls9 ls9Var5 = is9Var.x;
                if (is9Var.U && !is9Var.Y && ls9Var5 != null && is9Var.w == ls9Var5) {
                    is9Var.x = null;
                    is9Var.M(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    return;
                }
                return;
            default:
                if (is9Var.k0 && is9Var.M > 0.0f) {
                    if (is9Var.U && !is9Var.V && is9Var.z != null && is9Var.l0) {
                        is9Var.v("zoom requested", null, 5);
                        return;
                    }
                    return;
                }
                is9Var.a();
                return;
        }
    }
}
