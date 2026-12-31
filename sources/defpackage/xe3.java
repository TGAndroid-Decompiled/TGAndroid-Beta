package defpackage;

import android.content.Context;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.SparseArray;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
public final class xe3 implements u25 {
    public final bn3 a;
    public final um7 b;
    public final nw3 c;
    public final oh2 d;
    public final pmf e;
    public boolean g;
    public jm2 l;
    public EGLDisplay m;
    public EGLSurface n;
    public int o = -1;
    public final SparseArray f = new SparseArray();
    public final aue h = new aue(1, false);
    public final xv4 i = new xv4(1);
    public final xv4 j = new xv4(1);
    public rfi k = rfi.d;

    public xe3(Context context, nw3 nw3Var, ScheduledExecutorService scheduledExecutorService, bn3 bn3Var, um7 um7Var) {
        this.a = bn3Var;
        this.b = um7Var;
        this.c = nw3Var;
        this.d = new oh2(context);
        pmf pmfVar = new pmf(scheduledExecutorService, false, new mm2(bn3Var, (byte) 21));
        this.e = pmfVar;
        pmfVar.f(new te3(this, (byte) 2), true);
    }

    @Override
    public final void a(long j) {
        this.e.f(new se3(this, j, (byte) 0), true);
    }

    public final synchronized wd9 b() {
        if (this.h.d() == 0) {
            mp4 mp4Var = vr5.b;
            return wd9.e;
        }
        for (int i = 0; i < this.f.size(); i++) {
            if (((we3) this.f.valueAt(i)).a.isEmpty()) {
                mp4 mp4Var2 = vr5.b;
                return wd9.e;
            }
        }
        ?? pr5Var = new pr5(4);
        ve3 ve3Var = (ve3) ((we3) this.f.get(this.o)).a.element();
        pr5Var.c(ve3Var);
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            if (this.f.keyAt(i2) != this.o) {
                we3 we3Var = (we3) this.f.valueAt(i2);
                if (we3Var.a.size() == 1 && !we3Var.b) {
                    mp4 mp4Var3 = vr5.b;
                    return wd9.e;
                }
                Iterator it = we3Var.a.iterator();
                long j = Long.MAX_VALUE;
                ve3 ve3Var2 = null;
                while (it.hasNext()) {
                    ve3 ve3Var3 = (ve3) it.next();
                    long j2 = ve3Var3.b.b;
                    long abs = Math.abs(j2 - ve3Var.b.b);
                    if (abs < j) {
                        ve3Var2 = ve3Var3;
                        j = abs;
                    }
                    if (j2 > ve3Var.b.b || (!it.hasNext() && we3Var.b)) {
                        ve3Var2.getClass();
                        pr5Var.c(ve3Var2);
                        break;
                    }
                }
            }
        }
        wd9 g = pr5Var.g();
        if (g.d != this.f.size()) {
            mp4 mp4Var4 = vr5.b;
            return wd9.e;
        }
        return g;
    }

    public final synchronized void c() {
        wd9 b = b();
        if (b.isEmpty()) {
            return;
        }
        ve3 ve3Var = (ve3) b.get(this.o);
        knh.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < b.d) {
            t25 t25Var = ((ve3) b.get(i2)).b.a;
            ypa ypaVar = new ypa(t25Var.c, t25Var.d);
            int i4 = i3 + 1;
            int b2 = qr5.b(objArr.length, i4);
            if (b2 > objArr.length) {
                objArr = Arrays.copyOf(objArr, b2);
            }
            objArr[i3] = ypaVar;
            i2++;
            i3 = i4;
        }
        rfi rfiVar = this.k;
        wd9 o = vr5.o(i3, objArr);
        rfiVar.getClass();
        ypa ypaVar2 = (ypa) o.get(0);
        this.h.c(this.c, ypaVar2.a, ypaVar2.b);
        t25 f = this.h.f();
        long j = ve3Var.b.b;
        this.i.b(j);
        knh.b(4, "initialCapacity");
        Object[] objArr2 = new Object[4];
        int i5 = 0;
        while (i < b.d) {
            k25 k25Var = new k25(((ve3) b.get(i)).b.a, ((ve3) b.get(i)).c);
            int i6 = i5 + 1;
            int b3 = qr5.b(objArr2.length, i6);
            if (b3 > objArr2.length) {
                objArr2 = Arrays.copyOf(objArr2, b3);
            }
            objArr2[i5] = k25Var;
            i++;
            i5 = i6;
        }
        this.d.m(vr5.o(i5, objArr2), f);
        this.j.b(wng.j());
        xm7 xm7Var = this.b.a;
        a7i.q(!xm7Var.q);
        y93.c();
        xm7Var.i.add(new uye(f, j));
        xm7Var.j.put(f.a, new vm7(this, j));
        xm7Var.b();
        we3 we3Var = (we3) this.f.get(this.o);
        f(we3Var, 1);
        d();
        if (this.g && we3Var.a.isEmpty()) {
            this.a.q();
        }
    }

    public final synchronized void d() {
        for (int i = 0; i < this.f.size(); i++) {
            if (this.f.keyAt(i) != this.o) {
                e((we3) this.f.valueAt(i));
            }
        }
    }

    public final synchronized void e(we3 we3Var) {
        final long j;
        int e;
        we3 we3Var2 = (we3) this.f.get(this.o);
        if (we3Var2.a.isEmpty() && we3Var2.b) {
            f(we3Var, we3Var.a.size());
            return;
        }
        ve3 ve3Var = (ve3) we3Var2.a.peek();
        if (ve3Var != null) {
            j = ve3Var.b.b;
        } else {
            j = -9223372036854775807L;
        }
        dy5 dy5Var = new dy5(we3Var.a, new xo8() {
            @Override
            public final boolean apply(Object obj) {
                if (((ve3) obj).b.b <= j) {
                    return true;
                }
                return false;
            }
        });
        if (dy5Var instanceof Collection) {
            e = ((Collection) dy5Var).size();
        } else {
            Iterator it = dy5Var.iterator();
            long j2 = 0;
            while (true) {
                ey5 ey5Var = (ey5) it;
                if (!ey5Var.hasNext()) {
                    break;
                }
                ey5Var.next();
                j2++;
            }
            e = h1i.e(j2);
        }
        f(we3Var, Math.max(e - 1, 0));
    }

    public final synchronized void f(we3 we3Var, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            ve3 ve3Var = (ve3) we3Var.a.remove();
            ve3Var.a.a(ve3Var.b.b);
        }
    }
}
