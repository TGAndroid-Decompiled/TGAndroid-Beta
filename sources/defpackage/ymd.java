package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ymd extends c4 {
    public static final Parcelable.Creator<ymd> CREATOR = new okd((byte) 19);
    public final iqe a;
    public final iqe b;
    public final iqe c;
    public final int d;

    public ymd(iqe iqeVar, iqe iqeVar2, iqe iqeVar3, int i) {
        this.a = iqeVar;
        this.b = iqeVar2;
        this.c = iqeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ymd) {
            ymd ymdVar = (ymd) obj;
            if (j6f.a(this.a, ymdVar.a) && j6f.a(this.b, ymdVar.b) && j6f.a(this.c, ymdVar.c) && this.d == ymdVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, Integer.valueOf(this.d)});
    }

    public final String toString() {
        byte[] p;
        byte[] p2;
        byte[] bArr = null;
        iqe iqeVar = this.a;
        if (iqeVar == null) {
            p = null;
        } else {
            p = iqeVar.p();
        }
        String b = u3e.b(p);
        iqe iqeVar2 = this.b;
        if (iqeVar2 == null) {
            p2 = null;
        } else {
            p2 = iqeVar2.p();
        }
        String b2 = u3e.b(p2);
        iqe iqeVar3 = this.c;
        if (iqeVar3 != null) {
            bArr = iqeVar3.p();
        }
        String b3 = u3e.b(bArr);
        StringBuilder l = l4c.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return qs9.k(l, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = o9f.r(parcel, 20293);
        byte[] bArr = null;
        iqe iqeVar = this.a;
        if (iqeVar == null) {
            p = null;
        } else {
            p = iqeVar.p();
        }
        o9f.c(parcel, 1, p);
        iqe iqeVar2 = this.b;
        if (iqeVar2 == null) {
            p2 = null;
        } else {
            p2 = iqeVar2.p();
        }
        o9f.c(parcel, 2, p2);
        iqe iqeVar3 = this.c;
        if (iqeVar3 != null) {
            bArr = iqeVar3.p();
        }
        o9f.c(parcel, 3, bArr);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        o9f.s(parcel, r);
    }
}
