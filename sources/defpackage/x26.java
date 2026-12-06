package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class x26 extends gw1 {
    public final i36 Vd;

    public x26(i36 i36Var) {
        super(null);
        this.Vd = i36Var;
    }

    @Override
    public final boolean X7() {
        return false;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final Activity getParentActivity() {
        return ul.X(this.Vd.getContext());
    }

    @Override
    public final nvb getResourceProvider() {
        return this.Vd.q1;
    }

    @Override
    public final TLRPC.User i() {
        return uic.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
