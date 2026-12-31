package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
public final class x78 implements Runnable {
    public final byte a;
    public final m b;
    public final jxb c;
    public final TLObject d;

    public x78(m mVar, jxb jxbVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = mVar;
        this.c = jxbVar;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        jxb jxbVar = this.c;
        m mVar = this.b;
        switch (b) {
            case 0:
                mVar.i0 = false;
                if (jxbVar == null) {
                    led ledVar = (led) tLObject;
                    mVar.e0 = ledVar;
                    if (!TwoStepVerificationActivity.i0(ledVar, false)) {
                        sk.u0(mVar.getParentActivity(), rf6.M0(2131743233, null), true);
                        return;
                    }
                    hqd hqdVar = mVar.G0;
                    if (hqdVar != null && mVar.e0.has_password) {
                        hqdVar.password_missing = false;
                        hqdVar.can_save_credentials = true;
                        mVar.Y0();
                    }
                    TwoStepVerificationActivity.m0(mVar.e0);
                    m mVar2 = mVar.j0;
                    if (mVar2 != null) {
                        mVar2.Q0(mVar.e0);
                    }
                    if (!mVar.e0.has_password && mVar.h0 == null) {
                        r78 r78Var = new r78(mVar, (byte) 1);
                        mVar.h0 = r78Var;
                        pm.i3(r78Var, 5000L);
                        return;
                    }
                    return;
                }
                return;
            default:
                mVar.D0(jxbVar, tLObject);
                return;
        }
    }
}
