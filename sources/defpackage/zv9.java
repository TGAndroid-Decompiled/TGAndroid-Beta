package defpackage;

import android.os.Handler;
public final class zv9 implements Runnable {
    public final byte a;
    public final jw9 b;

    public zv9(jw9 jw9Var, byte b) {
        this.a = b;
        this.b = jw9Var;
    }

    @Override
    public final void run() {
        sw9 sw9Var;
        byte b = this.a;
        jw9 jw9Var = this.b;
        switch (b) {
            case 0:
                jw9Var.U = false;
                jw9Var.f();
                mw9 mw9Var = jw9Var.w;
                if (mw9Var != null) {
                    long p = mw9Var.p();
                    sw9 sw9Var2 = jw9Var.v;
                    if (sw9Var2 != null && p != Long.MAX_VALUE) {
                        sw9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = sw9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(sw9Var2.y0);
                        }
                    }
                }
                jw9Var.k();
                mw9 mw9Var2 = jw9Var.w;
                if (mw9Var2 != null) {
                    mw9Var2.u();
                    jw9Var.w = null;
                }
                jw9Var.Y = false;
                cy9 cy9Var = (cy9) jw9Var.k.b;
                cy9Var.i.post(new nx9(cy9Var, (byte) 3));
                return;
            case 1:
                jw9Var.H();
                return;
            case 2:
                jw9Var.r();
                return;
            case 3:
                int x = jw9Var.x();
                if (x != jw9Var.D0 && (sw9Var = jw9Var.v) != null) {
                    jw9Var.D0 = x;
                    sw9Var.s0 = x;
                    Handler handler2 = sw9Var.u;
                    if (sw9Var.r0 && handler2 != null) {
                        handler2.post(new gi7(sw9Var, x, (byte) 19));
                    }
                    nw9 nw9Var = jw9Var.j;
                    nw9Var.b("display rotation applied: degrees=" + x);
                    return;
                }
                return;
            case 4:
                jw9Var.c0();
                return;
            case 5:
                jw9Var.d0 = true;
                Handler handler3 = jw9Var.n;
                if (handler3 != null) {
                    handler3.post(new zv9(jw9Var, (byte) 6));
                    return;
                }
                return;
            case 6:
                jw9Var.W();
                return;
            case 7:
                mw9 mw9Var3 = jw9Var.x;
                if (jw9Var.U && !jw9Var.Y && mw9Var3 != null && jw9Var.w == mw9Var3) {
                    jw9Var.x = null;
                    jw9Var.N(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    return;
                }
                return;
            case 8:
                if (jw9Var.U && !jw9Var.Y && !jw9Var.d0 && jw9Var.z != null) {
                    nw9 nw9Var2 = jw9Var.j;
                    nw9Var2.b("active camera first frame timeout: dualActive=" + jw9Var.m0 + ", captureFrames=" + jw9Var.Z0 + ", retried=" + jw9Var.e0 + ", segmentElapsedMs=" + jw9.y(jw9Var.E0));
                    if (!jw9Var.e0) {
                        jw9Var.e0 = true;
                        if (jw9Var.m0) {
                            jw9Var.z("active camera delivered no frames", null, false);
                            return;
                        } else {
                            jw9Var.j("active camera delivered no frames", null);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                if (jw9Var.m0 && jw9Var.M > 0.0f) {
                    if (jw9Var.U && !jw9Var.V && jw9Var.z != null && jw9Var.n0) {
                        jw9Var.w("zoom requested", null, 5);
                        return;
                    }
                    return;
                }
                jw9Var.a();
                return;
        }
    }
}
