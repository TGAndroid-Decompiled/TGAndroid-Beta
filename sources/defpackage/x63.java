package defpackage;

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;
public final class x63 extends DataSetObserver {
    public final byte a;
    public final Object b;

    public x63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xmb xmbVar = (xmb) obj;
                xmbVar.a = true;
                xmbVar.notifyDataSetChanged();
                return;
            case 1:
                gc6 gc6Var = (gc6) obj;
                if (gc6Var.P.isShowing()) {
                    gc6Var.g();
                    return;
                }
                return;
            case 2:
                xy8 xy8Var = (xy8) obj;
                ProfileActivity profileActivity = xy8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                xy8Var.a(false);
                xy8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        ul.f3(new dk8(xy8Var, (byte) 19), 500L);
                        return;
                    } else {
                        xy8Var.c();
                        return;
                    }
                }
                return;
            default:
                ((cqc) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xmb xmbVar = (xmb) obj;
                xmbVar.a = false;
                xmbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((gc6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((cqc) obj).f();
                return;
        }
    }
}
