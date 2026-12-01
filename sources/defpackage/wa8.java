package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class wa8 extends c4 {
    public static final Parcelable.Creator<wa8> CREATOR = new p07((byte) 8);
    public final PendingIntent a;

    public wa8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u3f.r(parcel, 20293);
        u3f.k(parcel, 1, this.a, i);
        u3f.s(parcel, r);
    }
}
