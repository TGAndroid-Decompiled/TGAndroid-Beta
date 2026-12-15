package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
public final class yma implements View.OnTouchListener {
    public final byte a;
    public final Rect b;
    public final qna c;

    public yma(qna qnaVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = qnaVar;
                this.b = new Rect();
                return;
            default:
                this.c = qnaVar;
                this.b = new Rect();
                return;
        }
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        qna qnaVar = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                if (motionEvent.getActionMasked() == 0 && (o8Var = qnaVar.A2) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        qnaVar.A2.d(true);
                    }
                }
                return false;
            default:
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = qnaVar.A2) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        qnaVar.A2.d(true);
                    }
                }
                return false;
        }
    }
}
