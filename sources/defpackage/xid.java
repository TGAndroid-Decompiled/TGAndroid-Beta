package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class xid extends jy6 {
    public static final rg6 b = new rg6("MediaRouterCallback", null);
    public final shd a;

    public xid(shd shdVar) {
        r0f.h(shdVar);
        this.a = shdVar;
    }

    @Override
    public final void d(oy6 oy6Var) {
        try {
            shd shdVar = this.a;
            String str = oy6Var.c;
            Bundle bundle = oy6Var.s;
            Parcel R = shdVar.R();
            R.writeString(str);
            ppd.c(R, bundle);
            shdVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", shd.class.getSimpleName());
        }
    }

    @Override
    public final void e(oy6 oy6Var) {
        try {
            shd shdVar = this.a;
            String str = oy6Var.c;
            Bundle bundle = oy6Var.s;
            Parcel R = shdVar.R();
            R.writeString(str);
            ppd.c(R, bundle);
            shdVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", shd.class.getSimpleName());
        }
    }

    @Override
    public final void f(oy6 oy6Var) {
        try {
            shd shdVar = this.a;
            String str = oy6Var.c;
            Bundle bundle = oy6Var.s;
            Parcel R = shdVar.R();
            R.writeString(str);
            ppd.c(R, bundle);
            shdVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", shd.class.getSimpleName());
        }
    }

    @Override
    public final void h(qy6 qy6Var, oy6 oy6Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        shd shdVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = oy6Var.c;
        rg6 rg6Var = b;
        Log.i(rg6Var.a, rg6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (oy6Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(oy6Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    qy6.b();
                    ArrayList arrayList = qy6.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        oy6 oy6Var2 = (oy6) obj;
                        str = oy6Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(oy6Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                rg6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                rg6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", shd.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = shdVar.T(shdVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = oy6Var.s;
        if (readInt >= 220400000) {
            Parcel R = shdVar.R();
            R.writeString(str);
            R.writeString(str2);
            ppd.c(R, bundle);
            shdVar.V(R, 8);
            return;
        }
        Parcel R2 = shdVar.R();
        R2.writeString(str);
        ppd.c(R2, bundle);
        shdVar.V(R2, 4);
    }

    @Override
    public final void j(qy6 qy6Var, oy6 oy6Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = oy6Var.c;
        rg6 rg6Var = b;
        Log.i(rg6Var.a, rg6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (oy6Var.l != 1) {
            rg6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            shd shdVar = this.a;
            Bundle bundle = oy6Var.s;
            Parcel R = shdVar.R();
            R.writeString(str);
            ppd.c(R, bundle);
            R.writeInt(i);
            shdVar.V(R, 6);
        } catch (RemoteException e) {
            rg6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", shd.class.getSimpleName());
        }
    }
}
