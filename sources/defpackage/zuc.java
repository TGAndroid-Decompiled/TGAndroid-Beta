package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class zuc implements Runnable {
    public final byte a;
    public final dvc b;

    public zuc(dvc dvcVar, byte b) {
        this.a = b;
        this.b = dvcVar;
    }

    @Override
    public final void run() {
        dvc dvcVar;
        ey eyVar;
        int i;
        byte b = this.a;
        dvc dvcVar2 = this.b;
        switch (b) {
            case 0:
                if (!dvcVar2.R && dvcVar2.W <= 0.0f && (dvcVar = ((lvc) dvcVar2.a.e).L) != null) {
                    pl.D2(dvcVar);
                    return;
                }
                return;
            default:
                if (dvcVar2.f0 == 0) {
                    dvcVar2.f0 = -1;
                    dvcVar2.invalidate();
                    try {
                        dvcVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    lvc lvcVar = (lvc) dvcVar2.a.e;
                    String trim = lvcVar.n.trim();
                    if (!trim.isEmpty() && lvcVar.c == 4) {
                        c cVar = lvcVar.b;
                        evc evcVar = new evc(lvcVar, (byte) 3);
                        dvc dvcVar3 = lvcVar.L;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i2 = ChatActivityEnterView.Y7;
                        hvb hvbVar = chatActivityEnterView.K4;
                        bw1 bw1Var = chatActivityEnterView.E3;
                        dy1 dy1Var = chatActivityEnterView.K0;
                        if (dy1Var != null && dy1Var.getWidth() > 0) {
                            eb7 eb7Var = chatActivityEnterView.M0;
                            if (eb7Var != null) {
                                eb7Var.f(false);
                            }
                            pl.r(chatActivityEnterView.q6);
                            az1 az1Var = new az1(chatActivityEnterView, chatActivityEnterView.getContext(), hvbVar, dvcVar3);
                            chatActivityEnterView.M0 = az1Var;
                            az1Var.setOnDismissListener(new cx1(chatActivityEnterView, (byte) 0));
                            if (dvcVar3 != null) {
                                eyVar = new ey(dvcVar3);
                            } else {
                                eyVar = null;
                            }
                            boolean z = true;
                            ey eyVar2 = eyVar;
                            boolean[] zArr = new boolean[1];
                            if (eyVar2 != null) {
                                eb7 eb7Var2 = chatActivityEnterView.M0;
                                ?? obj = new Object();
                                obj.c = zArr;
                                obj.d = eyVar2;
                                obj.b = new float[4];
                                eb7Var2.m0 = obj;
                                eb7Var2.n0 = eyVar2;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = kh7.s1(chatActivityEnterView.R).y1(chatActivityEnterView.F3);
                            tL_message.from_id = kh7.s1(chatActivityEnterView.R).y1(nic.h(chatActivityEnterView.R).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            e97.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(sw6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            e97 e97Var = chatActivityEnterView.I3;
                            if (e97Var != null && !e97Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                e97 e97Var2 = chatActivityEnterView.J3;
                                if (e97Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = e97Var2.f1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            e97 e97Var3 = new e97(chatActivityEnterView.R, tL_message, false, false);
                            e97 e97Var4 = chatActivityEnterView.I3;
                            if (e97Var4 != null && !e97Var4.p) {
                                e97Var3.C = e97Var4;
                            }
                            e97Var3.B0 = true;
                            e97Var3.W2 = Boolean.TRUE;
                            e97Var3.D = 0;
                            e97Var3.n0(null);
                            e97Var3.w1 = true;
                            chatActivityEnterView.M0.r(tg4.u(e97Var3));
                            dx1 dx1Var = new dx1(chatActivityEnterView, zArr, evcVar, trim, (byte) 0);
                            chatActivityEnterView.M0.s(dy1Var, true, new s91(dx1Var, (byte) 10));
                            if (chatActivityEnterView.F3 >= 0) {
                                chatActivityEnterView.M0.a(bw1Var);
                                chatActivityEnterView.M0.p(chatActivityEnterView.p7);
                            }
                            ny5 I = ny5.I(chatActivityEnterView, hvbVar, dy1Var);
                            if (bw1Var == null || !bjc.D(bw1Var.h())) {
                                z = false;
                            }
                            if (bw1Var != null && bw1Var.M4()) {
                                if (z) {
                                    i = 2131745186;
                                } else {
                                    i = 2131745531;
                                }
                                I.b(2131232085, ag6.M0(i, null), new kk1(chatActivityEnterView, dx1Var, (byte) 26), false);
                            }
                            if (!z && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                I.b(2131231515, ag6.M0(2131745255, null), new bp1(dx1Var, (byte) 13), false);
                            }
                            I.b0();
                            chatActivityEnterView.M0.q(I);
                            chatActivityEnterView.M0.show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
