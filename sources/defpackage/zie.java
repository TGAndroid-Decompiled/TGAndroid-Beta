package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class zie extends c4 implements kl9 {
    public static final Parcelable.Creator<zie> CREATOR = new tbe((byte) 20);
    public final Status a;

    public zie(Status status) {
        this.a = status;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 1, this.a, i);
        u6f.s(parcel, r);
    }
}
