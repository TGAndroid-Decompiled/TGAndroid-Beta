package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class z0e implements Parcelable.Creator {
    public final byte a;

    public z0e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z0e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new s0e[i];
            case 1:
                return new l1e[i];
            case 2:
                return new w1e[i];
            case 3:
                return new h2e[i];
            case 4:
                return new ufa[i];
            case 5:
                return new t2e[i];
            case 6:
                return new rsb[i];
            case 7:
                return new ejc[i];
            case 8:
                return new f3e[i];
            case 9:
                return new dlc[i];
            case 10:
                return new r3e[i];
            case 11:
                return new c4e[i];
            case 12:
                return new a5e[i];
            case 13:
                return new x50[i];
            case 14:
                return new kyd[i];
            case 15:
                return new pyd[i];
            case 16:
                return new of0[i];
            case 17:
                return new aae[i];
            case 18:
                return new ce1[i];
            case 19:
                return new Status[i];
            case 20:
                return new g5e[i];
            case 21:
                return new t5e[i];
            case 22:
                return new c6e[i];
            case 23:
                return new n6e[i];
            case 24:
                return new w6e[i];
            case 25:
                return new f7e[i];
            case 26:
                return new p7e[i];
            case 27:
                return new y7e[i];
            case 28:
                return new i8e[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
