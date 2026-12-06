package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class xm9 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        k97 k97Var;
        e57 e57Var;
        ym9 ym9Var = (ym9) view;
        ql0 ql0Var = (ql0) yfcVar.H;
        ym9Var.a = ql0Var;
        ym9Var.T = (jp9) yfcVar.I;
        ym9Var.N = fg6.a0;
        ym9Var.c(ql0Var);
        ym9Var.G.b();
        TLRPC.Document i = ym9Var.i();
        if (ym9Var.V != i) {
            ym9Var.V = i;
            if (i == null) {
                k97Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(i.id).hashCode();
                tL_message.peer_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                TLRPC.Peer peer = tL_message.peer_id;
                int i2 = ym9Var.n;
                long e = uic.h(i2).e();
                peer.user_id = e;
                tL_peerUser.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = i;
                tL_message.flags |= 768;
                ql0 ql0Var2 = ym9Var.a;
                if (ql0Var2 != null && (e57Var = ql0Var2.g) != null && !TextUtils.isEmpty(e57Var.e)) {
                    tL_message.attachPath = ym9Var.a.g.e;
                }
                k97Var = new k97(i2, tL_message, false, true);
            }
            ym9Var.U = k97Var;
        }
        ym9Var.g(i);
        ym9Var.l();
        if (ym9Var.O) {
            ym9Var.n(false);
        }
        ym9Var.requestLayout();
        ym9Var.invalidate();
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        ym9 ym9Var = new ym9(i, nvbVar, context);
        ym9Var.setBackground(new vn9(svb.w0(svb.d6, nvbVar)));
        ym9Var.a0 = true;
        return ym9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
