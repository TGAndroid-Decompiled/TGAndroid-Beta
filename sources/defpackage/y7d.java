package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class y7d extends d6 {
    public final byte a;
    public final e b;

    public y7d(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                e8d e8dVar = (e8d) eVar;
                if (i == -1) {
                    e8dVar.finishFragment();
                    return;
                } else if (i == 2) {
                    Activity parentActivity = e8dVar.getParentActivity();
                    i2 = ((e) e8dVar).currentAccount;
                    s4d.P0(i2, e8dVar.getResourceProvider(), parentActivity);
                    return;
                } else if (i == 3) {
                    e8dVar.u0();
                    return;
                } else {
                    return;
                }
            default:
                ji2 ji2Var = (ji2) eVar;
                if (i == -1) {
                    if (ji2Var.h0(true)) {
                        ji2Var.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    ji2Var.z0();
                    return;
                } else {
                    return;
                }
        }
    }
}
