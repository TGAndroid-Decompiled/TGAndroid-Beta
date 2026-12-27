package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class xte implements Runnable {
    public final byte a;
    public final bue b;

    public xte(bue bueVar, byte b) {
        this.a = b;
        this.b = bueVar;
    }

    @Override
    public final void run() {
        bue bueVar;
        rz rzVar;
        int i;
        byte b = this.a;
        bue bueVar2 = this.b;
        switch (b) {
            case 0:
                if (!bueVar2.T && bueVar2.b0 <= 0.0f && (bueVar = ((lue) bueVar2.a.e).R) != null) {
                    an.F2(bueVar);
                    return;
                }
                return;
            default:
                if (bueVar2.h0 == 8) {
                    bueVar2.h0 = -1;
                    bueVar2.invalidate();
                    try {
                        bueVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    lue lueVar = (lue) bueVar2.a.e;
                    String trim = lueVar.n.trim();
                    if (!trim.isEmpty() && lueVar.c == 4) {
                        c cVar = lueVar.b;
                        cue cueVar = new cue(lueVar, (byte) 4);
                        bue bueVar3 = lueVar.R;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        float f = ChatActivityEnterView.s9;
                        krd krdVar = chatActivityEnterView.N4;
                        rx1 rx1Var = chatActivityEnterView.H3;
                        xz1 xz1Var = chatActivityEnterView.N0;
                        if (xz1Var != null && xz1Var.getWidth() > 0) {
                            vj7 vj7Var = chatActivityEnterView.P0;
                            if (vj7Var != null) {
                                vj7Var.f(false);
                            }
                            an.r(chatActivityEnterView.r6);
                            u02 u02Var = new u02(chatActivityEnterView, chatActivityEnterView.getContext(), krdVar, bueVar3);
                            chatActivityEnterView.P0 = u02Var;
                            u02Var.setOnDismissListener(new xy1(chatActivityEnterView, (byte) 0));
                            if (bueVar3 != null) {
                                rzVar = new rz(bueVar3);
                            } else {
                                rzVar = null;
                            }
                            boolean z = true;
                            rz rzVar2 = rzVar;
                            boolean[] zArr = new boolean[1];
                            if (rzVar2 != null) {
                                vj7 vj7Var2 = chatActivityEnterView.P0;
                                ?? obj = new Object();
                                obj.c = zArr;
                                obj.d = rzVar2;
                                obj.b = new float[4];
                                vj7Var2.p0 = obj;
                                vj7Var2.q0 = rzVar2;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = kq7.w1(chatActivityEnterView.U).C1(chatActivityEnterView.I3);
                            tL_message.from_id = kq7.w1(chatActivityEnterView.U).C1(mfe.h(chatActivityEnterView.U).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            vh7.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(q57.e0(chatActivityEnterView.U).Z(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            vh7 vh7Var = chatActivityEnterView.L3;
                            if (vh7Var != null && !vh7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                vh7 vh7Var2 = chatActivityEnterView.M3;
                                if (vh7Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = vh7Var2.i1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.L3.i1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            vh7 vh7Var3 = new vh7(chatActivityEnterView.U, tL_message, false, false);
                            vh7 vh7Var4 = chatActivityEnterView.L3;
                            if (vh7Var4 != null && !vh7Var4.p) {
                                vh7Var3.C = vh7Var4;
                            }
                            vh7Var3.B0 = true;
                            vh7Var3.c3 = Boolean.TRUE;
                            vh7Var3.D = 0;
                            vh7Var3.o0(null);
                            vh7Var3.w1 = true;
                            chatActivityEnterView.P0.r(qz6.s(vh7Var3));
                            yy1 yy1Var = new yy1(chatActivityEnterView, zArr, cueVar, trim, (byte) 0);
                            chatActivityEnterView.P0.s(xz1Var, true, new t91(yy1Var, (byte) 12));
                            if (chatActivityEnterView.I3 >= 0) {
                                chatActivityEnterView.P0.a(rx1Var);
                                chatActivityEnterView.P0.p(chatActivityEnterView.G8);
                            }
                            y66 I = y66.I(chatActivityEnterView, krdVar, xz1Var);
                            if (rx1Var == null || !zfe.D(rx1Var.j())) {
                                z = false;
                            }
                            if (rx1Var != null && rx1Var.T4()) {
                                if (z) {
                                    i = 2131745070;
                                } else {
                                    i = 2131745421;
                                }
                                I.b(2131232092, qo6.M0(i, null), new xk1(chatActivityEnterView, yy1Var, (byte) 27), false);
                            }
                            if (!z && (chatActivityEnterView.K0 <= 0 || chatActivityEnterView.d())) {
                                I.b(2131231518, qo6.M0(2131745139, null), new tq1(yy1Var, (byte) 14), false);
                            }
                            I.b0();
                            chatActivityEnterView.P0.q(I);
                            chatActivityEnterView.P0.show();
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
