package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class ywd {
    public final pg1 a;

    public ywd(pg1 pg1Var) {
        this.a = pg1Var;
    }

    public final void a() {
        pg1 pg1Var = this.a;
        rzd rzdVar = pg1Var.e;
        if (rzdVar != null) {
            try {
                lq9 lq9Var = pg1Var.j;
                if (lq9Var != null) {
                    lq9Var.u();
                }
                gzd gzdVar = (gzd) rzdVar;
                Parcel R = gzdVar.R();
                int i = r7e.a;
                R.writeInt(0);
                gzdVar.V(R, 1);
            } catch (RemoteException e) {
                pg1.m.a(e, "Unable to call %s on %s.", "onConnected", rzd.class.getSimpleName());
            }
            awd awdVar = pg1Var.l;
            if (awdVar != null) {
                pq2.L((pq2) awdVar.b, new a9g(new ou8(3)));
            }
        }
    }
}
