package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class vy6 {
    public final nhf a;

    public vy6(nhf nhfVar) {
        g4h.h(nhfVar);
        this.a = nhfVar;
    }

    public final void a(mm0 mm0Var) {
        nhf nhfVar = this.a;
        try {
            cx5 cx5Var = mm0Var.a;
            kth kthVar = (kth) nhfVar;
            Parcel R = kthVar.R();
            qsf.c(R, cx5Var);
            kthVar.V(R, 18);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof vy6)) {
            return false;
        }
        try {
            nhf nhfVar = this.a;
            nhf nhfVar2 = ((vy6) obj).a;
            kth kthVar = (kth) nhfVar;
            Parcel R = kthVar.R();
            qsf.c(R, nhfVar2);
            Parcel Q = kthVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            yaf.j(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            kth kthVar = (kth) this.a;
            Parcel Q = kthVar.Q(kthVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            yaf.j(e);
            return 0;
        }
    }
}
