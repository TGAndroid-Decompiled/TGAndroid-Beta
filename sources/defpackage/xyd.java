package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class xyd implements Parcelable.Creator {
    public final byte a;

    public xyd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xyd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new qyd[i];
            case 1:
                return new jzd[i];
            case 2:
                return new uzd[i];
            case 3:
                return new f0e[i];
            case 4:
                return new aea[i];
            case 5:
                return new r0e[i];
            case 6:
                return new rqb[i];
            case 7:
                return new bhc[i];
            case 8:
                return new d1e[i];
            case 9:
                return new ajc[i];
            case 10:
                return new p1e[i];
            case 11:
                return new a2e[i];
            case 12:
                return new y2e[i];
            case 13:
                return new z40[i];
            case 14:
                return new hwd[i];
            case 15:
                return new mwd[i];
            case 16:
                return new qe0[i];
            case 17:
                return new y7e[i];
            case 18:
                return new dd1[i];
            case 19:
                return new Status[i];
            case 20:
                return new e3e[i];
            case 21:
                return new r3e[i];
            case 22:
                return new a4e[i];
            case 23:
                return new l4e[i];
            case 24:
                return new u4e[i];
            case 25:
                return new d5e[i];
            case 26:
                return new n5e[i];
            case 27:
                return new w5e[i];
            case 28:
                return new g6e[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
