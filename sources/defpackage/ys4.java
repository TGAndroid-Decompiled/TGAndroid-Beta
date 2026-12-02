package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ys4 implements Parcelable {
    public static final Parcelable.Creator<ys4> CREATOR = new e41((byte) 18);
    public String a;
    public int b;

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
    }
}
