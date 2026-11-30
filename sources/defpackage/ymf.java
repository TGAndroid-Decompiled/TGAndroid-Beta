package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ymf extends s6d {
    public final gnf Z(ws7 ws7Var, smf smfVar) {
        gnf createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = kod.a;
        obtain.writeStrongBinder(ws7Var);
        obtain.writeInt(1);
        smfVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<gnf> creator = gnf.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        gnf gnfVar = createFromParcel;
        T.recycle();
        return gnfVar;
    }
}
