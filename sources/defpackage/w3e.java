package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class w3e extends c4 {
    public static final Parcelable.Creator<w3e> CREATOR = new a9e((byte) 2);
    public final nlf a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final m84[] h;
    public final boolean n;
    public final cne r;

    public w3e(nlf nlfVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, m84[] m84VarArr) {
        this.a = nlfVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = m84VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w3e) {
            w3e w3eVar = (w3e) obj;
            if (s0f.a(this.a, w3eVar.a) && Arrays.equals(this.b, w3eVar.b) && Arrays.equals(this.c, w3eVar.c) && Arrays.equals(this.d, w3eVar.d) && s0f.a(this.r, w3eVar.r) && s0f.a(null, null) && s0f.a(null, null) && Arrays.equals(this.e, w3eVar.e) && Arrays.deepEquals(this.f, w3eVar.f) && Arrays.equals(this.h, w3eVar.h) && this.n == w3eVar.n) {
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
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 2, this.a, i);
        y3f.c(parcel, 3, this.b);
        y3f.g(parcel, 4, this.c);
        y3f.m(parcel, 5, this.d);
        y3f.g(parcel, 6, this.e);
        y3f.d(parcel, 7, this.f);
        y3f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        y3f.o(parcel, 9, this.h, i);
        y3f.s(parcel, r);
    }

    public w3e(nlf nlfVar, cne cneVar) {
        this.a = nlfVar;
        this.r = cneVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
