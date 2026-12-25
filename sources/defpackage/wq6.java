package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class wq6 extends c4 implements vu9 {
    public static final Parcelable.Creator<wq6> CREATOR = new jwd((byte) 3);
    public final Status a;
    public final xq6 b;

    public wq6(Status status, xq6 xq6Var) {
        this.a = status;
        this.b = xq6Var;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 1, this.a, i);
        nlf.k(parcel, 2, this.b, i);
        nlf.s(parcel, r);
    }
}
