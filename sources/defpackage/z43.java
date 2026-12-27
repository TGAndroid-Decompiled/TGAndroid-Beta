package defpackage;

import android.os.Looper;
public final class z43 extends w15 implements u05 {
    public final byte a;

    public z43(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        boolean z = false;
        rde rdeVar = rde.a;
        switch (b) {
            case 0:
                ((a53) this.receiver).getClass();
                String name = Thread.currentThread().getName();
                name.getClass();
                if (wwb.f(0, 2, name, "Firebase Background Thread #") >= 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                ((a53) this.receiver).getClass();
                String name2 = Thread.currentThread().getName();
                name2.getClass();
                if (wwb.f(0, 2, name2, "Firebase Blocking Thread #") >= 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                ((a53) this.receiver).getClass();
                return Boolean.valueOf(!Looper.getMainLooper().isCurrentThread());
            case 3:
                ((a88) this.receiver).c();
                return rdeVar;
            default:
                ((a88) this.receiver).c();
                return rdeVar;
        }
    }
}
