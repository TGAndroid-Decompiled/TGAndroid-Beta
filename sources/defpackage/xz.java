package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum xz implements Parcelable {
    PLATFORM("platform"),
    CROSS_PLATFORM("cross-platform");
    
    public static final Parcelable.Creator<xz> CREATOR = new veg((byte) 26);
    public final String a;

    xz(String str) {
        this.a = str;
    }

    public static xz a(String str) {
        xz[] values;
        for (xz xzVar : values()) {
            if (str.equals(xzVar.a)) {
                return xzVar;
            }
        }
        throw new Exception(zo6.o("Attachment ", str, " not supported"));
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final String toString() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
    }
}
