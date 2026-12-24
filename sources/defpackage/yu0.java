package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class yu0 implements kyc {
    public final ef a;
    public final Context b;
    public final int c;
    public final long d;
    public final TLRPC.TL_messages_preparedInlineMessage e;
    public final h8c f;
    public final xw0 g;
    public final o h;

    public yu0(ef efVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, h8c h8cVar, xw0 xw0Var, o oVar) {
        this.a = efVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = h8cVar;
        this.g = xw0Var;
        this.h = oVar;
    }

    @Override
    public final void a(Object obj) {
        this.a.dismiss();
        new iv0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
