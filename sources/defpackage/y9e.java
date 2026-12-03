package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class y9e implements Parcelable.Creator {
    public final byte a;

    public y9e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y9e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new kt5[i];
            case 1:
                return new nf0[i];
            case 2:
                return new u4e[i];
            case 3:
                return new x26[i];
            case 4:
                return new gxe[i];
            case 5:
                return new pge[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new lt5[i];
            case 8:
                return new z9e[i];
            case 9:
                return new qf0[i];
            case 10:
                return new de1[i];
            case 11:
                return new bae[i];
            case 12:
                return new eae[i];
            case 13:
                return new hke[i];
            case 14:
                return new tke[i];
            case 15:
                return new dle[i];
            case 16:
                return new rle[i];
            case 17:
                return new dme[i];
            case 18:
                return new bne[i];
            case 19:
                return new dhe[i];
            case 20:
                return new ehe[i];
            case 21:
                return new cq5[i];
            case 22:
                return new lo6[i];
            case 23:
                return new i94[i];
            case 24:
                return new pf0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new zne[i];
            case 27:
                return new loe[i];
            case 28:
                return new dpe[i];
            default:
                return new kne[i];
        }
    }
}
