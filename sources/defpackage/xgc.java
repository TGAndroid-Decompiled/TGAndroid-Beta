package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum xgc implements Parcelable {
    USER_VERIFICATION_REQUIRED("required"),
    USER_VERIFICATION_PREFERRED("preferred"),
    USER_VERIFICATION_DISCOURAGED("discouraged");
    
    public static final Parcelable.Creator<xgc> CREATOR = new ujd((byte) 21);
    public final String a;

    xgc(String str) {
        this.a = str;
    }

    public static xgc a(String str) {
        xgc[] values;
        for (xgc xgcVar : values()) {
            if (str.equals(xgcVar.a)) {
                return xgcVar;
            }
        }
        throw new Exception(sw6.o("User verification requirement ", str, " not supported"));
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
