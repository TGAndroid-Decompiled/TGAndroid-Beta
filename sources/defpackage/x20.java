package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
public final class x20 implements uh5 {
    public final d50 a;
    public final ConcurrentLinkedQueue b;
    public final ConcurrentLinkedQueue c;
    public final ConcurrentLinkedQueue d;
    public final AtomicLong e;
    public final a4b f;
    public c50 g;
    public c50 h;
    public boolean i;
    public boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public boolean n;

    public x20(d50 d50Var, q14 q14Var, ix4 ix4Var) {
        boolean z;
        d50 d50Var2 = new d50(ix4Var);
        if (d50Var2.c == -1 || d50Var2.a == -1 || d50Var2.b == -1) {
            z = false;
        } else {
            z = true;
        }
        alf.e(d50Var2, z);
        this.b = new ConcurrentLinkedQueue();
        ByteBuffer order = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        for (int i = 0; i < 10; i++) {
            bf3 bf3Var = new bf3(2, 0);
            bf3Var.c = order;
            this.b.add(bf3Var);
        }
        this.c = new ConcurrentLinkedQueue();
        this.d = new ConcurrentLinkedQueue();
        ?? obj = new Object();
        d50 d50Var3 = d50.e;
        obj.d = d50Var3;
        obj.e = d50Var3;
        obj.b = -9223372036854775807L;
        obj.c = -9223372036854775807L;
        ByteBuffer byteBuffer = h50.a;
        obj.f = byteBuffer;
        obj.g = byteBuffer;
        obj.h = byteBuffer;
        this.f = obj;
        c50 c50Var = new c50(q14Var.h);
        this.g = c50Var;
        d50 a = c50Var.a(d50Var2);
        c50 c50Var2 = this.g;
        f50 f50Var = f50.d;
        c50Var2.b(f50Var);
        c50 i2 = i(q14Var, ix4Var.m, a, d50Var, obj);
        this.h = i2;
        i2.b(f50Var);
        d50 d50Var4 = this.h.d;
        this.a = d50Var4;
        alf.e(d50Var4, d50Var4.c == 2);
        this.e = new AtomicLong(-9223372036854775807L);
        this.k = -9223372036854775807L;
    }

    public static c50 i(q14 q14Var, qt7 qt7Var, d50 d50Var, d50 d50Var2, a4b a4bVar) {
        int i;
        ?? u06Var = new u06(4);
        u06Var.c(a4bVar);
        q14Var.getClass();
        u06Var.d(q14Var.f.a);
        int i2 = d50Var2.a;
        int i3 = d50Var2.b;
        if (i2 != -1) {
            boolean z = false;
            r7b r7bVar = new r7b(false);
            if (i2 == -1 || i2 > 0) {
                z = true;
            }
            alf.f(z);
            r7bVar.c = i2;
            u06Var.c(r7bVar);
        }
        if (i3 == 1 || i3 == 2) {
            rl1 rl1Var = new rl1();
            SparseArray sparseArray = (SparseArray) rl1Var.j;
            sl1 a = sl1.a(1, i3);
            sparseArray.put(a.a, a);
            sl1 a2 = sl1.a(2, i3);
            sparseArray.put(a2.a, a2);
            u06Var.c(rl1Var);
        }
        c50 c50Var = new c50(u06Var.g());
        d50 a3 = c50Var.a(d50Var);
        if ((i2 != -1 && i2 != a3.a) || ((i3 != -1 && i3 != a3.b) || ((i = d50Var2.c) != -1 && i != a3.c))) {
            throw new g50("Audio can not be modified to match downstream format", d50Var);
        }
        return c50Var;
    }

    @Override
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final bf3 b() {
        alf.q(!this.m);
        if (!this.d.isEmpty()) {
            return null;
        }
        return (bf3) this.b.peek();
    }

    @Override
    public final void c(q14 q14Var, long j, ix4 ix4Var, boolean z) {
        boolean z2 = true;
        alf.q(!this.m);
        if (ix4Var == null) {
            if (j == -9223372036854775807L) {
                z2 = false;
            }
            alf.p("Could not generate silent audio because duration is unknown.", z2);
        } else {
            alf.q(zt7.i(ix4Var.t));
            d50 d50Var = new d50(ix4Var);
            if (d50Var.c == -1 || d50Var.a == -1 || d50Var.b == -1) {
                z2 = false;
            }
            alf.p(d50Var, z2);
        }
        this.d.add(new w20(q14Var, j, ix4Var, z));
    }

    @Override
    public final int d() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int e(Bitmap bitmap, jy2 jy2Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void f() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean g() {
        alf.q(!this.m);
        alf.q(this.d.isEmpty());
        bf3 bf3Var = (bf3) this.b.remove();
        this.c.add(bf3Var);
        this.e.compareAndSet(-9223372036854775807L, bf3Var.e);
        LinkedHashMap linkedHashMap = re3.a;
        synchronized (re3.class) {
        }
        return true;
    }

    @Override
    public final boolean h(long j) {
        throw new UnsupportedOperationException();
    }

    public final ByteBuffer j() {
        boolean n;
        ByteBuffer d;
        qt7 qt7Var;
        boolean z;
        d50 d50Var;
        boolean z2;
        alf.q(!this.m);
        if (!this.i) {
            d = h50.a;
        } else {
            if (this.g.f()) {
                c50 c50Var = this.g;
                while (true) {
                    ByteBuffer l = l();
                    if (!l.hasRemaining()) {
                        if (n()) {
                            c50Var.h();
                        }
                    } else {
                        c50Var.i(l);
                        if (l.hasRemaining()) {
                            break;
                        }
                    }
                }
            }
            if (!this.h.f()) {
                d = k();
            } else {
                c50 c50Var2 = this.h;
                while (true) {
                    ByteBuffer k = k();
                    if (!k.hasRemaining()) {
                        if (this.g.f()) {
                            n = this.g.e();
                        } else {
                            n = n();
                        }
                        if (n) {
                            c50Var2.h();
                        }
                    } else {
                        c50Var2.i(k);
                        if (k.hasRemaining()) {
                            break;
                        }
                    }
                }
                d = this.h.d();
            }
        }
        if (d.hasRemaining()) {
            d.remaining();
            LinkedHashMap linkedHashMap = re3.a;
            synchronized (re3.class) {
            }
            return d;
        }
        if (!m() && !this.d.isEmpty()) {
            a4b a4bVar = this.f;
            d50 d50Var2 = this.a;
            w20 w20Var = (w20) this.d.poll();
            w20Var.getClass();
            long j = w20Var.b;
            q14 q14Var = w20Var.a;
            this.l = w20Var.d;
            ix4 ix4Var = w20Var.c;
            if (ix4Var != null) {
                this.k = j;
                d50Var = new d50(ix4Var);
                qt7Var = ix4Var.m;
                z = false;
            } else {
                if (q14Var.f.a.isEmpty()) {
                    this.k = q14Var.b(j);
                } else {
                    this.k = j;
                }
                this.e.compareAndSet(-9223372036854775807L, 0L);
                qt7Var = null;
                z = true;
                d50Var = d50Var2;
            }
            long j2 = this.k;
            a4bVar.getClass();
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            alf.f(z2);
            a4bVar.c = j2;
            if (this.i) {
                c50 c50Var3 = new c50(q14Var.h);
                this.g = c50Var3;
                this.h = i(q14Var, qt7Var, c50Var3.a(d50Var), d50Var2, a4bVar);
            }
            e50 e50Var = new e50();
            e50Var.a = 0L;
            f50 a = e50Var.a();
            this.g.b(a);
            this.h.b(a);
            this.j = false;
            this.i = true;
            if (z) {
                this.g.j();
                this.h.h();
            }
        }
        p();
        return h50.a;
    }

    public final ByteBuffer k() {
        if (this.g.f()) {
            return this.g.d();
        }
        return l();
    }

    public final ByteBuffer l() {
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.c;
            bf3 bf3Var = (bf3) concurrentLinkedQueue.peek();
            if (bf3Var != null) {
                boolean isEndOfStream = bf3Var.isEndOfStream();
                this.j = isEndOfStream;
                ConcurrentLinkedQueue concurrentLinkedQueue2 = this.b;
                if (isEndOfStream) {
                    bf3 bf3Var2 = (bf3) concurrentLinkedQueue.remove();
                    bf3Var2.clear();
                    bf3Var2.e = 0L;
                    concurrentLinkedQueue2.add(bf3Var2);
                    return h50.a;
                }
                ByteBuffer byteBuffer = bf3Var.c;
                byteBuffer.getClass();
                if (byteBuffer.hasRemaining()) {
                    return byteBuffer;
                }
                bf3 bf3Var3 = (bf3) concurrentLinkedQueue.remove();
                bf3Var3.clear();
                bf3Var3.e = 0L;
                concurrentLinkedQueue2.add(bf3Var3);
            } else {
                return h50.a;
            }
        }
    }

    public final boolean m() {
        if (this.i) {
            if (this.c.isEmpty()) {
                if (!this.h.f() || this.h.e()) {
                    if (this.g.f() && !this.g.e()) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final boolean n() {
        if (!this.j && this.d.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean o() {
        if (this.m) {
            return true;
        }
        if (m() || !this.d.isEmpty()) {
            return false;
        }
        if (this.k != -9223372036854775807L) {
            return this.l;
        }
        return this.j;
    }

    public final void p() {
        if (!this.n && o()) {
            LinkedHashMap linkedHashMap = re3.a;
            synchronized (re3.class) {
            }
            this.n = true;
        }
    }
}
