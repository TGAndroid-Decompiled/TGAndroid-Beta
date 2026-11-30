package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class zcd {
    public final od1 a;

    public zcd(od1 od1Var) {
        this.a = od1Var;
    }

    public final void a() {
        od1 od1Var = this.a;
        vfd vfdVar = od1Var.e;
        if (vfdVar != null) {
            try {
                dc9 dc9Var = od1Var.j;
                if (dc9Var != null) {
                    dc9Var.u();
                }
                kfd kfdVar = (kfd) vfdVar;
                Parcel R = kfdVar.R();
                int i = xnd.a;
                R.writeInt(0);
                kfdVar.V(R, 1);
            } catch (RemoteException e) {
                od1.m.a(e, "Unable to call %s on %s.", "onConnected", vfd.class.getSimpleName());
            }
            rde rdeVar = od1Var.l;
            if (rdeVar != null) {
                jm2.K((jm2) rdeVar.b, new kpf(new rg8(3)));
            }
        }
    }
}
