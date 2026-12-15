package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLngBounds;
public final class y4e implements Parcelable.Creator {
    public final byte a;

    public y4e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y4e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new r4e[i];
            case 1:
                return new k5e[i];
            case 2:
                return new v5e[i];
            case 3:
                return new g6e[i];
            case 4:
                return new kja[i];
            case 5:
                return new s6e[i];
            case 6:
                return new qwb[i];
            case 7:
                return new enc[i];
            case 8:
                return new e7e[i];
            case 9:
                return new dpc[i];
            case 10:
                return new q7e[i];
            case 11:
                return new b8e[i];
            case 12:
                return new z8e[i];
            case 13:
                return new i60[i];
            case 14:
                return new j2e[i];
            case 15:
                return new n2e[i];
            case 16:
                return new zf0[i];
            case 17:
                return new zde[i];
            case 18:
                return new pe1[i];
            case 19:
                return new Status[i];
            case 20:
                return new f9e[i];
            case 21:
                return new s9e[i];
            case 22:
                return new bae[i];
            case 23:
                return new mae[i];
            case 24:
                return new vae[i];
            case 25:
                return new ebe[i];
            case 26:
                return new obe[i];
            case 27:
                return new xbe[i];
            case 28:
                return new hce[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
