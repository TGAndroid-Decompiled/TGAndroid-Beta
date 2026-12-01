package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum zyb implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<zyb> CREATOR = new rjd((byte) 8);
    public final String a;

    zyb(String str) {
        this.a = str;
    }

    public static zyb a(String str) {
        zyb[] values;
        for (zyb zybVar : values()) {
            if (str.equals(zybVar.a)) {
                return zybVar;
            }
        }
        throw new Exception(rw6.o("TokenBindingStatus ", str, " not supported"));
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
