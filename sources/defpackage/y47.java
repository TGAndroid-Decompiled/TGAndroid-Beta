package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class y47 implements Parcelable {
    public static final Parcelable.Creator<y47> CREATOR = new w47((byte) 0);
    public final xz6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public y47(xz6 xz6Var, long j) {
        if (j != -1) {
            this.a = xz6Var;
            this.b = j;
            this.c = null;
            return;
        }
        vi6.i("Id cannot be QueueItem.UNKNOWN_ID");
        throw null;
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSession.QueueItem { Description=");
        sb.append(this.a);
        sb.append(", Id=");
        return j47.p(sb, this.b, " }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public y47(Parcel parcel) {
        this.a = xz6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
