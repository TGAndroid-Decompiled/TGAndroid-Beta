package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;
public final class xx3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<xx3> CREATOR = new a61((byte) 15);
    public final wx3[] a;
    public int b;
    public final String c;
    public final int d;

    public xx3(Parcel parcel) {
        this.c = parcel.readString();
        wx3[] wx3VarArr = (wx3[]) parcel.createTypedArray(wx3.CREATOR);
        String str = ghe.a;
        this.a = wx3VarArr;
        this.d = wx3VarArr.length;
    }

    public final xx3 a(String str) {
        if (Objects.equals(this.c, str)) {
            return this;
        }
        return new xx3(str, false, this.a);
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        wx3 wx3Var = (wx3) obj;
        wx3 wx3Var2 = (wx3) obj2;
        UUID uuid = l81.b;
        if (uuid.equals(wx3Var.b)) {
            if (uuid.equals(wx3Var2.b)) {
                return 0;
            }
            return 1;
        }
        return wx3Var.b.compareTo(wx3Var2.b);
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
        if (obj != null && xx3.class == obj.getClass()) {
            xx3 xx3Var = (xx3) obj;
            if (Objects.equals(this.c, xx3Var.c) && Arrays.equals(this.a, xx3Var.a)) {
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

    public xx3(String str, boolean z, wx3... wx3VarArr) {
        this.c = str;
        wx3VarArr = z ? (wx3[]) wx3VarArr.clone() : wx3VarArr;
        this.a = wx3VarArr;
        this.d = wx3VarArr.length;
        Arrays.sort(wx3VarArr, this);
    }

    public xx3(String str, ArrayList arrayList) {
        this(str, false, (wx3[]) arrayList.toArray(new wx3[0]));
    }
}
