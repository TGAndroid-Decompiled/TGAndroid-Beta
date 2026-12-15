package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class yr6 {
    public final fld a;

    public yr6(fld fldVar) {
        n7f.h(fldVar);
        this.a = fldVar;
    }

    public final void a(el0 el0Var) {
        fld fldVar = this.a;
        try {
            mr5 mr5Var = el0Var.a;
            lxf lxfVar = (lxf) fldVar;
            Parcel R = lxfVar.R();
            nwd.c(R, mr5Var);
            lxfVar.V(R, 18);
        } catch (RemoteException e) {
            bbd.g(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof yr6)) {
            return false;
        }
        try {
            fld fldVar = this.a;
            fld fldVar2 = ((yr6) obj).a;
            lxf lxfVar = (lxf) fldVar;
            Parcel R = lxfVar.R();
            nwd.c(R, fldVar2);
            Parcel Q = lxfVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            bbd.g(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            lxf lxfVar = (lxf) this.a;
            Parcel Q = lxfVar.Q(lxfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            bbd.g(e);
            return 0;
        }
    }
}
