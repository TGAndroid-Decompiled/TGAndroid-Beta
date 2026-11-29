package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class z22 implements Runnable {
    public final byte a;
    public final k32 b;

    public z22(k32 k32Var, byte b) {
        this.a = b;
        this.b = k32Var;
    }

    @Override
    public final void run() {
        TLRPC.ChatFull O0;
        TLRPC.Peer peer;
        byte b = this.a;
        k32 k32Var = this.b;
        switch (b) {
            case 0:
                k32Var.n.O();
                return;
            case 1:
                k32Var.P();
                return;
            case 2:
                if (!k32Var.U) {
                    TLRPC.TL_messages_prolongWebView tL_messages_prolongWebView = new TLRPC.TL_messages_prolongWebView();
                    tL_messages_prolongWebView.bot = ye7.t1(k32Var.G).p1(k32Var.w);
                    tL_messages_prolongWebView.peer = ye7.t1(k32Var.G).k1(k32Var.x);
                    tL_messages_prolongWebView.query_id = k32Var.y;
                    tL_messages_prolongWebView.silent = false;
                    if (k32Var.E != 0) {
                        jaa.B(k32Var.G);
                        int i = k32Var.E;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (k32Var.F != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = ye7.t1(k32Var.G).k1(k32Var.F);
                            tL_messages_prolongWebView.reply_to.flags |= 32;
                        }
                        tL_messages_prolongWebView.flags |= 1;
                    } else if (k32Var.F != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = ye7.t1(k32Var.G).k1(k32Var.F);
                        tL_messages_prolongWebView.flags |= 1;
                    }
                    if (k32Var.x < 0 && (O0 = ye7.t1(k32Var.G).O0(-k32Var.x)) != null && (peer = O0.default_send_as) != null) {
                        tL_messages_prolongWebView.send_as = ye7.t1(k32Var.G).n1(peer);
                        tL_messages_prolongWebView.flags |= 8192;
                    }
                    ConnectionsManager.getInstance(k32Var.G).sendRequest(tL_messages_prolongWebView, new zf(k32Var, (byte) 11));
                    return;
                }
                return;
            case 3:
                k32Var.b.I1(k32Var, 0);
                k32Var.n.l(false, false);
                System.currentTimeMillis();
                return;
            default:
                k32Var.n.l(true, false);
                return;
        }
    }
}
