package defpackage;

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;
public final class w93 extends DataSetObserver {
    public final byte a;
    public final Object b;

    public w93(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pzb pzbVar = (pzb) obj;
                pzbVar.a = true;
                pzbVar.notifyDataSetChanged();
                return;
            case 1:
                yk6 yk6Var = (yk6) obj;
                if (yk6Var.S.isShowing()) {
                    yk6Var.g();
                    return;
                }
                return;
            case 2:
                i99 i99Var = (i99) obj;
                ProfileActivity profileActivity = i99Var.n;
                int realCount = profileActivity.r0.getRealCount();
                if (profileActivity.E0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.Q.I) {
                    profileActivity.E0 = (byte) 1;
                }
                i99Var.a(false);
                i99Var.b(1.0f);
                if (profileActivity.u0 != null) {
                    if (profileActivity.W0.y()) {
                        cn.h3(new h99(i99Var, (byte) 0), 500L);
                        return;
                    } else {
                        i99Var.c();
                        return;
                    }
                }
                return;
            default:
                ((j5d) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pzb pzbVar = (pzb) obj;
                pzbVar.a = false;
                pzbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((yk6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((j5d) obj).f();
                return;
        }
    }
}
