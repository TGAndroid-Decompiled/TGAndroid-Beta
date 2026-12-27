package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xy4 implements Parcelable {
    public static final Parcelable.Creator<xy4> CREATOR = new a61((byte) 18);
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
