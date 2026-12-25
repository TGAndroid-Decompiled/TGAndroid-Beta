package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
public final class yud extends c4 {
    public static final Parcelable.Creator<yud> CREATOR = new msd((byte) 15);
    public final int a;
    public final IBinder b;
    public final tx2 c;
    public final boolean d;
    public final boolean e;

    public yud(int i, IBinder iBinder, tx2 tx2Var, boolean z, boolean z2) {
        this.a = i;
        this.b = iBinder;
        this.c = tx2Var;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        Object pqdVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof yud) {
                    yud yudVar = (yud) obj;
                    if (this.c.equals(yudVar.c)) {
                        Object obj2 = null;
                        IBinder iBinder = this.b;
                        if (iBinder == null) {
                            pqdVar = null;
                        } else {
                            int i = f5.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof dv5) {
                                pqdVar = (dv5) queryLocalInterface;
                            } else {
                                pqdVar = new pqd(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        IBinder iBinder2 = yudVar.b;
                        if (iBinder2 != null) {
                            int i2 = f5.b;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof dv5) {
                                obj2 = (dv5) queryLocalInterface2;
                            } else {
                                obj2 = new pqd(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                        }
                        if (lif.a(pqdVar, obj2)) {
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
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        nlf.f(parcel, 2, this.b);
        nlf.k(parcel, 3, this.c, i);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        nlf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        nlf.s(parcel, r);
    }
}
