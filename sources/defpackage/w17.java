package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class w17 implements Parcelable {
    public static final Parcelable.Creator<w17> CREATOR = new u17((byte) 0);
    public final vw6 a;
    public final long b;
    public MediaSession.QueueItem c;

    public w17(vw6 vw6Var, long j) {
        if (j != -1) {
            this.a = vw6Var;
            this.b = j;
            this.c = null;
            return;
        }
        zf6.i("Id cannot be QueueItem.UNKNOWN_ID");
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
        return wx6.q(sb, this.b, " }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeLong(this.b);
    }

    public w17(Parcel parcel) {
        this.a = vw6.CREATOR.createFromParcel(parcel);
        this.b = parcel.readLong();
    }
}
