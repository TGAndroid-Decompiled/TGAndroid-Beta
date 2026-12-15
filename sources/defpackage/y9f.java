package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public abstract class y9f {
    public static void a(pq5 pq5Var) {
        if (pq5Var != null) {
            try {
                oq5 oq5Var = (oq5) pq5Var;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                obtain.writeInt(0);
                oq5Var.a.transact(3006, obtain, null, 1);
                obtain.recycle();
            } catch (RemoteException unused) {
            }
        }
    }
}
