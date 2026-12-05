package defpackage;

import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.maps.model.CameraPosition;
public final class ydd implements Parcelable.Creator {
    public final byte a;

    public ydd(byte b) {
        this.a = b;
    }

    @Override
    public final java.lang.Object createFromParcel(android.os.Parcel r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ydd.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new trb[i];
            case 1:
                return new ml7[i];
            case 2:
                return new xdd[i];
            case 3:
                return new GoogleSignInAccount[i];
            case 4:
                return new ked[i];
            case 5:
                return new nl7[i];
            case 6:
                return new so[i];
            case 7:
                return new DataHolder[i];
            case 8:
                return new GoogleSignInOptions[i];
            case 9:
                return new r5d[i];
            case 10:
                return new rfd[i];
            case 11:
                return new tfd[i];
            case 12:
                return new zfd[i];
            case 13:
                return new sk7[i];
            case 14:
                return new hgd[i];
            case 15:
                return new jgd[i];
            case 16:
                return new SignInAccount[i];
            case 17:
                return new gi0[i];
            case 18:
                return new hi0[i];
            case 19:
                return new ci0[i];
            case 20:
                return new di0[i];
            case 21:
                return new ei0[i];
            case 22:
                return new fi0[i];
            case 23:
                return new SignInConfiguration[i];
            case 24:
                return new vra[i];
            case 25:
                return new Transport[i];
            case 26:
                return new bz[i];
            case 27:
                return new z9[i];
            case 28:
                return new ke1[i];
            default:
                return new CameraPosition[i];
        }
    }
}
