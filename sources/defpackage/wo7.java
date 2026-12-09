package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class wo7 extends lob implements tv4 {
    public final byte a;
    public final ap7 b;

    public wo7(ap7 ap7Var, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.b = ap7Var;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        ap7 ap7Var = this.b;
        switch (b) {
            case 0:
                return new wo7(ap7Var, gz2Var, (byte) 0);
            default:
                return new wo7(ap7Var, gz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        b03 b03Var = (b03) obj;
        gz2 gz2Var = (gz2) obj2;
        switch (b) {
            case 0:
                return ((wo7) create(b03Var, gz2Var)).invokeSuspend(whcVar);
            default:
                return ((wo7) create(b03Var, gz2Var)).invokeSuspend(whcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = cna.b;
        ap7 ap7Var = this.b;
        f7f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((cna) ap7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((cna) ap7Var.i.getValue()).a));
        }
    }
}
