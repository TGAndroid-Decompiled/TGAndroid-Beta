package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum zwb implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<zwb> CREATOR = new lhd((byte) 8);
    public final String a;

    zwb(String str) {
        this.a = str;
    }

    public static zwb a(String str) {
        zwb[] values;
        for (zwb zwbVar : values()) {
            if (str.equals(zwbVar.a)) {
                return zwbVar;
            }
        }
        throw new Exception(te4.y("TokenBindingStatus ", str, " not supported"));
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
