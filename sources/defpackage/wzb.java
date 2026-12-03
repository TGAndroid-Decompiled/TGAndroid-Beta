package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum wzb implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<wzb> CREATOR = new ukd((byte) 8);
    public final String a;

    wzb(String str) {
        this.a = str;
    }

    public static wzb a(String str) {
        wzb[] values;
        for (wzb wzbVar : values()) {
            if (str.equals(wzbVar.a)) {
                return wzbVar;
            }
        }
        throw new Exception(en4.x("TokenBindingStatus ", str, " not supported"));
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
