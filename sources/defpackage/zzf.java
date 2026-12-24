package defpackage;

import android.os.Parcel;
public final class zzf extends yrd {
    public final lx5 Z(a78 a78Var, String str, int i) {
        Parcel R = R();
        d9e.b(R, a78Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 2);
        lx5 T = a78.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final lx5 a0(a78 a78Var, String str, int i) {
        Parcel R = R();
        d9e.b(R, a78Var);
        R.writeString(str);
        R.writeInt(i);
        Parcel P = P(R, 4);
        lx5 T = a78.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final lx5 b0(a78 a78Var, String str, boolean z, long j) {
        Parcel R = R();
        d9e.b(R, a78Var);
        R.writeString(str);
        R.writeInt(z ? 1 : 0);
        R.writeLong(j);
        Parcel P = P(R, 7);
        lx5 T = a78.T(P.readStrongBinder());
        P.recycle();
        return T;
    }

    public final lx5 c0(a78 a78Var, String str, int i, a78 a78Var2) {
        Parcel R = R();
        d9e.b(R, a78Var);
        R.writeString(str);
        R.writeInt(i);
        d9e.b(R, a78Var2);
        Parcel P = P(R, 8);
        lx5 T = a78.T(P.readStrongBinder());
        P.recycle();
        return T;
    }
}
