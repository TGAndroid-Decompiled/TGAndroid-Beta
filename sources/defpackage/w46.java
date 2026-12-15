package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class w46 extends gw1 {
    public final h56 Yd;

    public w46(h56 h56Var) {
        super(null);
        this.Yd = h56Var;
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
    public final rxb getResourceProvider() {
        return this.Yd.r1;
    }

    @Override
    public final TLRPC.User h() {
        return wkc.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
