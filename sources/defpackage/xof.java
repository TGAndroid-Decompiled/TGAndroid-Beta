package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class xof extends iid implements cpf {
    public final vof Z(o08 o08Var, kpf kpfVar) {
        vof iidVar;
        Parcel R = R();
        int i = a0e.a;
        R.writeStrongBinder(o08Var);
        R.writeInt(1);
        kpfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            iidVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof vof) {
                iidVar = (vof) queryLocalInterface;
            } else {
                iidVar = new iid(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return iidVar;
    }
}
