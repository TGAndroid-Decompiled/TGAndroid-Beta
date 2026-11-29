package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wd7 extends b81 {
    public final ye7 e;

    public wd7(ye7 ye7Var) {
        this.e = ye7Var;
    }

    @Override
    public final void e(int i, Object obj, kfc kfcVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.c(new ud7(i, (f) kfcVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, a81 a81Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new vd7(a81Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        nh7.a0(i).a.c(new om3(i, (TLRPC.TL_help_appConfig) obj2, (byte) 25));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}
