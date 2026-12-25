package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_help_getAppConfig;
public final class zo7 extends da1 {
    public final cq7 e;

    public zo7(cq7 cq7Var) {
        this.e = cq7Var;
    }

    @Override
    public final void e(int i, Object obj, vwc vwcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new xo7(i, (e) vwcVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, ca1 ca1Var) {
        Integer num = (Integer) obj;
        TLMethod_help_getAppConfig tLMethod_help_getAppConfig = new TLMethod_help_getAppConfig();
        tLMethod_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tLMethod_help_getAppConfig, new yo7(ca1Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        qs7.a0(i).a.b(new l53(i, (TLRPC.TL_help_appConfig) obj2, (byte) 26));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}
