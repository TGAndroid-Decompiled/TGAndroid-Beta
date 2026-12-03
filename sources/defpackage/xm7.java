package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class xm7 extends tlb implements zu4 {
    public final byte a;
    public final bn7 b;

    public xm7(bn7 bn7Var, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.b = bn7Var;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        bn7 bn7Var = this.b;
        switch (b) {
            case 0:
                return new xm7(bn7Var, wy2Var, (byte) 0);
            default:
                return new xm7(bn7Var, wy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((xm7) create(rz2Var, wy2Var)).invokeSuspend(ffcVar);
            default:
                return ((xm7) create(rz2Var, wy2Var)).invokeSuspend(ffcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = mka.b;
        bn7 bn7Var = this.b;
        j4f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((mka) bn7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((mka) bn7Var.i.getValue()).a));
        }
    }
}
