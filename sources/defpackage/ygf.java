package defpackage;

import android.os.Parcel;
public final class ygf extends s6d {
    public final zl5 Z(ws7 ws7Var, String str, int i, ws7 ws7Var2) {
        Parcel R = R();
        aod.b(R, ws7Var);
        R.writeString(str);
        R.writeInt(i);
        aod.b(R, ws7Var2);
        Parcel P = P(R, 2);
        zl5 T = ws7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final zl5 a0(ws7 ws7Var, String str, int i, ws7 ws7Var2) {
        Parcel R = R();
        aod.b(R, ws7Var);
        R.writeString(str);
        R.writeInt(i);
        aod.b(R, ws7Var2);
        Parcel P = P(R, 3);
        zl5 T = ws7.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
