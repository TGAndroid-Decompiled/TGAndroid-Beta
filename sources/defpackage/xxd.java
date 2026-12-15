package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xxd extends c4 {
    public static final Parcelable.Creator<xxd> CREATOR = new dwd((byte) 10);
    public final int a;

    public xxd(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.s(parcel, r);
    }
}
