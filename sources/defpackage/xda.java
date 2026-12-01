package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class xda implements View.OnLongClickListener {
    public final TLRPC.TL_authorization a;
    public final dea b;

    public xda(dea deaVar, TLRPC.TL_authorization tL_authorization) {
        this.b = deaVar;
        this.a = tL_authorization;
    }

    @Override
    public final boolean onLongClick(View view) {
        this.b.y0(this.a.country);
        return true;
    }
}
