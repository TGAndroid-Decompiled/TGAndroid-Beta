package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class yl8 extends c4 {
    public static final Parcelable.Creator<yl8> CREATOR = new k97((byte) 7);
    public final PendingIntent a;

    public yl8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 1, this.a, i);
        hkf.s(parcel, r);
    }
}
