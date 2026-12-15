package defpackage;

import android.os.CancellationSignal;
public final class z43 implements tv4 {
    public final byte a;
    public final Object b;

    public z43(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return ojcVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((jc1) obj2).resumeWith(ojcVar);
                return ojcVar;
        }
    }
}
