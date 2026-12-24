package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class zd implements k0c {
    public final byte a;
    public final Object b;

    public zd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
            case 1:
            case 2:
            default:
                return p0c.I.o();
            case 3:
                return ((oe8) obj).T;
            case 4:
                return ((g3c) obj).f.a.a();
        }
    }

    @Override
    public final ColorFilter b() {
        byte b = this.a;
        return p0c.p3;
    }

    @Override
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return p0c.V0(str);
            case 3:
                return p0c.V0(str);
            case 4:
                return ((g3c) this.b).f.a.c(str);
        }
    }

    @Override
    public final uja d() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            default:
                return p0c.X;
            case 4:
                l2c l2cVar = ((g3c) this.b).f.a;
                if (l2cVar != null) {
                    return l2cVar.c;
                }
                return p0c.X;
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return hqa.B0;
    }

    @Override
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((de) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((zv1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((g3c) obj).f.a.h(i);
            default:
                return ((jmc) obj).I(i);
        }
    }

    @Override
    public final boolean g() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
                return ((g3c) this.b).f.a.g();
            default:
                return false;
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
                oe8 oe8Var = (oe8) obj;
                if (str.equals("drawableMsgIn")) {
                    return oe8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return oe8Var.y;
                }
                k0c k0cVar = oe8Var.s;
                if (k0cVar != null) {
                    return k0cVar.getDrawable(str);
                }
                return p0c.Q0(str);
            case 4:
                k3c k3cVar = ((g3c) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return k3cVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return k3cVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return k3cVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return k3cVar.W;
                }
                l2c l2cVar = k3cVar.a;
                if (l2cVar != null) {
                    return l2cVar.getDrawable(str);
                }
                return p0c.Q0(str);
            default:
                return null;
        }
    }

    @Override
    public final int h(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((de) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((zv1) obj).getThemedColor(i);
            case 3:
                oe8 oe8Var = (oe8) obj;
                SparseIntArray sparseIntArray = oe8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                k0c k0cVar = oe8Var.s;
                if (k0cVar != null) {
                    return k0cVar.h(i);
                }
                return p0c.v0(null, i, false);
            case 4:
                return ((g3c) obj).f.a.h(i);
            default:
                return ((jmc) obj).I(i);
        }
    }

    @Override
    public final void i(int i, int i2) {
        byte b = this.a;
    }

    @Override
    public final int j(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((de) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((zv1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((g3c) obj).f.a.j(i);
            default:
                return ((jmc) obj).I(i);
        }
    }

    private final void k(int i, int i2) {
    }

    private final void l(int i, int i2) {
    }

    private final void m(int i, int i2) {
    }

    private final void n(int i, int i2) {
    }

    private final void o(int i, int i2) {
    }

    private final void p(int i, int i2) {
    }
}
