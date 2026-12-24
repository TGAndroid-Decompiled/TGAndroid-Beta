package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class wg8 extends c4 {
    public static final Parcelable.Creator<wg8> CREATOR = new w47((byte) 7);
    public final PendingIntent a;

    public wg8(PendingIntent pendingIntent) {
        pendingIntent.getClass();
        this.a = pendingIntent;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = vcf.r(parcel, 20293);
        vcf.k(parcel, 1, this.a, i);
        vcf.s(parcel, r);
    }
}
