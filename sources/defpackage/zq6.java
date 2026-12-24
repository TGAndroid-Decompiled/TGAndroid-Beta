package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class zq6 extends c4 implements vv9 {
    public static final Parcelable.Creator<zq6> CREATOR = new sxd((byte) 3);
    public final Status a;
    public final ar6 b;

    public zq6(Status status, ar6 ar6Var) {
        this.a = status;
        this.b = ar6Var;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 1, this.a, i);
        umf.k(parcel, 2, this.b, i);
        umf.s(parcel, r);
    }
}
