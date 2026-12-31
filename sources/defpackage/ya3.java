package defpackage;

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
public final class ya3 {
    public int b;
    public long h;
    public long j;
    public boolean k;
    public final SparseArray a = new SparseArray();
    public h40 c = h40.e;
    public int d = -1;
    public wa3[] e = new wa3[0];
    public long f = -9223372036854775807L;
    public long g = -1;
    public long i = Long.MAX_VALUE;

    public final int a(h40 h40Var, long j) {
        c();
        c();
        h40 h40Var2 = this.c;
        if (h40Var.a == h40Var2.a && s1h.a(h40Var) && s1h.a(h40Var2)) {
            long s = pjf.s(h40Var.a, j - this.f);
            int i = this.b;
            this.b = i + 1;
            this.a.append(i, new xa3(this, h40Var, lj1.a(h40Var.b, this.c.b), s));
            LinkedHashMap linkedHashMap = y93.a;
            synchronized (y93.class) {
            }
            return i;
        }
        h40 h40Var3 = this.c;
        throw new k40("Can not add source. MixerFormat=" + h40Var3, h40Var);
    }

    public final wa3 b(long j) {
        ByteBuffer order = ByteBuffer.allocateDirect(this.d * this.c.d).order(ByteOrder.nativeOrder());
        order.mark();
        return new wa3(order, j, j + this.d);
    }

    public final void c() {
        a7i.p("Audio mixer is not configured.", !this.c.equals(h40.e));
    }

    public final void d(h40 h40Var) {
        a7i.p("Audio mixer already configured.", this.c.equals(h40.e));
        if (s1h.a(h40Var)) {
            this.c = h40Var;
            this.d = (500 * h40Var.a) / 1000;
            this.f = 0L;
            LinkedHashMap linkedHashMap = y93.a;
            synchronized (y93.class) {
            }
            this.e = new wa3[]{b(0L), b(this.d)};
            this.g = Math.min(this.i, this.h + this.d);
            return;
        }
        throw new k40("Can not mix to this AudioFormat.", h40Var);
    }

    public final ByteBuffer e() {
        c();
        if (f()) {
            return l40.a;
        }
        long j = this.i;
        if (this.a.size() == 0) {
            j = Math.min(j, this.j);
        }
        for (int i = 0; i < this.a.size(); i++) {
            j = Math.min(j, ((xa3) this.a.valueAt(i)).a);
        }
        if (j <= this.h) {
            return l40.a;
        }
        wa3 wa3Var = this.e[0];
        long min = Math.min(j, wa3Var.b);
        ByteBuffer duplicate = ((ByteBuffer) wa3Var.c).duplicate();
        duplicate.position(((int) (this.h - wa3Var.a)) * this.c.d).limit(((int) (min - wa3Var.a)) * this.c.d);
        ByteBuffer order = duplicate.slice().order(ByteOrder.nativeOrder());
        if (min == wa3Var.b) {
            wa3[] wa3VarArr = this.e;
            wa3 wa3Var2 = wa3VarArr[1];
            wa3VarArr[0] = wa3Var2;
            wa3VarArr[1] = b(wa3Var2.b);
        }
        this.h = min;
        this.g = Math.min(this.i, min + this.d);
        order.remaining();
        LinkedHashMap linkedHashMap = y93.a;
        synchronized (y93.class) {
        }
        if (!this.k && f()) {
            y93.c();
            this.k = true;
        }
        return order;
    }

    public final boolean f() {
        c();
        long j = this.h;
        if (j < this.i) {
            if (j < this.j || this.a.size() != 0) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void g(int i, ByteBuffer byteBuffer) {
        boolean z;
        boolean z2;
        long j;
        c();
        if (byteBuffer.hasRemaining()) {
            SparseArray sparseArray = this.a;
            String str = pjf.a;
            if (sparseArray.indexOfKey(i) >= 0) {
                z = true;
            } else {
                z = false;
            }
            a7i.p("Source not found.", z);
            xa3 xa3Var = (xa3) sparseArray.get(i);
            if (xa3Var.a < this.g) {
                long min = Math.min(xa3Var.a + (byteBuffer.remaining() / xa3Var.b.d), this.g);
                if (xa3Var.c.d) {
                    xa3Var.a(min, byteBuffer);
                    return;
                }
                long j2 = xa3Var.a;
                long j3 = this.h;
                if (j2 < j3) {
                    xa3Var.a(Math.min(min, j3), byteBuffer);
                    if (xa3Var.a == min) {
                        return;
                    }
                }
                wa3[] wa3VarArr = this.e;
                int length = wa3VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    wa3 wa3Var = wa3VarArr[i2];
                    long j4 = xa3Var.a;
                    if (j4 >= wa3Var.b) {
                        j = min;
                    } else {
                        int i3 = ((int) (j4 - wa3Var.a)) * this.c.d;
                        ByteBuffer byteBuffer2 = (ByteBuffer) wa3Var.c;
                        byteBuffer2.position(byteBuffer2.position() + i3);
                        long min2 = Math.min(min, wa3Var.b);
                        ByteBuffer byteBuffer3 = (ByteBuffer) wa3Var.c;
                        h40 h40Var = this.c;
                        if (min2 >= xa3Var.a) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        a7i.f(z2);
                        h40 h40Var2 = xa3Var.b;
                        lj1 lj1Var = xa3Var.c;
                        xa3Var.d.getClass();
                        j = min;
                        s1h.c(byteBuffer, h40Var2, byteBuffer3, h40Var, lj1Var, (int) (min2 - xa3Var.a), true);
                        xa3Var.a = min2;
                        ((ByteBuffer) wa3Var.c).reset();
                        if (xa3Var.a == j) {
                            break;
                        }
                    }
                    i2++;
                    min = j;
                }
                LinkedHashMap linkedHashMap = y93.a;
                synchronized (y93.class) {
                }
            }
        }
    }
}
