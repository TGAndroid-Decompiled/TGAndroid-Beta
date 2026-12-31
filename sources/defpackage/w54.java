package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public enum w54 implements Parcelable {
    NOT_SUPPORTED_ERR(9),
    INVALID_STATE_ERR(11),
    SECURITY_ERR(18),
    NETWORK_ERR(19),
    ABORT_ERR(20),
    TIMEOUT_ERR(23),
    ENCODING_ERR(27),
    UNKNOWN_ERR(28),
    CONSTRAINT_ERR(29),
    DATA_ERR(30),
    NOT_ALLOWED_ERR(35),
    ATTESTATION_NOT_PRIVATE_ERR(36);
    
    public static final Parcelable.Creator<w54> CREATOR = new cti((byte) 7);
    public final byte a;

    w54(int i) {
        this.a = i;
    }

    public static w54 a(int i) {
        w54[] values;
        for (w54 w54Var : values()) {
            if (i == w54Var.a) {
                return w54Var;
            }
        }
        Locale locale = Locale.US;
        throw new Exception(of4.q(i, "Error code ", " is not supported"));
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
    }
}
