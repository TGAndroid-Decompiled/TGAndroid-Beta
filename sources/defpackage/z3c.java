package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum z3c implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<z3c> CREATOR = new tod((byte) 8);
    public final String a;

    z3c(String str) {
        this.a = str;
    }

    public static z3c a(String str) {
        z3c[] values;
        for (z3c z3cVar : values()) {
            if (str.equals(z3cVar.a)) {
                return z3cVar;
            }
        }
        throw new Exception(go4.x("TokenBindingStatus ", str, " not supported"));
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
