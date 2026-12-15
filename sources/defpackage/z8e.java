package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
public final class z8e extends wed implements rle {
    public final w2e Z(iz7 iz7Var, i2f i2fVar) {
        w2e wedVar;
        Parcel R = R();
        int i = owd.a;
        R.writeStrongBinder(iz7Var);
        R.writeInt(1);
        i2fVar.writeToParcel(R, 0);
        Parcel T = T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        if (readStrongBinder == null) {
            wedVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabeler");
            if (queryLocalInterface instanceof w2e) {
                wedVar = (w2e) queryLocalInterface;
            } else {
                wedVar = new wed(readStrongBinder, "com.google.android.gms.vision.label.internal.client.INativeImageLabeler", (byte) 7);
            }
        }
        T.recycle();
        return wedVar;
    }
}
