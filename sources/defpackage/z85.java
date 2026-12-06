package defpackage;

import java.util.Arrays;
import org.telegram.tgnet.tl.TL_wallet;
public final class z85 implements mkc {
    public final byte a = 0;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public z85(h95 h95Var, d95 d95Var, j75 j75Var, boolean z, b75 b75Var) {
        this.c = h95Var;
        this.d = d95Var;
        this.e = j75Var;
        this.b = z;
        this.f = b75Var;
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
                h95 h95Var = (h95) obj5;
                d95 d95Var = (d95) obj4;
                j75 j75Var = (j75) obj3;
                b75 b75Var = (b75) obj2;
                byte[] bArr = (byte[]) obj;
                if (!h95Var.i(d95Var) && h95Var.A(d95Var)) {
                    TL_wallet.tonConnectClaimRequest tonconnectclaimrequest = new TL_wallet.tonConnectClaimRequest();
                    tonconnectclaimrequest.session_id = d95Var.a.id;
                    tonconnectclaimrequest.msg_id = d95Var.b;
                    tonconnectclaimrequest.app_request_id = d95Var.d;
                    boolean z = this.b;
                    tonconnectclaimrequest.declined = z;
                    tonconnectclaimrequest.challenge_answer = bArr;
                    h95Var.f.sendRequestTyped(tonconnectclaimrequest, new sc((byte) 0), new y85(h95Var, bArr, d95Var, j75Var, z, b75Var));
                    return;
                }
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                j75Var.a("Request expired or wallet changed");
                return;
            default:
                m2b m2bVar = (m2b) obj5;
                p11 p11Var = (p11) obj4;
                Runnable runnable = (Runnable) obj3;
                wd wdVar = (wd) obj2;
                if (((Boolean) obj).booleanValue()) {
                    uic h = uic.h(m2bVar.a);
                    h.y = null;
                    h.u(false);
                    m2bVar.U1(this.b, p11Var, runnable);
                    return;
                }
                p11Var.c(false);
                wdVar.dismiss();
                runnable.run();
                return;
        }
    }

    public z85(m2b m2bVar, boolean z, p11 p11Var, Runnable runnable, wd wdVar) {
        this.c = m2bVar;
        this.b = z;
        this.d = p11Var;
        this.e = runnable;
        this.f = wdVar;
    }
}
