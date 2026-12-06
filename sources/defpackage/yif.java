package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class yif extends hcd implements djf {
    public final wif Z(px7 px7Var, ljf ljfVar) {
        wif hcdVar;
        Parcel R = R();
        int i = ztd.a;
        R.writeStrongBinder(px7Var);
        R.writeInt(1);
        ljfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            hcdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof wif) {
                hcdVar = (wif) queryLocalInterface;
            } else {
                hcdVar = new hcd(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return hcdVar;
    }
}
