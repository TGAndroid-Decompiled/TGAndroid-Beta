package defpackage;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
public final class z47 implements Parcelable {
    public static final Parcelable.Creator<z47> CREATOR = new w47((byte) 2);
    public final MediaSession.Token b;
    public kr5 c;
    public final Object a = new Object();
    public qrc d = null;

    public z47(MediaSession.Token token, p47 p47Var) {
        this.b = token;
        this.c = p47Var;
    }

    public final kr5 a() {
        kr5 kr5Var;
        synchronized (this.a) {
            kr5Var = this.c;
        }
        return kr5Var;
    }

    public final void b(kr5 kr5Var) {
        synchronized (this.a) {
            this.c = kr5Var;
        }
    }

    public final void c(qrc qrcVar) {
        synchronized (this.a) {
            this.d = qrcVar;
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
        if (!(obj instanceof z47)) {
            return false;
        }
        return this.b.equals(((z47) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.b, i);
    }
}
