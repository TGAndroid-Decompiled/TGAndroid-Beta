package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum zz implements Parcelable {
    NONE("none"),
    INDIRECT("indirect"),
    DIRECT("direct");
    
    public static final Parcelable.Creator<zz> CREATOR = new bng((byte) 10);
    public final String a;

    zz(String str) {
        this.a = str;
    }

    public static zz a(String str) {
        zz[] values;
        for (zz zzVar : values()) {
            if (str.equals(zzVar.a)) {
                return zzVar;
            }
        }
        throw new Exception(zo6.o("Attestation conveyance preference ", str, " not supported"));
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
