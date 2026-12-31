package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.TwoStepVerificationActivity;
public final class wua implements Runnable {
    public final byte a = 0;
    public final zxa b;
    public final TLObject c;
    public final TwoStepVerificationActivity d;
    public final boolean e;
    public final jxb f;

    public wua(zxa zxaVar, jxb jxbVar, TwoStepVerificationActivity twoStepVerificationActivity, TLObject tLObject, boolean z) {
        this.b = zxaVar;
        this.f = jxbVar;
        this.d = twoStepVerificationActivity;
        this.c = tLObject;
        this.e = z;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        jxb jxbVar = this.f;
        boolean z = this.e;
        TwoStepVerificationActivity twoStepVerificationActivity = this.d;
        TLObject tLObject = this.c;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                if (jxbVar == null && twoStepVerificationActivity != null) {
                    led ledVar = (led) tLObject;
                    twoStepVerificationActivity.H = ledVar;
                    TwoStepVerificationActivity.m0(ledVar);
                    t0c l0 = twoStepVerificationActivity.l0();
                    ?? tLMethod = new TLMethod();
                    tLMethod.password = l0;
                    tLMethod.period = 600;
                    ConnectionsManager.getInstance(zxaVar.a).sendRequest(tLMethod, new oua(zxaVar, twoStepVerificationActivity, z, (byte) 1));
                    return;
                }
                if (twoStepVerificationActivity != null) {
                    twoStepVerificationActivity.A0();
                }
                if (jxbVar != null) {
                    str = jxbVar.text;
                } else {
                    str = "NULL_ERROR";
                }
                j41.d0(str);
                return;
            default:
                if (tLObject instanceof lfd) {
                    lfd lfdVar = (lfd) tLObject;
                    zhf.h(zxaVar.a).y = lfdVar;
                    zhf.h(zxaVar.a).u(false);
                    zxaVar.D1(lfdVar.tmp_password, twoStepVerificationActivity, z, null);
                    return;
                }
                zxaVar.Q1(jxbVar, twoStepVerificationActivity, z);
                return;
        }
    }

    public wua(zxa zxaVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, jxb jxbVar) {
        this.b = zxaVar;
        this.c = tLObject;
        this.d = twoStepVerificationActivity;
        this.e = z;
        this.f = jxbVar;
    }
}
