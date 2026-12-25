package defpackage;

import android.util.Log;
public final class yc3 extends bzb implements o15 {
    public final byte a;
    public Object b;

    public yc3(hra hraVar, v13 v13Var) {
        super(2, v13Var);
        this.a = (byte) 2;
        this.b = hraVar;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        switch (this.a) {
            case 0:
                yc3 yc3Var = new yc3(2, v13Var, (byte) 0);
                yc3Var.b = obj;
                return yc3Var;
            case 1:
                yc3 yc3Var2 = new yc3(2, v13Var, (byte) 1);
                yc3Var2.b = obj;
                return yc3Var2;
            default:
                return new yc3((hra) this.b, v13Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        switch (b) {
            case 0:
                return ((yc3) create((zib) obj, (v13) obj2)).invokeSuspend(etcVar);
            case 1:
                ((yc3) create((String) obj, (v13) obj2)).invokeSuspend(etcVar);
                return etcVar;
            default:
                return ((yc3) create((hra) obj, (v13) obj2)).invokeSuspend(etcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                blf.b(obj);
                return Boolean.valueOf(!(((zib) this.b) instanceof oq4));
            case 1:
                blf.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return etc.a;
            default:
                blf.b(obj);
                return (hra) this.b;
        }
    }

    public yc3(int i, v13 v13Var, byte b) {
        super(i, v13Var);
        this.a = b;
    }
}
