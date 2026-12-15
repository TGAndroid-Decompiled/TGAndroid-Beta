package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class zd implements yxb {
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
                return cyb.I.o();
            case 3:
                return ((xc8) obj).T;
            case 4:
                return ((s0c) obj).f.a.a();
        }
    }

    @Override
    public final ColorFilter b() {
        byte b = this.a;
        return cyb.p3;
    }

    @Override
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return cyb.U0(str);
            case 3:
                return cyb.U0(str);
            case 4:
                return ((s0c) this.b).f.a.c(str);
        }
    }

    @Override
    public final vha d() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            default:
                return cyb.X;
            case 4:
                yzb yzbVar = ((s0c) this.b).f.a;
                if (yzbVar != null) {
                    return yzbVar.c;
                }
                return cyb.X;
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return goa.C0;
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
                return ((s0c) obj).f.a.i(i);
            default:
                return ((rjc) obj).I(i);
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
                return ((s0c) this.b).f.a.g();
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
                xc8 xc8Var = (xc8) obj;
                if (str.equals("drawableMsgIn")) {
                    return xc8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return xc8Var.y;
                }
                yxb yxbVar = xc8Var.s;
                if (yxbVar != null) {
                    return yxbVar.getDrawable(str);
                }
                return cyb.P0(str);
            case 4:
                w0c w0cVar = ((s0c) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return w0cVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return w0cVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return w0cVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return w0cVar.W;
                }
                yzb yzbVar = w0cVar.a;
                if (yzbVar != null) {
                    return yzbVar.getDrawable(str);
                }
                return cyb.P0(str);
            default:
                return null;
        }
    }

    @Override
    public final yxb h() {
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
                xc8 xc8Var = (xc8) obj;
                SparseIntArray sparseIntArray = xc8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                yxb yxbVar = xc8Var.s;
                if (yxbVar != null) {
                    return yxbVar.i(i);
                }
                return cyb.v0(null, i, false);
            case 4:
                return ((s0c) obj).f.a.i(i);
            default:
                return ((rjc) obj).I(i);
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
                return ((s0c) obj).f.a.k(i);
            default:
                return ((rjc) obj).I(i);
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
