package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class z8e implements Parcelable.Creator {
    public final byte a;

    public z8e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z8e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ps5[i];
            case 1:
                return new ze0[i];
            case 2:
                return new v3e[i];
            case 3:
                return new c26[i];
            case 4:
                return new iwe[i];
            case 5:
                return new qfe[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new qs5[i];
            case 8:
                return new a9e[i];
            case 9:
                return new cf0[i];
            case 10:
                return new qd1[i];
            case 11:
                return new c9e[i];
            case 12:
                return new f9e[i];
            case 13:
                return new ije[i];
            case 14:
                return new uje[i];
            case 15:
                return new eke[i];
            case 16:
                return new ske[i];
            case 17:
                return new ele[i];
            case 18:
                return new cme[i];
            case 19:
                return new ege[i];
            case 20:
                return new fge[i];
            case 21:
                return new hp5[i];
            case 22:
                return new rn6[i];
            case 23:
                return new n84[i];
            case 24:
                return new bf0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new ane[i];
            case 27:
                return new mne[i];
            case 28:
                return new eoe[i];
            default:
                return new lme[i];
        }
    }
}
