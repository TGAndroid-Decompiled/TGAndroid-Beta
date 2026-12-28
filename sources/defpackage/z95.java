package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class z95 implements w7f {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public z95(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                oa5 oa5Var = (oa5) this.d;
                w7f w7fVar = (w7f) this.e;
                boolean z = this.b;
                fjd fjdVar = (fjd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (fjdVar == null) {
                    oa5Var.close();
                    if (tL_error == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = tL_error.text;
                    }
                    w7fVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                du2.w(sb, fjdVar.expires, ", now = ", currentTime, ", expires in ");
                sb.append(fjdVar.expires - currentTime);
                sb.append("s");
                c.V(sb.toString());
                Utilities.d.b(new ca5(cVar, z, oa5Var, fjdVar, currentTime, w7fVar));
                return;
            default:
                sc5 sc5Var = (sc5) this.c;
                sh7 sh7Var = (sh7) this.d;
                pc5 pc5Var = (pc5) this.e;
                boolean z2 = this.b;
                oa5 oa5Var2 = (oa5) obj;
                String str2 = (String) obj2;
                if (oa5Var2 != null && str2 == null) {
                    oa5 b = oa5Var2.b();
                    aa5 aa5Var = new aa5(b, sh7Var, (byte) 8);
                    String str3 = pc5Var.e;
                    ssc sscVar = pc5Var.a;
                    if ("sendTransaction".equals(str3) && gj7.w1(sc5Var.a).d4.contains(sc5.k(sscVar.id, pc5Var.b).concat(".transfer"))) {
                        sc5Var.B(pc5Var, b, aa5Var);
                        return;
                    }
                    kc5 kc5Var = new kc5(sc5Var, pc5Var, aa5Var, z2, b);
                    if (sscVar.closed) {
                        kc5Var.a(null);
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.session_id = sscVar.id;
                    tLMethod.client_id = sscVar.client_id;
                    sc5Var.f.sendRequestTyped(tLMethod, new lc((byte) 0), new ew0(aa5Var, b, pc5Var, kc5Var, (byte) 10));
                    return;
                }
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                sh7Var.a(str2);
                return;
        }
    }
}
