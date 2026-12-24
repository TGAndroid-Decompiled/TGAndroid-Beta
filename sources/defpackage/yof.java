package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class yof extends iid implements dpf {
    public final wof Z(o08 o08Var, lpf lpfVar) {
        wof iidVar;
        Parcel R = R();
        int i = a0e.a;
        R.writeStrongBinder(o08Var);
        R.writeInt(1);
        lpfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            iidVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof wof) {
                iidVar = (wof) queryLocalInterface;
            } else {
                iidVar = new iid(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return iidVar;
    }
}
