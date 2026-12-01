package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;
public final class wda implements View.OnClickListener {
    public final qz1 a;
    public final TLRPC.TL_authorization b;
    public final zda c;

    public wda(zda zdaVar, qz1 qz1Var, TLRPC.TL_authorization tL_authorization) {
        this.c = zdaVar;
        this.a = qz1Var;
        this.b = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        Switch r3 = (Switch) this.a.f;
        r3.c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.z0();
    }
}
