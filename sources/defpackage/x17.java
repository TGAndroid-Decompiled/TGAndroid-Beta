package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class x17 implements Parcelable {
    public static final Parcelable.Creator<x17> CREATOR = new u17((byte) 2);
    public final MediaSession.Token b;
    public qo5 c;
    public final Object a = new Object();
    public qlc d = null;

    public x17(MediaSession.Token token, n17 n17Var) {
        this.b = token;
        this.c = n17Var;
    }

    public final qo5 a() {
        qo5 qo5Var;
        synchronized (this.a) {
            qo5Var = this.c;
        }
        return qo5Var;
    }

    public final void b(qo5 qo5Var) {
        synchronized (this.a) {
            this.c = qo5Var;
        }
    }

    public final void c(qlc qlcVar) {
        synchronized (this.a) {
            this.d = qlcVar;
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
        if (!(obj instanceof x17)) {
            return false;
        }
        return this.b.equals(((x17) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
