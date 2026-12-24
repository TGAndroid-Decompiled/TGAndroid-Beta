package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class zja {
    public static final ql6 b = new ql6("Session", null);
    public final mtd a;

    public zja(Context context, String str, String str2) {
        mtd mtdVar;
        try {
            mtdVar = ypd.b(context).b0(str, str2, new wod(this));
        } catch (RemoteException | to7 e) {
            ypd.a.a(e, "Unable to call %s on %s.", "newSessionImpl", tqd.class.getSimpleName());
            mtdVar = null;
        }
        this.a = mtdVar;
    }

    public final String a() {
        raf.e("Must be called from the main thread.");
        mtd mtdVar = this.a;
        if (mtdVar != null) {
            try {
                zsd zsdVar = (zsd) mtdVar;
                Parcel T = zsdVar.T(zsdVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", mtd.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        raf.e("Must be called from the main thread.");
        mtd mtdVar = this.a;
        if (mtdVar != null) {
            try {
                zsd zsdVar = (zsd) mtdVar;
                Parcel T = zsdVar.T(zsdVar.R(), 5);
                int i = ozd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", mtd.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        raf.e("Must be called from the main thread.");
        mtd mtdVar = this.a;
        if (mtdVar != null) {
            try {
                zsd zsdVar = (zsd) mtdVar;
                Parcel T = zsdVar.T(zsdVar.R(), 6);
                int i = ozd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", mtd.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        mtd mtdVar = this.a;
        if (mtdVar == null) {
            return;
        }
        try {
            zsd zsdVar = (zsd) mtdVar;
            Parcel R = zsdVar.R();
            R.writeInt(i);
            zsdVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", mtd.class.getSimpleName());
        }
    }

    public final int e() {
        raf.e("Must be called from the main thread.");
        mtd mtdVar = this.a;
        if (mtdVar != null) {
            try {
                zsd zsdVar = (zsd) mtdVar;
                Parcel T = zsdVar.T(zsdVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    zsd zsdVar2 = (zsd) mtdVar;
                    Parcel T2 = zsdVar2.T(zsdVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", mtd.class.getSimpleName());
            }
        }
        return 0;
    }

    public final xr5 f() {
        mtd mtdVar = this.a;
        if (mtdVar != null) {
            try {
                zsd zsdVar = (zsd) mtdVar;
                Parcel T = zsdVar.T(zsdVar.R(), 1);
                xr5 T2 = o08.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", mtd.class.getSimpleName());
            }
        }
        return null;
    }
}
