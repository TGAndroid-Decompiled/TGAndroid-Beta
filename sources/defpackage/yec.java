package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum yec implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<yec> CREATOR = new d2e((byte) 8);
    public final String a;

    yec(String str) {
        this.a = str;
    }

    public static yec a(String str) {
        yec[] values;
        for (yec yecVar : values()) {
            if (str.equals(yecVar.a)) {
                return yecVar;
            }
        }
        throw new Exception(yz6.m("TokenBindingStatus ", str, " not supported"));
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
