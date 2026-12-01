package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class zi2 {
    public final n6f a;

    public zi2(n6f n6fVar) {
        t1f.h(n6fVar);
        this.a = n6fVar;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof zi2)) {
            return false;
        }
        try {
            n6f n6fVar = this.a;
            n6f n6fVar2 = ((zi2) obj).a;
            uwe uweVar = (uwe) n6fVar;
            Parcel R = uweVar.R();
            yqd.c(R, n6fVar2);
            Parcel Q = uweVar.Q(R, 17);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            p5d.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            uwe uweVar = (uwe) this.a;
            Parcel Q = uweVar.Q(uweVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            p5d.k(e);
            return 0;
        }
    }
}
