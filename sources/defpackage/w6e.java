package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class w6e extends c4 {
    public static final Parcelable.Creator<w6e> CREATOR = new wzd((byte) 27);
    public final int a;
    public final fje b;

    public w6e(int i, fje fjeVar) {
        this.a = i;
        this.b = fjeVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u3f.k(parcel, 3, this.b, i);
        u3f.s(parcel, r);
    }
}
