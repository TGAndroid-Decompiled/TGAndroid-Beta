package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class y88 extends c4 {
    public static final Parcelable.Creator<y88> CREATOR = new jz6((byte) 7);
    public final PendingIntent a;

    public y88(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 1, this.a, i);
        m1f.s(parcel, r);
    }
}
