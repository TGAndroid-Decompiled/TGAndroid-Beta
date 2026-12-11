package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class zid {
    public final we1 a;

    public zid(we1 we1Var) {
        this.a = we1Var;
    }

    public final void a() {
        we1 we1Var = this.a;
        wld wldVar = we1Var.e;
        if (wldVar != null) {
            try {
                ph9 ph9Var = we1Var.j;
                if (ph9Var != null) {
                    ph9Var.u();
                }
                lld lldVar = (lld) wldVar;
                Parcel R = lldVar.R();
                int i = ztd.a;
                R.writeInt(0);
                lldVar.V(R, 1);
            } catch (RemoteException e) {
                we1.m.a(e, "Unable to call %s on %s.", "onConnected", wld.class.getSimpleName());
            }
            ykd ykdVar = we1Var.l;
            if (ykdVar != null) {
                ao2.L((ao2) ykdVar.b, new lvf(new gm8(3)));
            }
        }
    }
}
