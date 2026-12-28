package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class ywg extends c4 {
    public static final Parcelable.Creator<ywg> CREATOR = new urg((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public ywg(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.o(parcel, 3, this.b, i);
        wwh.s(parcel, r);
    }
}
