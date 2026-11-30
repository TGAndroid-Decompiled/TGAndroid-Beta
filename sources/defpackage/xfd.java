package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class xfd extends j8d {
    public static final rg6 d = new rg6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public xfd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            Set<wjd> set = this.b;
            rg6 rg6Var = d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                Log.i(rg6Var.a, rg6Var.d("onAppEnteredBackground", new Object[0]));
                this.c = (byte) 2;
                for (wjd wjdVar : set) {
                    zjd zjdVar = wjdVar.a;
                    zjd.f.b("Stopping RouteDiscovery.", new Object[0]);
                    zjdVar.c.clear();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        gbb gbbVar = zjdVar.e;
                        qy6 qy6Var = (qy6) gbbVar.c;
                        if (qy6Var == null) {
                            qy6Var = qy6.d((Context) gbbVar.b);
                            gbbVar.c = qy6Var;
                        }
                        qy6Var.h(zjdVar);
                    } else {
                        new qc9(Looper.getMainLooper(), (byte) 3).post(new djd(zjdVar, (byte) 0));
                    }
                }
                parcel2.writeNoException();
                return true;
            }
            Log.i(rg6Var.a, rg6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            for (wjd wjdVar2 : set) {
                wjdVar2.a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        eu7 eu7Var = new eu7(this);
        parcel2.writeNoException();
        ppd.d(parcel2, eu7Var);
        return true;
    }
}
