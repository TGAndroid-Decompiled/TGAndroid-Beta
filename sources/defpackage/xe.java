package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class xe implements wue {
    public final byte a;
    public final Object b;

    public xe(Object obj, byte b) {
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
                return ave.I.o();
            case 3:
                return ((w98) obj).W;
            case 4:
                return ((hxe) obj).f.a.a();
        }
    }

    @Override
    public final ColorFilter b() {
        byte b = this.a;
        return ave.p3;
    }

    @Override
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return ave.W0(str);
            case 3:
                return ave.W0(str);
            case 4:
                return ((hxe) this.b).f.a.c(str);
        }
    }

    @Override
    public final oca d() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            default:
                return ave.X;
            case 4:
                wwe wweVar = ((hxe) this.b).f.a;
                if (wweVar != null) {
                    return wweVar.c;
                }
                return ave.X;
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return oia.B0;
    }

    @Override
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((bf) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((wu1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((hxe) obj).f.a.h(i);
            default:
                return ((kgf) obj).I(i);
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
                return ((hxe) this.b).f.a.g();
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
                w98 w98Var = (w98) obj;
                if (str.equals("drawableMsgIn")) {
                    return w98Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return w98Var.y;
                }
                wue wueVar = w98Var.s;
                if (wueVar != null) {
                    return wueVar.getDrawable(str);
                }
                return ave.R0(str);
            case 4:
                kxe kxeVar = ((hxe) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return kxeVar.W;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return kxeVar.X;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return kxeVar.Y;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return kxeVar.Z;
                }
                wwe wweVar = kxeVar.a;
                if (wweVar != null) {
                    return wweVar.getDrawable(str);
                }
                return ave.R0(str);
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
                return ((bf) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((wu1) obj).getThemedColor(i);
            case 3:
                w98 w98Var = (w98) obj;
                SparseIntArray sparseIntArray = w98Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                wue wueVar = w98Var.s;
                if (wueVar != null) {
                    return wueVar.h(i);
                }
                return ave.v0(null, i, false);
            case 4:
                return ((hxe) obj).f.a.h(i);
            default:
                return ((kgf) obj).I(i);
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
                return ((bf) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((wu1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((hxe) obj).f.a.j(i);
            default:
                return ((kgf) obj).I(i);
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
