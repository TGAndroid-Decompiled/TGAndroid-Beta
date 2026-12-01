package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class z2d extends c4 {
    public static final Parcelable.Creator<z2d> CREATOR = new hbd((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public z2d(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z2d.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof z2d)) {
            z2d z2dVar = (z2d) obj;
            if (o0f.a(this.b, z2dVar.b) && this.c == z2dVar.c && this.d == z2dVar.d) {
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
        StringBuilder o = et2.o("Image ", this.c, "x", this.d, " ");
        o.append(uri);
        return o.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u3f.k(parcel, 2, this.b, i);
        u3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u3f.s(parcel, r);
    }

    public z2d(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            te6.j("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            te6.j("width and height must not be negative");
            throw null;
        }
    }

    public z2d(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
