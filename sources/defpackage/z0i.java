package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class z0i {
    public static void a(vq5 vq5Var) {
        if (vq5Var != null) {
            try {
                uq5 uq5Var = (uq5) vq5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                uq5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
