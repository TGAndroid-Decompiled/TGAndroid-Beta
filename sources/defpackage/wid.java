package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class wid extends c4 {
    public static final Parcelable.Creator<wid> CREATOR = new ird((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public wid(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wid.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof wid)) {
            wid widVar = (wid) obj;
            if (ghf.a(this.b, widVar.b) && this.c == widVar.c && this.d == widVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, Integer.valueOf(this.c), Integer.valueOf(this.d)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        String uri = this.b.toString();
        StringBuilder p = xv2.p("Image ", this.c, "x", this.d, " ");
        p.append(uri);
        return p.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.k(parcel, 2, this.b, i);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        hkf.s(parcel, r);
    }

    public wid(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            nn6.k("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            nn6.k("width and height must not be negative");
            throw null;
        }
    }

    public wid(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
