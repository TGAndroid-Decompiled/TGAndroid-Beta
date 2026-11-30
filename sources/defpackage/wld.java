package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
public final class wld extends j8d implements IInterface {
    public static final rg6 i = new rg6("MediaRouterProxy", null);
    public final qy6 b;
    public final nd1 c;
    public final HashMap d;
    public final end e;
    public final boolean f;

    public wld(Context context, qy6 qy6Var, nd1 nd1Var, sb4 sb4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = qy6Var;
        this.c = nd1Var;
        int i2 = Build.VERSION.SDK_INT;
        rg6 rg6Var = i;
        if (i2 <= 32) {
            Log.i(rg6Var.a, rg6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        rg6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new end(nd1Var);
        Intent intent = new Intent(context, t27.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            oef.a(qaf.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        sb4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new ylc(this, nd1Var, false, (byte) 11));
    }

    public final void T(wz6 wz6Var) {
        cn3 cn3Var;
        this.b.getClass();
        qy6.b();
        s15 c = qy6.c();
        c.D = wz6Var;
        if (wz6Var != null) {
            cn3Var = new cn3(c, wz6Var, (byte) 6);
        } else {
            cn3Var = null;
        }
        cn3 cn3Var2 = c.C;
        if (cn3Var2 != null) {
            cn3Var2.o();
        }
        c.C = cn3Var;
        if (cn3Var != null) {
            c.l();
        }
    }

    public final void U(iy6 iy6Var, int i2) {
        Set<jy6> set = (Set) this.d.get(iy6Var);
        if (set != null) {
            for (jy6 jy6Var : set) {
                this.b.a(iy6Var, jy6Var, i2);
            }
        }
    }

    public final void V(iy6 iy6Var) {
        Set<jy6> set = (Set) this.d.get(iy6Var);
        if (set != null) {
            for (jy6 jy6Var : set) {
                this.b.h(jy6Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        shd shdVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        qy6 qy6Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) ppd.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof shd) {
                        shdVar = (shd) queryLocalInterface;
                    } else {
                        shdVar = new k8d(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                ppd.b(parcel);
                iy6 b = iy6.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new xid(shdVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                ppd.b(parcel);
                iy6 b2 = iy6.b((Bundle) ppd.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new qc9(Looper.getMainLooper(), (byte) 3).post(new jq(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                ppd.b(parcel);
                iy6 b3 = iy6.b((Bundle) ppd.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new qc9(Looper.getMainLooper(), (byte) 3).post(new zt4(this, b3, (byte) 19));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                ppd.b(parcel);
                iy6 b4 = iy6.b((Bundle) ppd.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    qy6Var.getClass();
                    qy6.b();
                    s15 c = qy6.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            sy6 sy6Var = c.u;
                            if (sy6Var != null && sy6Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                oy6 oy6Var = (oy6) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && oy6Var.d()) || ((z && !oy6Var.d() && oy6Var.c() != c.r) || !oy6Var.h(b4))) {
                                }
                            }
                        }
                        i3 = 1;
                    }
                }
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 5:
                String readString = parcel.readString();
                ppd.b(parcel);
                rg6 rg6Var = i;
                rg6Var.b("select route with routeId = %s", readString);
                qy6Var.getClass();
                qy6.b();
                ArrayList arrayList2 = qy6.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        oy6 oy6Var2 = (oy6) obj;
                        if (oy6Var2.c.equals(readString)) {
                            rg6Var.b("media route is found and selected", new Object[0]);
                            qy6.b();
                            qy6.c().i(oy6Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                qy6Var.getClass();
                qy6.b();
                oy6 oy6Var3 = qy6.c().v;
                if (oy6Var3 != null) {
                    qy6.b();
                    qy6.c().i(oy6Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                llb.g("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                qy6Var.getClass();
                qy6.b();
                oy6 oy6Var4 = qy6.c().v;
                if (oy6Var4 != null) {
                    boolean equals = qy6.f().c.equals(oy6Var4.c);
                    parcel2.writeNoException();
                    int i6 = ppd.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                llb.g("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                ppd.b(parcel);
                qy6Var.getClass();
                qy6.b();
                ArrayList arrayList3 = qy6.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        oy6 oy6Var5 = (oy6) obj2;
                        if (oy6Var5.c.equals(readString2)) {
                            bundle = oy6Var5.s;
                        }
                    }
                }
                parcel2.writeNoException();
                if (bundle == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                bundle.writeToParcel(parcel2, 1);
                return true;
            case 9:
                qy6Var.getClass();
                String str = qy6.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<jy6> set : hashMap.values()) {
                    for (jy6 jy6Var : set) {
                        qy6Var.h(jy6Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                qy6Var.getClass();
                qy6.b();
                oy6 oy6Var6 = qy6.c().w;
                if (oy6Var6 != null && qy6.f().c.equals(oy6Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = ppd.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                ppd.b(parcel);
                qy6Var.getClass();
                qy6.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
