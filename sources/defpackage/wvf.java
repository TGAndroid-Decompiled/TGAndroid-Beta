package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class wvf extends kpd implements awf {
    public final uvf Z(l58 l58Var, iwf iwfVar) {
        uvf kpdVar;
        Parcel R = R();
        int i = x6e.a;
        R.writeStrongBinder(l58Var);
        R.writeInt(1);
        iwfVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            kpdVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabeler");
            if (queryLocalInterface instanceof uvf) {
                kpdVar = (uvf) queryLocalInterface;
            } else {
                kpdVar = new kpd(readStrongBinder, "com.google.mlkit.vision.label.aidls.IImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return kpdVar;
    }
}
