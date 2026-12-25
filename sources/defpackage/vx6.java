package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vx6 extends c4 {
    public static final Parcelable.Creator<vx6> CREATOR = new xpe((byte) 22);
    public final String a;

    public vx6(String str) {
        rjf.i(str, "json must not be null");
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.s(parcel, r);
    }
}
