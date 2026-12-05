package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class xn3 implements yjc {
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
                        pl.f3(new ui3(yn3Var, tL_composedMessageWithAI, (byte) 12), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        return;
                    } else {
                        yn3Var.c(tL_error, null);
                        return;
                    }
                }
                return;
            case 1:
                sw6 sw6Var = (sw6) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    ef4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    sw6Var.k();
                    if (sw6.j((TL_aicompose.inputAiComposeStyle) sw6Var.r1.f(j), inputaicomposestyle)) {
                        sw6Var.G1(j, inputaicomposestyle2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                d2b d2bVar = (d2b) obj4;
                qd qdVar = (qd) obj5;
                t05 t05Var = (t05) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload == null) {
                    qdVar.dismiss();
                    new c41(t05Var.c, d2bVar.H0).g0(tL_error3, false);
                    return;
                }
                pw5 pw5Var = new pw5(d2bVar, new boolean[1], qdVar, t05Var, this.b, stargiftdepositpayload);
                r3a r3aVar = new r3a(r1, pw5Var, (byte) 28);
                pl.f3(r3aVar, 5000L);
                Runnable[] runnableArr = {c.D(d2bVar.a).j(stargiftdepositpayload, new xe7(r3aVar, pw5Var, (byte) 10))};
                return;
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                me7 me7Var = (me7) obj4;
                z8d z8dVar = (z8d) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    pl.r(me7Var);
                    if (tL_messages_botWidgetQueryAnswer != null) {
                        z8dVar.b(0, t8d.D(tL_messages_botWidgetQueryAnswer.result), j);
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
                    z8dVar.b(i, null, j);
                    return;
                }
                return;
        }
    }

    public xn3(sw6 sw6Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = sw6Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public xn3(d2b d2bVar, qd qdVar, t05 t05Var, long j) {
        this.c = d2bVar;
        this.d = qdVar;
        this.e = t05Var;
        this.b = j;
    }

    public xn3(boolean[] zArr, me7 me7Var, z8d z8dVar, long j) {
        this.d = zArr;
        this.c = me7Var;
        this.e = z8dVar;
        this.b = j;
    }
}
