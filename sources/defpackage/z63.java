package defpackage;

import android.os.CancellationSignal;
public final class z63 implements w05 {
    public final byte a;
    public final Object b;

    public z63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        rde rdeVar = rde.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Throwable th = (Throwable) obj;
                ((CancellationSignal) obj2).cancel();
                return rdeVar;
            default:
                Throwable th2 = (Throwable) obj;
                ((td1) obj2).resumeWith(rdeVar);
                return rdeVar;
        }
    }
}
