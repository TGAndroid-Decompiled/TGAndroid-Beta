package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class z0e extends c4 {
    public static final Parcelable.Creator<z0e> CREATOR = new d6e((byte) 2);
    public final sif a;
    public byte[] b;
    public final int[] c;
    public final String[] d;
    public final int[] e;
    public final byte[][] f;
    public final p74[] h;
    public final boolean n;
    public final hke r;

    public z0e(sif sifVar, byte[] bArr, int[] iArr, String[] strArr, int[] iArr2, byte[][] bArr2, boolean z, p74[] p74VarArr) {
        this.a = sifVar;
        this.b = bArr;
        this.c = iArr;
        this.d = strArr;
        this.r = null;
        this.e = iArr2;
        this.f = bArr2;
        this.h = p74VarArr;
        this.n = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z0e) {
            z0e z0eVar = (z0e) obj;
            if (txe.a(this.a, z0eVar.a) && Arrays.equals(this.b, z0eVar.b) && Arrays.equals(this.c, z0eVar.c) && Arrays.equals(this.d, z0eVar.d) && txe.a(this.r, z0eVar.r) && txe.a(null, null) && txe.a(null, null) && Arrays.equals(this.e, z0eVar.e) && Arrays.deepEquals(this.f, z0eVar.f) && Arrays.equals(this.h, z0eVar.h) && this.n == z0eVar.n) {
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
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 2, this.a, i);
        a1f.c(parcel, 3, this.b);
        a1f.g(parcel, 4, this.c);
        a1f.m(parcel, 5, this.d);
        a1f.g(parcel, 6, this.e);
        a1f.d(parcel, 7, this.f);
        a1f.q(parcel, 8, 4);
        parcel.writeInt(this.n ? 1 : 0);
        a1f.o(parcel, 9, this.h, i);
        a1f.s(parcel, r);
    }

    public z0e(sif sifVar, hke hkeVar) {
        this.a = sifVar;
        this.r = hkeVar;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.n = true;
    }
}
