package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class zrd extends c4 {
    public static final Parcelable.Creator<zrd> CREATOR = new ha7((byte) 26);
    public final List a;

    public zrd(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = nlf.r(parcel, 20293);
        nlf.h(parcel, 1, this.a);
        nlf.s(parcel, r);
    }
}
