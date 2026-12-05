package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class z23 extends c4 {
    public static final Parcelable.Creator<z23> CREATOR = new f41((byte) 12);
    public final String a;
    public final Bundle b;

    public z23(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 1, this.a);
        q6f.b(parcel, 2, this.b);
        q6f.s(parcel, r);
    }
}
