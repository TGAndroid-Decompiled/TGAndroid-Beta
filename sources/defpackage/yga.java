package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class yga implements View.OnClickListener {
    public final TLRPC.TL_authorization a;
    public final fha b;

    public yga(fha fhaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = fhaVar;
        this.a = tL_authorization;
    }

    @Override
    public final void onClick(View view) {
        this.b.y0(this.a.country);
    }
}
