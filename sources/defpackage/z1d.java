package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class z1d extends c4 {
    public static final Parcelable.Creator<z1d> CREATOR = new had((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public z1d(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z1d.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof z1d)) {
            z1d z1dVar = (z1d) obj;
            if (nze.a(this.b, z1dVar.b) && this.c == z1dVar.c && this.d == z1dVar.d) {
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
        StringBuilder o = ls2.o("Image ", this.c, "x", this.d, " ");
        o.append(uri);
        return o.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.k(parcel, 2, this.b, i);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u2f.s(parcel, r);
    }

    public z1d(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            wd6.i("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            wd6.i("width and height must not be negative");
            throw null;
        }
    }

    public z1d(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
