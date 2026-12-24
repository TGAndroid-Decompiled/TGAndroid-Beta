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
public final class vvd extends hid implements IInterface {
    public static final ql6 i = new ql6("MediaRouterProxy", null);
    public final u37 b;
    public final ve1 c;
    public final HashMap d;
    public final dxd e;
    public final boolean f;

    public vvd(Context context, u37 u37Var, ve1 ve1Var, ne4 ne4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = u37Var;
        this.c = ve1Var;
        int i2 = Build.VERSION.SDK_INT;
        ql6 ql6Var = i;
        if (i2 <= 32) {
            Log.i(ql6Var.a, ql6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        ql6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new dxd(ve1Var);
        Intent intent = new Intent(context, y77.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            kof.a(mkf.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        ne4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new zob(this, ve1Var, false, (byte) 15));
    }

    public final void T(b57 b57Var) {
        ue3 ue3Var;
        this.b.getClass();
        u37.b();
        h65 c = u37.c();
        c.D = b57Var;
        if (b57Var != null) {
            ue3Var = new ue3(c, b57Var);
        } else {
            ue3Var = null;
        }
        ue3 ue3Var2 = c.C;
        if (ue3Var2 != null) {
            ue3Var2.o();
        }
        c.C = ue3Var;
        if (ue3Var != null) {
            c.l();
        }
    }

    public final void U(m37 m37Var, int i2) {
        Set<n37> set = (Set) this.d.get(m37Var);
        if (set != null) {
            for (n37 n37Var : set) {
                this.b.a(m37Var, n37Var, i2);
            }
        }
    }

    public final void V(m37 m37Var) {
        Set<n37> set = (Set) this.d.get(m37Var);
        if (set != null) {
            for (n37 n37Var : set) {
                this.b.h(n37Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        prd prdVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        u37 u37Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) ozd.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof prd) {
                        prdVar = (prd) queryLocalInterface;
                    } else {
                        prdVar = new iid(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                ozd.b(parcel);
                m37 b = m37.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new vsd(prdVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                ozd.b(parcel);
                m37 b2 = m37.b((Bundle) ozd.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new yj9(Looper.getMainLooper(), (byte) 3).post(new jr(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                ozd.b(parcel);
                m37 b3 = m37.b((Bundle) ozd.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new yj9(Looper.getMainLooper(), (byte) 3).post(new dx4(this, b3, (byte) 19));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                ozd.b(parcel);
                m37 b4 = m37.b((Bundle) ozd.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    u37Var.getClass();
                    u37.b();
                    h65 c = u37.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            w37 w37Var = c.u;
                            if (w37Var != null && w37Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                s37 s37Var = (s37) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && s37Var.d()) || ((z && !s37Var.d() && s37Var.c() != c.r) || !s37Var.h(b4))) {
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
                ozd.b(parcel);
                ql6 ql6Var = i;
                ql6Var.b("select route with routeId = %s", readString);
                u37Var.getClass();
                u37.b();
                ArrayList arrayList2 = u37.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        s37 s37Var2 = (s37) obj;
                        if (s37Var2.c.equals(readString)) {
                            ql6Var.b("media route is found and selected", new Object[0]);
                            u37.b();
                            u37.c().i(s37Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                u37Var.getClass();
                u37.b();
                s37 s37Var3 = u37.c().v;
                if (s37Var3 != null) {
                    u37.b();
                    u37.c().i(s37Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                cub.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                u37Var.getClass();
                u37.b();
                s37 s37Var4 = u37.c().v;
                if (s37Var4 != null) {
                    boolean equals = u37.f().c.equals(s37Var4.c);
                    parcel2.writeNoException();
                    int i6 = ozd.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                cub.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                ozd.b(parcel);
                u37Var.getClass();
                u37.b();
                ArrayList arrayList3 = u37.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        s37 s37Var5 = (s37) obj2;
                        if (s37Var5.c.equals(readString2)) {
                            bundle = s37Var5.s;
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
                u37Var.getClass();
                String str = u37.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<n37> set : hashMap.values()) {
                    for (n37 n37Var : set) {
                        u37Var.h(n37Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                u37Var.getClass();
                u37.b();
                s37 s37Var6 = u37.c().w;
                if (s37Var6 != null && u37.f().c.equals(s37Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = ozd.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                ozd.b(parcel);
                u37Var.getClass();
                u37.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
