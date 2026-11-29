package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class z1f {
    public static void a(am5 am5Var) {
        if (am5Var != null) {
            try {
                zl5 zl5Var = (zl5) am5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                zl5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
