package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class w37 implements Parcelable {
    public static final Parcelable.Creator<w37> CREATOR = new t37((byte) 2);
    public final MediaSession.Token b;
    public zq5 c;
    public final Object a = new Object();
    public noc d = null;

    public w37(MediaSession.Token token, m37 m37Var) {
        this.b = token;
        this.c = m37Var;
    }

    public final zq5 a() {
        zq5 zq5Var;
        synchronized (this.a) {
            zq5Var = this.c;
        }
        return zq5Var;
    }

    public final void b(zq5 zq5Var) {
        synchronized (this.a) {
            this.c = zq5Var;
        }
    }

    public final void c(noc nocVar) {
        synchronized (this.a) {
            this.d = nocVar;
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
        if (!(obj instanceof w37)) {
            return false;
        }
        return this.b.equals(((w37) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
