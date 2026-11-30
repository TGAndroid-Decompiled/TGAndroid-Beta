package defpackage;

import android.media.MediaRoute2Info;
import android.os.Bundle;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class wr6 implements kv4, bz6, t07, xt2, r07 {
    public final byte a;

    public wr6(boolean z, uba ubaVar, Bundle bundle) {
        this.a = (byte) 11;
    }

    public static MediaRoute2Info c(Object obj) {
        return (MediaRoute2Info) obj;
    }

    @Override
    public final void a(ay6 ay6Var, int i) {
        switch (this.a) {
            case 4:
                ay6Var.getClass();
                return;
            case 5:
                ay6Var.b(i);
                return;
            default:
                ay6Var.getClass();
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        qi8 qi8Var = (qi8) obj;
        switch (this.a) {
            case 9:
                qi8Var.C0();
                return;
            case 10:
                qi8Var.d0();
                return;
            case 11:
            case 14:
            case 15:
            case 17:
            case 18:
            case 19:
            case 21:
            case 24:
            case 26:
            default:
                qi8Var.S();
                return;
            case 12:
                qi8Var.E0();
                return;
            case 13:
                qi8Var.C();
                return;
            case 16:
                qi8Var.I();
                return;
            case 20:
                qi8Var.a0();
                return;
            case 22:
                qi8Var.E();
                return;
            case 23:
                qi8Var.a();
                return;
            case 25:
                qi8Var.t();
                return;
            case 27:
                qi8Var.b();
                return;
            case 28:
                qi8Var.L0();
                return;
        }
    }

    @Override
    public final void b(qi8 qi8Var, by6 by6Var, List list) {
        switch (this.a) {
            case 17:
                qi8Var.w0(list);
                return;
            default:
                qi8Var.w0(list);
                return;
        }
    }

    @Override
    public final Object j(Object obj) {
        Void r1 = (Void) obj;
        switch (this.a) {
            case 0:
                return new TLRPC.TL_messageEntitySpoiler();
            default:
                return new TLRPC.TL_messageEntityStrike();
        }
    }

    @Override
    public final Object m(cz6 cz6Var, by6 by6Var, int i) {
        switch (this.a) {
            case 7:
                cz6Var.getClass();
                throw new ClassCastException();
            case 8:
                cz6Var.getClass();
                throw new ClassCastException();
            case 11:
                return cz6Var.m(by6Var);
            case 14:
                cz6Var.getClass();
                throw new ClassCastException();
            case 15:
                pmf pmfVar = cz6Var.e;
                cz6Var.q(by6Var);
                pmfVar.getClass();
                return cqe.c(new tca(-6));
            case 19:
                cz6Var.getClass();
                throw new ClassCastException();
            case 21:
                cz6Var.getClass();
                throw new ClassCastException();
            case 24:
                cz6Var.getClass();
                throw new ClassCastException();
            default:
                cz6Var.getClass();
                throw new ClassCastException();
        }
    }

    public wr6(byte b, Object obj, String str) {
        this.a = b;
    }

    public wr6(Object obj, byte b) {
        this.a = b;
    }

    public wr6(String str, int i, int i2, lu6 lu6Var, byte b) {
        this.a = b;
    }

    public wr6(byte b) {
        this.a = b;
    }
}
