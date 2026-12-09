package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class zd implements iwb {
    public final byte a;
    public final Object b;

    public zd(Object obj, byte b) {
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
                return nwb.I.o();
            case 3:
                return ((bc8) obj).T;
            case 4:
                return ((zyb) obj).f.a.b();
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
                nwb.q(f, f2, i, i2);
                return;
            case 4:
                eyb eybVar = ((zyb) this.b).f.a;
                if (eybVar != null) {
                    eybVar.c(f, f2, i, i2);
                    return;
                } else {
                    nwb.q(f, f2, i, i2);
                    return;
                }
        }
    }

    @Override
    public final ColorFilter d() {
        byte b = this.a;
        return nwb.v3;
    }

    @Override
    public final Paint e(String str) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            default:
                return nwb.U0(str);
            case 3:
                return nwb.U0(str);
            case 4:
                return ((zyb) this.b).f.a.e(str);
        }
    }

    @Override
    public final boolean f() {
        byte b = this.a;
        return bna.C0;
    }

    @Override
    public final int g(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((de) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((kw1) obj).getThemedColor(i);
            case 3:
                return j(i);
            case 4:
                return ((zyb) obj).f.a.j(i);
            default:
                return ((bic) obj).I(i);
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
                bc8 bc8Var = (bc8) obj;
                if (str.equals("drawableMsgIn")) {
                    return bc8Var.x;
                }
                if (str.equals("drawableMsgInSelected")) {
                    return bc8Var.y;
                }
                iwb iwbVar = bc8Var.s;
                if (iwbVar != null) {
                    return iwbVar.getDrawable(str);
                }
                return nwb.Q0(str);
            case 4:
                dzb dzbVar = ((zyb) obj).f;
                if (str.equals("drawableMsgOut")) {
                    return dzbVar.T;
                }
                if (str.equals("drawableMsgOutSelected")) {
                    return dzbVar.U;
                }
                if (str.equals("drawableMsgOutMedia")) {
                    return dzbVar.V;
                }
                if (str.equals("drawableMsgOutMediaSelected")) {
                    return dzbVar.W;
                }
                eyb eybVar = dzbVar.a;
                if (eybVar != null) {
                    return eybVar.getDrawable(str);
                }
                return nwb.Q0(str);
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
                return ((zyb) this.b).f.a.h();
            default:
                return false;
        }
    }

    @Override
    public final iwb i() {
        byte b = this.a;
        return this;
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
                return ((kw1) obj).getThemedColor(i);
            case 3:
                bc8 bc8Var = (bc8) obj;
                SparseIntArray sparseIntArray = bc8Var.w;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                if (indexOfKey >= 0) {
                    return sparseIntArray.valueAt(indexOfKey);
                }
                iwb iwbVar = bc8Var.s;
                if (iwbVar != null) {
                    return iwbVar.j(i);
                }
                return nwb.x0(null, i, false);
            case 4:
                return ((zyb) obj).f.a.j(i);
            default:
                return ((bic) obj).I(i);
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
                return ((de) obj).f(i);
            case 1:
                return ((e) obj).getThemedColor(i);
            case 2:
                return ((kw1) obj).getThemedColor(i);
            case 3:
                return j(i);
            case 4:
                return ((zyb) obj).f.a.l(i);
            default:
                return ((bic) obj).I(i);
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
