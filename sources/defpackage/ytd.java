package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ytd extends c4 {
    public static final Parcelable.Creator<ytd> CREATOR = new eud((byte) 0);
    public final int a;

    public ytd(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.s(parcel, r);
    }
}
