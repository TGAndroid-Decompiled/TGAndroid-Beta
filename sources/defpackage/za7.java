package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class za7 implements Parcelable {
    public static final Parcelable.Creator<za7> CREATOR = new wa7((byte) 2);
    public final MediaSession.Token b;
    public yw5 c;
    public final Object a = new Object();
    public yzc d = null;

    public za7(MediaSession.Token token, pa7 pa7Var) {
        this.b = token;
        this.c = pa7Var;
    }

    public final yw5 a() {
        yw5 yw5Var;
        synchronized (this.a) {
            yw5Var = this.c;
        }
        return yw5Var;
    }

    public final void b(yw5 yw5Var) {
        synchronized (this.a) {
            this.c = yw5Var;
        }
    }

    public final void c(yzc yzcVar) {
        synchronized (this.a) {
            this.d = yzcVar;
        }
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof za7)) {
            return false;
        }
        return this.b.equals(((za7) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
