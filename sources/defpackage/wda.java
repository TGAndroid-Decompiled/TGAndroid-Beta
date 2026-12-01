package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class wda implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final dea b;

    public wda(dea deaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = deaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.y0(this.a.country);
    }
}
