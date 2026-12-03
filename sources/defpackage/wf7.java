package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wf7 extends z71 {
    public final yg7 e;

    public wf7(yg7 yg7Var) {
        this.e = yg7Var;
    }

    @Override
    public final void e(int i, Object obj, iic iicVar) {
        Integer num = (Integer) obj;
        this.e.getMessagesStorage().a.c(new uf7(i, (f) iicVar, (byte) 0));
    }

    @Override
    public final void f(int i, Object obj, long j, y71 y71Var) {
        Integer num = (Integer) obj;
        TLRPC.TL_help_getAppConfig tL_help_getAppConfig = new TLRPC.TL_help_getAppConfig();
        tL_help_getAppConfig.hash = (int) j;
        this.e.getConnectionsManager().sendRequest(tL_help_getAppConfig, new vf7(y71Var, (byte) 0));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        oj7.a0(i).a.c(new en3(i, (TLRPC.TL_help_appConfig) obj2, (byte) 26));
    }

    @Override
    public final boolean j(Object obj) {
        Integer num = (Integer) obj;
        return false;
    }
}
