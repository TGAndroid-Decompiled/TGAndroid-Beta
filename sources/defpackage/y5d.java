package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class y5d extends c4 {
    public static final Parcelable.Creator<y5d> CREATOR = new eed((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public y5d(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y5d.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof y5d)) {
            y5d y5dVar = (y5d) obj;
            if (o3f.a(this.b, y5dVar.b) && this.c == y5dVar.c && this.d == y5dVar.d) {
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
        StringBuilder o = gu2.o("Image ", this.c, "x", this.d, " ");
        o.append(uri);
        return o.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u6f.k(parcel, 2, this.b, i);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u6f.s(parcel, r);
    }

    public y5d(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            eg6.i("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            eg6.i("width and height must not be negative");
            throw null;
        }
    }

    public y5d(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
