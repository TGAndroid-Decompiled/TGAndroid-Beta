package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class wp6 implements q0b {
    public final eq6 a;

    public wp6(eq6 eq6Var) {
        this.a = eq6Var;
    }

    @Override
    public final void c0() {
        int X;
        boolean z;
        eq6 eq6Var = this.a;
        xp6 xp6Var = eq6Var.U0;
        if (xp6Var == null) {
            X = 0;
        } else {
            X = xp6Var.X(8);
        }
        eq6Var.V0.setText(xo6.G(X, "LocationStories", new Object[0]));
        up6 up6Var = eq6Var.T;
        if (X > 0) {
            z = true;
        } else {
            z = false;
        }
        if (up6Var.d0 != z) {
            up6Var.d0 = z;
            up6Var.f();
            eq6Var.U.C0(0, cn.M(200.0f), null);
        }
    }

    @Override
    public final uo9 d() {
        return this.a.U;
    }

    @Override
    public final TLRPC.Chat e() {
        return null;
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final boolean h(TLRPC.ChatParticipant chatParticipant, boolean z, boolean z2, View view) {
        return false;
    }

    @Override
    public final boolean x() {
        return true;
    }

    @Override
    public final void N() {
    }
}
