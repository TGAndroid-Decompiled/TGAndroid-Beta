package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class xc8 extends c4 {
    public static final Parcelable.Creator<xc8> CREATOR = new u17((byte) 7);
    public final PendingIntent a;

    public xc8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 1, this.a, i);
        q6f.s(parcel, r);
    }
}
