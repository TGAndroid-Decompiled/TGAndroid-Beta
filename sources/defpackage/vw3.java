package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;
public final class vw3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<vw3> CREATOR = new g51((byte) 15);
    public final uw3[] a;
    public int b;
    public final String c;
    public final int d;

    public vw3(Parcel parcel) {
        this.c = parcel.readString();
        uw3[] uw3VarArr = (uw3[]) parcel.createTypedArray(uw3.CREATOR);
        String str = ovc.a;
        this.a = uw3VarArr;
        this.d = uw3VarArr.length;
    }

    public final vw3 a(String str) {
        if (Objects.equals(this.c, str)) {
            return this;
        }
        return new vw3(str, false, this.a);
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        uw3 uw3Var = (uw3) obj;
        uw3 uw3Var2 = (uw3) obj2;
        UUID uuid = r71.b;
        if (uuid.equals(uw3Var.b)) {
            if (uuid.equals(uw3Var2.b)) {
                return 0;
            }
            return 1;
        }
        return uw3Var.b.compareTo(uw3Var2.b);
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vw3.class == obj.getClass()) {
            vw3 vw3Var = (vw3) obj;
            if (Objects.equals(this.c, vw3Var.c) && Arrays.equals(this.a, vw3Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i = this.b;
        if (i == 0) {
            String str = this.c;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int hashCode2 = (hashCode * 31) + Arrays.hashCode(this.a);
            this.b = hashCode2;
            return hashCode2;
        }
        return i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.c);
        parcel.writeTypedArray(this.a, 0);
    }

    public vw3(String str, boolean z, uw3... uw3VarArr) {
        this.c = str;
        uw3VarArr = z ? (uw3[]) uw3VarArr.clone() : uw3VarArr;
        this.a = uw3VarArr;
        this.d = uw3VarArr.length;
        Arrays.sort(uw3VarArr, this);
    }

    public vw3(String str, ArrayList arrayList) {
        this(str, false, (uw3[]) arrayList.toArray(new uw3[0]));
    }
}
