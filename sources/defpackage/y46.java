package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class y46 extends gw1 {
    public final j56 Yd;

    public y46(j56 j56Var) {
        super(null);
        this.Yd = j56Var;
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
    public final yxb getResourceProvider() {
        return this.Yd.r1;
    }

    @Override
    public final TLRPC.User h() {
        return dlc.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
