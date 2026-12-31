package defpackage;

import android.os.Bundle;
public final class xv0 extends wu1 {
    public final byte je = 1;
    public boolean ke;
    public final s8d le;
    public final long me;
    public final Object ne;

    public xv0(Bundle bundle, s8d s8dVar, s8d[] s8dVarArr, long j) {
        super(bundle);
        this.le = s8dVar;
        this.ne = s8dVarArr;
        this.me = j;
    }

    @Override
    public final void onBecomeFullyVisible() {
        byte b = this.je;
        long j = this.me;
        Object obj = this.ne;
        s8d s8dVar = this.le;
        switch (b) {
            case 0:
                super.onBecomeFullyVisible();
                if (!this.ke) {
                    this.ke = true;
                    j41.b0(this).I(2131623990, rf6.a0(null, null, 2131751662, iif.r(s8dVar)), pm.S2(rf6.a0(null, null, 2131751663, iif.r(((ww0) obj).b0)), -1, 0, new uu(this, j, (byte) 3), null)).j();
                    return;
                }
                return;
            default:
                super.onBecomeFullyVisible();
                if (!this.ke) {
                    this.ke = true;
                    j41.b0(this).I(2131623990, rf6.a0(null, null, 2131751662, iif.r(s8dVar)), pm.S2(rf6.a0(null, null, 2131751663, iif.r(((s8d[]) obj)[0])), -1, 0, new uu(this, j, (byte) 18), null)).j();
                    return;
                }
                return;
        }
    }

    public xv0(ww0 ww0Var, Bundle bundle, s8d s8dVar, long j) {
        super(bundle);
        this.ne = ww0Var;
        this.le = s8dVar;
        this.me = j;
    }
}
