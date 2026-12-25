package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xe6 implements rp7 {
    public final mc6 a;
    public final boolean[] b;
    public final Bundle c;
    public final TLRPC.ChatInvite d;
    public final LaunchActivity e;

    public xe6(LaunchActivity launchActivity, mc6 mc6Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = mc6Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            el.r0((e) y50.g(1, launchActivity.h0), null, uo6.M0(2131748717, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void f(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        wx1 wx1Var = new wx1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            wx1Var.g6 = chatInvite;
        }
        ((ActionBarLayout) this.e.O()).S(wx1Var);
    }
}
