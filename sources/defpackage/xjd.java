package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class xjd extends hz6 {
    public static final oh6 b = new oh6("MediaRouterCallback", null);
    public final sid a;

    public xjd(sid sidVar) {
        t1f.h(sidVar);
        this.a = sidVar;
    }

    @Override
    public final void d(mz6 mz6Var) {
        try {
            sid sidVar = this.a;
            String str = mz6Var.c;
            Bundle bundle = mz6Var.s;
            Parcel R = sidVar.R();
            R.writeString(str);
            pqd.c(R, bundle);
            sidVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", sid.class.getSimpleName());
        }
    }

    @Override
    public final void e(mz6 mz6Var) {
        try {
            sid sidVar = this.a;
            String str = mz6Var.c;
            Bundle bundle = mz6Var.s;
            Parcel R = sidVar.R();
            R.writeString(str);
            pqd.c(R, bundle);
            sidVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", sid.class.getSimpleName());
        }
    }

    @Override
    public final void f(mz6 mz6Var) {
        try {
            sid sidVar = this.a;
            String str = mz6Var.c;
            Bundle bundle = mz6Var.s;
            Parcel R = sidVar.R();
            R.writeString(str);
            pqd.c(R, bundle);
            sidVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", sid.class.getSimpleName());
        }
    }

    @Override
    public final void h(oz6 oz6Var, mz6 mz6Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        sid sidVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = mz6Var.c;
        oh6 oh6Var = b;
        Log.i(oh6Var.a, oh6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (mz6Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(mz6Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    oz6.b();
                    ArrayList arrayList = oz6.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        mz6 mz6Var2 = (mz6) obj;
                        str = mz6Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(mz6Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                oh6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                oh6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", sid.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = sidVar.T(sidVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = mz6Var.s;
        if (readInt >= 220400000) {
            Parcel R = sidVar.R();
            R.writeString(str);
            R.writeString(str2);
            pqd.c(R, bundle);
            sidVar.V(R, 8);
            return;
        }
        Parcel R2 = sidVar.R();
        R2.writeString(str);
        pqd.c(R2, bundle);
        sidVar.V(R2, 4);
    }

    @Override
    public final void j(oz6 oz6Var, mz6 mz6Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = mz6Var.c;
        oh6 oh6Var = b;
        Log.i(oh6Var.a, oh6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (mz6Var.l != 1) {
            oh6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            sid sidVar = this.a;
            Bundle bundle = mz6Var.s;
            Parcel R = sidVar.R();
            R.writeString(str);
            pqd.c(R, bundle);
            R.writeInt(i);
            sidVar.V(R, 6);
        } catch (RemoteException e) {
            oh6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", sid.class.getSimpleName());
        }
    }
}
