package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class z7e extends c4 {
    public static final Parcelable.Creator<z7e> CREATOR = new w7e((byte) 11);
    public final int a;

    public z7e(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.s(parcel, r);
    }
}
