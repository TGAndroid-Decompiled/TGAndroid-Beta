package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class z46 extends gw1 {
    public final k56 Yd;

    public z46(k56 k56Var) {
        super(null);
        this.Yd = k56Var;
    }

    @Override
    public final boolean U7() {
        return false;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final Activity getParentActivity() {
        return bm.X(this.Yd.getContext());
    }

    @Override
    public final ayb getResourceProvider() {
        return this.Yd.r1;
    }

    @Override
    public final TLRPC.User h() {
        return glc.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
