package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class xu0 implements cxc {
    public final ef a;
    public final Context b;
    public final int c;
    public final long d;
    public final TLRPC.TL_messages_preparedInlineMessage e;
    public final z6c f;
    public final ww0 g;
    public final o h;

    public xu0(ef efVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, z6c z6cVar, ww0 ww0Var, o oVar) {
        this.a = efVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = z6cVar;
        this.g = ww0Var;
        this.h = oVar;
    }

    @Override
    public final void a(Object obj) {
        this.a.dismiss();
        new hv0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
