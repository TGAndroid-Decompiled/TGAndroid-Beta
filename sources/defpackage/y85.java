package defpackage;

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;
public final class y85 implements fkc {
    public final byte a = 0;
    public final boolean b;
    public final byte[] c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public y85(h95 h95Var, byte[] bArr, d95 d95Var, j75 j75Var, boolean z, b75 b75Var) {
        this.d = h95Var;
        this.c = bArr;
        this.e = d95Var;
        this.f = j75Var;
        this.b = z;
        this.g = b75Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                h95 h95Var = (h95) this.d;
                byte[] bArr = this.c;
                d95 d95Var = (d95) this.e;
                j75 j75Var = (j75) this.f;
                boolean z = this.b;
                b75 b75Var = (b75) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        d95Var.o = true;
                        if (!z && d95Var.l < 0) {
                            if ("disconnect".equals(d95Var.e)) {
                                h95Var.y(d95Var, b75Var, new JSONObject(), -1, null, j75Var);
                                return;
                            } else if ("signData".equals(d95Var.e)) {
                                if (h95Var.A(d95Var) && !h95Var.i(d95Var)) {
                                    Utilities.e.b(new jp1(h95Var, b75Var, d95Var, j75Var, (byte) 26));
                                    return;
                                } else {
                                    h95Var.y(d95Var, b75Var, null, 0, "Request expired or wallet changed", j75Var);
                                    return;
                                }
                            } else if ("signMessage".equals(d95Var.e)) {
                                WalletEngine2 walletEngine2 = h95Var.b.b;
                                if (walletEngine2 != null && h95Var.A(d95Var) && !h95Var.i(d95Var)) {
                                    g95 g95Var = d95Var.f;
                                    walletEngine2.signMessage(b75Var, g95Var, "ton-connect:" + d95Var.a.id + ":" + d95Var.b, new rv0(h95Var, d95Var, b75Var, j75Var, (byte) 8));
                                    return;
                                }
                                h95Var.y(d95Var, b75Var, null, 0, "Wallet unavailable or request expired", j75Var);
                                return;
                            } else {
                                h95Var.B(d95Var, b75Var, j75Var);
                                return;
                            }
                        }
                        if (z) {
                            i = 300;
                            str = "User declined the request";
                        } else {
                            i = d95Var.l;
                            str = d95Var.j;
                        }
                        h95Var.y(d95Var, b75Var, null, i, str, j75Var);
                        return;
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    d95Var.n = true;
                }
                j75Var.a(h95.z(tL_error, "claimRequest"));
                return;
            default:
                boolean z2 = this.b;
                w8d w8dVar = (w8d) this.d;
                TLRPC.WidgetQueryType widgetQueryType = (TLRPC.WidgetQueryType) this.e;
                byte[] bArr2 = this.c;
                int[] iArr = (int[]) this.f;
                do3 do3Var = (do3) this.g;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!z2 && tL_error2 != null && (str2 = tL_error2.text) != null && (str2.startsWith("INPUT_METHOD_INVALID") || tL_error2.text.startsWith("INPUT_CONSTRUCTOR_INVALID"))) {
                    z8d.k[w8dVar.b] = true;
                    z8d.z(w8dVar, widgetQueryType, bArr2, iArr, do3Var);
                    return;
                }
                do3Var.a(tL_messages_botWidgetQueryAnswer, tL_error2);
                return;
        }
    }

    public y85(boolean z, w8d w8dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, do3 do3Var) {
        this.b = z;
        this.d = w8dVar;
        this.e = widgetQueryType;
        this.c = bArr;
        this.f = iArr;
        this.g = do3Var;
    }
}
