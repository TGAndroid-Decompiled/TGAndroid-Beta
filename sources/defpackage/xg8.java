package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class xg8 extends c4 {
    public static final Parcelable.Creator<xg8> CREATOR = new w47((byte) 8);
    public final PendingIntent a;

    public xg8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = ucf.r(parcel, 20293);
        ucf.k(parcel, 1, this.a, i);
        ucf.s(parcel, r);
    }
}
