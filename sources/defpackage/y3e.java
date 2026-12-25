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
public final class y3e extends oqd implements IInterface {
    public static final pr6 i = new pr6("MediaRouterProxy", null);
    public final g97 b;
    public final og1 c;
    public final HashMap d;
    public final g5e e;
    public final boolean f;

    public y3e(Context context, g97 g97Var, og1 og1Var, fj4 fj4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = g97Var;
        this.c = og1Var;
        int i2 = Build.VERSION.SDK_INT;
        pr6 pr6Var = i;
        if (i2 <= 32) {
            Log.i(pr6Var.a, pr6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        pr6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new g5e(og1Var);
        Intent intent = new Intent(context, jd7.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            nwf.a(osf.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        fj4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new t7b(this, og1Var, (byte) 18));
    }

    public final void T(ma7 ma7Var) {
        z63 z63Var;
        this.b.getClass();
        g97.b();
        sb5 c = g97.c();
        c.D = ma7Var;
        if (ma7Var != null) {
            z63Var = new z63(c, ma7Var);
        } else {
            z63Var = null;
        }
        z63 z63Var2 = c.C;
        if (z63Var2 != null) {
            z63Var2.i();
        }
        c.C = z63Var;
        if (z63Var != null) {
            c.l();
        }
    }

    public final void U(y87 y87Var, int i2) {
        Set<z87> set = (Set) this.d.get(y87Var);
        if (set != null) {
            for (z87 z87Var : set) {
                this.b.a(y87Var, z87Var, i2);
            }
        }
    }

    public final void V(y87 y87Var) {
        Set<z87> set = (Set) this.d.get(y87Var);
        if (set != null) {
            for (z87 z87Var : set) {
                this.b.h(z87Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        wzd wzdVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        g97 g97Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) r7e.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof wzd) {
                        wzdVar = (wzd) queryLocalInterface;
                    } else {
                        wzdVar = new pqd(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                r7e.b(parcel);
                y87 b = y87.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new a1e(wzdVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                r7e.b(parcel);
                y87 b2 = y87.b((Bundle) r7e.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new rp9(Looper.getMainLooper(), (byte) 3).post(new ks(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                r7e.b(parcel);
                y87 b3 = y87.b((Bundle) r7e.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new rp9(Looper.getMainLooper(), (byte) 3).post(new dde(this, b3, (byte) 17));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                r7e.b(parcel);
                y87 b4 = y87.b((Bundle) r7e.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    g97Var.getClass();
                    g97.b();
                    sb5 c = g97.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            i97 i97Var = c.u;
                            if (i97Var != null && i97Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                e97 e97Var = (e97) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && e97Var.d()) || ((z && !e97Var.d() && e97Var.c() != c.r) || !e97Var.h(b4))) {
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
                r7e.b(parcel);
                pr6 pr6Var = i;
                pr6Var.b("select route with routeId = %s", readString);
                g97Var.getClass();
                g97.b();
                ArrayList arrayList2 = g97.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        e97 e97Var2 = (e97) obj;
                        if (e97Var2.c.equals(readString)) {
                            pr6Var.b("media route is found and selected", new Object[0]);
                            g97.b();
                            g97.c().i(e97Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                g97Var.getClass();
                g97.b();
                e97 e97Var3 = g97.c().v;
                if (e97Var3 != null) {
                    g97.b();
                    g97.c().i(e97Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                qac.g("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                g97Var.getClass();
                g97.b();
                e97 e97Var4 = g97.c().v;
                if (e97Var4 != null) {
                    boolean equals = g97.f().c.equals(e97Var4.c);
                    parcel2.writeNoException();
                    int i6 = r7e.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                qac.g("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                r7e.b(parcel);
                g97Var.getClass();
                g97.b();
                ArrayList arrayList3 = g97.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        e97 e97Var5 = (e97) obj2;
                        if (e97Var5.c.equals(readString2)) {
                            bundle = e97Var5.s;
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
                g97Var.getClass();
                String str = g97.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<z87> set : hashMap.values()) {
                    for (z87 z87Var : set) {
                        g97Var.h(z87Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                g97Var.getClass();
                g97.b();
                e97 e97Var6 = g97.c().w;
                if (e97Var6 != null && g97.f().c.equals(e97Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = r7e.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                r7e.b(parcel);
                g97Var.getClass();
                g97.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
