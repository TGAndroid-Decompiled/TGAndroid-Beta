package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class wz1 extends yfc {
    public final xz1 l1;

    public wz1(xz1 xz1Var, Context context, e eVar, mgc mgcVar, ayb aybVar) {
        super(context, eVar, mgcVar, aybVar);
        this.l1 = xz1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ChatActivityEnterView chatActivityEnterView = this.l1.a;
        if (chatActivityEnterView.P3 == this) {
            chatActivityEnterView.P3 = null;
        }
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.k(false);
        }
    }
}
