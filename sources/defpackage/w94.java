package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class w94 extends c4 {
    public static final Parcelable.Creator<w94> CREATOR = new p41((byte) 17);
    public final Bundle a;

    public w94(Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = r7f.r(parcel, 20293);
        r7f.b(parcel, 1, this.a);
        r7f.s(parcel, r);
    }
}
