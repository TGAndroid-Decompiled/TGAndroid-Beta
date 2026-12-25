package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class yt5 implements caa {
    public final int a;
    public final cu5 b;
    public int c = -1;

    public yt5(cu5 cu5Var, int i) {
        this.b = cu5Var;
        this.a = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b() {
        boolean z;
        if (this.c == -1) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        cu5 cu5Var = this.b;
        cu5Var.g();
        cu5Var.e0.getClass();
        int[] iArr = cu5Var.e0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (cu5Var.d0.contains(cu5Var.c0.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = cu5Var.h0;
            if (!zArr[i2]) {
                zArr[i2] = true;
            }
            i2 = -2;
        }
        this.c = i2;
    }

    public final boolean c() {
        int i = this.c;
        if (i != -1 && i != -3 && i != -2) {
            return true;
        }
        return false;
    }

    @Override
    public final void g() {
        int i = this.c;
        cu5 cu5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                cu5Var.D();
                return;
            } else if (i != -3) {
                cu5Var.D();
                cu5Var.P[i].C();
                return;
            } else {
                return;
            }
        }
        cu5Var.g();
        throw new IOException(jz6.n("Unable to bind a sample queue to TrackGroup with MIME type ", cu5Var.c0.a(this.a).d[0].t, "."));
    }

    @Override
    public final boolean j() {
        if (this.c != -3) {
            if (c()) {
                int i = this.c;
                cu5 cu5Var = this.b;
                if (cu5Var.B() || !cu5Var.P[i].A(cu5Var.n0)) {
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
        if (c()) {
            int i = this.c;
            cu5 cu5Var = this.b;
            if (!cu5Var.B()) {
                bu5 bu5Var = cu5Var.P[i];
                int x = bu5Var.x(j, cu5Var.n0);
                ArrayList arrayList = cu5Var.H;
                if (arrayList != null) {
                    if (!arrayList.isEmpty()) {
                        obj = y50.g(1, arrayList);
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
                ct5 ct5Var = (ct5) obj;
                if (ct5Var != null && !ct5Var.g()) {
                    x = Math.min(x, ct5Var.f(i) - bu5Var.v());
                }
                bu5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int r(yi4 yi4Var, ze3 ze3Var, int i) {
        gx4 gx4Var;
        if (this.c == -3) {
            ze3Var.addFlag(4);
            return -4;
        }
        if (c()) {
            int i2 = this.c;
            cu5 cu5Var = this.b;
            ArrayList arrayList = cu5Var.H;
            if (!cu5Var.B()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((ct5) arrayList.get(i4)).w;
                        int length = cu5Var.P.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (cu5Var.h0[i6] && cu5Var.P[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    swc.d0(0, i4, arrayList);
                    ct5 ct5Var = (ct5) arrayList.get(0);
                    gx4 gx4Var2 = ct5Var.d;
                    if (!gx4Var2.equals(cu5Var.a0)) {
                        cu5Var.w.j(cu5Var.b, gx4Var2, ct5Var.e, ct5Var.f, ct5Var.h);
                    }
                    cu5Var.a0 = gx4Var2;
                }
                if (arrayList.isEmpty() || ((ct5) arrayList.get(0)).g()) {
                    int F = cu5Var.P[i2].F(yi4Var, ze3Var, i, cu5Var.n0);
                    if (F == -5) {
                        gx4 gx4Var3 = (gx4) yi4Var.c;
                        gx4Var3.getClass();
                        if (i2 == cu5Var.V) {
                            int b = hdf.b(cu5Var.P[i2].E());
                            while (i3 < arrayList.size() && ((ct5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                gx4Var = ((ct5) arrayList.get(i3)).d;
                            } else {
                                gx4Var = cu5Var.Z;
                                gx4Var.getClass();
                            }
                            gx4Var3 = gx4Var3.e(gx4Var);
                        }
                        yi4Var.c = gx4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
