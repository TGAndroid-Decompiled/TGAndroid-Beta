package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yf7 extends a81 {
    public final ah7 e;

    public yf7(ah7 ah7Var) {
        this.e = ah7Var;
    }

    @Override
    public final void e(int i, Object obj, jic jicVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.b(new wf7(i, (f) jicVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, z71 z71Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new xf7(z71Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        pj7.a0(i).a.b(new fn3(i, (TLRPC.TL_help_appConfig) obj2, (byte) 26));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}
