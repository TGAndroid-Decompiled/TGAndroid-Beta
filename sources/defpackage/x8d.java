package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class x8d implements kyc {
    public final byte a;
    public final Object b;

    public x8d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        byte b;
        CharSequence V;
        suc sucVar;
        byte b2;
        byte b3 = this.a;
        Object obj2 = this.b;
        switch (b3) {
            case 0:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                return;
            case 1:
                ((ebd) ((qra) obj2).e).m(obj);
                return;
            case 2:
                cn.g3(new a9d((mgd) obj2, (TLRPC.UserFull) obj, (byte) 20));
                return;
            case 3:
                pgd pgdVar = (pgd) obj2;
                if (((Integer) obj).intValue() == 0) {
                    b = 12;
                } else {
                    b = 24;
                }
                if (pgdVar.a != b) {
                    pgdVar.a = b;
                    pgdVar.g0(pgdVar.getParentActivity());
                    pgdVar.k0();
                    vj6 vj6Var = pgdVar.h;
                    if (pgdVar.s != null) {
                        V = xo6.V(null, null, 2131742532, Integer.valueOf(b));
                    } else {
                        V = xo6.V(null, null, 2131742530, Integer.valueOf(b));
                    }
                    vj6Var.setText(V);
                    return;
                }
                return;
            case 4:
                jld jldVar = (jld) obj2;
                jldVar.r = ((ArrayList) obj).size();
                za zaVar = jldVar.a;
                if (zaVar != null && (sucVar = zaVar.j3) != null && zaVar.K) {
                    sucVar.O(true);
                    return;
                }
                return;
            default:
                zqd zqdVar = (zqd) obj2;
                if (((ta6) obj) == ta6.d && ((b2 = zqdVar.s) == 2 || b2 == 3)) {
                    zqdVar.s = (byte) 1;
                }
                zqdVar.h.run();
                return;
        }
    }
}
