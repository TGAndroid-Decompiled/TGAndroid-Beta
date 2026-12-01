package defpackage;

import android.os.Parcelable;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
public final class w8e implements Parcelable.Creator {
    public final byte a;

    public w8e(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w8e.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new os5[i];
            case 1:
                return new ze0[i];
            case 2:
                return new s3e[i];
            case 3:
                return new b26[i];
            case 4:
                return new fwe[i];
            case 5:
                return new nfe[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new ps5[i];
            case 8:
                return new x8e[i];
            case 9:
                return new cf0[i];
            case 10:
                return new qd1[i];
            case 11:
                return new z8e[i];
            case 12:
                return new c9e[i];
            case 13:
                return new fje[i];
            case 14:
                return new rje[i];
            case 15:
                return new bke[i];
            case 16:
                return new pke[i];
            case 17:
                return new ble[i];
            case 18:
                return new zle[i];
            case 19:
                return new bge[i];
            case 20:
                return new cge[i];
            case 21:
                return new gp5[i];
            case 22:
                return new qn6[i];
            case 23:
                return new m84[i];
            case 24:
                return new bf0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new xme[i];
            case 27:
                return new jne[i];
            case 28:
                return new boe[i];
            default:
                return new ime[i];
        }
    }
}
