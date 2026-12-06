package defpackage;

import android.view.MotionEvent;
public final class z45 {
    public final byte a;
    public final ku b;

    public z45(ku kuVar, byte b) {
        this.a = b;
        this.b = kuVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        ku kuVar = this.b;
        switch (b) {
            case 0:
                return kuVar.c(motionEvent);
            default:
                return kuVar.d(motionEvent);
        }
    }
}
