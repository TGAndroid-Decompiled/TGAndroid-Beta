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
public final class wi3 implements tyc {
    public static final int z = 0;
    public final Context b;
    public final e85 c;
    public final boolean d;
    public final EGLDisplay e;
    public final t16 f;
    public final pyc g;
    public final syc h;
    public final Executor i;
    public final boolean j;
    public final mp4 k;
    public final kv2 m;
    public final kv2 n;
    public vi3 o;
    public vi3 p;
    public boolean q;
    public final rp2 t;
    public final yq9 v;
    public volatile kz4 w;
    public volatile boolean x;
    public volatile boolean y;
    public final ArrayList r = new ArrayList();
    public final Object s = new Object();
    public final pd3 u = pd3.b;
    public final ArrayList l = new ArrayList();

    static {
        h57.a("media3.effect");
    }

    public wi3(Context context, e85 e85Var, boolean z2, EGLDisplay eGLDisplay, t16 t16Var, pyc pycVar, syc sycVar, Executor executor, mp4 mp4Var, boolean z3, rp2 rp2Var, yq9 yq9Var) {
        this.b = context;
        this.c = e85Var;
        this.d = z2;
        this.e = eGLDisplay;
        this.f = t16Var;
        this.g = pycVar;
        this.h = sycVar;
        this.i = executor;
        this.j = z3;
        this.t = rp2Var;
        this.v = yq9Var;
        this.k = mp4Var;
        kv2 kv2Var = new kv2();
        this.m = kv2Var;
        kv2Var.e();
        kv2 kv2Var2 = new kv2();
        this.n = kv2Var2;
        kv2Var2.e();
        pp2 pp2Var = new pp2((byte) 5, this, executor, sycVar, pycVar, yq9Var, false);
        mp4Var.h.h();
        mp4Var.w = pp2Var;
    }

    public static void a(e85 e85Var, hp9 hp9Var, mp4 mp4Var, pyc pycVar, syc sycVar, Executor executor) {
        ArrayList arrayList = new ArrayList(hp9Var);
        arrayList.add(mp4Var);
        int i = 0;
        while (i < arrayList.size() - 1) {
            k85 k85Var = (k85) arrayList.get(i);
            i++;
            k85 k85Var2 = (k85) arrayList.get(i);
            p97 p97Var = new p97(e85Var, k85Var, k85Var2, pycVar);
            k85Var.f(p97Var);
            k85Var.e(executor, new ni3(sycVar, (byte) 0));
            k85Var2.g(p97Var);
        }
    }

    public static defpackage.hp9 d(android.content.Context r10, defpackage.hp9 r11, defpackage.rp2 r12, defpackage.mp4 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi3.d(android.content.Context, hp9, rp2, mp4):hp9");
    }

    public final void b(defpackage.vi3 r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi3.b(vi3, boolean):void");
    }

    public final void c() {
        vi3 vi3Var;
        this.g.h();
        synchronized (this.s) {
            vi3Var = this.p;
            if (vi3Var != null) {
                this.p = null;
            } else {
                vi3Var = null;
            }
        }
        if (vi3Var != null) {
            b(vi3Var, false);
        }
    }

    public final void e() {
        boolean z2;
        try {
            this.n.a();
            this.x = false;
            pu2 pu2Var = (pu2) this.f.j;
            if (pu2Var != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                return;
            }
            pu2Var.getClass();
            pu2Var.d();
            this.g.a();
            pu2Var.m();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ri3 ri3Var = new ri3(countDownLatch, (byte) 0);
            synchronized (pu2Var.b) {
                pu2Var.c = ri3Var;
            }
            pyc pycVar = this.g;
            final mp4 mp4Var = this.k;
            Objects.requireNonNull(mp4Var);
            pycVar.f(new oyc() {
                @Override
                public final void run() {
                    int d;
                    byte b = r2;
                    mp4 mp4Var2 = mp4Var;
                    switch (b) {
                        case 0:
                            mp4Var2.flush();
                            return;
                        default:
                            rh rhVar = mp4Var2.o;
                            i5c i5cVar = mp4Var2.l;
                            if (rhVar != null) {
                                ArrayDeque arrayDeque = i5cVar.a;
                                ArrayDeque arrayDeque2 = i5cVar.b;
                                arrayDeque.addAll(arrayDeque2);
                                arrayDeque2.clear();
                                o15 o15Var = mp4Var2.m;
                                int i = 0;
                                o15Var.a = 0;
                                o15Var.b = -1;
                                o15Var.c = 0;
                                o15 o15Var2 = mp4Var2.n;
                                o15Var2.a = 0;
                                o15Var2.b = -1;
                                o15Var2.c = 0;
                                while (true) {
                                    if (mp4Var2.o == null) {
                                        d = 1;
                                    } else {
                                        d = i5cVar.d();
                                    }
                                    if (i < d) {
                                        mp4Var2.u.G();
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
            pu2Var.o(null);
            pyc pycVar2 = this.g;
            final mp4 mp4Var2 = this.k;
            Objects.requireNonNull(mp4Var2);
            pycVar2.c(new oyc() {
                @Override
                public final void run() {
                    int d;
                    byte b = r2;
                    mp4 mp4Var22 = mp4Var2;
                    switch (b) {
                        case 0:
                            mp4Var22.flush();
                            return;
                        default:
                            rh rhVar = mp4Var22.o;
                            i5c i5cVar = mp4Var22.l;
                            if (rhVar != null) {
                                ArrayDeque arrayDeque = i5cVar.a;
                                ArrayDeque arrayDeque2 = i5cVar.b;
                                arrayDeque.addAll(arrayDeque2);
                                arrayDeque2.clear();
                                o15 o15Var = mp4Var22.m;
                                int i = 0;
                                o15Var.a = 0;
                                o15Var.b = -1;
                                o15Var.c = 0;
                                o15 o15Var2 = mp4Var22.n;
                                o15Var2.a = 0;
                                o15Var2.b = -1;
                                o15Var2.c = 0;
                                while (true) {
                                    if (mp4Var22.o == null) {
                                        d = 1;
                                    } else {
                                        d = i5cVar.d();
                                    }
                                    if (i < d) {
                                        mp4Var22.u.G();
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
            this.g.c(new oi3(this, (byte) 1));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new qi3(this, e, (byte) 1));
        }
    }

    public final boolean f(Bitmap bitmap, gx2 gx2Var) {
        boolean z2;
        nif.q(!this.x);
        kv2 kv2Var = this.m;
        synchronized (kv2Var) {
            z2 = kv2Var.b;
        }
        boolean z3 = false;
        if (!z2 || this.y) {
            return false;
        }
        if (rp2.h(this.t)) {
            if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                z3 = true;
            }
            nif.e("VideoFrameProcessor configured for HDR output, but either received SDR input, or is on an API level that doesn't support gainmaps. SDR to HDR tonemapping is not supported.", z3);
        }
        kz4 kz4Var = this.w;
        kz4Var.getClass();
        pu2 pu2Var = (pu2) this.f.j;
        pu2Var.getClass();
        pu2Var.i(bitmap, kz4Var, gx2Var);
        return true;
    }

    public final boolean g() {
        boolean z2;
        nif.q(!this.x);
        nif.l(this.w, "registerInputStream must be called before registering input frames");
        kv2 kv2Var = this.m;
        synchronized (kv2Var) {
            z2 = kv2Var.b;
        }
        if (z2 && !this.y) {
            pu2 pu2Var = (pu2) this.f.j;
            pu2Var.getClass();
            pu2Var.k(this.w);
            return true;
        }
        return false;
    }

    public final void h(int i, long j, ew4 ew4Var, List list) {
        ew4 ew4Var2;
        if (!this.y) {
            if (i != 1 && i != 2 && i != 3 && i != 4) {
                nn6.k(String.valueOf(i));
                return;
            }
            int i2 = ew4Var.A;
            nd3.b();
            float f = ew4Var.I;
            if (f > 1.0f) {
                dw4 a = ew4Var.a();
                a.z = (int) (ew4Var.A * f);
                a.H = 1.0f;
                ew4Var2 = new ew4(a);
            } else if (f < 1.0f) {
                dw4 a2 = ew4Var.a();
                a2.A = (int) (ew4Var.B / f);
                a2.H = 1.0f;
                ew4Var2 = new ew4(a2);
            } else {
                ew4Var2 = ew4Var;
            }
            this.w = new kz4(ew4Var2, j);
            try {
                this.m.a();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                this.i.execute(new qi3(this, e, (byte) 0));
            }
            synchronized (this.s) {
                vi3 vi3Var = new vi3(i, j, ew4Var, list);
                if (!this.q) {
                    this.q = true;
                    this.m.d();
                    this.g.f(new mg1(this, vi3Var, (byte) 1), true);
                } else {
                    this.p = vi3Var;
                    this.m.d();
                    pu2 pu2Var = (pu2) this.f.j;
                    pu2Var.getClass();
                    pu2Var.s();
                }
            }
        }
    }

    public final void i() {
        this.y = true;
        try {
            this.g.e(new oi3(this, (byte) 2));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            ffa.o(e);
        }
    }

    public final void j(dyb dybVar) {
        mp4 mp4Var = this.k;
        mp4Var.getClass();
        try {
            mp4Var.h.c(new mg1(mp4Var, dybVar, (byte) 3));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            mp4Var.i.execute(new hm4(mp4Var, e, (byte) 8));
        }
    }

    public final void k() {
        nd3.c();
        nif.q(!this.x);
        this.x = true;
        if (this.y) {
            return;
        }
        pu2 pu2Var = (pu2) this.f.j;
        pu2Var.getClass();
        pu2Var.s();
    }
}
