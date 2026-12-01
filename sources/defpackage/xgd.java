package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class xgd extends j9d {
    public static final oh6 d = new oh6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public xgd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            Set<wkd> set = this.b;
            oh6 oh6Var = d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                Log.i(oh6Var.a, oh6Var.d("onAppEnteredBackground", new Object[0]));
                this.c = (byte) 2;
                for (wkd wkdVar : set) {
                    zkd zkdVar = wkdVar.a;
                    zkd.f.b("Stopping RouteDiscovery.", new Object[0]);
                    zkdVar.c.clear();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        thb thbVar = zkdVar.e;
                        oz6 oz6Var = (oz6) thbVar.c;
                        if (oz6Var == null) {
                            oz6Var = oz6.d((Context) thbVar.b);
                            thbVar.c = oz6Var;
                        }
                        oz6Var.h(zkdVar);
                    } else {
                        new rd9(Looper.getMainLooper(), (byte) 3).post(new dkd(zkdVar, (byte) 0));
                    }
                }
                parcel2.writeNoException();
                return true;
            }
            Log.i(oh6Var.a, oh6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            for (wkd wkdVar2 : set) {
                wkdVar2.a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        fv7 fv7Var = new fv7(this);
        parcel2.writeNoException();
        pqd.d(parcel2, fv7Var);
        return true;
    }
}
