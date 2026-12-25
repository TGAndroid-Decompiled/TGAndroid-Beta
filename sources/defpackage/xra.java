package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public final class xra {
    public static final pr6 c = new pr6("SessionManager", null);
    public final y1e a;
    public final Context b;

    public xra(y1e y1eVar, Context context) {
        this.a = y1eVar;
        this.b = context;
    }

    public final void a(yra yraVar) {
        rjf.e("Must be called from the main thread.");
        try {
            y1e y1eVar = this.a;
            r4e r4eVar = new r4e(yraVar);
            Parcel R = y1eVar.R();
            r7e.d(R, r4eVar);
            y1eVar.V(R, 2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "addSessionManagerListener", y1e.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        pr6 pr6Var = c;
        rjf.e("Must be called from the main thread.");
        try {
            Log.i(pr6Var.a, pr6Var.d("End session for %s", this.b.getPackageName()));
            y1e y1eVar = this.a;
            Parcel R = y1eVar.R();
            int i = r7e.a;
            R.writeInt(1);
            R.writeInt(z ? 1 : 0);
            y1eVar.V(R, 6);
        } catch (RemoteException e) {
            pr6Var.a(e, "Unable to call %s on %s.", "endCurrentSession", y1e.class.getSimpleName());
        }
    }

    public final pg1 c() {
        rjf.e("Must be called from the main thread.");
        rqa d = d();
        if (d != null && (d instanceof pg1)) {
            return (pg1) d;
        }
        return null;
    }

    public final rqa d() {
        rjf.e("Must be called from the main thread.");
        try {
            y1e y1eVar = this.a;
            Parcel T = y1eVar.T(y1eVar.R(), 1);
            hx5 T2 = m68.T(T.readStrongBinder());
            T.recycle();
            return (rqa) m68.U(T2);
        } catch (RemoteException e) {
            c.a(e, "Unable to call %s on %s.", "getWrappedCurrentSession", y1e.class.getSimpleName());
            return null;
        }
    }
}
