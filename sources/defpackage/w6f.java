package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class w6f extends c4 {
    public static final Parcelable.Creator<w6f> CREATOR = new kaf((byte) 3);
    public final int a;

    public w6f(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.s(parcel, r);
    }
}
