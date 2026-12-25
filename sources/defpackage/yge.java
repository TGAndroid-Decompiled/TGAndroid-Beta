package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class yge implements Parcelable.Creator {
    public final byte a;

    public yge(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yge.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new rge[i];
            case 1:
                return new khe[i];
            case 2:
                return new vhe[i];
            case 3:
                return new gie[i];
            case 4:
                return new dsa[i];
            case 5:
                return new sie[i];
            case 6:
                return new x5c[i];
            case 7:
                return new qxc[i];
            case 8:
                return new eje[i];
            case 9:
                return new d0d[i];
            case 10:
                return new rje[i];
            case 11:
                return new cke[i];
            case 12:
                return new ale[i];
            case 13:
                return new t70[i];
            case 14:
                return new kee[i];
            case 15:
                return new oee[i];
            case 16:
                return new lh0[i];
            case 17:
                return new zpe[i];
            case 18:
                return new eg1[i];
            case 19:
                return new Status[i];
            case 20:
                return new gle[i];
            case 21:
                return new sle[i];
            case 22:
                return new bme[i];
            case 23:
                return new mme[i];
            case 24:
                return new vme[i];
            case 25:
                return new ene[i];
            case 26:
                return new one[i];
            case 27:
                return new xne[i];
            case 28:
                return new hoe[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
