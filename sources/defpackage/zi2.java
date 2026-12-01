package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class zi2 {
    public final r6f a;

    public zi2(r6f r6fVar) {
        x1f.h(r6fVar);
        this.a = r6fVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof zi2)) {
            return false;
        }
        try {
            r6f r6fVar = this.a;
            r6f r6fVar2 = ((zi2) obj).a;
            ywe yweVar = (ywe) r6fVar;
            Parcel R = yweVar.R();
            crd.c(R, r6fVar2);
            Parcel Q = yweVar.Q(R, 17);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            u5d.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            ywe yweVar = (ywe) this.a;
            Parcel Q = yweVar.Q(yweVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            u5d.k(e);
            return 0;
        }
    }
}
