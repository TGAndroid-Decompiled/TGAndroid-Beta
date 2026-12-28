package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class x7i extends o1g implements c8i {
    public final v7i Z(oz7 oz7Var, k8i k8iVar) {
        v7i o1gVar;
        Parcel R = R();
        int i = bjg.a;
        R.writeStrongBinder(oz7Var);
        R.writeInt(1);
        k8iVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            o1gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof v7i) {
                o1gVar = (v7i) queryLocalInterface;
            } else {
                o1gVar = new o1g(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return o1gVar;
    }
}
