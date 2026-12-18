package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class zee {
    public static q7f a;

    public static pl0 a(Bitmap bitmap) {
        try {
            q7f q7fVar = a;
            mif.i(q7fVar, "IBitmapDescriptorFactory is not initialized");
            zve zveVar = (zve) q7fVar;
            Parcel R = zveVar.R();
            u6e.b(R, bitmap);
            Parcel Q = zveVar.Q(R, 6);
            ew5 T = l58.T(Q.readStrongBinder());
            Q.recycle();
            return new pl0(T, (byte) 0);
        } catch (RemoteException e) {
            hpd.i(e);
            return null;
        }
    }

    public static pl0 b(int i) {
        try {
            q7f q7fVar = a;
            mif.i(q7fVar, "IBitmapDescriptorFactory is not initialized");
            zve zveVar = (zve) q7fVar;
            Parcel R = zveVar.R();
            R.writeInt(i);
            Parcel Q = zveVar.Q(R, 1);
            ew5 T = l58.T(Q.readStrongBinder());
            Q.recycle();
            return new pl0(T, (byte) 0);
        } catch (RemoteException e) {
            hpd.i(e);
            return null;
        }
    }
}
