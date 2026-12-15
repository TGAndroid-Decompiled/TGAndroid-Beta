package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class wxc implements Runnable {
    public final byte a;
    public final ayc b;

    public wxc(ayc aycVar, byte b) {
        this.a = b;
        this.b = aycVar;
    }

    @Override
    public final void run() {
        ayc aycVar;
        oy oyVar;
        int i;
        byte b = this.a;
        ayc aycVar2 = this.b;
        switch (b) {
            case 0:
                if (!aycVar2.Q && aycVar2.V <= 0.0f && (aycVar = ((jyc) aycVar2.a.e).O) != null) {
                    bm.E2(aycVar);
                    return;
                }
                return;
            default:
                if (aycVar2.e0 == 8) {
                    aycVar2.e0 = -1;
                    aycVar2.invalidate();
                    try {
                        aycVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    jyc jycVar = (jyc) aycVar2.a.e;
                    String trim = jycVar.n.trim();
                    if (!trim.isEmpty() && jycVar.c == 4) {
                        c cVar = jycVar.b;
                        byc bycVar = new byc(jycVar, (byte) 4);
                        ayc aycVar3 = jycVar.O;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i2 = ChatActivityEnterView.U7;
                        cyb cybVar = chatActivityEnterView.K4;
                        gw1 gw1Var = chatActivityEnterView.E3;
                        jy1 jy1Var = chatActivityEnterView.K0;
                        if (jy1Var != null && jy1Var.getWidth() > 0) {
                            ed7 ed7Var = chatActivityEnterView.M0;
                            if (ed7Var != null) {
                                ed7Var.f(false);
                            }
                            bm.r(chatActivityEnterView.o6);
                            fz1 fz1Var = new fz1(chatActivityEnterView, chatActivityEnterView.getContext(), cybVar, aycVar3);
                            chatActivityEnterView.M0 = fz1Var;
                            fz1Var.setOnDismissListener(new ix1(chatActivityEnterView, (byte) 0));
                            if (aycVar3 != null) {
                                oyVar = new oy(aycVar3);
                            } else {
                                oyVar = null;
                            }
                            boolean z = true;
                            oy oyVar2 = oyVar;
                            boolean[] zArr = new boolean[1];
                            if (oyVar2 != null) {
                                ed7 ed7Var2 = chatActivityEnterView.M0;
                                ?? obj = new Object();
                                obj.c = zArr;
                                obj.d = oyVar2;
                                obj.b = new float[4];
                                ed7Var2.m0 = obj;
                                ed7Var2.n0 = oyVar2;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = oj7.s1(chatActivityEnterView.R).y1(chatActivityEnterView.F3);
                            tL_message.from_id = oj7.s1(chatActivityEnterView.R).y1(ilc.h(chatActivityEnterView.R).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            db7.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(sy6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            db7 db7Var = chatActivityEnterView.I3;
                            if (db7Var != null && !db7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                db7 db7Var2 = chatActivityEnterView.J3;
                                if (db7Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = db7Var2.f1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            db7 db7Var3 = new db7(chatActivityEnterView.R, tL_message, false, false);
                            db7 db7Var4 = chatActivityEnterView.I3;
                            if (db7Var4 != null && !db7Var4.p) {
                                db7Var3.C = db7Var4;
                            }
                            db7Var3.B0 = true;
                            db7Var3.X2 = Boolean.TRUE;
                            db7Var3.D = 0;
                            db7Var3.n0(null);
                            db7Var3.w1 = true;
                            chatActivityEnterView.M0.r(jo4.t(db7Var3));
                            jx1 jx1Var = new jx1(chatActivityEnterView, zArr, bycVar, trim, (byte) 0);
                            chatActivityEnterView.M0.s(jy1Var, true, new x81(jx1Var, (byte) 11));
                            if (chatActivityEnterView.F3 >= 0) {
                                chatActivityEnterView.M0.a(gw1Var);
                                chatActivityEnterView.M0.p(chatActivityEnterView.l7);
                            }
                            v06 I = v06.I(chatActivityEnterView, cybVar, jy1Var);
                            if (gw1Var == null || !wlc.D(gw1Var.h())) {
                                z = false;
                            }
                            if (gw1Var != null && gw1Var.L4()) {
                                if (z) {
                                    i = 2131745148;
                                } else {
                                    i = 2131745499;
                                }
                                I.b(2131232087, ki6.M0(i, null), new hk1(chatActivityEnterView, jx1Var, (byte) 25), false);
                            }
                            if (!z && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                I.b(2131231515, ki6.M0(2131745217, null), new hp1(jx1Var, (byte) 13), false);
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
