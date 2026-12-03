package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class y7e extends c4 {
    public static final Parcelable.Creator<y7e> CREATOR = new z0e((byte) 27);
    public final int a;
    public final hke b;

    public y7e(int i, hke hkeVar) {
        this.a = i;
        this.b = hkeVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.k(parcel, 3, this.b, i);
        v4f.s(parcel, r);
    }
}
