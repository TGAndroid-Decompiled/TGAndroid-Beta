package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
public final class yqf extends c4 {
    public static final Parcelable.Creator<yqf> CREATOR = new kbf((byte) 28);
    public final float[] a;
    public final Bitmap b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int h;

    public yqf(float[] fArr, Bitmap bitmap, int i, int i2, int i3, int i4, int i5) {
        this.a = fArr;
        this.b = bitmap;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.h = i5;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        float[] fArr = this.a;
        if (fArr != null) {
            int r2 = v4f.r(parcel, 1);
            parcel.writeFloatArray(fArr);
            v4f.s(parcel, r2);
        }
        v4f.k(parcel, 2, this.b, i);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        v4f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        v4f.q(parcel, 6, 4);
        parcel.writeInt(this.f);
        v4f.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        v4f.s(parcel, r);
    }
}
