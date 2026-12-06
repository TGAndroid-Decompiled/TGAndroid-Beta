package defpackage;

import android.location.Location;
import org.telegram.tgnet.TLRPC;
public final class x57 implements rea {
    public final g67 a;

    public x57(g67 g67Var) {
        this.a = g67Var;
    }

    @Override
    public final void L() {
        this.a.Q();
    }

    @Override
    public final void O(Location location) {
        g67 g67Var = this.a;
        TLRPC.User user = g67Var.x0;
        if (user != null && user.bot_inline_geo) {
            g67Var.A0 = location;
            g67Var.T(true, user, g67Var.s0, "");
        }
    }
}
