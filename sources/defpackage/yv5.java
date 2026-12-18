package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
public class yv5 implements f6c {
    public final byte a;
    public Object b;
    public Object c;

    public yv5(f6c f6cVar) {
        this.a = (byte) 2;
        this.b = new SparseIntArray();
        this.c = f6cVar;
        l();
    }

    @Override
    public final boolean a() {
        switch (this.a) {
            case 0:
            default:
                return j6c.I.o();
            case 1:
                return true;
        }
    }

    @Override
    public final ColorFilter b() {
        switch (this.a) {
            case 0:
                return j6c.p3;
            case 1:
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) this.b;
                if (porterDuffColorFilter == null) {
                    PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
                    this.b = porterDuffColorFilter2;
                    return porterDuffColorFilter2;
                }
                return porterDuffColorFilter;
            default:
                f6c f6cVar = (f6c) this.c;
                if (f6cVar == null) {
                    return j6c.p3;
                }
                return f6cVar.b();
        }
    }

    @Override
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
                return j6c.U0(str);
            case 1:
                return ((y93) this.c).c(str);
            default:
                f6c f6cVar = (f6c) this.c;
                if (f6cVar == null) {
                    return j6c.U0(str);
                }
                return f6cVar.c(str);
        }
    }

    @Override
    public final vpa d() {
        switch (this.a) {
            case 0:
                return j6c.X;
            case 1:
                return ((y93) this.c).d();
            default:
                return j6c.L0((f6c) this.c);
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return hwa.C0;
    }

    @Override
    public final int f(int i) {
        switch (this.a) {
            case 0:
            case 1:
                return i(i);
            default:
                f6c f6cVar = (f6c) this.c;
                if (f6cVar == null) {
                    return j6c.v0(null, i, false);
                }
                return f6cVar.f(i);
        }
    }

    @Override
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
                return false;
            default:
                f6c f6cVar = (f6c) this.c;
                if (f6cVar == null) {
                    return j6c.X.e();
                }
                return f6cVar.g();
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        switch (this.a) {
            case 0:
            case 1:
                return null;
            default:
                f6c f6cVar = (f6c) this.c;
                if (f6cVar == null) {
                    return j6c.P0(str);
                }
                return f6cVar.getDrawable(str);
        }
    }

    @Override
    public final f6c h() {
        byte b = this.a;
        return this;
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
                return j6c.t0(i);
            case 1:
                if (i == j6c.A8) {
                    return -14145495;
                }
                if (i != j6c.y8) {
                    if (i == j6c.b5) {
                        return -14737633;
                    }
                    if (i == j6c.d5) {
                        return -592138;
                    }
                    if (i == j6c.l5) {
                        return -8553091;
                    }
                    if (i == j6c.tf) {
                        return -16777216;
                    }
                    if (i == j6c.wf) {
                        return -1610612736;
                    }
                    if (i == j6c.zf || i == j6c.Df || i == j6c.yf) {
                        return -9539985;
                    }
                    if (i != j6c.A6) {
                        int i2 = j6c.vi;
                        if (i == i2) {
                            return -11754001;
                        }
                        if (i == j6c.c6) {
                            return 536870911;
                        }
                        if (i != j6c.oi && i != j6c.ni && i != j6c.pi) {
                            if (i == j6c.qi) {
                                return 352321535;
                            }
                            if (i != j6c.vf && i != i2) {
                                if (i == j6c.uf) {
                                    return 780633991;
                                }
                                if (i == j6c.U6) {
                                    return -15921907;
                                }
                                y93 y93Var = (y93) this.c;
                                if (y93Var != null) {
                                    return y93Var.i(i);
                                }
                                return j6c.v0(null, i, false);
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
                f6c f6cVar = (f6c) this.c;
                if (f6cVar == null) {
                    return j6c.v0(null, i, false);
                }
                return f6cVar.i(i);
        }
    }

    @Override
    public final void j(int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
                return;
            default:
                f6c f6cVar = (f6c) this.c;
                if (f6cVar != null) {
                    f6cVar.j(i, i2);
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
                f6c f6cVar = (f6c) this.c;
                if (f6cVar == null) {
                    return j6c.v0(null, i, false);
                }
                return f6cVar.k(i);
        }
    }

    public yv5() {
        this.a = (byte) 0;
    }

    public yv5(y93 y93Var) {
        this.a = (byte) 1;
        this.c = y93Var;
    }

    public void l() {
    }

    private final void m(int i, int i2) {
    }

    private final void n(int i, int i2) {
    }
}
