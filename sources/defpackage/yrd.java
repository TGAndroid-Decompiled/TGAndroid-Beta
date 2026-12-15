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
public final class yrd extends ked implements IInterface {
    public static final zk6 i = new zk6("MediaRouterProxy", null);
    public final l27 b;
    public final ze1 c;
    public final HashMap d;
    public final gtd e;
    public final boolean f;

    public yrd(Context context, l27 l27Var, ze1 ze1Var, ne4 ne4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = l27Var;
        this.c = ze1Var;
        int i2 = Build.VERSION.SDK_INT;
        zk6 zk6Var = i;
        if (i2 <= 32) {
            Log.i(zk6Var.a, zk6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        zk6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new gtd(ze1Var);
        Intent intent = new Intent(context, p67.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            okf.a(qgf.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        ne4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new bza(this, ze1Var, (byte) 17));
    }

    public final void T(s37 s37Var) {
        jp3 jp3Var;
        this.b.getClass();
        l27.b();
        t55 c = l27.c();
        c.D = s37Var;
        if (s37Var != null) {
            jp3Var = new jp3(c, s37Var, (byte) 6);
        } else {
            jp3Var = null;
        }
        jp3 jp3Var2 = c.C;
        if (jp3Var2 != null) {
            jp3Var2.o();
        }
        c.C = jp3Var;
        if (jp3Var != null) {
            c.l();
        }
    }

    public final void U(d27 d27Var, int i2) {
        Set<e27> set = (Set) this.d.get(d27Var);
        if (set != null) {
            for (e27 e27Var : set) {
                this.b.a(d27Var, e27Var, i2);
            }
        }
    }

    public final void V(d27 d27Var) {
        Set<e27> set = (Set) this.d.get(d27Var);
        if (set != null) {
            for (e27 e27Var : set) {
                this.b.h(e27Var);
            }
        }
    }

    @Override
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        boolean z;
        und undVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        l27 l27Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) qvd.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    if (queryLocalInterface instanceof und) {
                        undVar = (und) queryLocalInterface;
                    } else {
                        undVar = new led(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                    }
                }
                qvd.b(parcel);
                d27 b = d27.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new zod(undVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                int readInt = parcel.readInt();
                qvd.b(parcel);
                d27 b2 = d27.b((Bundle) qvd.a(parcel, Bundle.CREATOR));
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new xh9(Looper.getMainLooper(), (byte) 3).post(new jr(this, b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                qvd.b(parcel);
                d27 b3 = d27.b((Bundle) qvd.a(parcel, Bundle.CREATOR));
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new xh9(Looper.getMainLooper(), (byte) 3).post(new tw4(this, b3, (byte) 19));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                int readInt2 = parcel.readInt();
                qvd.b(parcel);
                d27 b4 = d27.b((Bundle) qvd.a(parcel, Bundle.CREATOR));
                if (b4 != null) {
                    l27Var.getClass();
                    l27.b();
                    t55 c = l27.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            n27 n27Var = c.u;
                            if (n27Var != null && n27Var.c && c.f()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                j27 j27Var = (j27) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && j27Var.d()) || ((z && !j27Var.d() && j27Var.c() != c.r) || !j27Var.h(b4))) {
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
                qvd.b(parcel);
                zk6 zk6Var = i;
                zk6Var.b("select route with routeId = %s", readString);
                l27Var.getClass();
                l27.b();
                ArrayList arrayList2 = l27.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        j27 j27Var2 = (j27) obj;
                        if (j27Var2.c.equals(readString)) {
                            zk6Var.b("media route is found and selected", new Object[0]);
                            l27.b();
                            l27.c().i(j27Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                l27Var.getClass();
                l27.b();
                j27 j27Var3 = l27.c().v;
                if (j27Var3 != null) {
                    l27.b();
                    l27.c().i(j27Var3, 3);
                    parcel2.writeNoException();
                    return true;
                }
                irb.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 7:
                l27Var.getClass();
                l27.b();
                j27 j27Var4 = l27.c().v;
                if (j27Var4 != null) {
                    boolean equals = l27.f().c.equals(j27Var4.c);
                    parcel2.writeNoException();
                    int i6 = qvd.a;
                    parcel2.writeInt(equals ? 1 : 0);
                    return true;
                }
                irb.b("There is no default route.  The media router has not yet been fully initialized.");
                return false;
            case 8:
                String readString2 = parcel.readString();
                qvd.b(parcel);
                l27Var.getClass();
                l27.b();
                ArrayList arrayList3 = l27.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        j27 j27Var5 = (j27) obj2;
                        if (j27Var5.c.equals(readString2)) {
                            bundle = j27Var5.s;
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
                l27Var.getClass();
                String str = l27.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                for (Set<e27> set : hashMap.values()) {
                    for (e27 e27Var : set) {
                        l27Var.h(e27Var);
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                l27Var.getClass();
                l27.b();
                j27 j27Var6 = l27.c().w;
                if (j27Var6 != null && l27.f().c.equals(j27Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = qvd.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                qvd.b(parcel);
                l27Var.getClass();
                l27.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
