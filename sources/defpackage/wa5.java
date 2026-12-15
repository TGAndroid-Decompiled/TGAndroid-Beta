package defpackage;

import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;
public final class wa5 implements xmc {
    public final byte a = 0;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public wa5(eb5 eb5Var, ab5 ab5Var, l85 l85Var, boolean z, y85 y85Var) {
        this.c = eb5Var;
        this.d = ab5Var;
        this.e = l85Var;
        this.b = z;
        this.f = y85Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                eb5 eb5Var = (eb5) obj5;
                ab5 ab5Var = (ab5) obj4;
                l85 l85Var = (l85) obj3;
                y85 y85Var = (y85) obj2;
                byte[] bArr = (byte[]) obj;
                if (!eb5Var.i(ab5Var) && eb5Var.A(ab5Var)) {
                    TL_wallet.tonConnectClaimRequest tonconnectclaimrequest = new TL_wallet.tonConnectClaimRequest();
                    tonconnectclaimrequest.session_id = ab5Var.a.id;
                    tonconnectclaimrequest.msg_id = ab5Var.b;
                    tonconnectclaimrequest.app_request_id = ab5Var.d;
                    boolean z = this.b;
                    tonconnectclaimrequest.declined = z;
                    tonconnectclaimrequest.challenge_answer = bArr;
                    eb5Var.f.sendRequestTyped(tonconnectclaimrequest, new tc((byte) 0), new va5(eb5Var, bArr, ab5Var, l85Var, z, y85Var));
                    return;
                }
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                l85Var.a("Request expired or wallet changed");
                return;
            default:
                s4b s4bVar = (s4b) obj5;
                u11 u11Var = (u11) obj4;
                Runnable runnable = (Runnable) obj3;
                de deVar = (de) obj2;
                if (((Boolean) obj).booleanValue()) {
                    dlc h = dlc.h(s4bVar.a);
                    h.y = null;
                    h.u(false);
                    s4bVar.W1(this.b, u11Var, runnable);
                    return;
                }
                u11Var.c(false);
                deVar.dismiss();
                runnable.run();
                return;
        }
    }

    public wa5(s4b s4bVar, boolean z, u11 u11Var, Runnable runnable, de deVar) {
        this.c = s4bVar;
        this.b = z;
        this.d = u11Var;
        this.e = runnable;
        this.f = deVar;
    }
}
