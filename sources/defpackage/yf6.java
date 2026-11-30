package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class yf6 extends c4 implements zh9 {
    public static final Parcelable.Creator<yf6> CREATOR = new bed((byte) 3);
    public final Status a;
    public final zf6 b;

    public yf6(Status status, zf6 zf6Var) {
        this.a = status;
        this.b = zf6Var;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 1, this.a, i);
        u2f.k(parcel, 2, this.b, i);
        u2f.s(parcel, r);
    }
}
