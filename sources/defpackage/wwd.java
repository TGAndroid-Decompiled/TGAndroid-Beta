package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class wwd extends jpd {
    public static final jq6 d = new jq6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public wwd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            Set<u0e> set = this.b;
            jq6 jq6Var = d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                Log.i(jq6Var.a, jq6Var.d("onAppEnteredBackground", new Object[0]));
                this.c = (byte) 2;
                for (u0e u0eVar : set) {
                    x0e x0eVar = u0eVar.a;
                    x0e.f.b("Stopping RouteDiscovery.", new Object[0]);
                    x0eVar.c.clear();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        hsa hsaVar = x0eVar.e;
                        j87 j87Var = (j87) hsaVar.c;
                        if (j87Var == null) {
                            j87Var = j87.d((Context) hsaVar.b);
                            hsaVar.c = j87Var;
                        }
                        j87Var.h(x0eVar);
                    } else {
                        new yo9(Looper.getMainLooper(), (byte) 3).post(new b0e(x0eVar, (byte) 0));
                    }
                }
                parcel2.writeNoException();
                return true;
            }
            Log.i(jq6Var.a, jq6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            for (u0e u0eVar2 : set) {
                u0eVar2.a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        l58 l58Var = new l58(this);
        parcel2.writeNoException();
        l6e.d(parcel2, l58Var);
        return true;
    }
}
