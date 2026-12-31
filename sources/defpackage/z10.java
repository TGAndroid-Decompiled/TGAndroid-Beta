package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.ListIterator;
public final class z10 {
    public final g40 c;
    public boolean e;
    public boolean f;
    public boolean h;
    public int i;
    public final ArrayList a = new ArrayList();
    public final ya3 b = new ya3();
    public h40 d = h40.e;
    public ByteBuffer g = l40.a;

    public z10(hsi hsiVar, wd9 wd9Var) {
        this.c = new g40(wd9Var);
    }

    public final ByteBuffer a() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ya3 ya3Var = this.b;
        boolean z5 = false;
        if (this.f) {
            z = true;
        } else {
            if (!this.e) {
                try {
                    ya3Var.d(this.d);
                    this.e = true;
                } catch (k40 e) {
                    throw b94.b(e, "Error while configuring mixer");
                }
            }
            this.f = true;
            ListIterator listIterator = this.a.listIterator();
            while (listIterator.hasNext()) {
                y10 y10Var = (y10) listIterator.next();
                if (y10Var.b == -1) {
                    b20 b20Var = y10Var.a;
                    if (b20Var.m) {
                        listIterator.remove();
                        this.i--;
                    } else {
                        try {
                            b20Var.j();
                            long j = b20Var.e.get();
                            if (j == -9223372036854775807L) {
                                this.f = false;
                            } else if (j == Long.MIN_VALUE) {
                                y10Var.b = Integer.MIN_VALUE;
                                this.i--;
                            } else {
                                y10Var.b = ya3Var.a(b20Var.a, j);
                            }
                        } catch (k40 e2) {
                            throw b94.b(e2, "Unhandled format while adding source " + y10Var.b);
                        }
                    }
                }
            }
            z = this.f;
        }
        if (!z) {
            return l40.a;
        }
        if (!this.b.f()) {
            ListIterator listIterator2 = this.a.listIterator();
            while (listIterator2.hasNext()) {
                y10 y10Var2 = (y10) listIterator2.next();
                int i = y10Var2.b;
                ya3 ya3Var2 = this.b;
                ya3Var2.c();
                if (ya3Var2.a.indexOfKey(i) >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                b20 b20Var2 = y10Var2.a;
                if (!z2) {
                    z3 = b20Var2.m;
                } else if (b20Var2.o()) {
                    ya3 ya3Var3 = this.b;
                    ya3Var3.c();
                    long j2 = ya3Var3.j;
                    SparseArray sparseArray = ya3Var3.a;
                    String str = pjf.a;
                    if (sparseArray.indexOfKey(i) >= 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    a7i.p("Source not found.", z4);
                    ya3Var3.j = Math.max(j2, ((xa3) sparseArray.get(i)).a);
                    ya3Var3.a.delete(i);
                    LinkedHashMap linkedHashMap = y93.a;
                    synchronized (y93.class) {
                    }
                    if (!ya3Var3.k && ya3Var3.f()) {
                        y93.c();
                        ya3Var3.k = true;
                    }
                    y10Var2.b = Integer.MIN_VALUE;
                    this.i--;
                    z3 = b20Var2.m;
                } else {
                    z3 = false;
                }
                if (z3) {
                    listIterator2.remove();
                }
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                y10 y10Var3 = (y10) obj;
                int i3 = y10Var3.b;
                try {
                    this.b.g(i3, y10Var3.a.j());
                } catch (k40 e3) {
                    throw b94.b(e3, "AudioGraphInput (sourceId=" + i3 + ") reconfiguration");
                }
            }
        }
        if (!this.g.hasRemaining()) {
            this.g = this.b.e();
        }
        ByteBuffer byteBuffer = this.g;
        if (this.c.f()) {
            if (!this.g.hasRemaining() && this.i == 0 && this.b.f()) {
                z5 = true;
            }
            g40 g40Var = this.c;
            if (z5) {
                g40Var.h();
            } else {
                g40Var.i(this.g);
            }
            byteBuffer = this.c.d();
        }
        byteBuffer.position();
        byteBuffer.remaining();
        y93.b();
        if (b() && !this.h) {
            y93.c();
            this.h = true;
        }
        return byteBuffer;
    }

    public final boolean b() {
        boolean z;
        if (!this.g.hasRemaining() && this.i == 0 && this.b.f()) {
            z = true;
        } else {
            z = false;
        }
        g40 g40Var = this.c;
        if (g40Var.f()) {
            z = g40Var.e();
        }
        if (z && !this.h) {
            y93.c();
            this.h = true;
        }
        return z;
    }

    public final b20 c(tw3 tw3Var, qq4 qq4Var) {
        boolean z;
        if (qq4Var.Q != -1) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        try {
            b20 b20Var = new b20(this.d, tw3Var, qq4Var);
            if (Objects.equals(this.d, h40.e)) {
                h40 h40Var = b20Var.a;
                this.d = h40Var;
                this.c.a(h40Var);
                g40 g40Var = this.c;
                i40 i40Var = new i40((byte) 0);
                i40Var.a = 0L;
                g40Var.b(i40Var.a());
                LinkedHashMap linkedHashMap = y93.a;
                synchronized (y93.class) {
                }
            }
            this.a.add(new y10(b20Var));
            this.i++;
            y93.b();
            return b20Var;
        } catch (k40 e) {
            throw b94.b(e, "Error while registering input " + this.a.size());
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        x10 x10Var = new x10((byte) 0);
        Iterator it = arrayList.iterator();
        it.getClass();
        ey5 ey5Var = new ey5(it, x10Var);
        while (ey5Var.hasNext()) {
            b20 b20Var = ((y10) ey5Var.next()).a;
            a7i.q(!b20Var.m);
            b20Var.g.j();
            b20Var.h.j();
            b20Var.d.clear();
            b20Var.b.clear();
            b20Var.c.clear();
            b20Var.m = true;
            LinkedHashMap linkedHashMap = y93.a;
            synchronized (y93.class) {
            }
        }
        this.a.clear();
        ya3 ya3Var = this.b;
        ya3Var.a.clear();
        ya3Var.b = 0;
        h40 h40Var = h40.e;
        ya3Var.c = h40Var;
        ya3Var.d = -1;
        ya3Var.e = new wa3[0];
        ya3Var.f = -9223372036854775807L;
        ya3Var.g = -1L;
        ya3Var.h = 0L;
        ya3Var.i = Long.MAX_VALUE;
        ya3Var.j = 0L;
        ya3Var.k = false;
        y93.c();
        this.c.j();
        this.i = 0;
        this.g = l40.a;
        this.d = h40Var;
        this.h = false;
        y93.c();
    }
}
