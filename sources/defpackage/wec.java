package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum wec implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<wec> CREATOR = new lhd((byte) 21);
    public final String a;

    wec(String str) {
        this.a = str;
    }

    public static wec a(String str) {
        wec[] values;
        for (wec wecVar : values()) {
            if (str.equals(wecVar.a)) {
                return wecVar;
            }
        }
        throw new Exception(te4.y("User verification requirement ", str, " not supported"));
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
