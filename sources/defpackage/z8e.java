package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class z8e extends c4 {
    public static final Parcelable.Creator<z8e> CREATOR = new y4e((byte) 12);
    public final int a;
    public final boolean b;

    public z8e(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        c9f.s(parcel, r);
    }
}
