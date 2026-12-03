package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class wzd {
    public static wse a;

    public static ls9 a(Bitmap bitmap) {
        try {
            wse wseVar = a;
            u2f.i(wseVar, "IBitmapDescriptorFactory is not initialized");
            fhe fheVar = (fhe) wseVar;
            Parcel R = fheVar.R();
            bsd.b(R, bitmap);
            Parcel Q = fheVar.Q(R, 6);
            wo5 T = zv7.T(Q.readStrongBinder());
            Q.recycle();
            return new ls9(T);
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }

    public static ls9 b(int i) {
        try {
            wse wseVar = a;
            u2f.i(wseVar, "IBitmapDescriptorFactory is not initialized");
            fhe fheVar = (fhe) wseVar;
            Parcel R = fheVar.R();
            R.writeInt(i);
            Parcel Q = fheVar.Q(R, 1);
            wo5 T = zv7.T(Q.readStrongBinder());
            Q.recycle();
            return new ls9(T);
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }
}
