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
public final class xg3 implements qef {
    public static final int z = 0;
    public final Context b;
    public final g55 c;
    public final boolean d;
    public final EGLDisplay e;
    public final xd1 f;
    public final mef g;
    public final pef h;
    public final Executor i;
    public final boolean j;
    public final qm4 k;
    public final rt2 m;
    public final rt2 n;
    public wg3 o;
    public wg3 p;
    public boolean q;
    public final xn2 t;
    public final yk9 v;
    public volatile kw4 w;
    public volatile boolean x;
    public volatile boolean y;
    public final ArrayList r = new ArrayList();
    public final Object s = new Object();
    public final pb3 u = pb3.b;
    public final ArrayList l = new ArrayList();

    static {
        v07.a("media3.effect");
    }

    public xg3(Context context, g55 g55Var, boolean z2, EGLDisplay eGLDisplay, xd1 xd1Var, mef mefVar, pef pefVar, Executor executor, qm4 qm4Var, boolean z3, xn2 xn2Var, yk9 yk9Var) {
        this.b = context;
        this.c = g55Var;
        this.d = z2;
        this.e = eGLDisplay;
        this.f = xd1Var;
        this.g = mefVar;
        this.h = pefVar;
        this.i = executor;
        this.j = z3;
        this.t = xn2Var;
        this.v = yk9Var;
        this.k = qm4Var;
        rt2 rt2Var = new rt2();
        this.m = rt2Var;
        rt2Var.e();
        rt2 rt2Var2 = new rt2();
        this.n = rt2Var2;
        rt2Var2.e();
        vn2 vn2Var = new vn2((byte) 5, this, executor, pefVar, mefVar, yk9Var, false);
        qm4Var.h.h();
        qm4Var.w = vn2Var;
    }

    public static void a(g55 g55Var, gj9 gj9Var, qm4 qm4Var, mef mefVar, pef pefVar, Executor executor) {
        ArrayList arrayList = new ArrayList(gj9Var);
        arrayList.add(qm4Var);
        int i = 0;
        while (i < arrayList.size() - 1) {
            m55 m55Var = (m55) arrayList.get(i);
            i++;
            m55 m55Var2 = (m55) arrayList.get(i);
            d57 d57Var = new d57(g55Var, m55Var, m55Var2, mefVar);
            m55Var.f(d57Var);
            m55Var.e(executor, new pg3(pefVar, (byte) 0));
            m55Var2.g(d57Var);
        }
    }

    public static defpackage.gj9 d(android.content.Context r10, defpackage.gj9 r11, defpackage.xn2 r12, defpackage.qm4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg3.d(android.content.Context, gj9, xn2, qm4):gj9");
    }

    public final void b(defpackage.wg3 r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg3.b(wg3, boolean):void");
    }

    public final void c() {
        wg3 wg3Var;
        this.g.h();
        synchronized (this.s) {
            wg3Var = this.p;
            if (wg3Var != null) {
                this.p = null;
            } else {
                wg3Var = null;
            }
        }
        if (wg3Var != null) {
            b(wg3Var, false);
        }
    }

    public final void e() {
        boolean z2;
        try {
            this.n.a();
            this.x = false;
            ws2 ws2Var = (ws2) this.f.j;
            if (ws2Var != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                return;
            }
            ws2Var.getClass();
            ws2Var.d();
            this.g.a();
            ws2Var.m();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            sg3 sg3Var = new sg3(countDownLatch, (byte) 0);
            synchronized (ws2Var.b) {
                ws2Var.c = sg3Var;
            }
            mef mefVar = this.g;
            final qm4 qm4Var = this.k;
            Objects.requireNonNull(qm4Var);
            mefVar.f(new lef() {
                @Override
                public final void run() {
                    int d;
                    byte b = r2;
                    qm4 qm4Var2 = qm4Var;
                    switch (b) {
                        case 0:
                            qm4Var2.flush();
                            return;
                        default:
                            oi oiVar = qm4Var2.o;
                            yke ykeVar = qm4Var2.l;
                            if (oiVar != null) {
                                ArrayDeque arrayDeque = ykeVar.a;
                                ArrayDeque arrayDeque2 = ykeVar.b;
                                arrayDeque.addAll(arrayDeque2);
                                arrayDeque2.clear();
                                ny4 ny4Var = qm4Var2.m;
                                int i = 0;
                                ny4Var.a = 0;
                                ny4Var.b = -1;
                                ny4Var.c = 0;
                                ny4 ny4Var2 = qm4Var2.n;
                                ny4Var2.a = 0;
                                ny4Var2.b = -1;
                                ny4Var2.c = 0;
                                while (true) {
                                    if (qm4Var2.o == null) {
                                        d = 1;
                                    } else {
                                        d = ykeVar.d();
                                    }
                                    if (i < d) {
                                        qm4Var2.u.C();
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
            ws2Var.o(null);
            mef mefVar2 = this.g;
            final qm4 qm4Var2 = this.k;
            Objects.requireNonNull(qm4Var2);
            mefVar2.c(new lef() {
                @Override
                public final void run() {
                    int d;
                    byte b = r2;
                    qm4 qm4Var22 = qm4Var2;
                    switch (b) {
                        case 0:
                            qm4Var22.flush();
                            return;
                        default:
                            oi oiVar = qm4Var22.o;
                            yke ykeVar = qm4Var22.l;
                            if (oiVar != null) {
                                ArrayDeque arrayDeque = ykeVar.a;
                                ArrayDeque arrayDeque2 = ykeVar.b;
                                arrayDeque.addAll(arrayDeque2);
                                arrayDeque2.clear();
                                ny4 ny4Var = qm4Var22.m;
                                int i = 0;
                                ny4Var.a = 0;
                                ny4Var.b = -1;
                                ny4Var.c = 0;
                                ny4 ny4Var2 = qm4Var22.n;
                                ny4Var2.a = 0;
                                ny4Var2.b = -1;
                                ny4Var2.c = 0;
                                while (true) {
                                    if (qm4Var22.o == null) {
                                        d = 1;
                                    } else {
                                        d = ykeVar.d();
                                    }
                                    if (i < d) {
                                        qm4Var22.u.C();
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
            this.g.c(new qg3(this, (byte) 1));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new rg3(this, e, (byte) 1));
        }
    }

    public final boolean f(Bitmap bitmap, kv2 kv2Var) {
        boolean z2;
        wyh.q(!this.x);
        rt2 rt2Var = this.m;
        synchronized (rt2Var) {
            z2 = rt2Var.b;
        }
        boolean z3 = false;
        if (!z2 || this.y) {
            return false;
        }
        if (xn2.h(this.t)) {
            if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                z3 = true;
            }
            wyh.e("VideoFrameProcessor configured for HDR output, but either received SDR input, or is on an API level that doesn't support gainmaps. SDR to HDR tonemapping is not supported.", z3);
        }
        kw4 kw4Var = this.w;
        kw4Var.getClass();
        ws2 ws2Var = (ws2) this.f.j;
        ws2Var.getClass();
        ws2Var.i(bitmap, kw4Var, kv2Var);
        return true;
    }

    public final boolean g() {
        boolean z2;
        wyh.q(!this.x);
        wyh.l(this.w, "registerInputStream must be called before registering input frames");
        rt2 rt2Var = this.m;
        synchronized (rt2Var) {
            z2 = rt2Var.b;
        }
        if (z2 && !this.y) {
            ws2 ws2Var = (ws2) this.f.j;
            ws2Var.getClass();
            ws2Var.k(this.w);
            return true;
        }
        return false;
    }

    public final void h(int i, long j, et4 et4Var, List list) {
        et4 et4Var2;
        if (!this.y) {
            if (i != 1 && i != 2 && i != 3 && i != 4) {
                ej6.j(String.valueOf(i));
                return;
            }
            int i2 = et4Var.A;
            nb3.b();
            float f = et4Var.I;
            if (f > 1.0f) {
                dt4 a = et4Var.a();
                a.z = (int) (et4Var.A * f);
                a.H = 1.0f;
                et4Var2 = new et4(a);
            } else if (f < 1.0f) {
                dt4 a2 = et4Var.a();
                a2.A = (int) (et4Var.B / f);
                a2.H = 1.0f;
                et4Var2 = new et4(a2);
            } else {
                et4Var2 = et4Var;
            }
            this.w = new kw4(et4Var2, j);
            try {
                this.m.a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                this.i.execute(new rg3(this, e, (byte) 0));
            }
            synchronized (this.s) {
                wg3 wg3Var = new wg3(i, j, et4Var, list);
                if (!this.q) {
                    this.q = true;
                    this.m.d();
                    this.g.f(new wf1(this, wg3Var, (byte) 1), true);
                } else {
                    this.p = wg3Var;
                    this.m.d();
                    ws2 ws2Var = (ws2) this.f.j;
                    ws2Var.getClass();
                    ws2Var.s();
                }
            }
        }
    }

    public final void i() {
        this.y = true;
        try {
            this.g.e(new qg3(this, (byte) 2));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            xha.p(e);
        }
    }

    public final void j(iqb iqbVar) {
        qm4 qm4Var = this.k;
        qm4Var.getClass();
        try {
            qm4Var.h.c(new wf1(qm4Var, iqbVar, (byte) 3));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            qm4Var.i.execute(new nj4(qm4Var, e, (byte) 9));
        }
    }

    public final void k() {
        nb3.c();
        wyh.q(!this.x);
        this.x = true;
        if (this.y) {
            return;
        }
        ws2 ws2Var = (ws2) this.f.j;
        ws2Var.getClass();
        ws2Var.s();
    }
}
