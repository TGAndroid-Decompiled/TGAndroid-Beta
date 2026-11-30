package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public enum wxb implements Parcelable {
    PRESENT("present"),
    SUPPORTED("supported"),
    NOT_SUPPORTED("not-supported");
    
    public static final Parcelable.Creator<wxb> CREATOR = new rid((byte) 8);
    public final String a;

    wxb(String str) {
        this.a = str;
    }

    public static wxb a(String str) {
        wxb[] values;
        for (wxb wxbVar : values()) {
            if (str.equals(wxbVar.a)) {
                return wxbVar;
            }
        }
        throw new Exception(uv6.o("TokenBindingStatus ", str, " not supported"));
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
