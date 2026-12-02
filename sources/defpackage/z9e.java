package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class z9e implements Parcelable.Creator {
    public final byte a;

    public z9e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z9e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new jt5[i];
            case 1:
                return new mf0[i];
            case 2:
                return new v4e[i];
            case 3:
                return new w26[i];
            case 4:
                return new hxe[i];
            case 5:
                return new qge[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new kt5[i];
            case 8:
                return new aae[i];
            case 9:
                return new pf0[i];
            case 10:
                return new ce1[i];
            case 11:
                return new cae[i];
            case 12:
                return new fae[i];
            case 13:
                return new ike[i];
            case 14:
                return new uke[i];
            case 15:
                return new ele[i];
            case 16:
                return new sle[i];
            case 17:
                return new eme[i];
            case 18:
                return new cne[i];
            case 19:
                return new ehe[i];
            case 20:
                return new fhe[i];
            case 21:
                return new bq5[i];
            case 22:
                return new ko6[i];
            case 23:
                return new h94[i];
            case 24:
                return new of0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new aoe[i];
            case 27:
                return new moe[i];
            case 28:
                return new epe[i];
            default:
                return new lne[i];
        }
    }
}
