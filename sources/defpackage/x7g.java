package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class x7g extends yrd {
    public final f8g Z(a78 a78Var, r7g r7gVar) {
        f8g createFromParcel;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.c);
        int i = n9e.a;
        obtain.writeStrongBinder(a78Var);
        obtain.writeInt(1);
        r7gVar.writeToParcel(obtain, 0);
        Parcel T = T(obtain, 3);
        Parcelable.Creator<f8g> creator = f8g.CREATOR;
        if (T.readInt() == 0) {
            createFromParcel = null;
        } else {
            createFromParcel = creator.createFromParcel(T);
        }
        f8g f8gVar = createFromParcel;
        T.recycle();
        return f8gVar;
    }
}
