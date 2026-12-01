package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
public final class yk2 extends c4 {
    public static final Parcelable.Creator<yk2> CREATOR = new efd((byte) 1);
    public final Intent a;

    public yk2(Intent intent) {
        this.a = intent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.k(parcel, 1, this.a, i);
        x3f.s(parcel, r);
    }
}
