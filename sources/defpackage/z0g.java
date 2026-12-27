package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class z0g {
    public static jtg a;

    public static mm0 a(Bitmap bitmap) {
        try {
            jtg jtgVar = a;
            g4h.i(jtgVar, "IBitmapDescriptorFactory is not initialized");
            thg thgVar = (thg) jtgVar;
            Parcel R = thgVar.R();
            qsf.b(R, bitmap);
            Parcel Q = thgVar.Q(R, 6);
            cx5 T = v68.T(Q.readStrongBinder());
            Q.recycle();
            return new mm0(T, (byte) 0);
        } catch (RemoteException e) {
            yaf.j(e);
            return null;
        }
    }

    public static mm0 b(int i) {
        try {
            jtg jtgVar = a;
            g4h.i(jtgVar, "IBitmapDescriptorFactory is not initialized");
            thg thgVar = (thg) jtgVar;
            Parcel R = thgVar.R();
            R.writeInt(i);
            Parcel Q = thgVar.Q(R, 1);
            cx5 T = v68.T(Q.readStrongBinder());
            Q.recycle();
            return new mm0(T, (byte) 0);
        } catch (RemoteException e) {
            yaf.j(e);
            return null;
        }
    }
}
