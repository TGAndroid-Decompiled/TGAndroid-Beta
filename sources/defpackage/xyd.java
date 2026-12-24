package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xyd extends c4 {
    public static final Parcelable.Creator<xyd> CREATOR = new psd((byte) 27);
    public final int a;

    public xyd(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.s(parcel, r);
    }
}
