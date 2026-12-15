package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class zy5 implements View.OnClickListener {
    public final byte a;
    public final TLRPC.User b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final zf9 h;

    public zy5(zf9 zf9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = zf9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        rxb rxbVar;
        byte b = this.a;
        zf9 zf9Var = this.h;
        switch (b) {
            case 0:
                jz5 jz5Var = ((ez5) zf9Var).c;
                mtb.b(jz5Var.getContext(), jz5Var.a, -jz5Var.W1, this.b, this.c, this.d, this.e, this.f, jz5Var.H0);
                return;
            case 1:
                ProfileActivity profileActivity = ((v09) zf9Var).f;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                rxbVar = ((e) profileActivity).resourceProvider;
                mtb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, rxbVar);
                return;
            default:
                nsa nsaVar = ((yqa) zf9Var).f;
                mtb.b(nsaVar.getContext(), nsaVar.y1.getCurrentAccount(), nsaVar.m1, this.b, this.c, this.d, this.e, this.f, nsaVar.I1);
                return;
        }
    }
}
