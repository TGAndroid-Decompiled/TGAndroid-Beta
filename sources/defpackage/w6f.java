package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum w6f implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<w6f> CREATOR = new sbg((byte) 21);
    public final String a;

    w6f(String str) {
        this.a = str;
    }

    public static w6f a(String str) {
        w6f[] values;
        for (w6f w6fVar : values()) {
            if (str.equals(w6fVar.a)) {
                return w6fVar;
            }
        }
        throw new Exception(ss6.o("User verification requirement ", str, " not supported"));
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
