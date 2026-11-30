package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public class xm5 implements trb {
    public final byte a;
    public Object b;
    public Object c;

    public xm5(trb trbVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = trbVar;
        k();
    }

    @Override
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return xrb.I.o();
            case 1:
                return true;
        }
    }

    @Override
    public final void b(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                xrb.q(f, f2, i, i2);
                return;
            default:
                trb trbVar = (trb) this.c;
                if (trbVar == null) {
                    xrb.q(f, f2, i, i2);
                    return;
                } else {
                    trbVar.b(f, f2, i, i2);
                    return;
                }
        }
    }

    @Override
    public final ColorFilter c() {
        switch (this.a) {
            case 0:
                return xrb.v3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter == null) {
                    PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    this.b = porterDuffColorFilter2;
                    return porterDuffColorFilter2;
                }
                return porterDuffColorFilter;
            default:
                trb trbVar = (trb) this.c;
                if (trbVar == null) {
                    return xrb.v3;
                }
                return trbVar.c();
        }
    }

    @Override
    public final Paint d(String str) {
        switch (this.a) {
            case 0:
                return xrb.T0(str);
            case 1:
                return ((j63) this.c).d(str);
            default:
                trb trbVar = (trb) this.c;
                if (trbVar == null) {
                    return xrb.T0(str);
                }
                return trbVar.d(str);
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return qia.D0;
    }

    @Override
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return h(i);
            default:
                trb trbVar = (trb) this.c;
                if (trbVar == null) {
                    return xrb.w0(null, i, false);
                }
                return trbVar.f(i);
        }
    }

    @Override
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                trb trbVar = (trb) this.c;
                if (trbVar == null) {
                    return xrb.b1();
                }
                return trbVar.g();
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                trb trbVar = (trb) this.c;
                if (trbVar == null) {
                    return xrb.P0(str);
                }
                return trbVar.getDrawable(str);
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) this.b;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                return xrb.u0(i);
            case 1:
                if (i == xrb.G8) {
                    return -14145495;
                }
                if (i != xrb.E8) {
                    if (i == xrb.h5) {
                        return -14737633;
                    }
                    if (i == xrb.j5) {
                        return -592138;
                    }
                    if (i == xrb.r5) {
                        return -8553091;
                    }
                    if (i == xrb.zf) {
                        return -16777216;
                    }
                    if (i == xrb.Cf) {
                        return -1610612736;
                    }
                    if (i == xrb.Ff || i == xrb.Jf || i == xrb.Ef) {
                        return -9539985;
                    }
                    if (i != xrb.G6) {
                        int i2 = xrb.Di;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == xrb.i6) {
                            return 536870911;
                        }
                        if (i != xrb.wi && i != xrb.vi && i != xrb.xi) {
                            if (i == xrb.yi) {
                                return 352321535;
                            }
                            if (i != xrb.Bf && i != i2) {
                                if (i == xrb.Af) {
                                    return 780633991;
                                }
                                if (i == xrb.a7) {
                                    return -15921907;
                                }
                                j63 j63Var = (j63) this.c;
                                if (j63Var != null) {
                                    return j63Var.h(i);
                                }
                                return xrb.w0(null, i, false);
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
                trb trbVar = (trb) this.c;
                if (trbVar == null) {
                    return xrb.w0(null, i, false);
                }
                return trbVar.h(i);
        }
    }

    @Override
    public final void i(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                trb trbVar = (trb) this.c;
                if (trbVar != null) {
                    trbVar.i(i, i2);
                    return;
                }
                return;
        }
    }

    @Override
    public final int j(int i) {
        switch (this.a) {
            case 0:
                return ((SparseIntArray) this.b).get(i);
            case 1:
                return h(i);
            default:
                trb trbVar = (trb) this.c;
                if (trbVar == null) {
                    return xrb.w0(null, i, false);
                }
                return trbVar.j(i);
        }
    }

    public xm5() {
        this.a = (byte) 0;
    }

    public xm5(j63 j63Var) {
        this.a = (byte) 1;
        this.c = j63Var;
    }

    public void k() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
