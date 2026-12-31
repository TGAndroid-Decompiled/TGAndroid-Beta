package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class y6h extends e4 {
    public static final Parcelable.Creator<y6h> CREATOR = new cch((byte) 2);
    public final koi a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final t84[] h;
    public final boolean n;
    public final cqh r;

    public y6h(koi koiVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, t84[] t84VarArr) {
        this.a = koiVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = t84VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y6h) {
            y6h y6hVar = (y6h) obj;
            if (t5i.a(this.a, y6hVar.a) && Arrays.equals(this.b, y6hVar.b) && Arrays.equals(this.c, y6hVar.c) && Arrays.equals(this.d, y6hVar.d) && t5i.a(this.r, y6hVar.r) && t5i.a(null, null) && t5i.a(null, null) && Arrays.equals(this.e, y6hVar.e) && Arrays.deepEquals(this.f, y6hVar.f) && Arrays.equals(this.h, y6hVar.h) && this.n == y6hVar.n) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.r, null, null, this.e, this.f, this.h, Boolean.valueOf(this.n)});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LogEventParcelable[");
        sb.append(this.a);
        sb.append(", LogEventBytes: ");
        byte[] bArr = this.b;
        if (bArr == null) {
            str = null;
        } else {
            str = new String(bArr);
        }
        sb.append(str);
        sb.append(", TestCodes: ");
        sb.append(Arrays.toString(this.c));
        sb.append(", MendelPackages: ");
        sb.append(Arrays.toString(this.d));
        sb.append(", LogEvent: ");
        sb.append(this.r);
        sb.append(", ExtensionProducer: null, VeProducer: null, ExperimentIDs: ");
        sb.append(Arrays.toString(this.e));
        sb.append(", ExperimentTokens: ");
        sb.append(Arrays.toString(this.f));
        sb.append(", ExperimentTokensParcelables: ");
        sb.append(Arrays.toString(this.h));
        sb.append(", AddPhenotypeExperimentTokens: ");
        sb.append(this.n);
        sb.append("]");
        return sb.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 2, this.a, i);
        o8i.c(parcel, 3, this.b);
        o8i.g(parcel, 4, this.c);
        o8i.m(parcel, 5, this.d);
        o8i.g(parcel, 6, this.e);
        o8i.d(parcel, 7, this.f);
        o8i.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        o8i.o(parcel, 9, this.h, i);
        o8i.s(parcel, r);
    }

    public y6h(koi koiVar, cqh cqhVar) {
        this.a = koiVar;
        this.r = cqhVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
