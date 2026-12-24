package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_bots_setCustomVerification;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class yu0 implements vd {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public yu0(long j, cqc cqcVar, int i, long j2, z28 z28Var) {
        this.b = j;
        this.e = cqcVar;
        this.c = i;
        this.d = j2;
        this.f = z28Var;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                vu0 vu0Var = (vu0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    TLMethod_bots_setCustomVerification tLMethod_bots_setCustomVerification = new TLMethod_bots_setCustomVerification();
                    tLMethod_bots_setCustomVerification.enabled = false;
                    int i2 = this.c;
                    tLMethod_bots_setCustomVerification.bot = pk7.u1(i2).q1(this.b);
                    tLMethod_bots_setCustomVerification.peer = pk7.u1(i2).l1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_bots_setCustomVerification, new km(zArr, vu0Var, (byte) 7));
                    return;
                }
                return;
            default:
                final cqc cqcVar = (cqc) obj2;
                final z28 z28Var = (z28) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    bkc bkcVar = new bkc() {
                        @Override
                        public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
                            cqc cqcVar2 = cqcVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            h00 h00Var = new h00(cqcVar2, i4, j3, eVar, z28Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = f85.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            f85.b(eVar, j, tL_inputCheckPasswordSRP, twoStepVerificationActivity, null, h00Var);
                        }
                    };
                    twoStepVerificationActivity.Z = (byte) 1;
                    twoStepVerificationActivity.b0 = bkcVar;
                    twoStepVerificationActivity.y0(new w75(T, twoStepVerificationActivity, (byte) 1));
                    return;
                }
                return;
        }
    }

    public yu0(boolean[] zArr, int i, long j, long j2, vu0 vu0Var) {
        this.e = zArr;
        this.c = i;
        this.b = j;
        this.d = j2;
        this.f = vu0Var;
    }
}
