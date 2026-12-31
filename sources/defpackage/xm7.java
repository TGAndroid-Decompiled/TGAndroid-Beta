package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
public final class xm7 implements dnf {
    public final Context a;
    public final jm2 b;
    public final nw3 c;
    public final cnf d;
    public final Executor e;
    public final SparseArray f;
    public final ScheduledExecutorService g;
    public final ef3 h;
    public final ArrayDeque i;
    public final SparseArray j;
    public final boolean k;
    public List l;
    public rfi m;
    public gf3 n;
    public xe3 o;
    public ypa p;
    public boolean q;
    public boolean r;
    public long s;
    public volatile boolean t;

    public xm7(Context context, ef3 ef3Var, jm2 jm2Var, cnf cnfVar, Executor executor, boolean z) {
        a7i.f(qp8.B(ef3Var));
        this.a = context;
        this.b = jm2Var;
        this.d = cnfVar;
        this.e = executor;
        this.k = z;
        this.s = -9223372036854775807L;
        this.f = new SparseArray();
        String str = pjf.a;
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new yr2("Effect:MultipleInputVideoGraph:Thread", (byte) 2));
        this.g = newSingleThreadScheduledExecutor;
        nw3 nw3Var = new nw3((byte) 21);
        this.c = nw3Var;
        DefaultVideoFrameProcessor$Factory$Builder b = ef3Var.b();
        b.b = nw3Var;
        b.a = newSingleThreadScheduledExecutor;
        this.h = b.build();
        this.i = new ArrayDeque();
        this.j = new SparseArray();
        this.p = ypa.c;
        mp4 mp4Var = vr5.b;
        this.l = wd9.e;
        this.m = rfi.d;
    }

    public final tmf a(int i) {
        boolean z;
        String str = pjf.a;
        SparseArray sparseArray = this.f;
        if (sparseArray.indexOfKey(i) >= 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        return (tmf) sparseArray.get(i);
    }

    public final void b() {
        boolean z;
        uye uyeVar = (uye) this.i.peek();
        if (uyeVar != null) {
            gf3 gf3Var = this.n;
            gf3Var.getClass();
            t25 t25Var = uyeVar.a;
            int i = t25Var.c;
            int i2 = t25Var.d;
            ypa ypaVar = this.p;
            if (i != ypaVar.a || i2 != ypaVar.b) {
                pq4 pq4Var = new pq4();
                pq4Var.K = this.b;
                pq4Var.z = i;
                pq4Var.A = i2;
                gf3Var.h(3, 0L, new qq4(pq4Var), this.l);
                this.p = new ypa(i, i2);
            }
            int i3 = uyeVar.a.a;
            long j = uyeVar.b;
            a7i.q(!gf3Var.x);
            bs2 bs2Var = gf3Var.m;
            synchronized (bs2Var) {
                z = bs2Var.b;
            }
            if (z && !gf3Var.y) {
                gr2 gr2Var = (gr2) gf3Var.f.j;
                gr2Var.getClass();
                gr2Var.j(i3, j);
                this.i.remove();
                if (this.q && this.i.isEmpty()) {
                    gf3Var.k();
                }
            }
        }
    }

    @Override
    public final void e() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void f() {
        boolean z;
        boolean z2 = false;
        if (this.f.size() == 0 && this.o == null && this.n == null && !this.r) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        gf3 c = this.h.c(this.a, this.b, this.k, mq3.a, new ej4(this, (byte) 19));
        this.n = c;
        um7 um7Var = new um7(this);
        SparseArray sparseArray = (SparseArray) c.f.h;
        if (sparseArray.indexOfKey(3) >= 0) {
            z2 = true;
        }
        a7i.q(z2);
        ((tt5) sparseArray.get(3)).a.p(um7Var);
        xe3 xe3Var = new xe3(this.a, this.c, this.g, new bn3(this, (byte) 25), new um7(this));
        this.o = xe3Var;
        xe3Var.k = this.m;
    }

    @Override
    public final void flush() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.f;
            if (i < sparseArray.size()) {
                ((gf3) ((tmf) sparseArray.get(sparseArray.keyAt(i)))).e();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean g(int i) {
        return ((gf3) a(i)).g();
    }

    @Override
    public final int h(int i) {
        gr2 gr2Var = (gr2) ((gf3) a(i)).f.j;
        if (gr2Var != null) {
            return gr2Var.g();
        }
        return 0;
    }

    @Override
    public final void i(List list) {
        this.l = list;
    }

    @Override
    public final void j(int i) {
        boolean z;
        SparseArray sparseArray = this.f;
        String str = pjf.a;
        if (sparseArray.indexOfKey(i) >= 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(!z);
        xe3 xe3Var = this.o;
        xe3Var.getClass();
        synchronized (xe3Var) {
            a7i.q(!pjf.l(xe3Var.f, i));
            xe3Var.f.put(i, new we3());
            if (xe3Var.o == -1) {
                xe3Var.o = i;
            }
        }
        DefaultVideoFrameProcessor$Factory$Builder b = this.h.b();
        b.c = new qi(this, i, (byte) 16);
        b.d = (byte) 2;
        this.f.put(i, b.build().c(this.a, this.b, true, this.e, new pe(this, i, (byte) 11)));
    }

    @Override
    public final Surface k(int i) {
        boolean z;
        SparseArray sparseArray = (SparseArray) ((gf3) a(i)).f.h;
        String str = pjf.a;
        if (sparseArray.indexOfKey(1) >= 0) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        return ((tt5) sparseArray.get(1)).a.f();
    }

    @Override
    public final void l(long j) {
        gf3 gf3Var = this.n;
        gf3Var.getClass();
        a7i.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !gf3Var.j);
        gf3Var.g.g(new se3(gf3Var, j, (byte) 1));
    }

    @Override
    public final void m(int i, int i2, qq4 qq4Var, List list, long j) {
        ((gf3) a(i)).h(i2, j, qq4Var, list);
    }

    @Override
    public final void n(rfi rfiVar) {
        this.m = rfiVar;
        xe3 xe3Var = this.o;
        if (xe3Var != null) {
            xe3Var.k = rfiVar;
        }
    }

    @Override
    public final boolean o(int i, Bitmap bitmap, vt2 vt2Var) {
        return ((gf3) a(i)).f(bitmap, vt2Var);
    }

    @Override
    public final boolean p() {
        return this.t;
    }

    @Override
    public final void q(xib xibVar) {
        gf3 gf3Var = this.n;
        gf3Var.getClass();
        gf3Var.j(xibVar);
    }

    @Override
    public final void r(int i) {
        ((gf3) a(i)).k();
    }

    @Override
    public final void release() {
        if (this.r) {
            return;
        }
        for (int i = 0; i < this.f.size(); i++) {
            SparseArray sparseArray = this.f;
            ((gf3) ((tmf) sparseArray.get(sparseArray.keyAt(i)))).i();
        }
        xe3 xe3Var = this.o;
        if (xe3Var != null) {
            synchronized (xe3Var) {
                try {
                    xe3Var.e.e(new te3(xe3Var, (byte) 0));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(e);
                }
            }
            this.o = null;
        }
        gf3 gf3Var = this.n;
        if (gf3Var != null) {
            gf3Var.i();
            this.n = null;
        }
        this.g.submit(new pt6(this, (byte) 15));
        this.g.shutdown();
        try {
            this.g.awaitTermination(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            log.d("MultiInputVG", "Thread interrupted while waiting for executor service termination");
        }
        this.r = true;
    }
}
