package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class zma extends c4 {
    public static final Parcelable.Creator<zma> CREATOR = new vcd((byte) 22);
    public ArrayList a;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.n(parcel, 1, this.a);
        m1f.s(parcel, r);
    }
}
