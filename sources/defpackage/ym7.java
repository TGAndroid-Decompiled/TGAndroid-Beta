package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class ym7 extends ulb implements av4 {
    public final byte a;
    public final cn7 b;

    public ym7(cn7 cn7Var, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.b = cn7Var;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        cn7 cn7Var = this.b;
        switch (b) {
            case 0:
                return new ym7(cn7Var, wy2Var, (byte) 0);
            default:
                return new ym7(cn7Var, wy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((ym7) create(rz2Var, wy2Var)).invokeSuspend(gfcVar);
            default:
                return ((ym7) create(rz2Var, wy2Var)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = nka.b;
        cn7 cn7Var = this.b;
        k4f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((nka) cn7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((nka) cn7Var.i.getValue()).a));
        }
    }
}
