package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class yd implements ewb {
    public final byte a;
    public final Object b;

    public yd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return jwb.I.o();
            case 3:
                return ((sb8) obj).T;
            case 4:
                return ((vyb) obj).f.a.b();
        }
    }

    @Override
    public final void c(float f, float f2, int i, int i2) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            default:
                jwb.q(f, f2, i, i2);
                return;
            case 4:
                ayb aybVar = ((vyb) this.b).f.a;
                if (aybVar != null) {
                    aybVar.c(f, f2, i, i2);
                    return;
                } else {
                    jwb.q(f, f2, i, i2);
                    return;
                }
        }
    }

    @Override
    public final ColorFilter d() {
        byte b = this.a;
        return jwb.v3;
    }

    @Override
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return jwb.U0(str);
            case 3:
                return jwb.U0(str);
            case 4:
                return ((vyb) this.b).f.a.e(str);
        }
    }

    @Override
    public final boolean f() {
        byte b = this.a;
        return uma.C0;
    }

    @Override
    public final int g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ce) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((hw1) obj).getThemedColor(i);
            case 3:
                return j(i);
            case 4:
                return ((vyb) obj).f.a.j(i);
            default:
                return ((rhc) obj).I(i);
        }
    }

    @Override
    public final Drawable getDrawable(String str) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return null;
            case 3:
                sb8 sb8Var = (sb8) obj;
                if (str.equals("drawableMsgIn")) {
                    return sb8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return sb8Var.y;
                }
                ewb ewbVar = sb8Var.s;
                if (ewbVar != null) {
                    return ewbVar.getDrawable(str);
                }
                return jwb.Q0(str);
            case 4:
                zyb zybVar = ((vyb) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return zybVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return zybVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return zybVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return zybVar.W;
                }
                ayb aybVar = zybVar.a;
                if (aybVar != null) {
                    return aybVar.getDrawable(str);
                }
                return jwb.Q0(str);
            default:
                return null;
        }
    }

    @Override
    public final boolean h() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((vyb) this.b).f.a.h();
            default:
                return false;
        }
    }

    @Override
    public final ewb i() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int j(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ce) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((hw1) obj).getThemedColor(i);
            case 3:
                sb8 sb8Var = (sb8) obj;
                SparseIntArray sparseIntArray = sb8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                ewb ewbVar = sb8Var.s;
                if (ewbVar != null) {
                    return ewbVar.j(i);
                }
                return jwb.x0(null, i, false);
            case 4:
                return ((vyb) obj).f.a.j(i);
            default:
                return ((rhc) obj).I(i);
        }
    }

    @Override
    public final void k(int i, int i2) {
        byte b = this.a;
    }

    @Override
    public final int l(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ce) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((hw1) obj).getThemedColor(i);
            case 3:
                return j(i);
            case 4:
                return ((vyb) obj).f.a.l(i);
            default:
                return ((rhc) obj).I(i);
        }
    }

    private final void a(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }

    private final void n(int i, int i2) {
    }

    private final void o(int i, int i2) {
    }

    private final void p(int i, int i2) {
    }

    private final void q(int i, int i2) {
    }
}
