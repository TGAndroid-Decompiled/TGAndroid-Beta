package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class x8e extends ued implements ple {
    public final u2e Z(hz7 hz7Var, g2f g2fVar) {
        u2e uedVar;
        Parcel R = R();
        int i = mwd.a;
        R.writeStrongBinder(hz7Var);
        R.writeInt(1);
        g2fVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            uedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof u2e) {
                uedVar = (u2e) queryLocalInterface;
            } else {
                uedVar = new ued(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return uedVar;
    }
}
