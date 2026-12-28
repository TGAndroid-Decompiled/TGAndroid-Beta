package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;
public final class wu3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<wu3> CREATOR = new x41((byte) 15);
    public final vu3[] a;
    public int b;
    public final String c;
    public final int d;

    public wu3(Parcel parcel) {
        this.c = parcel.readString();
        vu3[] vu3VarArr = (vu3[]) parcel.createTypedArray(vu3.CREATOR);
        String str = t7f.a;
        this.a = vu3VarArr;
        this.d = vu3VarArr.length;
    }

    public final wu3 a(String str) {
        if (Objects.equals(this.c, str)) {
            return this;
        }
        return new wu3(str, false, this.a);
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        vu3 vu3Var = (vu3) obj;
        vu3 vu3Var2 = (vu3) obj2;
        UUID uuid = h71.b;
        if (uuid.equals(vu3Var.b)) {
            if (uuid.equals(vu3Var2.b)) {
                return 0;
            }
            return 1;
        }
        return vu3Var.b.compareTo(vu3Var2.b);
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
        if (obj != null && wu3.class == obj.getClass()) {
            wu3 wu3Var = (wu3) obj;
            if (Objects.equals(this.c, wu3Var.c) && Arrays.equals(this.a, wu3Var.a)) {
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

    public wu3(String str, boolean z, vu3... vu3VarArr) {
        this.c = str;
        vu3VarArr = z ? (vu3[]) vu3VarArr.clone() : vu3VarArr;
        this.a = vu3VarArr;
        this.d = vu3VarArr.length;
        Arrays.sort(vu3VarArr, this);
    }

    public wu3(String str, ArrayList arrayList) {
        this(str, false, (vu3[]) arrayList.toArray(new vu3[0]));
    }
}
