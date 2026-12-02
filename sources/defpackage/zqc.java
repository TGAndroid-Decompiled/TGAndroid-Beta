package defpackage;

import android.app.Activity;
import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zqc extends a06 {
    public final TLRPC.User i1;
    public final TLRPC.Chat j1;
    public final String k1;
    public final TLRPC.InputPeer l1;
    public final boolean m1;
    public final boolean n1;
    public final Activity o1;
    public final e p1;
    public final k5 q1;

    public zqc(Context context, TLRPC.Chat chat, TLRPC.User user, TLRPC.Chat chat2, String str, TLRPC.InputPeer inputPeer, boolean z, boolean z2, Activity activity, e eVar, k5 k5Var) {
        super(context, chat);
        this.i1 = user;
        this.j1 = chat2;
        this.k1 = str;
        this.l1 = inputPeer;
        this.m1 = z;
        this.n1 = z2;
        this.o1 = activity;
        this.p1 = eVar;
        this.q1 = k5Var;
    }

    @Override
    public final void y0() {
        brc.b(this.i1, this.j1, this.k1, this.l1, true, this.m1, this.n1, false, this.o1, this.p1, this.q1, false, false, false);
    }
}
