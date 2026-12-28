package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class y23 extends c4 {
    public static final Parcelable.Creator<y23> CREATOR = new x41((byte) 12);
    public final String a;
    public final Bundle b;

    public y23(String str, Bundle bundle) {
        str.getClass();
        bundle.getClass();
        this.a = str;
        this.b = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 1, this.a);
        wwh.b(parcel, 2, this.b);
        wwh.s(parcel, r);
    }
}
