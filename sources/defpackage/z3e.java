package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class z3e extends c4 {
    public static final Parcelable.Creator<z3e> CREATOR = new n3e((byte) 1);
    public final int a;
    public final int b;

    public z3e(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        r7f.s(parcel, r);
    }
}
