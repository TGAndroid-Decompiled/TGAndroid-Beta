package defpackage;

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
public abstract class vva implements sb3 {
    public final li4 a;
    public final xb3[] e;
    public final zb3[] f;
    public int g;
    public int h;
    public xb3 i;
    public vb3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public uva p;
    public uva q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public vva(xb3[] xb3VarArr, zb3[] zb3VarArr) {
        this.e = xb3VarArr;
        this.g = xb3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = zb3VarArr;
        this.h = zb3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        li4 li4Var = new li4(this);
        this.a = li4Var;
        li4Var.start();
    }

    @Override
    public final void a(long j) {
        boolean z;
        synchronized (this.b) {
            if (this.g != this.e.length && !this.k) {
                z = false;
            } else {
                z = true;
            }
            wyh.q(z);
            this.n = j;
        }
    }

    @Override
    public final Object d() {
        boolean z;
        xb3 xb3Var;
        synchronized (this.b) {
            vb3 vb3Var = this.j;
            if (vb3Var == null) {
                if (this.i == null) {
                    z = true;
                } else {
                    z = false;
                }
                wyh.q(z);
                int i = this.g;
                if (i == 0) {
                    xb3Var = null;
                } else {
                    xb3[] xb3VarArr = this.e;
                    int i2 = i - 1;
                    this.g = i2;
                    xb3Var = xb3VarArr[i2];
                }
                this.i = xb3Var;
            } else {
                throw vb3Var;
            }
        }
        return xb3Var;
    }

    public xb3 f() {
        return new xb3(1, 0);
    }

    @Override
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            xb3 xb3Var = this.i;
            if (xb3Var != null) {
                n(xb3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((xb3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((zb3) this.d.removeFirst()).release();
            }
        }
    }

    public zb3 g() {
        return new SimpleDecoderOutputBuffer(new uu3(this, (byte) 20));
    }

    public vb3 h(Throwable th) {
        return new Exception("Unexpected decode error", th);
    }

    public abstract vb3 i(xb3 xb3Var, zb3 zb3Var, boolean z);

    public final boolean j() {
        vb3 h;
        boolean z;
        synchronized (this.b) {
            while (!this.l) {
                if (!this.c.isEmpty() && this.h > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    break;
                }
                this.b.wait();
            }
            if (this.l) {
                return false;
            }
            xb3 xb3Var = (xb3) this.c.removeFirst();
            zb3[] zb3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            zb3 zb3Var = zb3VarArr[i];
            boolean z2 = this.k;
            this.k = false;
            if (xb3Var.isEndOfStream()) {
                zb3Var.addFlag(4);
            } else {
                zb3Var.timeUs = xb3Var.e;
                if (xb3Var.isFirstSample()) {
                    zb3Var.addFlag(134217728);
                }
                if (!l(xb3Var.e)) {
                    zb3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(xb3Var, zb3Var, z2);
                } catch (OutOfMemoryError e) {
                    h = h(e);
                } catch (RuntimeException e2) {
                    h = h(e2);
                }
                if (h != null) {
                    synchronized (this.b) {
                        this.j = h;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                if (this.k) {
                    zb3Var.release();
                } else {
                    boolean z3 = zb3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z3) {
                        this.m = i2 + 1;
                        zb3Var.release();
                    } else {
                        zb3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(zb3Var);
                        uva uvaVar = this.p;
                        Executor executor = this.o;
                        if (uvaVar != null && executor != null) {
                            executor.execute(uvaVar);
                        }
                    }
                }
                n(xb3Var, true);
            }
            return true;
        }
    }

    @Override
    public final zb3 c() {
        synchronized (this.b) {
            vb3 vb3Var = this.j;
            if (vb3Var == null) {
                if (this.d.isEmpty()) {
                    return null;
                }
                return (zb3) this.d.removeFirst();
            }
            throw vb3Var;
        }
    }

    public final boolean l(long j) {
        boolean z;
        synchronized (this.b) {
            long j2 = this.n;
            if (j2 != -9223372036854775807L && j < j2) {
                z = false;
            } else {
                z = true;
            }
        }
        return z;
    }

    @Override
    public final void e(xb3 xb3Var) {
        boolean z;
        synchronized (this.b) {
            vb3 vb3Var = this.j;
            if (vb3Var == null) {
                if (xb3Var == this.i) {
                    z = true;
                } else {
                    z = false;
                }
                wyh.f(z);
                this.c.addLast(xb3Var);
                if (!this.c.isEmpty() && this.h > 0) {
                    this.b.notify();
                }
                this.i = null;
            } else {
                throw vb3Var;
            }
        }
    }

    public final void n(xb3 xb3Var, boolean z) {
        xb3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = xb3Var;
        uva uvaVar = this.q;
        Executor executor = this.o;
        if (z && uvaVar != null && executor != null) {
            executor.execute(uvaVar);
        }
    }

    public final void o(zb3 zb3Var) {
        synchronized (this.b) {
            zb3Var.clear();
            zb3[] zb3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            zb3VarArr[i] = zb3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    public final void p(final rb3 rb3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            this.p = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    rb3 rb3Var2 = rb3Var;
                    switch (b) {
                        case 0:
                            rb3Var2.a();
                            return;
                        default:
                            rb3Var2.b();
                            return;
                    }
                }
            };
            this.q = new Runnable() {
                @Override
                public final void run() {
                    byte b = r2;
                    rb3 rb3Var2 = rb3Var;
                    switch (b) {
                        case 0:
                            rb3Var2.a();
                            return;
                        default:
                            rb3Var2.b();
                            return;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        boolean z;
        int i2 = this.g;
        xb3[] xb3VarArr = this.e;
        if (i2 == xb3VarArr.length) {
            z = true;
        } else {
            z = false;
        }
        wyh.q(z);
        for (xb3 xb3Var : xb3VarArr) {
            xb3Var.b(i);
        }
    }

    @Override
    public void release() {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
