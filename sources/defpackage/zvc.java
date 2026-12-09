package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
public final class zvc implements Runnable {
    public final byte a;
    public final dwc b;

    public zvc(dwc dwcVar, byte b) {
        this.a = b;
        this.b = dwcVar;
    }

    @Override
    public final void run() {
        dwc dwcVar;
        oy oyVar;
        int i;
        byte b = this.a;
        dwc dwcVar2 = this.b;
        switch (b) {
            case 0:
                if (!dwcVar2.R && dwcVar2.W <= 0.0f && (dwcVar = ((mwc) dwcVar2.a.e).L) != null) {
                    bm.E2(dwcVar);
                    return;
                }
                return;
            default:
                if (dwcVar2.f0 == 0) {
                    dwcVar2.f0 = -1;
                    dwcVar2.invalidate();
                    try {
                        dwcVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    mwc mwcVar = (mwc) dwcVar2.a.e;
                    String trim = mwcVar.n.trim();
                    if (!trim.isEmpty() && mwcVar.c == 4) {
                        c cVar = mwcVar.b;
                        ewc ewcVar = new ewc(mwcVar, (byte) 3);
                        dwc dwcVar3 = mwcVar.L;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i2 = ChatActivityEnterView.W7;
                        iwb iwbVar = chatActivityEnterView.K4;
                        kw1 kw1Var = chatActivityEnterView.E3;
                        ny1 ny1Var = chatActivityEnterView.K0;
                        if (ny1Var != null && ny1Var.getWidth() > 0) {
                            pc7 pc7Var = chatActivityEnterView.M0;
                            if (pc7Var != null) {
                                pc7Var.f(false);
                            }
                            bm.r(chatActivityEnterView.o6);
                            jz1 jz1Var = new jz1(chatActivityEnterView, chatActivityEnterView.getContext(), iwbVar, dwcVar3);
                            chatActivityEnterView.M0 = jz1Var;
                            jz1Var.setOnDismissListener(new lx1(chatActivityEnterView, (byte) 0));
                            if (dwcVar3 != null) {
                                oyVar = new oy(dwcVar3);
                            } else {
                                oyVar = null;
                            }
                            boolean z = true;
                            oy oyVar2 = oyVar;
                            boolean[] zArr = new boolean[1];
                            if (oyVar2 != null) {
                                pc7 pc7Var2 = chatActivityEnterView.M0;
                                ?? obj = new Object();
                                obj.c = zArr;
                                obj.d = oyVar2;
                                obj.b = new float[4];
                                pc7Var2.m0 = obj;
                                pc7Var2.n0 = oyVar2;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = xi7.s1(chatActivityEnterView.R).y1(chatActivityEnterView.F3);
                            tL_message.from_id = xi7.s1(chatActivityEnterView.R).y1(njc.h(chatActivityEnterView.R).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            pa7.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(dy6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            pa7 pa7Var = chatActivityEnterView.I3;
                            if (pa7Var != null && !pa7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                pa7 pa7Var2 = chatActivityEnterView.J3;
                                if (pa7Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = pa7Var2.f1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            pa7 pa7Var3 = new pa7(chatActivityEnterView.R, tL_message, false, false);
                            pa7 pa7Var4 = chatActivityEnterView.I3;
                            if (pa7Var4 != null && !pa7Var4.p) {
                                pa7Var3.C = pa7Var4;
                            }
                            pa7Var3.B0 = true;
                            pa7Var3.W2 = Boolean.TRUE;
                            pa7Var3.D = 0;
                            pa7Var3.n0(null);
                            pa7Var3.w1 = true;
                            chatActivityEnterView.M0.r(bh4.t(pa7Var3));
                            mx1 mx1Var = new mx1(chatActivityEnterView, zArr, ewcVar, trim, (byte) 0);
                            chatActivityEnterView.M0.s(ny1Var, true, new u81(mx1Var, (byte) 11));
                            if (chatActivityEnterView.F3 >= 0) {
                                chatActivityEnterView.M0.a(kw1Var);
                                chatActivityEnterView.M0.p(chatActivityEnterView.n7);
                            }
                            wz5 I = wz5.I(chatActivityEnterView, iwbVar, ny1Var);
                            if (kw1Var == null || !bkc.D(kw1Var.i())) {
                                z = false;
                            }
                            if (kw1Var != null && kw1Var.M4()) {
                                if (z) {
                                    i = 2131745178;
                                } else {
                                    i = 2131745523;
                                }
                                I.b(2131232087, kh6.M0(i, null), new hk1(chatActivityEnterView, mx1Var, (byte) 27), false);
                            }
                            if (!z && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                I.b(2131231515, kh6.M0(2131745247, null), new wj1(mx1Var, (byte) 15), false);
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
