package defpackage;

import android.os.Parcel;
public final class xkd extends r6d {
    public final pca b;
    public final Class c;

    public xkd(pca pcaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = pcaVar;
        this.c = od1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        pca pcaVar = this.b;
        switch (i) {
            case 1:
                ws7 ws7Var = new ws7(pcaVar);
                parcel2.writeNoException();
                xnd.d(parcel2, ws7Var);
                return true;
            case 2:
                zl5 T = ws7.T(parcel.readStrongBinder());
                xnd.b(parcel);
                iba ibaVar = (iba) ws7.U(T);
                if (cls.isInstance(ibaVar) && pcaVar != null) {
                    pcaVar.n((iba) cls.cast(ibaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                zl5 T2 = ws7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                xnd.b(parcel);
                iba ibaVar2 = (iba) ws7.U(T2);
                if (cls.isInstance(ibaVar2) && pcaVar != null) {
                    pcaVar.P((iba) cls.cast(ibaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                zl5 T3 = ws7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                xnd.b(parcel);
                iba ibaVar3 = (iba) ws7.U(T3);
                if (cls.isInstance(ibaVar3) && pcaVar != null) {
                    pcaVar.J((iba) cls.cast(ibaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                zl5 T4 = ws7.T(parcel.readStrongBinder());
                xnd.b(parcel);
                iba ibaVar4 = (iba) ws7.U(T4);
                if (cls.isInstance(ibaVar4) && pcaVar != null) {
                    pcaVar.B((iba) cls.cast(ibaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                zl5 T5 = ws7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                xnd.b(parcel);
                iba ibaVar5 = (iba) ws7.U(T5);
                if (cls.isInstance(ibaVar5) && pcaVar != null) {
                    pcaVar.m((iba) cls.cast(ibaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                zl5 T6 = ws7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                xnd.b(parcel);
                iba ibaVar6 = (iba) ws7.U(T6);
                if (cls.isInstance(ibaVar6) && pcaVar != null) {
                    pcaVar.N((iba) cls.cast(ibaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                zl5 T7 = ws7.T(parcel.readStrongBinder());
                int i2 = xnd.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                xnd.b(parcel);
                iba ibaVar7 = (iba) ws7.U(T7);
                if (cls.isInstance(ibaVar7) && pcaVar != null) {
                    pcaVar.C((iba) cls.cast(ibaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                zl5 T8 = ws7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                xnd.b(parcel);
                iba ibaVar8 = (iba) ws7.U(T8);
                if (cls.isInstance(ibaVar8) && pcaVar != null) {
                    pcaVar.D((iba) cls.cast(ibaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                zl5 T9 = ws7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                xnd.b(parcel);
                iba ibaVar9 = (iba) ws7.U(T9);
                if (cls.isInstance(ibaVar9) && pcaVar != null) {
                    pcaVar.p((iba) cls.cast(ibaVar9), readInt4);
                }
                parcel2.writeNoException();
                return true;
            case 11:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            default:
                return false;
        }
    }
}
