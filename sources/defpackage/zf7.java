package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class zf7 extends z71 {
    public final yg7 e;

    public zf7(yg7 yg7Var) {
        super(3600000);
        this.e = yg7Var;
    }

    @Override
    public final void e(int i, Object obj, iic iicVar) {
        Void r3 = (Void) obj;
        oj7.a0(i).a.c(new en3(i, iicVar, (byte) 28));
    }

    @Override
    public final void f(int i, Object obj, long j, y71 y71Var) {
        Void r2 = (Void) obj;
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new pc((byte) 0), new yw4(y71Var, (byte) 21));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        oj7.a0(i).a.c(new en3(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 29));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}
