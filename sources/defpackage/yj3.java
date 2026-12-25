package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.EGLDisplay;
import android.os.Build;
import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
public final class yj3 implements szc {
    public static final int z = 0;
    public final Context b;
    public final l95 c;
    public final boolean d;
    public final EGLDisplay e;
    public final w26 f;
    public final ozc g;
    public final rzc h;
    public final Executor i;
    public final boolean j;
    public final qq4 k;
    public final lw2 m;
    public final lw2 n;
    public xj3 o;
    public xj3 p;
    public boolean q;
    public final rq2 t;
    public final qr9 v;
    public volatile n05 w;
    public volatile boolean x;
    public volatile boolean y;
    public final ArrayList r = new ArrayList();
    public final Object s = new Object();
    public final re3 u = re3.b;
    public final ArrayList l = new ArrayList();

    static {
        e67.a("media3.effect");
    }

    public yj3(Context context, l95 l95Var, boolean z2, EGLDisplay eGLDisplay, w26 w26Var, ozc ozcVar, rzc rzcVar, Executor executor, qq4 qq4Var, boolean z3, rq2 rq2Var, qr9 qr9Var) {
        this.b = context;
        this.c = l95Var;
        this.d = z2;
        this.e = eGLDisplay;
        this.f = w26Var;
        this.g = ozcVar;
        this.h = rzcVar;
        this.i = executor;
        this.j = z3;
        this.t = rq2Var;
        this.v = qr9Var;
        this.k = qq4Var;
        lw2 lw2Var = new lw2();
        this.m = lw2Var;
        lw2Var.e();
        lw2 lw2Var2 = new lw2();
        this.n = lw2Var2;
        lw2Var2.e();
        pq2 pq2Var = new pq2((byte) 5, this, executor, rzcVar, ozcVar, qr9Var, false);
        qq4Var.h.h();
        qq4Var.w = pq2Var;
    }

    public static void a(l95 l95Var, zp9 zp9Var, qq4 qq4Var, ozc ozcVar, rzc rzcVar, Executor executor) {
        ArrayList arrayList = new ArrayList(zp9Var);
        arrayList.add(qq4Var);
        int i = 0;
        while (i < arrayList.size() - 1) {
            r95 r95Var = (r95) arrayList.get(i);
            i++;
            r95 r95Var2 = (r95) arrayList.get(i);
            ma7 ma7Var = new ma7(l95Var, r95Var, r95Var2, ozcVar);
            r95Var.f(ma7Var);
            r95Var.e(executor, new qj3(rzcVar, (byte) 0));
            r95Var2.g(ma7Var);
        }
    }

    public static defpackage.zp9 d(android.content.Context r10, defpackage.zp9 r11, defpackage.rq2 r12, defpackage.qq4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj3.d(android.content.Context, zp9, rq2, qq4):zp9");
    }

    public final void b(defpackage.xj3 r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj3.b(xj3, boolean):void");
    }

    public final void c() {
        xj3 xj3Var;
        this.g.h();
        synchronized (this.s) {
            xj3Var = this.p;
            if (xj3Var != null) {
                this.p = null;
            } else {
                xj3Var = null;
            }
        }
        if (xj3Var != null) {
            b(xj3Var, false);
        }
    }

    public final void e() {
        boolean z2;
        try {
            this.n.a();
            this.x = false;
            qv2 qv2Var = (qv2) this.f.j;
            if (qv2Var != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                return;
            }
            qv2Var.getClass();
            qv2Var.d();
            this.g.a();
            qv2Var.m();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            tj3 tj3Var = new tj3(countDownLatch, (byte) 0);
            synchronized (qv2Var.b) {
                qv2Var.c = tj3Var;
            }
            ozc ozcVar = this.g;
            final qq4 qq4Var = this.k;
            Objects.requireNonNull(qq4Var);
            ozcVar.f(new nzc() {
                @Override
                public final void run() {
                    int d;
                    byte b = r2;
                    qq4 qq4Var2 = qq4Var;
                    switch (b) {
                        case 0:
                            qq4Var2.flush();
                            return;
                        default:
                            ri riVar = qq4Var2.o;
                            d6c d6cVar = qq4Var2.l;
                            if (riVar != null) {
                                ArrayDeque arrayDeque = d6cVar.a;
                                ArrayDeque arrayDeque2 = d6cVar.b;
                                arrayDeque.addAll(arrayDeque2);
                                arrayDeque2.clear();
                                q25 q25Var = qq4Var2.m;
                                int i = 0;
                                q25Var.a = 0;
                                q25Var.b = -1;
                                q25Var.c = 0;
                                q25 q25Var2 = qq4Var2.n;
                                q25Var2.a = 0;
                                q25Var2.b = -1;
                                q25Var2.c = 0;
                                while (true) {
                                    if (qq4Var2.o == null) {
                                        d = 1;
                                    } else {
                                        d = d6cVar.d();
                                    }
                                    if (i < d) {
                                        qq4Var2.u.J();
                                        i++;
                                    } else {
                                        return;
                                    }
                                }
                            } else {
                                return;
                            }
                    }
                }
            }, true);
            countDownLatch.await();
            qv2Var.o(null);
            ozc ozcVar2 = this.g;
            final qq4 qq4Var2 = this.k;
            Objects.requireNonNull(qq4Var2);
            ozcVar2.c(new nzc() {
                @Override
                public final void run() {
                    int d;
                    byte b = r2;
                    qq4 qq4Var22 = qq4Var2;
                    switch (b) {
                        case 0:
                            qq4Var22.flush();
                            return;
                        default:
                            ri riVar = qq4Var22.o;
                            d6c d6cVar = qq4Var22.l;
                            if (riVar != null) {
                                ArrayDeque arrayDeque = d6cVar.a;
                                ArrayDeque arrayDeque2 = d6cVar.b;
                                arrayDeque.addAll(arrayDeque2);
                                arrayDeque2.clear();
                                q25 q25Var = qq4Var22.m;
                                int i = 0;
                                q25Var.a = 0;
                                q25Var.b = -1;
                                q25Var.c = 0;
                                q25 q25Var2 = qq4Var22.n;
                                q25Var2.a = 0;
                                q25Var2.b = -1;
                                q25Var2.c = 0;
                                while (true) {
                                    if (qq4Var22.o == null) {
                                        d = 1;
                                    } else {
                                        d = d6cVar.d();
                                    }
                                    if (i < d) {
                                        qq4Var22.u.J();
                                        i++;
                                    } else {
                                        return;
                                    }
                                }
                            } else {
                                return;
                            }
                    }
                }
            });
            this.g.c(new rj3(this, (byte) 1));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new sj3(this, e, (byte) 1));
        }
    }

    public final boolean f(Bitmap bitmap, hy2 hy2Var) {
        boolean z2;
        tjf.q(!this.x);
        lw2 lw2Var = this.m;
        synchronized (lw2Var) {
            z2 = lw2Var.b;
        }
        boolean z3 = false;
        if (!z2 || this.y) {
            return false;
        }
        if (rq2.h(this.t)) {
            if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                z3 = true;
            }
            tjf.e("VideoFrameProcessor configured for HDR output, but either received SDR input, or is on an API level that doesn't support gainmaps. SDR to HDR tonemapping is not supported.", z3);
        }
        n05 n05Var = this.w;
        n05Var.getClass();
        qv2 qv2Var = (qv2) this.f.j;
        qv2Var.getClass();
        qv2Var.i(bitmap, n05Var, hy2Var);
        return true;
    }

    public final boolean g() {
        boolean z2;
        tjf.q(!this.x);
        tjf.l(this.w, "registerInputStream must be called before registering input frames");
        lw2 lw2Var = this.m;
        synchronized (lw2Var) {
            z2 = lw2Var.b;
        }
        if (z2 && !this.y) {
            qv2 qv2Var = (qv2) this.f.j;
            qv2Var.getClass();
            qv2Var.k(this.w);
            return true;
        }
        return false;
    }

    public final void h(int i, long j, gx4 gx4Var, List list) {
        gx4 gx4Var2;
        if (!this.y) {
            if (i != 1 && i != 2 && i != 3 && i != 4) {
                to6.k(String.valueOf(i));
                return;
            }
            int i2 = gx4Var.A;
            pe3.b();
            float f = gx4Var.I;
            if (f > 1.0f) {
                fx4 a = gx4Var.a();
                a.z = (int) (gx4Var.A * f);
                a.H = 1.0f;
                gx4Var2 = new gx4(a);
            } else if (f < 1.0f) {
                fx4 a2 = gx4Var.a();
                a2.A = (int) (gx4Var.B / f);
                a2.H = 1.0f;
                gx4Var2 = new gx4(a2);
            } else {
                gx4Var2 = gx4Var;
            }
            this.w = new n05(gx4Var2, j);
            try {
                this.m.a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                this.i.execute(new sj3(this, e, (byte) 0));
            }
            synchronized (this.s) {
                xj3 xj3Var = new xj3(i, j, gx4Var, list);
                if (!this.q) {
                    this.q = true;
                    this.m.d();
                    this.g.f(new ih1(this, xj3Var, (byte) 1), true);
                } else {
                    this.p = xj3Var;
                    this.m.d();
                    qv2 qv2Var = (qv2) this.f.j;
                    qv2Var.getClass();
                    qv2Var.s();
                }
            }
        }
    }

    public final void i() {
        this.y = true;
        try {
            this.g.e(new rj3(this, (byte) 2));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            wfa.q(e);
        }
    }

    public final void j(yyb yybVar) {
        qq4 qq4Var = this.k;
        qq4Var.getClass();
        try {
            qq4Var.h.c(new ih1(qq4Var, yybVar, (byte) 3));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            qq4Var.i.execute(new jn4(qq4Var, e, (byte) 9));
        }
    }

    public final void k() {
        pe3.c();
        tjf.q(!this.x);
        this.x = true;
        if (this.y) {
            return;
        }
        qv2 qv2Var = (qv2) this.f.j;
        qv2Var.getClass();
        qv2Var.s();
    }
}
