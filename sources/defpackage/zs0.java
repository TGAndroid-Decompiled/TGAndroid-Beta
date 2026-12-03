package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class zs0 implements pic {
    public final pd a;
    public final Context b;
    public final int c;
    public final long d;
    public final TLRPC.TL_messages_preparedInlineMessage e;
    public final rtb f;
    public final zu0 g;
    public final p h;

    public zs0(pd pdVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, rtb rtbVar, zu0 zu0Var, p pVar) {
        this.a = pdVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = tL_messages_preparedInlineMessage;
        this.f = rtbVar;
        this.g = zu0Var;
        this.h = pVar;
    }

    @Override
    public final void a(Object obj) {
        this.a.dismiss();
        new jt0(this.b, this.c, this.d, this.e, null, (TLRPC.WebPage) obj, this.f, this.g, this.h).show();
    }
}
