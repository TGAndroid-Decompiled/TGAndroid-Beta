package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class wmd extends c4 {
    public static final Parcelable.Creator<wmd> CREATOR = new mkd((byte) 19);
    public final gqe a;
    public final gqe b;
    public final gqe c;
    public final int d;

    public wmd(gqe gqeVar, gqe gqeVar2, gqe gqeVar3, int i) {
        this.a = gqeVar;
        this.b = gqeVar2;
        this.c = gqeVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wmd) {
            wmd wmdVar = (wmd) obj;
            if (h6f.a(this.a, wmdVar.a) && h6f.a(this.b, wmdVar.b) && h6f.a(this.c, wmdVar.c) && this.d == wmdVar.d) {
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
        gqe gqeVar = this.a;
        if (gqeVar == null) {
            p = null;
        } else {
            p = gqeVar.p();
        }
        String b = s3e.b(p);
        gqe gqeVar2 = this.b;
        if (gqeVar2 == null) {
            p2 = null;
        } else {
            p2 = gqeVar2.p();
        }
        String b2 = s3e.b(p2);
        gqe gqeVar3 = this.c;
        if (gqeVar3 != null) {
            bArr = gqeVar3.p();
        }
        String b3 = s3e.b(bArr);
        StringBuilder l = j4c.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return ps9.k(l, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = m9f.r(parcel, 20293);
        byte[] bArr = null;
        gqe gqeVar = this.a;
        if (gqeVar == null) {
            p = null;
        } else {
            p = gqeVar.p();
        }
        m9f.c(parcel, 1, p);
        gqe gqeVar2 = this.b;
        if (gqeVar2 == null) {
            p2 = null;
        } else {
            p2 = gqeVar2.p();
        }
        m9f.c(parcel, 2, p2);
        gqe gqeVar3 = this.c;
        if (gqeVar3 != null) {
            bArr = gqeVar3.p();
        }
        m9f.c(parcel, 3, bArr);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        m9f.s(parcel, r);
    }
}
