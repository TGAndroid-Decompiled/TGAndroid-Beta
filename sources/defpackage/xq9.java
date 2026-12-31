package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class xq9 implements Runnable {
    public final byte a;
    public final jr9 b;

    public xq9(jr9 jr9Var, byte b) {
        this.a = b;
        this.b = jr9Var;
    }

    @Override
    public final void run() {
        zr9 zr9Var;
        byte b = this.a;
        jr9 jr9Var = this.b;
        switch (b) {
            case 0:
                jr9Var.V = false;
                jr9Var.f();
                lr9 lr9Var = jr9Var.w;
                if (lr9Var != null) {
                    long r = lr9Var.r();
                    zr9 zr9Var2 = jr9Var.v;
                    if (zr9Var2 != null && r != Long.MAX_VALUE) {
                        zr9Var2.A = Math.max(0L, r) * 1000;
                        Handler handler = zr9Var2.E;
                        if (handler != null) {
                            handler.removeCallbacks(zr9Var2.d1);
                        }
                    }
                }
                ArrayList P = jr9Var.P();
                lr9 lr9Var2 = jr9Var.w;
                if (lr9Var2 != null) {
                    lr9Var2.w();
                    jr9Var.w = null;
                }
                jr9Var.Z = false;
                kt9 kt9Var = (kt9) jr9Var.k.b;
                kt9Var.i.post(new vs9(kt9Var, (byte) 3));
                jr9Var.m(P);
                return;
            case 1:
                jr9Var.K();
                return;
            case 2:
                jr9Var.r();
                return;
            case 3:
                int x = jr9Var.x();
                if (x != jr9Var.F0 && (zr9Var = jr9Var.v) != null) {
                    jr9Var.F0 = x;
                    zr9Var.X0 = x;
                    Handler handler2 = zr9Var.E;
                    if (zr9Var.W0 && handler2 != null) {
                        handler2.post(new uh7(zr9Var, x, (byte) 19));
                    }
                    mr9 mr9Var = jr9Var.j;
                    mr9Var.b("display rotation applied: degrees=" + x);
                    return;
                }
                return;
            case 4:
                jr9Var.f0();
                return;
            case 5:
                jr9Var.e0 = true;
                Handler handler3 = jr9Var.n;
                if (handler3 != null) {
                    handler3.post(new xq9(jr9Var, (byte) 6));
                    return;
                }
                return;
            case 6:
                jr9Var.Z();
                return;
            case 7:
                lr9 lr9Var3 = jr9Var.x;
                if (jr9Var.V && !jr9Var.Z && lr9Var3 != null && jr9Var.w == lr9Var3) {
                    jr9Var.x = null;
                    jr9Var.R(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    return;
                }
                return;
            case 8:
                if (jr9Var.V && !jr9Var.Z && !jr9Var.e0 && jr9Var.z != null) {
                    mr9 mr9Var2 = jr9Var.j;
                    mr9Var2.b("active camera first frame timeout: dualActive=" + jr9Var.n0 + ", captureFrames=" + jr9Var.b1 + ", retried=" + jr9Var.f0 + ", segmentElapsedMs=" + jr9.y(jr9Var.G0));
                    if (jr9Var.f0) {
                        jr9Var.R(new IllegalStateException("The camera delivered no frames"));
                        return;
                    }
                    jr9Var.f0 = true;
                    if (jr9Var.n0) {
                        jr9Var.z("active camera delivered no frames", null, false);
                        return;
                    } else {
                        jr9Var.j("active camera delivered no frames", null);
                        return;
                    }
                }
                return;
            default:
                if (jr9Var.n0 && jr9Var.M > 0.0f) {
                    if (jr9Var.V && !jr9Var.W && jr9Var.z != null && jr9Var.p0) {
                        jr9Var.o0 = true;
                        jr9Var.w("zoom requested", null, 5);
                        return;
                    }
                    return;
                }
                jr9Var.a();
                return;
        }
    }
}
