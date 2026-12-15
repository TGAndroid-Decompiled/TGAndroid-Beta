package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zg9 extends x1 {
    public static final Parcelable.Creator<zg9> CREATOR = new w1((byte) 1);
    public Parcelable c;

    public zg9(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.c = parcel.readParcelable(classLoader == null ? qg9.class.getClassLoader() : classLoader);
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.c, 0);
    }
}
