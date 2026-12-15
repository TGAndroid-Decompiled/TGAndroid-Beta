package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yr1 extends aa2 {
    public final gw1 B0;

    public yr1(gw1 gw1Var, Context context, gw1 gw1Var2, boolean z, ayb aybVar) {
        super(context, gw1Var2, z, aybVar);
        this.B0 = gw1Var;
    }

    @Override
    public final boolean a() {
        boolean z;
        gw1 gw1Var = this.B0;
        if (!gw1Var.rb && !gw1Var.isInPreviewMode()) {
            z = ((e) gw1Var).inBubbleMode;
            if (!z && gw1Var.k0 != null && !gw1Var.H3) {
                if ((!gw1Var.g8() || gw1Var.x4) && !tlc.B(gw1Var.f)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean d() {
        gw1 gw1Var = this.B0;
        TLRPC.User user = gw1Var.f;
        if (user != null && user.linked_community_id != 0) {
            gw1Var.showDialog(new ir2(gw1Var, gw1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = gw1Var.e;
        if (chat != null && chat.linked_community_id != 0) {
            gw1Var.showDialog(new ir2(gw1Var, gw1Var.e.linked_community_id, null, null));
            return true;
        }
        return false;
    }

    @Override
    public final void f() {
        String str;
        gw1 gw1Var = this.B0;
        if (gw1Var.f8()) {
            str = "";
        } else {
            str = null;
        }
        gw1Var.ya(str);
    }

    @Override
    public final boolean o() {
        if (this.B0.g4 == 3) {
            return true;
        }
        return false;
    }
}
