package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class w7e implements Parcelable.Creator {
    public final byte a;

    public w7e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w7e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new sr5[i];
            case 1:
                return new pe0[i];
            case 2:
                return new s2e[i];
            case 3:
                return new e16[i];
            case 4:
                return new gve[i];
            case 5:
                return new oee[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new tr5[i];
            case 8:
                return new x7e[i];
            case 9:
                return new se0[i];
            case 10:
                return new ed1[i];
            case 11:
                return new z7e[i];
            case 12:
                return new d8e[i];
            case 13:
                return new gie[i];
            case 14:
                return new sie[i];
            case 15:
                return new cje[i];
            case 16:
                return new qje[i];
            case 17:
                return new cke[i];
            case 18:
                return new ale[i];
            case 19:
                return new cfe[i];
            case 20:
                return new dfe[i];
            case 21:
                return new ko5[i];
            case 22:
                return new tm6[i];
            case 23:
                return new r74[i];
            case 24:
                return new re0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new yle[i];
            case 27:
                return new kme[i];
            case 28:
                return new cne[i];
            default:
                return new jle[i];
        }
    }
}
