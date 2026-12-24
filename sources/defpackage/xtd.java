package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Set;
public final class xtd implements jud {
    public final lud a;

    public xtd(lud ludVar) {
        this.a = ludVar;
    }

    @Override
    public final void E(int i) {
        lud ludVar = this.a;
        ludVar.h();
        ludVar.p.j(i);
    }

    @Override
    public final boolean Q() {
        lud ludVar = this.a;
        ludVar.o.getClass();
        ludVar.h();
        return true;
    }

    @Override
    public final fj0 c(fj0 fj0Var) {
        lud ludVar = this.a;
        try {
            gud gudVar = ludVar.o;
            ab7 ab7Var = gudVar.Q;
            ((Set) ab7Var.b).add(fj0Var);
            fj0Var.g.set((evd) ab7Var.c);
            zp zpVar = fj0Var.o;
            yb5 yb5Var = (yb5) gudVar.I.get(zpVar);
            zkf.i(yb5Var, "Appropriate Api was not requested.");
            if (!yb5Var.q() && ludVar.i.containsKey(zpVar)) {
                fj0Var.o(new Status(17, null, null, null));
                return fj0Var;
            }
            try {
                fj0Var.n(yb5Var);
            } catch (DeadObjectException e) {
                fj0Var.o(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                fj0Var.o(new Status(8, e2.getLocalizedMessage(), null, null));
            }
            return fj0Var;
        } catch (DeadObjectException unused) {
            wtd wtdVar = new wtd(this, this);
            eud eudVar = ludVar.e;
            eudVar.sendMessage(eudVar.obtainMessage(1, wtdVar));
            return fj0Var;
        }
    }

    @Override
    public final void X() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void e(Bundle bundle) {
    }

    @Override
    public final void V(vx2 vx2Var, bq bqVar, boolean z) {
    }
}
