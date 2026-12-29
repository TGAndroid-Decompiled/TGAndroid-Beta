package defpackage;

import android.util.Log;
public final class w93 extends lqb implements lx4 {
    public final byte a;
    public Object b;

    public w93(lja ljaVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.a = (byte) 2;
        this.b = ljaVar;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        switch (this.a) {
            case 0:
                w93 w93Var = new w93(2, wy2Var, (byte) 0);
                w93Var.b = obj;
                return w93Var;
            case 1:
                w93 w93Var2 = new w93(2, wy2Var, (byte) 1);
                w93Var2.b = obj;
                return w93Var2;
            default:
                return new w93((lja) this.b, wy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        switch (b) {
            case 0:
                return ((w93) create((gab) obj, (wy2) obj2)).invokeSuspend(a8fVar);
            case 1:
                ((w93) create((String) obj, (wy2) obj2)).invokeSuspend(a8fVar);
                return a8fVar;
            default:
                return ((w93) create((lja) obj, (wy2) obj2)).invokeSuspend(a8fVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                wzh.b(obj);
                return Boolean.valueOf(!(((gab) this.b) instanceof om4));
            case 1:
                wzh.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return a8f.a;
            default:
                wzh.b(obj);
                return (lja) this.b;
        }
    }

    public w93(int i, wy2 wy2Var, byte b) {
        super(i, wy2Var);
        this.a = b;
    }
}
