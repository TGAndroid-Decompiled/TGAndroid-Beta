package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class y1b extends c4 {
    public static final Parcelable.Creator<y1b> CREATOR = new jwd((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.n(parcel, 1, this.a);
        nlf.s(parcel, r);
    }
}
