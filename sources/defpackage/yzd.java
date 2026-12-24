package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class yzd extends c4 {
    public static final Parcelable.Creator<yzd> CREATOR = new sxd((byte) 19);
    public final e3f a;
    public final e3f b;
    public final e3f c;
    public final int d;

    public yzd(e3f e3fVar, e3f e3fVar2, e3f e3fVar3, int i) {
        this.a = e3fVar;
        this.b = e3fVar2;
        this.c = e3fVar3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yzd) {
            yzd yzdVar = (yzd) obj;
            if (tjf.a(this.a, yzdVar.a) && tjf.a(this.b, yzdVar.b) && tjf.a(this.c, yzdVar.c) && this.d == yzdVar.d) {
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
        e3f e3fVar = this.a;
        if (e3fVar == null) {
            p = null;
        } else {
            p = e3fVar.p();
        }
        String b = ehe.b(p);
        e3f e3fVar2 = this.b;
        if (e3fVar2 == null) {
            p2 = null;
        } else {
            p2 = e3fVar2.p();
        }
        String b2 = ehe.b(p2);
        e3f e3fVar3 = this.c;
        if (e3fVar3 != null) {
            bArr = e3fVar3.p();
        }
        String b3 = ehe.b(bArr);
        StringBuilder l = xyb.l("HmacSecretExtension{coseKeyAgreement=", b, ", saltEnc=", b2, ", saltAuth=");
        l.append(b3);
        l.append(", getPinUvAuthProtocol=");
        return xyb.i(l, this.d, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        byte[] p2;
        int r = umf.r(parcel, 20293);
        byte[] bArr = null;
        e3f e3fVar = this.a;
        if (e3fVar == null) {
            p = null;
        } else {
            p = e3fVar.p();
        }
        umf.c(parcel, 1, p);
        e3f e3fVar2 = this.b;
        if (e3fVar2 == null) {
            p2 = null;
        } else {
            p2 = e3fVar2.p();
        }
        umf.c(parcel, 2, p2);
        e3f e3fVar3 = this.c;
        if (e3fVar3 != null) {
            bArr = e3fVar3.p();
        }
        umf.c(parcel, 3, bArr);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        umf.s(parcel, r);
    }
}
