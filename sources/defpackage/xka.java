package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SessionsActivity;
public final class xka implements bc1 {
    public TLObject a = null;
    public TLRPC.TL_error b = null;
    public final SessionsActivity c;

    public xka(SessionsActivity sessionsActivity) {
        this.c = sessionsActivity;
    }

    @Override
    public final void D(String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof isb) {
            isb isbVar = (isb) tLObject;
            boolean z = isbVar.password_pending;
            SessionsActivity sessionsActivity = this.c;
            if (z) {
                sessionsActivity.e.add(0, isbVar);
                sessionsActivity.Y = 4;
                sessionsActivity.x0(false);
            } else {
                sessionsActivity.d.add(0, isbVar);
            }
            sessionsActivity.z0();
            sessionsActivity.a.f();
            sessionsActivity.r.m(0L, this.a, 11);
        } else if (this.b != null) {
            nm.h3(new wka(this, (byte) 0));
        }
    }

    @Override
    public final boolean T(String str, ub1 ub1Var) {
        this.a = null;
        this.b = null;
        nm.i3(new uka(this, str, ub1Var, (byte) 1), 750L);
        return true;
    }

    @Override
    public final String q0() {
        return null;
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void N0(yp7 yp7Var) {
    }
}
