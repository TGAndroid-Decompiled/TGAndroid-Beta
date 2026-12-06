package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class xu0 implements td {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final long d;
    public final Object e;
    public final Object f;

    public xu0(long j, kza kzaVar, int i, long j2, h56 h56Var) {
        this.b = j;
        this.e = kzaVar;
        this.c = i;
        this.d = j2;
        this.f = h56Var;
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                uu0 uu0Var = (uu0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                    setcustomverification.enabled = false;
                    setcustomverification.flags |= 1;
                    int i2 = this.c;
                    setcustomverification.bot = qh7.s1(i2).o1(this.b);
                    setcustomverification.peer = qh7.s1(i2).j1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(setcustomverification, new dm(zArr, uu0Var, (byte) 7));
                    return;
                }
                return;
            default:
                final kza kzaVar = (kza) obj2;
                final h56 h56Var = (h56) obj;
                final e S = LaunchActivity.S();
                if (S != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    xec xecVar = new xec() {
                        @Override
                        public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
                            kza kzaVar2 = kzaVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            a00 a00Var = new a00(kzaVar2, i4, j3, eVar, h56Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = y55.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            y55.b(eVar, j, tL_inputCheckPasswordSRP, twoStepVerificationActivity, null, a00Var);
                        }
                    };
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = xecVar;
                    twoStepVerificationActivity.x0(new o55(S, twoStepVerificationActivity, (byte) 1));
                    return;
                }
                return;
        }
    }

    public xu0(boolean[] zArr, int i, long j, long j2, uu0 uu0Var) {
        this.e = zArr;
        this.c = i;
        this.b = j;
        this.d = j2;
        this.f = uu0Var;
    }
}
