package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public enum x74 implements Parcelable {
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
    
    public static final Parcelable.Creator<x74> CREATOR = new rli((byte) 7);
    public final byte a;

    x74(int i) {
        this.a = i;
    }

    public static x74 a(int i) {
        x74[] values;
        for (x74 x74Var : values()) {
            if (i == x74Var.a) {
                return x74Var;
            }
        }
        Locale locale = Locale.US;
        throw new Exception(sh4.p(i, "Error code ", " is not supported"));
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
