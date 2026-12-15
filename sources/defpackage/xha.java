package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class xha {
    public static final zk6 b = new zk6("Session", null);
    public final qpd a;

    public xha(Context context, String str, String str2) {
        qpd qpdVar;
        try {
            qpdVar = dmd.b(context).b0(str, str2, new bld(this));
        } catch (RemoteException | ln7 e) {
            dmd.a.a(e, "Unable to call %s on %s.", "newSessionImpl", ymd.class.getSimpleName());
            qpdVar = null;
        }
        this.a = qpdVar;
    }

    public final String a() {
        z6f.e("Must be called from the main thread.");
        qpd qpdVar = this.a;
        if (qpdVar != null) {
            try {
                dpd dpdVar = (dpd) qpdVar;
                Parcel T = dpdVar.T(dpdVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", qpd.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        z6f.e("Must be called from the main thread.");
        qpd qpdVar = this.a;
        if (qpdVar != null) {
            try {
                dpd dpdVar = (dpd) qpdVar;
                Parcel T = dpdVar.T(dpdVar.R(), 5);
                int i = qvd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", qpd.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        z6f.e("Must be called from the main thread.");
        qpd qpdVar = this.a;
        if (qpdVar != null) {
            try {
                dpd dpdVar = (dpd) qpdVar;
                Parcel T = dpdVar.T(dpdVar.R(), 6);
                int i = qvd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", qpd.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        qpd qpdVar = this.a;
        if (qpdVar == null) {
            return;
        }
        try {
            dpd dpdVar = (dpd) qpdVar;
            Parcel R = dpdVar.R();
            R.writeInt(i);
            dpdVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", qpd.class.getSimpleName());
        }
    }

    public final int e() {
        z6f.e("Must be called from the main thread.");
        qpd qpdVar = this.a;
        if (qpdVar != null) {
            try {
                dpd dpdVar = (dpd) qpdVar;
                Parcel T = dpdVar.T(dpdVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    dpd dpdVar2 = (dpd) qpdVar;
                    Parcel T2 = dpdVar2.T(dpdVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", qpd.class.getSimpleName());
            }
        }
        return 0;
    }

    public final hr5 f() {
        qpd qpdVar = this.a;
        if (qpdVar != null) {
            try {
                dpd dpdVar = (dpd) qpdVar;
                Parcel T = dpdVar.T(dpdVar.R(), 1);
                hr5 T2 = ez7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", qpd.class.getSimpleName());
            }
        }
        return null;
    }
}
