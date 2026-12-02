package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xf7 extends z71 {
    public final zg7 e;

    public xf7(zg7 zg7Var) {
        this.e = zg7Var;
    }

    @Override
    public final void e(int i, Object obj, jic jicVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.c(new vf7(i, (f) jicVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, y71 y71Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new wf7(y71Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        pj7.a0(i).a.c(new en3(i, (TLRPC.TL_help_appConfig) obj2, (byte) 26));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}
