package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class zzd implements Parcelable.Creator {
    public final byte a;

    public zzd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zzd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new szd[i];
            case 1:
                return new l0e[i];
            case 2:
                return new w0e[i];
            case 3:
                return new h1e[i];
            case 4:
                return new efa[i];
            case 5:
                return new t1e[i];
            case 6:
                return new wrb[i];
            case 7:
                return new gic[i];
            case 8:
                return new f2e[i];
            case 9:
                return new fkc[i];
            case 10:
                return new r2e[i];
            case 11:
                return new c3e[i];
            case 12:
                return new b4e[i];
            case 13:
                return new j50[i];
            case 14:
                return new kxd[i];
            case 15:
                return new pxd[i];
            case 16:
                return new af0[i];
            case 17:
                return new b9e[i];
            case 18:
                return new pd1[i];
            case 19:
                return new Status[i];
            case 20:
                return new h4e[i];
            case 21:
                return new u4e[i];
            case 22:
                return new d5e[i];
            case 23:
                return new o5e[i];
            case 24:
                return new x5e[i];
            case 25:
                return new g6e[i];
            case 26:
                return new q6e[i];
            case 27:
                return new z6e[i];
            case 28:
                return new j7e[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
