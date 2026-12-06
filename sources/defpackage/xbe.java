package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
public final class xbe extends rhd {
    public final IBinder g;
    public final kh0 h;

    public xbe(kh0 kh0Var, int i, IBinder iBinder, Bundle bundle) {
        super(kh0Var, i, bundle);
        this.h = kh0Var;
        this.g = iBinder;
    }

    @Override
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            r4f.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            kh0 kh0Var = this.h;
            String l = kh0Var.l();
            n59 n59Var = kh0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = kh0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = kh0Var.b(iBinder);
            if (b == null || (!kh0Var.y(2, 4, b) && !kh0Var.y(3, 4, b))) {
                return false;
            }
            kh0Var.z = null;
            Bundle g = kh0Var.g();
            if (n59Var != null) {
                ((j45) n59Var.b).onConnected(g);
                return true;
            }
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override
    public final void b(wu2 wu2Var) {
        kh0 kh0Var = this.h;
        he9 he9Var = kh0Var.u;
        if (he9Var != null) {
            ((k45) he9Var.b).onConnectionFailed(wu2Var);
        }
        kh0Var.s(wu2Var);
    }
}
