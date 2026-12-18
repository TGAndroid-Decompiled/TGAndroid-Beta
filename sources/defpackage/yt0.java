package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class yt0 implements yvc {
    public final ee a;
    public final Context b;
    public final int c;
    public final long d;
    public final TLRPC.TL_messages_preparedInlineMessage e;
    public final f6c f;
    public final yv0 g;
    public final o h;

    public yt0(ee eeVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, f6c f6cVar, yv0 yv0Var, o oVar) {
        this.a = eeVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = f6cVar;
        this.g = yv0Var;
        this.h = oVar;
    }

    @Override
    public final void a(Object obj) {
        this.a.dismiss();
        new iu0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
