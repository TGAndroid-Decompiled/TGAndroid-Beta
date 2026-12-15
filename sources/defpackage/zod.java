package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class zod extends e27 {
    public static final zk6 b = new zk6("MediaRouterCallback", null);
    public final und a;

    public zod(und undVar) {
        z6f.h(undVar);
        this.a = undVar;
    }

    @Override
    public final void d(j27 j27Var) {
        try {
            und undVar = this.a;
            String str = j27Var.c;
            Bundle bundle = j27Var.s;
            Parcel R = undVar.R();
            R.writeString(str);
            qvd.c(R, bundle);
            undVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", und.class.getSimpleName());
        }
    }

    @Override
    public final void e(j27 j27Var) {
        try {
            und undVar = this.a;
            String str = j27Var.c;
            Bundle bundle = j27Var.s;
            Parcel R = undVar.R();
            R.writeString(str);
            qvd.c(R, bundle);
            undVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", und.class.getSimpleName());
        }
    }

    @Override
    public final void f(j27 j27Var) {
        try {
            und undVar = this.a;
            String str = j27Var.c;
            Bundle bundle = j27Var.s;
            Parcel R = undVar.R();
            R.writeString(str);
            qvd.c(R, bundle);
            undVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", und.class.getSimpleName());
        }
    }

    @Override
    public final void h(l27 l27Var, j27 j27Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        und undVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = j27Var.c;
        zk6 zk6Var = b;
        Log.i(zk6Var.a, zk6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (j27Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(j27Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    l27.b();
                    ArrayList arrayList = l27.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        j27 j27Var2 = (j27) obj;
                        str = j27Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(j27Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                zk6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                zk6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", und.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = undVar.T(undVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = j27Var.s;
        if (readInt >= 220400000) {
            Parcel R = undVar.R();
            R.writeString(str);
            R.writeString(str2);
            qvd.c(R, bundle);
            undVar.V(R, 8);
            return;
        }
        Parcel R2 = undVar.R();
        R2.writeString(str);
        qvd.c(R2, bundle);
        undVar.V(R2, 4);
    }

    @Override
    public final void j(l27 l27Var, j27 j27Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = j27Var.c;
        zk6 zk6Var = b;
        Log.i(zk6Var.a, zk6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (j27Var.l != 1) {
            zk6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            und undVar = this.a;
            Bundle bundle = j27Var.s;
            Parcel R = undVar.R();
            R.writeString(str);
            qvd.c(R, bundle);
            R.writeInt(i);
            undVar.V(R, 6);
        } catch (RemoteException e) {
            zk6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", und.class.getSimpleName());
        }
    }
}
