package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class vzd extends c87 {
    public static final jq6 b = new jq6("MediaRouterCallback", null);
    public final ryd a;

    public vzd(ryd rydVar) {
        mif.h(rydVar);
        this.a = rydVar;
    }

    @Override
    public final void d(h87 h87Var) {
        try {
            ryd rydVar = this.a;
            String str = h87Var.c;
            Bundle bundle = h87Var.s;
            Parcel R = rydVar.R();
            R.writeString(str);
            l6e.c(R, bundle);
            rydVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", ryd.class.getSimpleName());
        }
    }

    @Override
    public final void e(h87 h87Var) {
        try {
            ryd rydVar = this.a;
            String str = h87Var.c;
            Bundle bundle = h87Var.s;
            Parcel R = rydVar.R();
            R.writeString(str);
            l6e.c(R, bundle);
            rydVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", ryd.class.getSimpleName());
        }
    }

    @Override
    public final void f(h87 h87Var) {
        try {
            ryd rydVar = this.a;
            String str = h87Var.c;
            Bundle bundle = h87Var.s;
            Parcel R = rydVar.R();
            R.writeString(str);
            l6e.c(R, bundle);
            rydVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", ryd.class.getSimpleName());
        }
    }

    @Override
    public final void h(j87 j87Var, h87 h87Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        ryd rydVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = h87Var.c;
        jq6 jq6Var = b;
        Log.i(jq6Var.a, jq6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (h87Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(h87Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    j87.b();
                    ArrayList arrayList = j87.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        h87 h87Var2 = (h87) obj;
                        str = h87Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(h87Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                jq6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                jq6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", ryd.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = rydVar.T(rydVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = h87Var.s;
        if (readInt >= 220400000) {
            Parcel R = rydVar.R();
            R.writeString(str);
            R.writeString(str2);
            l6e.c(R, bundle);
            rydVar.V(R, 8);
            return;
        }
        Parcel R2 = rydVar.R();
        R2.writeString(str);
        l6e.c(R2, bundle);
        rydVar.V(R2, 4);
    }

    @Override
    public final void j(j87 j87Var, h87 h87Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = h87Var.c;
        jq6 jq6Var = b;
        Log.i(jq6Var.a, jq6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (h87Var.l != 1) {
            jq6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            ryd rydVar = this.a;
            Bundle bundle = h87Var.s;
            Parcel R = rydVar.R();
            R.writeString(str);
            l6e.c(R, bundle);
            R.writeInt(i);
            rydVar.V(R, 6);
        } catch (RemoteException e) {
            jq6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", ryd.class.getSimpleName());
        }
    }
}
