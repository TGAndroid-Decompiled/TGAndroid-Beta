package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
public final class yhe extends rnd {
    public final IBinder g;
    public final rh0 h;

    public yhe(rh0 rh0Var, int i, IBinder iBinder, Bundle bundle) {
        super(rh0Var, i, bundle);
        this.h = rh0Var;
        this.g = iBinder;
    }

    @Override
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            saf.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            rh0 rh0Var = this.h;
            String l = rh0Var.l();
            k59 k59Var = rh0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = rh0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = rh0Var.b(iBinder);
            if (b == null || (!rh0Var.y(2, 4, b) && !rh0Var.y(3, 4, b))) {
                return false;
            }
            rh0Var.z = null;
            Bundle g = rh0Var.g();
            if (k59Var != null) {
                ((q65) k59Var.b).onConnected(g);
                return true;
            }
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override
    public final void b(kv2 kv2Var) {
        rh0 rh0Var = this.h;
        rdd rddVar = rh0Var.u;
        if (rddVar != null) {
            ((r65) rddVar.b).onConnectionFailed(kv2Var);
        }
        rh0Var.s(kv2Var);
    }
}
