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
public final class xp7 implements ebf {
    public final Context a;
    public final wn2 b;
    public final jf4 c;
    public final dbf d;
    public final Executor e;
    public final SparseArray f;
    public final ScheduledExecutorService g;
    public final ug3 h;
    public final ArrayDeque i;
    public final SparseArray j;
    public final boolean k;
    public List l;
    public k4i m;
    public wg3 n;
    public ng3 o;
    public vua p;
    public boolean q;
    public boolean r;
    public long s;
    public volatile boolean t;

    public xp7(Context context, ug3 ug3Var, wn2 wn2Var, dbf dbfVar, Executor executor, boolean z) {
        evh.f(vs8.B(ug3Var));
        this.a = context;
        this.b = wn2Var;
        this.d = dbfVar;
        this.e = executor;
        this.k = z;
        this.s = -9223372036854775807L;
        this.f = new SparseArray();
        String str = t7f.a;
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new nt2("Effect:MultipleInputVideoGraph:Thread", (byte) 2));
        this.g = newSingleThreadScheduledExecutor;
        jf4 jf4Var = new jf4((byte) 18);
        this.c = jf4Var;
        DefaultVideoFrameProcessor$Factory$Builder b = ug3Var.b();
        b.b = jf4Var;
        b.a = newSingleThreadScheduledExecutor;
        this.h = b.build();
        this.i = new ArrayDeque();
        this.j = new SparseArray();
        this.p = vua.c;
        xr4 xr4Var = dv5.b;
        this.l = oh9.e;
        this.m = k4i.e;
    }

    public final uaf a(int i) {
        boolean z;
        String str = t7f.a;
        SparseArray sparseArray = this.f;
        if (sparseArray.indexOfKey(i) >= 0) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        return (uaf) sparseArray.get(i);
    }

    public final void b() {
        boolean z;
        xme xmeVar = (xme) this.i.peek();
        if (xmeVar != null) {
            wg3 wg3Var = this.n;
            wg3Var.getClass();
            m55 m55Var = xmeVar.a;
            int i = m55Var.c;
            int i2 = m55Var.d;
            vua vuaVar = this.p;
            if (i != vuaVar.a || i2 != vuaVar.b) {
                ct4 ct4Var = new ct4();
                ct4Var.K = this.b;
                ct4Var.z = i;
                ct4Var.A = i2;
                wg3Var.h(3, 0L, new dt4(ct4Var), this.l);
                this.p = new vua(i, i2);
            }
            int i3 = xmeVar.a.a;
            long j = xmeVar.b;
            evh.q(!wg3Var.x);
            qt2 qt2Var = wg3Var.m;
            synchronized (qt2Var) {
                z = qt2Var.b;
            }
            if (z && !wg3Var.y) {
                vs2 vs2Var = (vs2) wg3Var.f.j;
                vs2Var.getClass();
                vs2Var.j(i3, j);
                this.i.remove();
                if (this.q && this.i.isEmpty()) {
                    wg3Var.k();
                }
            }
        }
    }

    @Override
    public final void d() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void e() {
        boolean z;
        boolean z2 = false;
        if (this.f.size() == 0 && this.o == null && this.n == null && !this.r) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        wg3 c = this.h.c(this.a, this.b, this.k, bs3.a, new mk4(this));
        this.n = c;
        up7 up7Var = new up7(this);
        SparseArray sparseArray = (SparseArray) c.f.h;
        if (sparseArray.indexOfKey(3) >= 0) {
            z2 = true;
        }
        evh.q(z2);
        ((bx5) sparseArray.get(3)).a.p(up7Var);
        ng3 ng3Var = new ng3(this.a, this.c, this.g, new bf3(this, (byte) 25), new up7(this));
        this.o = ng3Var;
        ng3Var.k = this.m;
    }

    @Override
    public final boolean f(int i) {
        return ((wg3) a(i)).g();
    }

    @Override
    public final void flush() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.f;
            if (i < sparseArray.size()) {
                ((wg3) ((uaf) sparseArray.get(sparseArray.keyAt(i)))).e();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final int g(int i) {
        vs2 vs2Var = (vs2) ((wg3) a(i)).f.j;
        if (vs2Var != null) {
            return vs2Var.g();
        }
        return 0;
    }

    @Override
    public final void h(List list) {
        this.l = list;
    }

    @Override
    public final void i(int i) {
        boolean z;
        SparseArray sparseArray = this.f;
        String str = t7f.a;
        if (sparseArray.indexOfKey(i) >= 0) {
            z = true;
        } else {
            z = false;
        }
        evh.q(!z);
        ng3 ng3Var = this.o;
        ng3Var.getClass();
        synchronized (ng3Var) {
            evh.q(!t7f.l(ng3Var.f, i));
            ng3Var.f.put(i, new mg3());
            if (ng3Var.o == -1) {
                ng3Var.o = i;
            }
        }
        DefaultVideoFrameProcessor$Factory$Builder b = this.h.b();
        b.c = new oi(this, i, (byte) 16);
        b.d = (byte) 2;
        this.f.put(i, b.build().c(this.a, this.b, true, this.e, new ne(this, i, (byte) 10)));
    }

    @Override
    public final Surface j(int i) {
        boolean z;
        SparseArray sparseArray = (SparseArray) ((wg3) a(i)).f.h;
        String str = t7f.a;
        if (sparseArray.indexOfKey(1) >= 0) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        return ((bx5) sparseArray.get(1)).a.f();
    }

    @Override
    public final void k(long j) {
        wg3 wg3Var = this.n;
        wg3Var.getClass();
        evh.p("Calling this method is not allowed when renderFramesAutomatically is enabled", !wg3Var.j);
        wg3Var.g.g(new ig3(wg3Var, j, (byte) 1));
    }

    @Override
    public final void l(int i, int i2, dt4 dt4Var, List list, long j) {
        ((wg3) a(i)).h(i2, j, dt4Var, list);
    }

    @Override
    public final void m(k4i k4iVar) {
        this.m = k4iVar;
        ng3 ng3Var = this.o;
        if (ng3Var != null) {
            ng3Var.k = k4iVar;
        }
    }

    @Override
    public final boolean n(int i, Bitmap bitmap, jv2 jv2Var) {
        return ((wg3) a(i)).f(bitmap, jv2Var);
    }

    @Override
    public final boolean o() {
        return this.t;
    }

    @Override
    public final void p(aob aobVar) {
        wg3 wg3Var = this.n;
        wg3Var.getClass();
        wg3Var.j(aobVar);
    }

    @Override
    public final void q(int i) {
        ((wg3) a(i)).k();
    }

    @Override
    public final void release() {
        if (this.r) {
            return;
        }
        for (int i = 0; i < this.f.size(); i++) {
            SparseArray sparseArray = this.f;
            ((wg3) ((uaf) sparseArray.get(sparseArray.keyAt(i)))).i();
        }
        ng3 ng3Var = this.o;
        if (ng3Var != null) {
            synchronized (ng3Var) {
                try {
                    ng3Var.e.e(new jg3(ng3Var, (byte) 0));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(e);
                }
            }
            this.o = null;
        }
        wg3 wg3Var = this.n;
        if (wg3Var != null) {
            wg3Var.i();
            this.n = null;
        }
        this.g.submit(new av6(this, (byte) 16));
        this.g.shutdown();
        try {
            this.g.awaitTermination(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            cdg.d("MultiInputVG", "Thread interrupted while waiting for executor service termination");
        }
        this.r = true;
    }
}
