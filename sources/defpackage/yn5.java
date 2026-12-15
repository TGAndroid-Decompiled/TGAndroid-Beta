package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class yn5 implements u1a {
    public final int a;
    public final co5 b;
    public int c = -1;

    public yn5(co5 co5Var, int i) {
        this.b = co5Var;
        this.a = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    @Override
    public final void b() {
        int i = this.c;
        co5 co5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                co5Var.F();
                return;
            } else if (i != -3) {
                co5Var.F();
                co5Var.M[i].C();
                return;
            } else {
                return;
            }
        }
        co5Var.b();
        throw new IOException(go4.x("Unable to bind a sample queue to TrackGroup with MIME type ", co5Var.Z.a(this.a).d[0].t, "."));
    }

    public final void c() {
        boolean z;
        if (this.c == -1) {
            z = true;
        } else {
            z = false;
        }
        a7f.f(z);
        co5 co5Var = this.b;
        co5Var.b();
        co5Var.b0.getClass();
        int[] iArr = co5Var.b0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (co5Var.a0.contains(co5Var.Z.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = co5Var.e0;
            if (!zArr[i2]) {
                zArr[i2] = true;
            }
            i2 = -2;
        }
        this.c = i2;
    }

    public final boolean d() {
        int i = this.c;
        if (i != -1 && i != -3 && i != -2) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean j() {
        if (this.c != -3) {
            if (d()) {
                int i = this.c;
                co5 co5Var = this.b;
                if (co5Var.D() || !co5Var.M[i].A(co5Var.k0)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final int o(long j) {
        Object next;
        Object obj;
        if (d()) {
            int i = this.c;
            co5 co5Var = this.b;
            if (!co5Var.D()) {
                bo5 bo5Var = co5Var.M[i];
                int x = bo5Var.x(j, co5Var.k0);
                ArrayList arrayList = co5Var.E;
                if (arrayList != null) {
                    if (!arrayList.isEmpty()) {
                        obj = o40.h(1, arrayList);
                    }
                    obj = null;
                } else {
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        do {
                            next = it.next();
                        } while (it.hasNext());
                        obj = next;
                    }
                    obj = null;
                }
                cn5 cn5Var = (cn5) obj;
                if (cn5Var != null && !cn5Var.h()) {
                    x = Math.min(x, cn5Var.g(i) - bo5Var.v());
                }
                bo5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int t(oq4 oq4Var, nc3 nc3Var, int i) {
        fs4 fs4Var;
        if (this.c == -3) {
            nc3Var.addFlag(4);
            return -4;
        }
        if (d()) {
            int i2 = this.c;
            co5 co5Var = this.b;
            ArrayList arrayList = co5Var.E;
            if (!co5Var.D()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((cn5) arrayList.get(i4)).w;
                        int length = co5Var.M.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (co5Var.e0[i6] && co5Var.M[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    gmc.Y(0, i4, arrayList);
                    cn5 cn5Var = (cn5) arrayList.get(0);
                    fs4 fs4Var2 = cn5Var.d;
                    if (!fs4Var2.equals(co5Var.X)) {
                        co5Var.w.i(co5Var.b, fs4Var2, cn5Var.e, cn5Var.f, cn5Var.h);
                    }
                    co5Var.X = fs4Var2;
                }
                if (arrayList.isEmpty() || ((cn5) arrayList.get(0)).h()) {
                    int F = co5Var.M[i2].F(oq4Var, nc3Var, i, co5Var.k0);
                    if (F == -5) {
                        fs4 fs4Var3 = (fs4) oq4Var.c;
                        fs4Var3.getClass();
                        if (i2 == co5Var.S) {
                            int b = v0f.b(co5Var.M[i2].E());
                            while (i3 < arrayList.size() && ((cn5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                fs4Var = ((cn5) arrayList.get(i3)).d;
                            } else {
                                fs4Var = co5Var.W;
                                fs4Var.getClass();
                            }
                            fs4Var3 = fs4Var3.d(fs4Var);
                        }
                        oq4Var.c = fs4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
