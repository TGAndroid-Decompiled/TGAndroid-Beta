package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public class ww5 implements krd {
    public final byte a;
    public Object b;
    public Object c;

    public ww5(krd krdVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = krdVar;
        k();
    }

    @Override
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return ord.I.o();
            case 1:
                return true;
        }
    }

    @Override
    public final ColorFilter b() {
        switch (this.a) {
            case 0:
                return ord.p3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter == null) {
                    PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    this.b = porterDuffColorFilter2;
                    return porterDuffColorFilter2;
                }
                return porterDuffColorFilter;
            default:
                krd krdVar = (krd) this.c;
                if (krdVar == null) {
                    return ord.p3;
                }
                return krdVar.b();
        }
    }

    @Override
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
                return ord.W0(str);
            case 1:
                return ((ua3) this.c).c(str);
            default:
                krd krdVar = (krd) this.c;
                if (krdVar == null) {
                    return ord.W0(str);
                }
                return krdVar.c(str);
        }
    }

    @Override
    public era d() {
        switch (this.a) {
            case 0:
                return ord.X;
            case 1:
                return ((ua3) this.c).d();
            default:
                return ord.M0((krd) this.c);
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return pxa.B0;
    }

    @Override
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return h(i);
            default:
                krd krdVar = (krd) this.c;
                if (krdVar == null) {
                    return ord.v0(null, i, false);
                }
                return krdVar.f(i);
        }
    }

    @Override
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                krd krdVar = (krd) this.c;
                if (krdVar == null) {
                    return ord.X.e();
                }
                return krdVar.g();
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                krd krdVar = (krd) this.c;
                if (krdVar == null) {
                    return ord.R0(str);
                }
                return krdVar.getDrawable(str);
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
                return ord.t0(i);
            case 1:
                if (i == ord.A8) {
                    return -14145495;
                }
                if (i != ord.y8) {
                    if (i == ord.b5) {
                        return -14737633;
                    }
                    if (i == ord.d5) {
                        return -592138;
                    }
                    if (i == ord.l5) {
                        return -8553091;
                    }
                    if (i == ord.tf) {
                        return -16777216;
                    }
                    if (i == ord.wf) {
                        return -1610612736;
                    }
                    if (i == ord.zf || i == ord.Df || i == ord.yf) {
                        return -9539985;
                    }
                    if (i != ord.A6) {
                        int i2 = ord.vi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == ord.c6) {
                            return 536870911;
                        }
                        if (i != ord.oi && i != ord.ni && i != ord.pi) {
                            if (i == ord.qi) {
                                return 352321535;
                            }
                            if (i != ord.vf && i != i2) {
                                if (i == ord.uf) {
                                    return 780633991;
                                }
                                if (i == ord.U6) {
                                    return -15921907;
                                }
                                ua3 ua3Var = (ua3) this.c;
                                if (ua3Var != null) {
                                    return ua3Var.h(i);
                                }
                                return ord.v0(null, i, false);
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
                krd krdVar = (krd) this.c;
                if (krdVar == null) {
                    return ord.v0(null, i, false);
                }
                return krdVar.h(i);
        }
    }

    @Override
    public final void i(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                krd krdVar = (krd) this.c;
                if (krdVar != null) {
                    krdVar.i(i, i2);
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
                krd krdVar = (krd) this.c;
                if (krdVar == null) {
                    return ord.v0(null, i, false);
                }
                return krdVar.j(i);
        }
    }

    public ww5() {
        this.a = (byte) 0;
    }

    public ww5(ua3 ua3Var) {
        this.a = (byte) 1;
        this.c = ua3Var;
    }

    public void k() {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }
}
