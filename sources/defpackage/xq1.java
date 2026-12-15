package defpackage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
public final class xq1 implements View.OnTouchListener {
    public final byte a;
    public final int[] b;
    public final Rect c;
    public final Object d;

    public xq1(sf5 sf5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = sf5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        we5 we5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj;
                if (motionEvent.getActionMasked() == 0) {
                    o8 o8Var = gw1Var.i9;
                    if (o8Var != null && o8Var.isShowing()) {
                        View contentView = gw1Var.i9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            gw1Var.L5(true);
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4) {
                    gw1Var.L5(true);
                }
                return false;
            default:
                sf5 sf5Var = (sf5) obj;
                if (motionEvent.getActionMasked() == 0) {
                    we5 we5Var2 = sf5Var.Q4;
                    if (we5Var2 != null && we5Var2.isShowing()) {
                        View contentView2 = sf5Var.Q4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            sf5Var.Q4.dismiss();
                        }
                    }
                } else if (motionEvent.getActionMasked() == 4 && (we5Var = sf5Var.Q4) != null && we5Var.isShowing()) {
                    sf5Var.Q4.dismiss();
                }
                return false;
        }
    }

    public xq1(gw1 gw1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = gw1Var;
        this.c = rect;
        this.b = new int[2];
    }
}
