package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
public final class ybg extends j27 {
    public static final el6 b = new el6("MediaRouterCallback", null);
    public final tag a;

    public ybg(tag tagVar) {
        dvh.h(tagVar);
        this.a = tagVar;
    }

    @Override
    public final void d(o27 o27Var) {
        try {
            tag tagVar = this.a;
            String str = o27Var.c;
            Bundle bundle = o27Var.s;
            Parcel R = tagVar.R();
            R.writeString(str);
            pig.c(R, bundle);
            tagVar.V(R, 1);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteAdded", tag.class.getSimpleName());
        }
    }

    @Override
    public final void e(o27 o27Var) {
        try {
            tag tagVar = this.a;
            String str = o27Var.c;
            Bundle bundle = o27Var.s;
            Parcel R = tagVar.R();
            R.writeString(str);
            pig.c(R, bundle);
            tagVar.V(R, 2);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteChanged", tag.class.getSimpleName());
        }
    }

    @Override
    public final void f(o27 o27Var) {
        try {
            tag tagVar = this.a;
            String str = o27Var.c;
            Bundle bundle = o27Var.s;
            Parcel R = tagVar.R();
            R.writeString(str);
            pig.c(R, bundle);
            tagVar.V(R, 3);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "onRouteRemoved", tag.class.getSimpleName());
        }
    }

    @Override
    public final void h(q27 q27Var, o27 o27Var, int i) {
        CastDevice b2;
        String str;
        CastDevice b3;
        tag tagVar = this.a;
        Integer valueOf = Integer.valueOf(i);
        String str2 = o27Var.c;
        el6 el6Var = b;
        Log.i(el6Var.a, el6Var.d("onRouteSelected with reason = %d, routeId = %s", valueOf, str2));
        if (o27Var.l != 1) {
            return;
        }
        if (str2 != null) {
            try {
                if (str2.endsWith("-groupRoute") && (b2 = CastDevice.b(o27Var.s)) != null) {
                    String str3 = b2.a;
                    if (str3.startsWith("__cast_nearby__")) {
                        str3 = str3.substring(16);
                    }
                    q27.b();
                    ArrayList arrayList = q27.c().j;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        o27 o27Var2 = (o27) obj;
                        str = o27Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (b3 = CastDevice.b(o27Var2.s)) != null) {
                            String str4 = b3.a;
                            if (str4.startsWith("__cast_nearby__")) {
                                str4 = str4.substring(16);
                            }
                            if (TextUtils.equals(str4, str3)) {
                                el6Var.b("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            } catch (RemoteException e) {
                el6Var.a(e, "Unable to call %s on %s.", "onRouteSelected", tag.class.getSimpleName());
                return;
            }
        }
        str = str2;
        Parcel T = tagVar.T(tagVar.R(), 7);
        int readInt = T.readInt();
        T.recycle();
        Bundle bundle = o27Var.s;
        if (readInt >= 220400000) {
            Parcel R = tagVar.R();
            R.writeString(str);
            R.writeString(str2);
            pig.c(R, bundle);
            tagVar.V(R, 8);
            return;
        }
        Parcel R2 = tagVar.R();
        R2.writeString(str);
        pig.c(R2, bundle);
        tagVar.V(R2, 4);
    }

    @Override
    public final void j(q27 q27Var, o27 o27Var, int i) {
        Integer valueOf = Integer.valueOf(i);
        String str = o27Var.c;
        el6 el6Var = b;
        Log.i(el6Var.a, el6Var.d("onRouteUnselected with reason = %d, routeId = %s", valueOf, str));
        if (o27Var.l != 1) {
            el6Var.b("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            tag tagVar = this.a;
            Bundle bundle = o27Var.s;
            Parcel R = tagVar.R();
            R.writeString(str);
            pig.c(R, bundle);
            R.writeInt(i);
            tagVar.V(R, 6);
        } catch (RemoteException e) {
            el6Var.a(e, "Unable to call %s on %s.", "onRouteUnselected", tag.class.getSimpleName());
        }
    }
}
