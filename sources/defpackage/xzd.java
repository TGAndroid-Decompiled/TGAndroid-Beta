package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class xzd {
    public static xse a;

    public static ls9 a(Bitmap bitmap) {
        try {
            xse xseVar = a;
            v2f.i(xseVar, "IBitmapDescriptorFactory is not initialized");
            ghe gheVar = (ghe) xseVar;
            Parcel R = gheVar.R();
            csd.b(R, bitmap);
            Parcel Q = gheVar.Q(R, 6);
            vo5 T = zv7.T(Q.readStrongBinder());
            Q.recycle();
            return new ls9(T);
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }

    public static ls9 b(int i) {
        try {
            xse xseVar = a;
            v2f.i(xseVar, "IBitmapDescriptorFactory is not initialized");
            ghe gheVar = (ghe) xseVar;
            Parcel R = gheVar.R();
            R.writeInt(i);
            Parcel Q = gheVar.Q(R, 1);
            vo5 T = zv7.T(Q.readStrongBinder());
            Q.recycle();
            return new ls9(T);
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }
}
