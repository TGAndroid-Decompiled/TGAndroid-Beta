package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class wr6 {
    public final dld a;

    public wr6(dld dldVar) {
        l7f.h(dldVar);
        this.a = dldVar;
    }

    public final void a(el0 el0Var) {
        dld dldVar = this.a;
        try {
            kr5 kr5Var = el0Var.a;
            jxf jxfVar = (jxf) dldVar;
            Parcel R = jxfVar.R();
            lwd.c(R, kr5Var);
            jxfVar.V(R, 18);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof wr6)) {
            return false;
        }
        try {
            dld dldVar = this.a;
            dld dldVar2 = ((wr6) obj).a;
            jxf jxfVar = (jxf) dldVar;
            Parcel R = jxfVar.R();
            lwd.c(R, dldVar2);
            Parcel Q = jxfVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            zad.g(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            jxf jxfVar = (jxf) this.a;
            Parcel Q = jxfVar.Q(jxfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            zad.g(e);
            return 0;
        }
    }
}
