package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;
public final class yn3 implements jic {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yn3(bo3 bo3Var, boolean[] zArr, long j, zn3 zn3Var) {
        this.c = bo3Var;
        this.d = zArr;
        this.b = j;
        this.e = zn3Var;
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
                zn3 zn3Var = (zn3) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((bo3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        pl.f3(new vi3(zn3Var, tL_composedMessageWithAI, (byte) 12), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        return;
                    } else {
                        zn3Var.c(tL_error, null);
                        return;
                    }
                }
                return;
            case 1:
                iw6 iw6Var = (iw6) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    ve4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    iw6Var.k();
                    if (iw6.j((TL_aicompose.inputAiComposeStyle) iw6Var.r1.f(j), inputaicomposestyle)) {
                        iw6Var.G1(j, inputaicomposestyle2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                q0b q0bVar = (q0b) obj4;
                qd qdVar = (qd) obj5;
                l05 l05Var = (l05) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload == null) {
                    qdVar.dismiss();
                    new c41(l05Var.c, q0bVar.H0).g0(tL_error3, false);
                    return;
                }
                hw5 hw5Var = new hw5(q0bVar, new boolean[1], qdVar, l05Var, this.b, stargiftdepositpayload);
                kca kcaVar = new kca(r1, hw5Var, (byte) 17);
                pl.f3(kcaVar, 5000L);
                Runnable[] runnableArr = {c.D(q0bVar.a).j(stargiftdepositpayload, new ne7(kcaVar, hw5Var, (byte) 10))};
                return;
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                ce7 ce7Var = (ce7) obj4;
                j7d j7dVar = (j7d) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    pl.r(ce7Var);
                    if (tL_messages_botWidgetQueryAnswer != null) {
                        j7dVar.b(0, c7d.D(tL_messages_botWidgetQueryAnswer.result), j);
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
                    j7dVar.b(i, null, j);
                    return;
                }
                return;
        }
    }

    public yn3(iw6 iw6Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = iw6Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public yn3(q0b q0bVar, qd qdVar, l05 l05Var, long j) {
        this.c = q0bVar;
        this.d = qdVar;
        this.e = l05Var;
        this.b = j;
    }

    public yn3(boolean[] zArr, ce7 ce7Var, j7d j7dVar, long j) {
        this.d = zArr;
        this.c = ce7Var;
        this.e = j7dVar;
        this.b = j;
    }
}
