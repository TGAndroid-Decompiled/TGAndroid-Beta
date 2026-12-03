package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;
public final class zhd extends lad {
    public static final ii6 d = new ii6("AppVisibilityProxy", null);
    public static final boolean e = true;
    public final Set b;
    public byte c;

    public zhd() {
        super("com.google.android.gms.cast.framework.IAppVisibilityListener", (byte) 4);
        this.b = DesugarCollections.synchronizedSet(new HashSet());
        this.c = e ? (byte) 1 : (byte) 0;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            Set<zld> set = this.b;
            ii6 ii6Var = d;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                Log.i(ii6Var.a, ii6Var.d("onAppEnteredBackground", new Object[0]));
                this.c = (byte) 2;
                for (zld zldVar : set) {
                    cmd cmdVar = zldVar.a;
                    cmd.f.b("Stopping RouteDiscovery.", new Object[0]);
                    cmdVar.c.clear();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        ipb ipbVar = cmdVar.e;
                        h07 h07Var = (h07) ipbVar.c;
                        if (h07Var == null) {
                            h07Var = h07.d((Context) ipbVar.b);
                            ipbVar.c = h07Var;
                        }
                        h07Var.h(cmdVar);
                    } else {
                        new ke9(Looper.getMainLooper(), (byte) 3).post(new gld(cmdVar, (byte) 0));
                    }
                }
                parcel2.writeNoException();
                return true;
            }
            Log.i(ii6Var.a, ii6Var.d("onAppEnteredForeground", new Object[0]));
            this.c = (byte) 1;
            for (zld zldVar2 : set) {
                zldVar2.a.m();
            }
            parcel2.writeNoException();
            return true;
        }
        yv7 yv7Var = new yv7(this);
        parcel2.writeNoException();
        srd.d(parcel2, yv7Var);
        return true;
    }
}
