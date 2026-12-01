package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class xad extends c4 {
    public static final Parcelable.Creator<xad> CREATOR = new q07((byte) 26);
    public final List a;

    public xad(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = x3f.r(parcel, 20293);
        x3f.h(parcel, 1, this.a);
        x3f.s(parcel, r);
    }
}
