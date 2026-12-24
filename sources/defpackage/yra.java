package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;
public final class yra implements View.OnClickListener {
    public final h22 a;
    public final TLRPC.TL_authorization b;
    public final bsa c;

    public yra(bsa bsaVar, h22 h22Var, TLRPC.TL_authorization tL_authorization) {
        this.c = bsaVar;
        this.a = h22Var;
        this.b = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        Switch r3 = (Switch) this.a.f;
        r3.c(!r3.h, true);
        this.b.encrypted_requests_disabled = !r3.h;
        this.c.A0();
    }
}
