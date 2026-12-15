package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class zld extends ked {
    public static final zk6 d = new zk6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public zld() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            Set<ypd> set = this.b;
            zk6 zk6Var = d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                Log.i(zk6Var.a, zk6Var.d("onAppEnteredBackground", new Object[0]));
                this.c = (byte) 2;
                for (ypd ypdVar : set) {
                    bqd bqdVar = ypdVar.a;
                    bqd.f.b("Stopping RouteDiscovery.", new Object[0]);
                    bqdVar.c.clear();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        jgc jgcVar = bqdVar.e;
                        l27 l27Var = (l27) jgcVar.c;
                        if (l27Var == null) {
                            l27Var = l27.d((Context) jgcVar.b);
                            jgcVar.c = l27Var;
                        }
                        l27Var.h(bqdVar);
                    } else {
                        new xh9(Looper.getMainLooper(), (byte) 3).post(new fpd(bqdVar, (byte) 0));
                    }
                }
                parcel2.writeNoException();
                return true;
            }
            Log.i(zk6Var.a, zk6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            for (ypd ypdVar2 : set) {
                ypdVar2.a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        ez7 ez7Var = new ez7(this);
        parcel2.writeNoException();
        qvd.d(parcel2, ez7Var);
        return true;
    }
}
