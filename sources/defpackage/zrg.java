package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class zrg {
    public static qjh a;

    public static pp6 a(Bitmap bitmap) {
        try {
            qjh qjhVar = a;
            dvh.i(qjhVar, "IBitmapDescriptorFactory is not initialized");
            b8h b8hVar = (b8h) qjhVar;
            Parcel R = b8hVar.R();
            yig.b(R, bitmap);
            Parcel Q = b8hVar.Q(R, 6);
            nr5 T = oz7.T(Q.readStrongBinder());
            Q.recycle();
            return new pp6(T);
        } catch (RemoteException e) {
            i1g.i(e);
            return null;
        }
    }

    public static pp6 b(int i) {
        try {
            qjh qjhVar = a;
            dvh.i(qjhVar, "IBitmapDescriptorFactory is not initialized");
            b8h b8hVar = (b8h) qjhVar;
            Parcel R = b8hVar.R();
            R.writeInt(i);
            Parcel Q = b8hVar.Q(R, 1);
            nr5 T = oz7.T(Q.readStrongBinder());
            Q.recycle();
            return new pp6(T);
        } catch (RemoteException e) {
            i1g.i(e);
            return null;
        }
    }
}
