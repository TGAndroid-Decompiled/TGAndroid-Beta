package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class vw5 implements View.OnClickListener {
    public final byte a;
    public final TLRPC.User b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final sd9 h;

    public vw5(sd9 sd9Var, TLRPC.User user, String str, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.h = sd9Var;
        this.b = user;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }

    @Override
    public final void onClick(View view) {
        int i;
        hvb hvbVar;
        byte b = this.a;
        sd9 sd9Var = this.h;
        switch (b) {
            case 0:
                gx5 gx5Var = ((bx5) sd9Var).c;
                crb.b(gx5Var.getContext(), gx5Var.a, -gx5Var.W1, this.b, this.c, this.d, this.e, this.f, gx5Var.H0);
                return;
            case 1:
                ProfileActivity profileActivity = ((my8) sd9Var).e;
                Activity parentActivity = profileActivity.getParentActivity();
                i = ((e) profileActivity).currentAccount;
                long a = profileActivity.a();
                hvbVar = ((e) profileActivity).resourceProvider;
                crb.b(parentActivity, i, a, this.b, this.c, this.d, this.e, this.f, hvbVar);
                return;
            default:
                bqa bqaVar = ((poa) sd9Var).f;
                crb.b(bqaVar.getContext(), bqaVar.y1.getCurrentAccount(), bqaVar.m1, this.b, this.c, this.d, this.e, this.f, bqaVar.I1);
                return;
        }
    }
}
