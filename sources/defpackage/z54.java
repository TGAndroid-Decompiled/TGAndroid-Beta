package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;
public final class z54 extends ImageView {
    public final i84 a;

    public z54(i84 i84Var, Context context) {
        super(context);
        this.a = i84Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        j74 j74Var;
        int action = motionEvent.getAction();
        i84 i84Var = this.a;
        if (action == 0) {
            i84Var.T1 = true;
            i84Var.U1 = false;
            cm.g3(new k43(i84Var, 350, (byte) 6), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            i84Var.T1 = false;
            if (!i84Var.U1 && (j74Var = i84Var.x1) != null && j74Var.l()) {
                try {
                    i84Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
