package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum zf9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<zf9> CREATOR = new zgd((byte) 5);
    public final String a;

    zf9(String str) {
        this.a = str;
    }

    public static zf9 a(String str) {
        zf9[] values;
        for (zf9 zf9Var : values()) {
            if (str.equals(zf9Var.a)) {
                return zf9Var;
            }
        }
        throw new Exception(me4.y("Resident key requirement ", str, " not supported"));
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
