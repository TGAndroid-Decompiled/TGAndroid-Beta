package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class yh7 extends k81 {
    public final xi7 e;

    public yh7(xi7 xi7Var) {
        super(3600000);
        this.e = xi7Var;
    }

    @Override
    public final void e(int i, Object obj, zkc zkcVar) {
        Void r3 = (Void) obj;
        ml7.a0(i).a.b(new v23(i, zkcVar, (byte) 29));
    }

    @Override
    public final void f(int i, Object obj, long j, j81 j81Var) {
        Void r2 = (Void) obj;
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new tc((byte) 0), new sx4(j81Var, (byte) 21));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        ml7.a0(i).a.b(new xh7(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 0));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}
