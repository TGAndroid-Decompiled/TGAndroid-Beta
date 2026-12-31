package defpackage;

import android.os.Parcel;
public final class yqg extends xcg {
    public final uda b;
    public final Class c;

    public yqg(uda udaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = udaVar;
        this.c = oe1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        uda udaVar = this.b;
        switch (i) {
            case 1:
                nw7 nw7Var = new nw7(udaVar);
                parcel2.writeNoException();
                ytg.d(parcel2, nw7Var);
                return true;
            case 2:
                jo5 T = nw7.T(parcel.readStrongBinder());
                ytg.b(parcel);
                tca tcaVar = (tca) nw7.U(T);
                if (cls.isInstance(tcaVar) && udaVar != null) {
                    udaVar.r((tca) cls.cast(tcaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                jo5 T2 = nw7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                ytg.b(parcel);
                tca tcaVar2 = (tca) nw7.U(T2);
                if (cls.isInstance(tcaVar2) && udaVar != null) {
                    udaVar.z0((tca) cls.cast(tcaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                jo5 T3 = nw7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                ytg.b(parcel);
                tca tcaVar3 = (tca) nw7.U(T3);
                if (cls.isInstance(tcaVar3) && udaVar != null) {
                    udaVar.g0((tca) cls.cast(tcaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                jo5 T4 = nw7.T(parcel.readStrongBinder());
                ytg.b(parcel);
                tca tcaVar4 = (tca) nw7.U(T4);
                if (cls.isInstance(tcaVar4) && udaVar != null) {
                    udaVar.y((tca) cls.cast(tcaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                jo5 T5 = nw7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                ytg.b(parcel);
                tca tcaVar5 = (tca) nw7.U(T5);
                if (cls.isInstance(tcaVar5) && udaVar != null) {
                    udaVar.h((tca) cls.cast(tcaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                jo5 T6 = nw7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                ytg.b(parcel);
                tca tcaVar6 = (tca) nw7.U(T6);
                if (cls.isInstance(tcaVar6) && udaVar != null) {
                    udaVar.y0((tca) cls.cast(tcaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                jo5 T7 = nw7.T(parcel.readStrongBinder());
                int i2 = ytg.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                ytg.b(parcel);
                tca tcaVar7 = (tca) nw7.U(T7);
                if (cls.isInstance(tcaVar7) && udaVar != null) {
                    udaVar.E((tca) cls.cast(tcaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                jo5 T8 = nw7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                ytg.b(parcel);
                tca tcaVar8 = (tca) nw7.U(T8);
                if (cls.isInstance(tcaVar8) && udaVar != null) {
                    udaVar.V((tca) cls.cast(tcaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                jo5 T9 = nw7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                ytg.b(parcel);
                tca tcaVar9 = (tca) nw7.U(T9);
                if (cls.isInstance(tcaVar9) && udaVar != null) {
                    udaVar.x((tca) cls.cast(tcaVar9), readInt4);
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
