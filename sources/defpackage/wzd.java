package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class wzd {
    public static wse a;

    public static ks9 a(Bitmap bitmap) {
        try {
            wse wseVar = a;
            u2f.i(wseVar, "IBitmapDescriptorFactory is not initialized");
            fhe fheVar = (fhe) wseVar;
            Parcel R = fheVar.R();
            bsd.b(R, bitmap);
            Parcel Q = fheVar.Q(R, 6);
            uo5 T = yv7.T(Q.readStrongBinder());
            Q.recycle();
            return new ks9(T);
        } catch (RemoteException e) {
            g7d.k(e);
            return null;
        }
    }

    public static ks9 b(int i) {
        try {
            wse wseVar = a;
            u2f.i(wseVar, "IBitmapDescriptorFactory is not initialized");
            fhe fheVar = (fhe) wseVar;
            Parcel R = fheVar.R();
            R.writeInt(i);
            Parcel Q = fheVar.Q(R, 1);
            uo5 T = yv7.T(Q.readStrongBinder());
            Q.recycle();
            return new ks9(T);
        } catch (RemoteException e) {
            g7d.k(e);
            return null;
        }
    }
}
