package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class zd implements rxb {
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
                return vxb.I.o();
            case 3:
                return ((uc8) obj).T;
            case 4:
                return ((l0c) obj).f.a.a();
        }
    }

    @Override
    public final ColorFilter b() {
        byte b = this.a;
        return vxb.p3;
    }

    @Override
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return vxb.U0(str);
            case 3:
                return vxb.U0(str);
            case 4:
                return ((l0c) this.b).f.a.c(str);
        }
    }

    @Override
    public final sha d() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            default:
                return vxb.X;
            case 4:
                rzb rzbVar = ((l0c) this.b).f.a;
                if (rzbVar != null) {
                    return rzbVar.c;
                }
                return vxb.X;
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return doa.C0;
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
                return ((gw1) obj).getThemedColor(i);
            case 3:
                return i(i);
            case 4:
                return ((l0c) obj).f.a.i(i);
            default:
                return ((kjc) obj).I(i);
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
                return ((l0c) this.b).f.a.g();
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
                uc8 uc8Var = (uc8) obj;
                if (str.equals("drawableMsgIn")) {
                    return uc8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return uc8Var.y;
                }
                rxb rxbVar = uc8Var.s;
                if (rxbVar != null) {
                    return rxbVar.getDrawable(str);
                }
                return vxb.P0(str);
            case 4:
                p0c p0cVar = ((l0c) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return p0cVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return p0cVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return p0cVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return p0cVar.W;
                }
                rzb rzbVar = p0cVar.a;
                if (rzbVar != null) {
                    return rzbVar.getDrawable(str);
                }
                return vxb.P0(str);
            default:
                return null;
        }
    }

    @Override
    public final rxb h() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int i(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((de) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((gw1) obj).getThemedColor(i);
            case 3:
                uc8 uc8Var = (uc8) obj;
                SparseIntArray sparseIntArray = uc8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                rxb rxbVar = uc8Var.s;
                if (rxbVar != null) {
                    return rxbVar.i(i);
                }
                return vxb.v0(null, i, false);
            case 4:
                return ((l0c) obj).f.a.i(i);
            default:
                return ((kjc) obj).I(i);
        }
    }

    @Override
    public final void j(int i, int i2) {
        byte b = this.a;
    }

    @Override
    public final int k(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((de) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((gw1) obj).getThemedColor(i);
            case 3:
                return i(i);
            case 4:
                return ((l0c) obj).f.a.k(i);
            default:
                return ((kjc) obj).I(i);
        }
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

    private final void q(int i, int i2) {
    }
}
