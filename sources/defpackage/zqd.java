package defpackage;

import android.os.Parcel;
public final class zqd extends scd {
    public final uha b;
    public final Class c;

    public zqd(uha uhaVar) {
        super("com.google.android.gms.cast.framework.ISessionManagerListener", (byte) 4);
        this.b = uhaVar;
        this.c = we1.class;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        Class cls = this.c;
        uha uhaVar = this.b;
        switch (i) {
            case 1:
                hy7 hy7Var = new hy7(uhaVar);
                parcel2.writeNoException();
                ztd.d(parcel2, hy7Var);
                return true;
            case 2:
                mq5 T = hy7.T(parcel.readStrongBinder());
                ztd.b(parcel);
                nga ngaVar = (nga) hy7.U(T);
                if (cls.isInstance(ngaVar) && uhaVar != null) {
                    uhaVar.b((nga) cls.cast(ngaVar));
                }
                parcel2.writeNoException();
                return true;
            case 3:
                mq5 T2 = hy7.T(parcel.readStrongBinder());
                String readString = parcel.readString();
                ztd.b(parcel);
                nga ngaVar2 = (nga) hy7.U(T2);
                if (cls.isInstance(ngaVar2) && uhaVar != null) {
                    uhaVar.o((nga) cls.cast(ngaVar2), readString);
                }
                parcel2.writeNoException();
                return true;
            case 4:
                mq5 T3 = hy7.T(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                ztd.b(parcel);
                nga ngaVar3 = (nga) hy7.U(T3);
                if (cls.isInstance(ngaVar3) && uhaVar != null) {
                    uhaVar.k((nga) cls.cast(ngaVar3), readInt);
                }
                parcel2.writeNoException();
                return true;
            case 5:
                mq5 T4 = hy7.T(parcel.readStrongBinder());
                ztd.b(parcel);
                nga ngaVar4 = (nga) hy7.U(T4);
                if (cls.isInstance(ngaVar4) && uhaVar != null) {
                    uhaVar.e((nga) cls.cast(ngaVar4));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                mq5 T5 = hy7.T(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                ztd.b(parcel);
                nga ngaVar5 = (nga) hy7.U(T5);
                if (cls.isInstance(ngaVar5) && uhaVar != null) {
                    uhaVar.a((nga) cls.cast(ngaVar5), readInt2);
                }
                parcel2.writeNoException();
                return true;
            case 7:
                mq5 T6 = hy7.T(parcel.readStrongBinder());
                String readString2 = parcel.readString();
                ztd.b(parcel);
                nga ngaVar6 = (nga) hy7.U(T6);
                if (cls.isInstance(ngaVar6) && uhaVar != null) {
                    uhaVar.m((nga) cls.cast(ngaVar6), readString2);
                }
                parcel2.writeNoException();
                return true;
            case 8:
                mq5 T7 = hy7.T(parcel.readStrongBinder());
                int i2 = ztd.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                ztd.b(parcel);
                nga ngaVar7 = (nga) hy7.U(T7);
                if (cls.isInstance(ngaVar7) && uhaVar != null) {
                    uhaVar.i((nga) cls.cast(ngaVar7), z);
                }
                parcel2.writeNoException();
                return true;
            case 9:
                mq5 T8 = hy7.T(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                ztd.b(parcel);
                nga ngaVar8 = (nga) hy7.U(T8);
                if (cls.isInstance(ngaVar8) && uhaVar != null) {
                    uhaVar.j((nga) cls.cast(ngaVar8), readInt3);
                }
                parcel2.writeNoException();
                return true;
            case 10:
                mq5 T9 = hy7.T(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                ztd.b(parcel);
                nga ngaVar9 = (nga) hy7.U(T9);
                if (cls.isInstance(ngaVar9) && uhaVar != null) {
                    uhaVar.d((nga) cls.cast(ngaVar9), readInt4);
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
