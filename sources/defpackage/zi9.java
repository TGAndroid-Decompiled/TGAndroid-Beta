package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum zi9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<zi9> CREATOR = new ukd((byte) 5);
    public final String a;

    zi9(String str) {
        this.a = str;
    }

    public static zi9 a(String str) {
        zi9[] values;
        for (zi9 zi9Var : values()) {
            if (str.equals(zi9Var.a)) {
                return zi9Var;
            }
        }
        throw new Exception(ig4.y("Resident key requirement ", str, " not supported"));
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
