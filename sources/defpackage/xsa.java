package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class xsa {
    public static final sr6 c = new sr6("SessionManager", null);
    public final h3e a;
    public final Context b;

    public xsa(h3e h3eVar, Context context) {
        this.a = h3eVar;
        this.b = context;
    }

    public final void a(ysa ysaVar) {
        zkf.e("Must be called from the main thread.");
        try {
            h3e h3eVar = this.a;
            a6e a6eVar = new a6e(ysaVar);
            Parcel R = h3eVar.R();
            a9e.d(R, a6eVar);
            h3eVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", h3e.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        sr6 sr6Var = c;
        zkf.e("Must be called from the main thread.");
        try {
            Log.i(sr6Var.a, sr6Var.d("End session for %s", this.b.getPackageName()));
            h3e h3eVar = this.a;
            Parcel R = h3eVar.R();
            int i = a9e.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            h3eVar.V(R, 6);
        } catch (RemoteException e) {
            sr6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", h3e.class.getSimpleName());
        }
    }

    public final rg1 c() {
        zkf.e("Must be called from the main thread.");
        rra d = d();
        if (d != null && (d instanceof rg1)) {
            return (rg1) d;
        }
        return null;
    }

    public final rra d() {
        zkf.e("Must be called from the main thread.");
        try {
            h3e h3eVar = this.a;
            Parcel T = h3eVar.T(h3eVar.R(), 1);
            lx5 T2 = a78.T(T.readStrongBinder());
            T.recycle();
            return (rra) a78.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", h3e.class.getSimpleName());
            return null;
        }
    }
}
