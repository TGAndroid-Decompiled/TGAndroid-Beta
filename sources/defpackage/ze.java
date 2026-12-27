package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class ze implements krd {
    public final byte a;
    public final Object b;

    public ze(Object obj, byte b) {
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
                return ord.I.o();
            case 3:
                return ((yk8) obj).W;
            case 4:
                return ((fud) obj).f.a.a();
        }
    }

    @Override
    public final ColorFilter b() {
        byte b = this.a;
        return ord.p3;
    }

    @Override
    public final Paint c(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return ord.W0(str);
            case 3:
                return ord.W0(str);
            case 4:
                return ((fud) this.b).f.a.c(str);
        }
    }

    @Override
    public final era d() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            default:
                return ord.X;
            case 4:
                ktd ktdVar = ((fud) this.b).f.a;
                if (ktdVar != null) {
                    return ktdVar.c;
                }
                return ord.X;
        }
    }

    @Override
    public final boolean e() {
        byte b = this.a;
        return pxa.B0;
    }

    @Override
    public final int f(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((df) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((rx1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((fud) obj).f.a.h(i);
            default:
                return ((wde) obj).I(i);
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
                return ((fud) this.b).f.a.g();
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
                yk8 yk8Var = (yk8) obj;
                if (str.equals("drawableMsgIn")) {
                    return yk8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return yk8Var.y;
                }
                krd krdVar = yk8Var.s;
                if (krdVar != null) {
                    return krdVar.getDrawable(str);
                }
                return ord.R0(str);
            case 4:
                jud judVar = ((fud) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return judVar.W;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return judVar.X;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return judVar.Y;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return judVar.Z;
                }
                ktd ktdVar = judVar.a;
                if (ktdVar != null) {
                    return ktdVar.getDrawable(str);
                }
                return ord.R0(str);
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
                return ((df) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((rx1) obj).getThemedColor(i);
            case 3:
                yk8 yk8Var = (yk8) obj;
                SparseIntArray sparseIntArray = yk8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                krd krdVar = yk8Var.s;
                if (krdVar != null) {
                    return krdVar.h(i);
                }
                return ord.v0(null, i, false);
            case 4:
                return ((fud) obj).f.a.h(i);
            default:
                return ((wde) obj).I(i);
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
                return ((df) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((rx1) obj).getThemedColor(i);
            case 3:
                return h(i);
            case 4:
                return ((fud) obj).f.a.j(i);
            default:
                return ((wde) obj).I(i);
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
