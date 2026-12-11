package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yk2 extends c4 {
    public static final Parcelable.Creator<yk2> CREATOR = new p41((byte) 9);
    public final boolean a;

    public yk2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        i7f.s(parcel, r);
    }
}
