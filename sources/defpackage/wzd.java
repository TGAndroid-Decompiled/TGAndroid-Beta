package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class wzd implements Parcelable.Creator {
    public final byte a;

    public wzd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wzd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new pzd[i];
            case 1:
                return new i0e[i];
            case 2:
                return new t0e[i];
            case 3:
                return new e1e[i];
            case 4:
                return new bfa[i];
            case 5:
                return new q1e[i];
            case 6:
                return new trb[i];
            case 7:
                return new dic[i];
            case 8:
                return new c2e[i];
            case 9:
                return new ckc[i];
            case 10:
                return new o2e[i];
            case 11:
                return new z2e[i];
            case 12:
                return new y3e[i];
            case 13:
                return new j50[i];
            case 14:
                return new hxd[i];
            case 15:
                return new mxd[i];
            case 16:
                return new af0[i];
            case 17:
                return new y8e[i];
            case 18:
                return new pd1[i];
            case 19:
                return new Status[i];
            case 20:
                return new e4e[i];
            case 21:
                return new r4e[i];
            case 22:
                return new a5e[i];
            case 23:
                return new l5e[i];
            case 24:
                return new u5e[i];
            case 25:
                return new d6e[i];
            case 26:
                return new n6e[i];
            case 27:
                return new w6e[i];
            case 28:
                return new g7e[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
