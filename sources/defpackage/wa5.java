package defpackage;

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
public final class wa5 implements smc {
    public final byte a = 0;
    public final boolean b;
    public final byte[] c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public wa5(fb5 fb5Var, byte[] bArr, bb5 bb5Var, m85 m85Var, boolean z, z85 z85Var) {
        this.d = fb5Var;
        this.c = bArr;
        this.e = bb5Var;
        this.f = m85Var;
        this.b = z;
        this.g = z85Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                fb5 fb5Var = (fb5) this.d;
                byte[] bArr = this.c;
                bb5 bb5Var = (bb5) this.e;
                m85 m85Var = (m85) this.f;
                boolean z = this.b;
                z85 z85Var = (z85) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        bb5Var.o = true;
                        if (!z && bb5Var.l < 0) {
                            if ("disconnect".equals(bb5Var.e)) {
                                fb5Var.y(bb5Var, z85Var, new JSONObject(), -1, null, m85Var);
                                return;
                            } else if ("signData".equals(bb5Var.e)) {
                                if (fb5Var.A(bb5Var) && !fb5Var.i(bb5Var)) {
                                    Utilities.e.b(new kp1(fb5Var, z85Var, bb5Var, m85Var, (byte) 27));
                                    return;
                                } else {
                                    fb5Var.y(bb5Var, z85Var, null, 0, "Request expired or wallet changed", m85Var);
                                    return;
                                }
                            } else if ("signMessage".equals(bb5Var.e)) {
                                WalletEngine2 walletEngine2 = fb5Var.b.b;
                                if (walletEngine2 != null && fb5Var.A(bb5Var) && !fb5Var.i(bb5Var)) {
                                    eb5 eb5Var = bb5Var.f;
                                    walletEngine2.signMessage(z85Var, eb5Var, "ton-connect:" + bb5Var.a.id + ":" + bb5Var.b, new wv0(fb5Var, bb5Var, z85Var, m85Var, (byte) 8));
                                    return;
                                }
                                fb5Var.y(bb5Var, z85Var, null, 0, "Wallet unavailable or request expired", m85Var);
                                return;
                            } else {
                                fb5Var.B(bb5Var, z85Var, m85Var);
                                return;
                            }
                        }
                        if (z) {
                            i = 300;
                            str = "User declined the request";
                        } else {
                            i = bb5Var.l;
                            str = bb5Var.j;
                        }
                        fb5Var.y(bb5Var, z85Var, null, i, str, m85Var);
                        return;
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    bb5Var.n = true;
                }
                m85Var.a(fb5.z(tL_error, "claimRequest"));
                return;
            default:
                boolean z2 = this.b;
                mbd mbdVar = (mbd) this.d;
                TLRPC.WidgetQueryType widgetQueryType = (TLRPC.WidgetQueryType) this.e;
                byte[] bArr2 = this.c;
                int[] iArr = (int[]) this.f;
                so3 so3Var = (so3) this.g;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!z2 && tL_error2 != null && (str2 = tL_error2.text) != null && (str2.startsWith("INPUT_METHOD_INVALID") || tL_error2.text.startsWith("INPUT_CONSTRUCTOR_INVALID"))) {
                    pbd.k[mbdVar.b] = true;
                    pbd.z(mbdVar, widgetQueryType, bArr2, iArr, so3Var);
                    return;
                }
                so3Var.a(tL_messages_botWidgetQueryAnswer, tL_error2);
                return;
        }
    }

    public wa5(boolean z, mbd mbdVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, so3 so3Var) {
        this.b = z;
        this.d = mbdVar;
        this.e = widgetQueryType;
        this.c = bArr;
        this.f = iArr;
        this.g = so3Var;
    }
}
