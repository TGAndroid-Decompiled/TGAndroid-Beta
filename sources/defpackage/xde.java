package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class xde implements Parcelable.Creator {
    public final byte a;

    public xde(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xde.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new wv5[i];
            case 1:
                return new yf0[i];
            case 2:
                return new t8e[i];
            case 3:
                return new k56[i];
            case 4:
                return new f1f[i];
            case 5:
                return new oke[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new xv5[i];
            case 8:
                return new yde[i];
            case 9:
                return new bg0[i];
            case 10:
                return new qe1[i];
            case 11:
                return new aee[i];
            case 12:
                return new dee[i];
            case 13:
                return new goe[i];
            case 14:
                return new soe[i];
            case 15:
                return new cpe[i];
            case 16:
                return new qpe[i];
            case 17:
                return new cqe[i];
            case 18:
                return new are[i];
            case 19:
                return new cle[i];
            case 20:
                return new dle[i];
            case 21:
                return new os5[i];
            case 22:
                return new br6[i];
            case 23:
                return new ca4[i];
            case 24:
                return new ag0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new yre[i];
            case 27:
                return new kse[i];
            case 28:
                return new cte[i];
            default:
                return new jre[i];
        }
    }
}
