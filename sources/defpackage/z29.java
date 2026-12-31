package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class z29 implements Parcelable {
    z29 EF5;
    public static final z29[] a = {new Enum("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<z29> CREATOR = new bng((byte) 1);

    public static z29 a(String str) {
        z29[] values;
        for (z29 z29Var : values()) {
            z29Var.getClass();
            if (str.equals("public-key")) {
                return z29Var;
            }
        }
        throw new Exception(zo6.o("PublicKeyCredentialType ", str, " not supported"));
    }

    public static z29 valueOf(String str) {
        return (z29) Enum.valueOf(z29.class, str);
    }

    public static z29[] values() {
        return (z29[]) a.clone();
    }

    @Override
    public final int describeContents() {
        return 0;
    }

    @Override
    public final String toString() {
        return "public-key";
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString("public-key");
    }
}
