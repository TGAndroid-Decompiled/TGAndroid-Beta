package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class zb8 extends e4 {
    public static final Parcelable.Creator<zb8> CREATOR = new a17((byte) 8);
    public final PendingIntent a;

    public zb8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 1, this.a, i);
        o8i.s(parcel, r);
    }
}
