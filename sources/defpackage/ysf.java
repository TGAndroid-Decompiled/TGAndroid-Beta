package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ysf extends tcd {
    public final gtf Z(hy7 hy7Var, ssf ssfVar) {
        gtf createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = mud.a;
        obtain.writeStrongBinder(hy7Var);
        obtain.writeInt(1);
        ssfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<gtf> creator = gtf.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        gtf gtfVar = createFromParcel;
        T.recycle();
        return gtfVar;
    }
}
