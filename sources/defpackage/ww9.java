package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class ww9 implements Runnable {
    public final byte a;
    public final ix9 b;

    public ww9(ix9 ix9Var, byte b) {
        this.a = b;
        this.b = ix9Var;
    }

    @Override
    public final void run() {
        yx9 yx9Var;
        byte b = this.a;
        ix9 ix9Var = this.b;
        switch (b) {
            case 0:
                ix9Var.V = false;
                ix9Var.f();
                kx9 kx9Var = ix9Var.w;
                if (kx9Var != null) {
                    long r = kx9Var.r();
                    yx9 yx9Var2 = ix9Var.v;
                    if (yx9Var2 != null && r != Long.MAX_VALUE) {
                        yx9Var2.A = Math.max(0L, r) * 1000;
                        Handler handler = yx9Var2.E;
                        if (handler != null) {
                            handler.removeCallbacks(yx9Var2.d1);
                        }
                    }
                }
                ArrayList P = ix9Var.P();
                kx9 kx9Var2 = ix9Var.w;
                if (kx9Var2 != null) {
                    kx9Var2.w();
                    ix9Var.w = null;
                }
                ix9Var.Z = false;
                iz9 iz9Var = (iz9) ix9Var.k.b;
                iz9Var.i.post(new uy9(iz9Var, (byte) 3));
                ix9Var.m(P);
                return;
            case 1:
                ix9Var.K();
                return;
            case 2:
                ix9Var.r();
                return;
            case 3:
                int x = ix9Var.x();
                if (x != ix9Var.F0 && (yx9Var = ix9Var.v) != null) {
                    ix9Var.F0 = x;
                    yx9Var.X0 = x;
                    Handler handler2 = yx9Var.E;
                    if (yx9Var.W0 && handler2 != null) {
                        handler2.post(new yl7(yx9Var, x, (byte) 19));
                    }
                    lx9 lx9Var = ix9Var.j;
                    lx9Var.b("display rotation applied: degrees=" + x);
                    return;
                }
                return;
            case 4:
                ix9Var.f0();
                return;
            case 5:
                ix9Var.e0 = true;
                Handler handler3 = ix9Var.n;
                if (handler3 != null) {
                    handler3.post(new ww9(ix9Var, (byte) 6));
                    return;
                }
                return;
            case 6:
                ix9Var.Z();
                return;
            case 7:
                kx9 kx9Var3 = ix9Var.x;
                if (ix9Var.V && !ix9Var.Z && kx9Var3 != null && ix9Var.w == kx9Var3) {
                    ix9Var.x = null;
                    ix9Var.R(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    return;
                }
                return;
            case 8:
                if (ix9Var.V && !ix9Var.Z && !ix9Var.e0 && ix9Var.z != null) {
                    lx9 lx9Var2 = ix9Var.j;
                    lx9Var2.b("active camera first frame timeout: dualActive=" + ix9Var.n0 + ", captureFrames=" + ix9Var.b1 + ", retried=" + ix9Var.f0 + ", segmentElapsedMs=" + ix9.y(ix9Var.G0));
                    if (ix9Var.f0) {
                        ix9Var.R(new IllegalStateException("The camera delivered no frames"));
                        return;
                    }
                    ix9Var.f0 = true;
                    if (ix9Var.n0) {
                        ix9Var.z("active camera delivered no frames", null, false);
                        return;
                    } else {
                        ix9Var.j("active camera delivered no frames", null);
                        return;
                    }
                }
                return;
            default:
                if (ix9Var.n0 && ix9Var.M > 0.0f) {
                    if (ix9Var.V && !ix9Var.W && ix9Var.z != null && ix9Var.p0) {
                        ix9Var.o0 = true;
                        ix9Var.w("zoom requested", null, 5);
                        return;
                    }
                    return;
                }
                ix9Var.a();
                return;
        }
    }
}
