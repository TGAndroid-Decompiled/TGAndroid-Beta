package defpackage;

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
public final class za5 implements vmc {
    public final byte a = 0;
    public final boolean b;
    public final byte[] c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public za5(ib5 ib5Var, byte[] bArr, eb5 eb5Var, o85 o85Var, boolean z, b95 b95Var) {
        this.d = ib5Var;
        this.c = bArr;
        this.e = eb5Var;
        this.f = o85Var;
        this.b = z;
        this.g = b95Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                ib5 ib5Var = (ib5) this.d;
                byte[] bArr = this.c;
                eb5 eb5Var = (eb5) this.e;
                o85 o85Var = (o85) this.f;
                boolean z = this.b;
                b95 b95Var = (b95) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        eb5Var.o = true;
                        if (!z && eb5Var.l < 0) {
                            if ("disconnect".equals(eb5Var.e)) {
                                ib5Var.y(eb5Var, b95Var, new JSONObject(), -1, null, o85Var);
                                return;
                            } else if ("signData".equals(eb5Var.e)) {
                                if (ib5Var.A(eb5Var) && !ib5Var.i(eb5Var)) {
                                    Utilities.e.b(new kp1(ib5Var, b95Var, eb5Var, o85Var, (byte) 27));
                                    return;
                                } else {
                                    ib5Var.y(eb5Var, b95Var, null, 0, "Request expired or wallet changed", o85Var);
                                    return;
                                }
                            } else if ("signMessage".equals(eb5Var.e)) {
                                WalletEngine2 walletEngine2 = ib5Var.b.b;
                                if (walletEngine2 != null && ib5Var.A(eb5Var) && !ib5Var.i(eb5Var)) {
                                    hb5 hb5Var = eb5Var.f;
                                    walletEngine2.signMessage(b95Var, hb5Var, "ton-connect:" + eb5Var.a.id + ":" + eb5Var.b, new wv0(ib5Var, eb5Var, b95Var, o85Var, (byte) 8));
                                    return;
                                }
                                ib5Var.y(eb5Var, b95Var, null, 0, "Wallet unavailable or request expired", o85Var);
                                return;
                            } else {
                                ib5Var.B(eb5Var, b95Var, o85Var);
                                return;
                            }
                        }
                        if (z) {
                            i = 300;
                            str = "User declined the request";
                        } else {
                            i = eb5Var.l;
                            str = eb5Var.j;
                        }
                        ib5Var.y(eb5Var, b95Var, null, i, str, o85Var);
                        return;
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    eb5Var.n = true;
                }
                o85Var.a(ib5.z(tL_error, "claimRequest"));
                return;
            default:
                boolean z2 = this.b;
                obd obdVar = (obd) this.d;
                TLRPC.WidgetQueryType widgetQueryType = (TLRPC.WidgetQueryType) this.e;
                byte[] bArr2 = this.c;
                int[] iArr = (int[]) this.f;
                so3 so3Var = (so3) this.g;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!z2 && tL_error2 != null && (str2 = tL_error2.text) != null && (str2.startsWith("INPUT_METHOD_INVALID") || tL_error2.text.startsWith("INPUT_CONSTRUCTOR_INVALID"))) {
                    rbd.k[obdVar.b] = true;
                    rbd.z(obdVar, widgetQueryType, bArr2, iArr, so3Var);
                    return;
                }
                so3Var.a(tL_messages_botWidgetQueryAnswer, tL_error2);
                return;
        }
    }

    public za5(boolean z, obd obdVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, so3 so3Var) {
        this.b = z;
        this.d = obdVar;
        this.e = widgetQueryType;
        this.c = bArr;
        this.f = iArr;
        this.g = so3Var;
    }
}
