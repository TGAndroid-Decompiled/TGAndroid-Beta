package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum wu9 implements Parcelable {
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");
    
    public static final Parcelable.Creator<wu9> CREATOR = new klf((byte) 5);
    public final String a;

    wu9(String str) {
        this.a = str;
    }

    public static wu9 a(String str) {
        wu9[] values;
        for (wu9 wu9Var : values()) {
            if (str.equals(wu9Var.a)) {
                return wu9Var;
            }
        }
        throw new Exception(qz6.n("Resident key requirement ", str, " not supported"));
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
