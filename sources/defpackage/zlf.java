package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class zlf {
    public static void a(nw5 nw5Var) {
        if (nw5Var != null) {
            try {
                mw5 mw5Var = (mw5) nw5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                mw5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
