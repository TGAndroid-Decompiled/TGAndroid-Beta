package defpackage;

import org.telegram.tgnet.TLRPC;
public final class y76 implements Runnable {
    public final byte a;
    public final d86 b;
    public final TLRPC.TL_chatInviteJoinResultWebView c;
    public final long d;

    public y76(d86 d86Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = d86Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        d86 d86Var = this.b;
        switch (b) {
            case 0:
                ep7.s1(d86Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                as0.b(d86Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
            default:
                ep7.s1(d86Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                as0.b(d86Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                return;
        }
    }
}
