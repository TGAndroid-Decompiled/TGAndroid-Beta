package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum wh9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<wh9> CREATOR = new bng((byte) 5);
    public final String a;

    wh9(String str) {
        this.a = str;
    }

    public static wh9 a(String str) {
        wh9[] values;
        for (wh9 wh9Var : values()) {
            if (str.equals(wh9Var.a)) {
                return wh9Var;
            }
        }
        throw new Exception(zo6.o("Resident key requirement ", str, " not supported"));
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
