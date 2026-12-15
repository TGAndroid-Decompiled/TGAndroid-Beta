package defpackage;

import android.view.MotionEvent;
public final class w65 {
    public final byte a;
    public final n7a b;

    public w65(n7a n7aVar, byte b) {
        this.a = b;
        this.b = n7aVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        n7a n7aVar = this.b;
        switch (b) {
            case 0:
                return n7aVar.c(motionEvent);
            default:
                return n7aVar.d(motionEvent);
        }
    }
}
