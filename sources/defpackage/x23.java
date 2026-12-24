package defpackage;

import android.os.Looper;
public final class x23 extends ax4 implements yv4 {
    public final byte a;

    public x23(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke() {
        byte b = this.a;
        boolean z = false;
        emc emcVar = emc.a;
        switch (b) {
            case 0:
                ((y23) this.receiver).getClass();
                String name = Thread.currentThread().getName();
                name.getClass();
                if (jpb.f(0, 2, name, "Firebase Background Thread #") >= 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                ((y23) this.receiver).getClass();
                String name2 = Thread.currentThread().getName();
                name2.getClass();
                if (jpb.f(0, 2, name2, "Firebase Blocking Thread #") >= 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                ((y23) this.receiver).getClass();
                return Boolean.valueOf(!Looper.getMainLooper().isCurrentThread());
            case 3:
                ((t18) this.receiver).c();
                return emcVar;
            default:
                ((t18) this.receiver).c();
                return emcVar;
        }
    }
}
