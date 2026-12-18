package defpackage;

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
public final class x10 implements ng5 {
    public final c40 a;
    public final ConcurrentLinkedQueue b;
    public final ConcurrentLinkedQueue c;
    public final ConcurrentLinkedQueue d;
    public final AtomicLong e;
    public final m2b f;
    public b40 g;
    public b40 h;
    public boolean i;
    public boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public boolean n;

    public x10(c40 c40Var, j04 j04Var, ew4 ew4Var) {
        boolean z;
        c40 c40Var2 = new c40(ew4Var);
        if (c40Var2.c == -1 || c40Var2.a == -1 || c40Var2.b == -1) {
            z = false;
        } else {
            z = true;
        }
        nif.e(c40Var2, z);
        this.b = new ConcurrentLinkedQueue();
        ByteBuffer order = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        for (int i = 0; i < 10; i++) {
            xd3 xd3Var = new xd3(2, 0);
            xd3Var.c = order;
            this.b.add(xd3Var);
        }
        this.c = new ConcurrentLinkedQueue();
        this.d = new ConcurrentLinkedQueue();
        ?? obj = new Object();
        c40 c40Var3 = c40.e;
        obj.d = c40Var3;
        obj.e = c40Var3;
        obj.b = -9223372036854775807L;
        obj.c = -9223372036854775807L;
        ByteBuffer byteBuffer = g40.a;
        obj.f = byteBuffer;
        obj.g = byteBuffer;
        obj.h = byteBuffer;
        this.f = obj;
        b40 b40Var = new b40(j04Var.h);
        this.g = b40Var;
        c40 a = b40Var.a(c40Var2);
        b40 b40Var2 = this.g;
        e40 e40Var = e40.d;
        b40Var2.b(e40Var);
        b40 i2 = i(j04Var, ew4Var.m, a, c40Var, obj);
        this.h = i2;
        i2.b(e40Var);
        c40 c40Var4 = this.h.d;
        this.a = c40Var4;
        nif.e(c40Var4, c40Var4.c == 2);
        this.e = new AtomicLong(-9223372036854775807L);
        this.k = -9223372036854775807L;
    }

    public static b40 i(j04 j04Var, es7 es7Var, c40 c40Var, c40 c40Var2, m2b m2bVar) {
        int i;
        ?? nz5Var = new nz5(4);
        nz5Var.c(m2bVar);
        j04Var.getClass();
        nz5Var.d(j04Var.f.a);
        int i2 = c40Var2.a;
        int i3 = c40Var2.b;
        if (i2 != -1) {
            boolean z = false;
            v5b v5bVar = new v5b(false);
            if (i2 == -1 || i2 > 0) {
                z = true;
            }
            nif.f(z);
            v5bVar.c = i2;
            nz5Var.c(v5bVar);
        }
        if (i3 == 1 || i3 == 2) {
            sk1 sk1Var = new sk1();
            SparseArray sparseArray = (SparseArray) sk1Var.j;
            tk1 a = tk1.a(1, i3);
            sparseArray.put(a.a, a);
            tk1 a2 = tk1.a(2, i3);
            sparseArray.put(a2.a, a2);
            nz5Var.c(sk1Var);
        }
        b40 b40Var = new b40(nz5Var.g());
        c40 a3 = b40Var.a(c40Var);
        if ((i2 != -1 && i2 != a3.a) || ((i3 != -1 && i3 != a3.b) || ((i = c40Var2.c) != -1 && i != a3.c))) {
            throw new f40("Audio can not be modified to match downstream format", c40Var);
        }
        return b40Var;
    }

    @Override
    public final Surface a() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final xd3 b() {
        nif.q(!this.m);
        if (!this.d.isEmpty()) {
            return null;
        }
        return (xd3) this.b.peek();
    }

    @Override
    public final void c(j04 j04Var, long j, ew4 ew4Var, boolean z) {
        boolean z2 = true;
        nif.q(!this.m);
        if (ew4Var == null) {
            if (j == -9223372036854775807L) {
                z2 = false;
            }
            nif.p("Could not generate silent audio because duration is unknown.", z2);
        } else {
            nif.q(ns7.i(ew4Var.t));
            c40 c40Var = new c40(ew4Var);
            if (c40Var.c == -1 || c40Var.a == -1 || c40Var.b == -1) {
                z2 = false;
            }
            nif.p(c40Var, z2);
        }
        this.d.add(new w10(j04Var, j, ew4Var, z));
    }

    @Override
    public final int d() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int e(Bitmap bitmap, gx2 gx2Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void f() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean g() {
        nif.q(!this.m);
        nif.q(this.d.isEmpty());
        xd3 xd3Var = (xd3) this.b.remove();
        this.c.add(xd3Var);
        this.e.compareAndSet(-9223372036854775807L, xd3Var.e);
        LinkedHashMap linkedHashMap = nd3.a;
        synchronized (nd3.class) {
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
        es7 es7Var;
        boolean z;
        c40 c40Var;
        boolean z2;
        nif.q(!this.m);
        if (!this.i) {
            d = g40.a;
        } else {
            if (this.g.f()) {
                b40 b40Var = this.g;
                while (true) {
                    ByteBuffer l = l();
                    if (!l.hasRemaining()) {
                        if (n()) {
                            b40Var.h();
                        }
                    } else {
                        b40Var.i(l);
                        if (l.hasRemaining()) {
                            break;
                        }
                    }
                }
            }
            if (!this.h.f()) {
                d = k();
            } else {
                b40 b40Var2 = this.h;
                while (true) {
                    ByteBuffer k = k();
                    if (!k.hasRemaining()) {
                        if (this.g.f()) {
                            n = this.g.e();
                        } else {
                            n = n();
                        }
                        if (n) {
                            b40Var2.h();
                        }
                    } else {
                        b40Var2.i(k);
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
            LinkedHashMap linkedHashMap = nd3.a;
            synchronized (nd3.class) {
            }
            return d;
        }
        if (!m() && !this.d.isEmpty()) {
            m2b m2bVar = this.f;
            c40 c40Var2 = this.a;
            w10 w10Var = (w10) this.d.poll();
            w10Var.getClass();
            long j = w10Var.b;
            j04 j04Var = w10Var.a;
            this.l = w10Var.d;
            ew4 ew4Var = w10Var.c;
            if (ew4Var != null) {
                this.k = j;
                c40Var = new c40(ew4Var);
                es7Var = ew4Var.m;
                z = false;
            } else {
                if (j04Var.f.a.isEmpty()) {
                    this.k = j04Var.b(j);
                } else {
                    this.k = j;
                }
                this.e.compareAndSet(-9223372036854775807L, 0L);
                es7Var = null;
                z = true;
                c40Var = c40Var2;
            }
            long j2 = this.k;
            m2bVar.getClass();
            if (j2 < 0 && j2 != -9223372036854775807L) {
                z2 = false;
            } else {
                z2 = true;
            }
            nif.f(z2);
            m2bVar.c = j2;
            if (this.i) {
                b40 b40Var3 = new b40(j04Var.h);
                this.g = b40Var3;
                this.h = i(j04Var, es7Var, b40Var3.a(c40Var), c40Var2, m2bVar);
            }
            d40 d40Var = new d40();
            d40Var.a = 0L;
            e40 a = d40Var.a();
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
        return g40.a;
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
            xd3 xd3Var = (xd3) concurrentLinkedQueue.peek();
            if (xd3Var != null) {
                boolean isEndOfStream = xd3Var.isEndOfStream();
                this.j = isEndOfStream;
                ConcurrentLinkedQueue concurrentLinkedQueue2 = this.b;
                if (isEndOfStream) {
                    xd3 xd3Var2 = (xd3) concurrentLinkedQueue.remove();
                    xd3Var2.clear();
                    xd3Var2.e = 0L;
                    concurrentLinkedQueue2.add(xd3Var2);
                    return g40.a;
                }
                ByteBuffer byteBuffer = xd3Var.c;
                byteBuffer.getClass();
                if (byteBuffer.hasRemaining()) {
                    return byteBuffer;
                }
                xd3 xd3Var3 = (xd3) concurrentLinkedQueue.remove();
                xd3Var3.clear();
                xd3Var3.e = 0L;
                concurrentLinkedQueue2.add(xd3Var3);
            } else {
                return g40.a;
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
            LinkedHashMap linkedHashMap = nd3.a;
            synchronized (nd3.class) {
            }
            this.n = true;
        }
    }
}
