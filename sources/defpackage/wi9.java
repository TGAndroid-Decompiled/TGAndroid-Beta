package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class wi9 extends c4 {
    public static final Parcelable.Creator<wi9> CREATOR = new r37((byte) 17);
    public final Bundle a;
    public pt b;

    public wi9(Bundle bundle) {
        this.a = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.b(parcel, 2, this.a);
        o9f.s(parcel, r);
    }
}
