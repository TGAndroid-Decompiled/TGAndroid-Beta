package defpackage;

import android.os.Bundle;
import org.telegram.messenger.a;
public final class y65 implements q65 {
    public final kq5 a;

    public y65(kq5 kq5Var) {
        this.a = kq5Var;
    }

    @Override
    public final void onConnected(Bundle bundle) {
        qk6 qk6Var = (qk6) this.a;
        qk6Var.M = true;
        try {
            ((ue3) a.i()).checkLocationSettings(qk6Var.O, new jk6(qk6Var, (byte) 1));
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
