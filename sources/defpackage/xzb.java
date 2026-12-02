package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum xzb implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<xzb> CREATOR = new vkd((byte) 8);
    public final String a;

    xzb(String str) {
        this.a = str;
    }

    public static xzb a(String str) {
        xzb[] values;
        for (xzb xzbVar : values()) {
            if (str.equals(xzbVar.a)) {
                return xzbVar;
            }
        }
        throw new Exception(jg4.y("TokenBindingStatus ", str, " not supported"));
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
