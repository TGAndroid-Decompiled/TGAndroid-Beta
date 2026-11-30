package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class w5e extends c4 {
    public static final Parcelable.Creator<w5e> CREATOR = new xyd((byte) 27);
    public final int a;
    public final gie b;

    public w5e(int i, gie gieVar) {
        this.a = i;
        this.b = gieVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.k(parcel, 3, this.b, i);
        u2f.s(parcel, r);
    }
}
