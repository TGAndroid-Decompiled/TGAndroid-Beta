package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class zd7 extends b81 {
    public final ye7 e;

    public zd7(ye7 ye7Var) {
        super(3600000);
        this.e = ye7Var;
    }

    @Override
    public final void e(int i, Object obj, kfc kfcVar) {
        Void r3 = (Void) obj;
        nh7.a0(i).a.c(new om3(i, kfcVar, (byte) 27));
    }

    @Override
    public final void f(int i, Object obj, long j, a81 a81Var) {
        Void r2 = (Void) obj;
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new lc((byte) 0), new iv4(a81Var, (byte) 20));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        nh7.a0(i).a.c(new om3(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 28));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}
