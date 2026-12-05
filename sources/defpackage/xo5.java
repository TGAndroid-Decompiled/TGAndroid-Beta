package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public class xo5 implements hvb {
    public final byte a;
    public Object b;
    public Object c;

    public xo5(hvb hvbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = hvbVar;
        a();
    }

    @Override
    public final boolean b() {
        switch (this.a) {
            case 0:
            default:
                return lvb.I.o();
            case 1:
                return true;
        }
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                lvb.q(f, f2, i, i2);
                return;
            default:
                hvb hvbVar = (hvb) this.c;
                if (hvbVar == null) {
                    lvb.q(f, f2, i, i2);
                    return;
                } else {
                    hvbVar.c(f, f2, i, i2);
                    return;
                }
        }
    }

    @Override
    public final ColorFilter d() {
        switch (this.a) {
            case 0:
                return lvb.v3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter == null) {
                    PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    this.b = porterDuffColorFilter2;
                    return porterDuffColorFilter2;
                }
                return porterDuffColorFilter;
            default:
                hvb hvbVar = (hvb) this.c;
                if (hvbVar == null) {
                    return lvb.v3;
                }
                return hvbVar.d();
        }
    }

    @Override
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
                return lvb.T0(str);
            case 1:
                return ((w73) this.c).e(str);
            default:
                hvb hvbVar = (hvb) this.c;
                if (hvbVar == null) {
                    return lvb.T0(str);
                }
                return hvbVar.e(str);
        }
    }

    @Override
    public final boolean f() {
        byte b = this.a;
        return tla.C0;
    }

    @Override
    public final int g(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return i(i);
            default:
                hvb hvbVar = (hvb) this.c;
                if (hvbVar == null) {
                    return lvb.w0(null, i, false);
                }
                return hvbVar.g(i);
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                hvb hvbVar = (hvb) this.c;
                if (hvbVar == null) {
                    return lvb.P0(str);
                }
                return hvbVar.getDrawable(str);
        }
    }

    @Override
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                hvb hvbVar = (hvb) this.c;
                if (hvbVar == null) {
                    return lvb.b1();
                }
                return hvbVar.h();
        }
    }

    @Override
    public final int i(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                return lvb.u0(i);
            case 1:
                if (i == lvb.G8) {
                    return -14145495;
                }
                if (i != lvb.E8) {
                    if (i == lvb.h5) {
                        return -14737633;
                    }
                    if (i == lvb.j5) {
                        return -592138;
                    }
                    if (i == lvb.r5) {
                        return -8553091;
                    }
                    if (i == lvb.zf) {
                        return -16777216;
                    }
                    if (i == lvb.Cf) {
                        return -1610612736;
                    }
                    if (i == lvb.Ff || i == lvb.Jf || i == lvb.Ef) {
                        return -9539985;
                    }
                    if (i != lvb.G6) {
                        int i2 = lvb.Di;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == lvb.i6) {
                            return 536870911;
                        }
                        if (i != lvb.wi && i != lvb.vi && i != lvb.xi) {
                            if (i == lvb.yi) {
                                return 352321535;
                            }
                            if (i != lvb.Bf && i != i2) {
                                if (i == lvb.Af) {
                                    return 780633991;
                                }
                                if (i == lvb.a7) {
                                    return -15921907;
                                }
                                w73 w73Var = (w73) this.c;
                                if (w73Var != null) {
                                    return w73Var.i(i);
                                }
                                return lvb.w0(null, i, false);
                            }
                            return -7895161;
                        }
                    }
                }
                return -1;
            default:
                SparseIntArray sparseIntArray2 = (SparseIntArray) this.b;
                int indexOfKey2 = sparseIntArray2.indexOfKey(i);
                if (indexOfKey2 >= 0) {
                    return sparseIntArray2.valueAt(indexOfKey2);
                }
                hvb hvbVar = (hvb) this.c;
                if (hvbVar == null) {
                    return lvb.w0(null, i, false);
                }
                return hvbVar.i(i);
        }
    }

    @Override
    public final void j(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                hvb hvbVar = (hvb) this.c;
                if (hvbVar != null) {
                    hvbVar.j(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final int k(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return i(i);
            default:
                hvb hvbVar = (hvb) this.c;
                if (hvbVar == null) {
                    return lvb.w0(null, i, false);
                }
                return hvbVar.k(i);
        }
    }

    public xo5() {
        this.a = (byte) 0;
    }

    public xo5(w73 w73Var) {
        this.a = (byte) 1;
        this.c = w73Var;
    }

    public void a() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
