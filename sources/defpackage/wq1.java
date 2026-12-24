package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
public final class wq1 implements View.OnTouchListener {
    public final byte a;
    public final int[] b;
    public final Rect c;
    public final Object d;

    public wq1(jg5 jg5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = jg5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        mf5 mf5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) obj;
                if (motionEvent.getActionMasked() == 0) {
                    o8 o8Var = zv1Var.k9;
                    if (o8Var != null && o8Var.isShowing()) {
                        View contentView = zv1Var.k9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            zv1Var.L5(true);
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4) {
                    zv1Var.L5(true);
                }
                return false;
            default:
                jg5 jg5Var = (jg5) obj;
                if (motionEvent.getActionMasked() == 0) {
                    mf5 mf5Var2 = jg5Var.Q4;
                    if (mf5Var2 != null && mf5Var2.isShowing()) {
                        View contentView2 = jg5Var.Q4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            jg5Var.Q4.dismiss();
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4 && (mf5Var = jg5Var.Q4) != null && mf5Var.isShowing()) {
                    jg5Var.Q4.dismiss();
                }
                return false;
        }
    }

    public wq1(zv1 zv1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = zv1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
