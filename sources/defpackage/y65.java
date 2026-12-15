package defpackage;

import android.view.MotionEvent;
public final class y65 {
    public final byte a;
    public final p7a b;

    public y65(p7a p7aVar, byte b) {
        this.a = b;
        this.b = p7aVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        p7a p7aVar = this.b;
        switch (b) {
            case 0:
                return p7aVar.c(motionEvent);
            default:
                return p7aVar.d(motionEvent);
        }
    }
}
