package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum vuc implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<vuc> CREATOR = new pzd((byte) 21);
    public final String a;

    vuc(String str) {
        this.a = str;
    }

    public static vuc a(String str) {
        vuc[] values;
        for (vuc vucVar : values()) {
            if (str.equals(vucVar.a)) {
                return vucVar;
            }
        }
        throw new Exception(ny6.m("User verification requirement ", str, " not supported"));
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
