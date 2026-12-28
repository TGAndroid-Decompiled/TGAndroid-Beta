package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class x5g extends c4 {
    public static final Parcelable.Creator<x5g> CREATOR = new l3g((byte) 15);
    public final int a;
    public final IBinder b;
    public final vu2 c;
    public final boolean d;
    public final boolean e;

    public x5g(int i, IBinder iBinder, vu2 vu2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = vu2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object o1gVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof x5g) {
                    x5g x5gVar = (x5g) obj;
                    if (this.c.equals(x5gVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            o1gVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof jp5) {
                                o1gVar = (jp5) queryLocalInterface;
                            } else {
                                o1gVar = new o1g(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = x5gVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof jp5) {
                                obj2 = (jp5) queryLocalInterface2;
                            } else {
                                obj2 = new o1g(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (tth.a(o1gVar, obj2)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.f(parcel, 2, this.b);
        wwh.k(parcel, 3, this.c, i);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        wwh.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        wwh.s(parcel, r);
    }
}
