package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class xn3 implements iic {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xn3(ao3 ao3Var, boolean[] zArr, long j, yn3 yn3Var) {
        this.c = ao3Var;
        this.d = zArr;
        this.b = j;
        this.e = yn3Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String str;
        byte b = this.a;
        int i = 1;
        long j = this.b;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj5;
                yn3 yn3Var = (yn3) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((ao3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        ol.e3(new ui3(yn3Var, tL_composedMessageWithAI, (byte) 12), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        return;
                    } else {
                        yn3Var.c(tL_error, null);
                        return;
                    }
                }
                return;
            case 1:
                gw6 gw6Var = (gw6) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    ue4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    gw6Var.k();
                    if (gw6.j((TL_aicompose.inputAiComposeStyle) gw6Var.r1.f(j), inputaicomposestyle)) {
                        gw6Var.G1(j, inputaicomposestyle2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                p0b p0bVar = (p0b) obj4;
                pd pdVar = (pd) obj5;
                j05 j05Var = (j05) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload == null) {
                    pdVar.dismiss();
                    new b41(j05Var.c, p0bVar.H0).g0(tL_error3, false);
                    return;
                }
                fw5 fw5Var = new fw5(p0bVar, new boolean[1], pdVar, j05Var, this.b, stargiftdepositpayload);
                jca jcaVar = new jca(r1, fw5Var, (byte) 17);
                ol.e3(jcaVar, 5000L);
                Runnable[] runnableArr = {c.D(p0bVar.a).j(stargiftdepositpayload, new le7(jcaVar, fw5Var, (byte) 10))};
                return;
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                ge7 ge7Var = (ge7) obj4;
                i7d i7dVar = (i7d) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ol.r(ge7Var);
                    if (tL_messages_botWidgetQueryAnswer != null) {
                        i7dVar.b(0, b7d.D(tL_messages_botWidgetQueryAnswer.result), j);
                        return;
                    }
                    if (tL_error4 != null) {
                        str = tL_error4.text;
                    } else {
                        str = "";
                    }
                    if (!"WIDGET_RESPONSE_TIMEOUT".equals(str)) {
                        if (str != null && str.startsWith("FLOOD_WAIT")) {
                            i = 2;
                        } else {
                            i = 3;
                        }
                    }
                    i7dVar.b(i, null, j);
                    return;
                }
                return;
        }
    }

    public xn3(gw6 gw6Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = gw6Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public xn3(p0b p0bVar, pd pdVar, j05 j05Var, long j) {
        this.c = p0bVar;
        this.d = pdVar;
        this.e = j05Var;
        this.b = j;
    }

    public xn3(boolean[] zArr, ge7 ge7Var, i7d i7dVar, long j) {
        this.d = zArr;
        this.c = ge7Var;
        this.e = i7dVar;
        this.b = j;
    }
}
