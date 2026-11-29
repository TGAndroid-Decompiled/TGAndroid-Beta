package defpackage;

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;
public final class zl1 implements Runnable {
    public final byte a;
    public final q49 b;

    public zl1(q49 q49Var, byte b) {
        this.a = b;
        this.b = q49Var;
    }

    @Override
    public final void run() {
        int i;
        Bitmap.Config config;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        q49 q49Var = this.b;
        switch (b) {
            case 0:
                q49Var.C(false);
                return;
            case 1:
                q49Var.getClass();
                try {
                    el0 el0Var = q49Var.C0;
                    if (el0Var != null) {
                        el0Var.b();
                    }
                } catch (Throwable unused) {
                }
                hm.c3(q49Var.A0);
                return;
            case 2:
                q49Var.Q = null;
                q49Var.k();
                return;
            case 3:
                q49Var.Y = true;
                if ((!q49Var.l0 && q49Var.X) || (q49Var.R == null && q49Var.S != null)) {
                    q49Var.s();
                }
                q49Var.k();
                return;
            case 4:
                if (!q49Var.m0 && !q49Var.W && q49Var.f() && q49Var.P == null) {
                    q49Var.y0 = true;
                    if (q49.U0 == null) {
                        q49.U0 = new bq3("cache generator queue", true);
                    }
                    el0.A++;
                    bq3 bq3Var = q49.U0;
                    zl1 zl1Var = new zl1(q49Var, (byte) 1);
                    q49Var.P = zl1Var;
                    bq3Var.postRunnable(zl1Var);
                    return;
                }
                return;
            case 5:
                if (q49Var.P != null) {
                    el0.c();
                    q49Var.P = null;
                }
                q49Var.y0 = false;
                q49Var.k();
                Runnable runnable = q49Var.B0;
                if (runnable != null) {
                    runnable.run();
                    q49Var.B0 = null;
                    return;
                }
                return;
            case 6:
                try {
                    i = q49Var.e();
                    if (i == 1) {
                        if (q49Var.T != null) {
                            createBitmap = q49Var.T;
                            z = true;
                        } else {
                            if (q49Var.H) {
                                config = Bitmap.Config.ALPHA_8;
                            } else {
                                config = Bitmap.Config.ARGB_8888;
                            }
                            createBitmap = Bitmap.createBitmap(q49Var.b, q49Var.c, config);
                            q49Var.T = createBitmap;
                            z = false;
                        }
                        int w = q49Var.w(createBitmap, z);
                        if (w == 1) {
                            q49Var.S = createBitmap;
                            q49Var.d();
                        }
                        i = w;
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    q49Var.H0 = 0;
                    hm.c3(q49Var.x0);
                } else if (i == 2) {
                    hm.d3(q49Var.w0, q49Var.H0);
                    q49Var.H0 = Math.min((Math.max(q49Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    hm.c3(q49Var.w0);
                }
                CountDownLatch countDownLatch = q49Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            case 7:
                q49Var.h();
                return;
            default:
                q49Var.start();
                return;
        }
    }
}
