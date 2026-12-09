package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class yy1 implements View.OnTouchListener {
    public final byte a = 2;
    public final Rect b = new Rect();
    public final zu7 c;

    public yy1(qf8 qf8Var) {
        this.c = qf8Var;
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        zy1 zy1Var;
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        zu7 zu7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) zu7Var;
                if (motionEvent.getActionMasked() == 0 && (zy1Var = chatActivityEnterView.O0) != null && zy1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                    }
                }
                return false;
            case 1:
                qf8 qf8Var = (qf8) zu7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var = qf8Var.L) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        qf8Var.L.d(true);
                    }
                }
                return false;
            default:
                eh8 eh8Var = (eh8) zu7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = eh8Var.n0) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        eh8Var.n0.d(true);
                    }
                }
                return false;
        }
    }

    public yy1(eh8 eh8Var) {
        this.c = eh8Var;
    }

    public yy1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}
