package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class zad extends c4 {
    public static final Parcelable.Creator<zad> CREATOR = new p8d((byte) 15);
    public final int a;
    public final IBinder b;
    public final ft2 c;
    public final boolean d;
    public final boolean e;

    public zad(int i, IBinder iBinder, ft2 ft2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = ft2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object s6dVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof zad) {
                    zad zadVar = (zad) obj;
                    if (this.c.equals(zadVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            s6dVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof vj5) {
                                s6dVar = (vj5) queryLocalInterface;
                            } else {
                                s6dVar = new s6d(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = zadVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof vj5) {
                                obj2 = (vj5) queryLocalInterface2;
                            } else {
                                obj2 = new s6d(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (txe.a(s6dVar, obj2)) {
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
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.f(parcel, 2, this.b);
        a1f.k(parcel, 3, this.c, i);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        a1f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        a1f.s(parcel, r);
    }
}
