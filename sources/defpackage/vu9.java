package defpackage;

import android.view.View;
import org.telegram.messenger.voip.VoIPService;
public final class vu9 implements te, lx7 {
    public final ev9 a;

    public vu9(ev9 ev9Var) {
        this.a = ev9Var;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        ut5 g = qbgVar.a.g(647);
        ev9 ev9Var = this.a;
        ev9Var.U = g;
        ev9Var.f.requestLayout();
        return qbg.b;
    }

    @Override
    public final void q(bf bfVar, int i) {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        this.a.dismiss();
        ws7.e().k(ws7.w2, new Object[0]);
    }
}
