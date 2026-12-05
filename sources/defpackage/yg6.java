package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class yg6 implements roa {
    public final gh6 a;

    public yg6(gh6 gh6Var) {
        this.a = gh6Var;
    }

    @Override
    public final void W() {
        int Y;
        boolean z;
        gh6 gh6Var = this.a;
        zg6 zg6Var = gh6Var.R0;
        if (zg6Var == null) {
            Y = 0;
        } else {
            Y = zg6Var.Y(8);
        }
        gh6Var.S0.setText(ag6.G(Y, "LocationStories", new Object[0]));
        wg6 wg6Var = gh6Var.Q;
        if (Y > 0) {
            z = true;
        } else {
            z = false;
        }
        if (wg6Var.a0 != z) {
            wg6Var.a0 = z;
            wg6Var.f();
            gh6Var.R.A0(0, pl.M(200.0f), null);
        }
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final td9 e() {
        return this.a.R;
    }

    @Override
    public final TLRPC.Chat f() {
        return null;
    }

    @Override
    public final boolean g(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override
    public final boolean u() {
        return true;
    }

    @Override
    public final void K() {
    }
}
