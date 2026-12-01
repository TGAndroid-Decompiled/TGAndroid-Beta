package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class yea {
    public static final ph6 c = new ph6("SessionManager", null);
    public final ykd a;
    public final Context b;

    public yea(ykd ykdVar, Context context) {
        this.a = ykdVar;
        this.b = context;
    }

    public final void a(zea zeaVar) {
        w1f.e("Must be called from the main thread.");
        try {
            ykd ykdVar = this.a;
            tnd tndVar = new tnd(zeaVar);
            Parcel R = ykdVar.R();
            sqd.d(R, tndVar);
            ykdVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", ykd.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        ph6 ph6Var = c;
        w1f.e("Must be called from the main thread.");
        try {
            Log.i(ph6Var.a, ph6Var.d("End session for %s", this.b.getPackageName()));
            ykd ykdVar = this.a;
            Parcel R = ykdVar.R();
            int i = sqd.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            ykdVar.V(R, 6);
        } catch (RemoteException e) {
            ph6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", ykd.class.getSimpleName());
        }
    }

    public final ae1 c() {
        w1f.e("Must be called from the main thread.");
        sda d = d();
        if (d != null && (d instanceof ae1)) {
            return (ae1) d;
        }
        return null;
    }

    public final sda d() {
        w1f.e("Must be called from the main thread.");
        try {
            ykd ykdVar = this.a;
            Parcel T = ykdVar.T(ykdVar.R(), 1);
            bo5 T2 = iv7.T(T.readStrongBinder());
            T.recycle();
            return (sda) iv7.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", ykd.class.getSimpleName());
            return null;
        }
    }
}
