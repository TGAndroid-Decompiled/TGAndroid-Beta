package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class xpe implements Parcelable.Creator {
    public final byte a;

    public xpe(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xpe.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new z16[i];
            case 1:
                return new kh0[i];
            case 2:
                return new uke[i];
            case 3:
                return new zb6[i];
            case 4:
                return new edf[i];
            case 5:
                return new owe[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new a26[i];
            case 8:
                return new ype[i];
            case 9:
                return new nh0[i];
            case 10:
                return new fg1[i];
            case 11:
                return new aqe[i];
            case 12:
                return new dqe[i];
            case 13:
                return new f0f[i];
            case 14:
                return new r0f[i];
            case 15:
                return new b1f[i];
            case 16:
                return new p1f[i];
            case 17:
                return new b2f[i];
            case 18:
                return new z2f[i];
            case 19:
                return new cxe[i];
            case 20:
                return new dxe[i];
            case 21:
                return new ry5[i];
            case 22:
                return new vx6[i];
            case 23:
                return new ne4[i];
            case 24:
                return new mh0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new x3f[i];
            case 27:
                return new j4f[i];
            case 28:
                return new b5f[i];
            default:
                return new i3f[i];
        }
    }
}
