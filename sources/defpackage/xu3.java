package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;
public final class xu3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<xu3> CREATOR = new y41((byte) 15);
    public final wu3[] a;
    public int b;
    public final String c;
    public final int d;

    public xu3(Parcel parcel) {
        this.c = parcel.readString();
        wu3[] wu3VarArr = (wu3[]) parcel.createTypedArray(wu3.CREATOR);
        String str = lbf.a;
        this.a = wu3VarArr;
        this.d = wu3VarArr.length;
    }

    public final xu3 a(String str) {
        if (Objects.equals(this.c, str)) {
            return this;
        }
        return new xu3(str, false, this.a);
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        wu3 wu3Var = (wu3) obj;
        wu3 wu3Var2 = (wu3) obj2;
        UUID uuid = i71.b;
        if (uuid.equals(wu3Var.b)) {
            if (uuid.equals(wu3Var2.b)) {
                return 0;
            }
            return 1;
        }
        return wu3Var.b.compareTo(wu3Var2.b);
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
        if (obj != null && xu3.class == obj.getClass()) {
            xu3 xu3Var = (xu3) obj;
            if (Objects.equals(this.c, xu3Var.c) && Arrays.equals(this.a, xu3Var.a)) {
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

    public xu3(String str, boolean z, wu3... wu3VarArr) {
        this.c = str;
        wu3VarArr = z ? (wu3[]) wu3VarArr.clone() : wu3VarArr;
        this.a = wu3VarArr;
        this.d = wu3VarArr.length;
        Arrays.sort(wu3VarArr, this);
    }

    public xu3(String str, ArrayList arrayList) {
        this(str, false, (wu3[]) arrayList.toArray(new wu3[0]));
    }
}
