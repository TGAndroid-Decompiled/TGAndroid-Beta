package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class xle extends yrd implements oye {
    public final ufe Z(a78 a78Var, eff effVar) {
        ufe yrdVar;
        Parcel R = R();
        int i = m9e.a;
        R.writeStrongBinder(a78Var);
        R.writeInt(1);
        effVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            yrdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof ufe) {
                yrdVar = (ufe) queryLocalInterface;
            } else {
                yrdVar = new yrd(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return yrdVar;
    }
}
