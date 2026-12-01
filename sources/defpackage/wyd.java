package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class wyd {
    public static xre a;

    public static tr9 a(Bitmap bitmap) {
        try {
            xre xreVar = a;
            w1f.i(xreVar, "IBitmapDescriptorFactory is not initialized");
            gge ggeVar = (gge) xreVar;
            Parcel R = ggeVar.R();
            brd.b(R, bitmap);
            Parcel Q = ggeVar.Q(R, 6);
            bo5 T = iv7.T(Q.readStrongBinder());
            Q.recycle();
            return new tr9(T);
        } catch (RemoteException e) {
            s5d.k(e);
            return null;
        }
    }

    public static tr9 b(int i) {
        try {
            xre xreVar = a;
            w1f.i(xreVar, "IBitmapDescriptorFactory is not initialized");
            gge ggeVar = (gge) xreVar;
            Parcel R = ggeVar.R();
            R.writeInt(i);
            Parcel Q = ggeVar.Q(R, 1);
            bo5 T = iv7.T(Q.readStrongBinder());
            Q.recycle();
            return new tr9(T);
        } catch (RemoteException e) {
            s5d.k(e);
            return null;
        }
    }
}
