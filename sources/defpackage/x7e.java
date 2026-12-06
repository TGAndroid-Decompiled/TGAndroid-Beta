package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class x7e extends c4 {
    public static final Parcelable.Creator<x7e> CREATOR = new u2e((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public x7e(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.o(parcel, 3, this.b, i);
        u6f.s(parcel, r);
    }
}
