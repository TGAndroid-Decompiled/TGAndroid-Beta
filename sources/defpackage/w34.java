package defpackage;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
public final class w34 implements View.OnTouchListener {
    public final byte a;
    public final Object b;

    public w34(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                a54 a54Var = ((a44) obj).G;
                if (motionEvent.getAction() == 0) {
                    a54Var.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    a54Var.f = false;
                }
                return false;
            case 1:
                a54 a54Var2 = ((o44) obj).H;
                if (motionEvent.getAction() == 0) {
                    a54Var2.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    a54Var2.f = false;
                }
                return false;
            case 2:
                a54 a54Var3 = ((v44) obj).R;
                if (motionEvent.getAction() == 0) {
                    a54Var3.f = true;
                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    a54Var3.f = false;
                }
                return false;
            default:
                ld6 ld6Var = (ld6) obj;
                jd6 jd6Var = ld6Var.H;
                Handler handler = ld6Var.L;
                mq mqVar = ld6Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && mqVar != null && mqVar.isShowing() && x >= 0 && x < mqVar.getWidth() && y >= 0 && y < mqVar.getHeight()) {
                    handler.postDelayed(jd6Var, 250L);
                } else if (action == 1) {
                    handler.removeCallbacks(jd6Var);
                }
                return false;
        }
    }
}
