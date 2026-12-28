package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class xt9 extends FrameLayout {
    public final do9 a;
    public qhc b;

    public xt9(Context context, wie wieVar) {
        super(context);
        do9 do9Var = new do9(context, wieVar);
        this.a = do9Var;
        do9Var.setTextSize(1, Math.max(8, fna.S0 - 2));
        do9Var.setAllowNewlines(true);
        setCompact(false);
        addView(do9Var, nqh.e(-1, -2, 51));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        do9 do9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) do9Var.getLayoutParams();
        qhc qhcVar = this.b;
        if (qhcVar.align_right) {
            i = 5;
        } else if (qhcVar.align_center) {
            i = 1;
        } else {
            i = 3;
        }
        if (qhcVar.valign_middle) {
            i2 = i | 16;
        } else if (qhcVar.valign_bottom) {
            i2 = i | 80;
        } else {
            i2 = i | 48;
        }
        layoutParams.gravity = i2;
        do9Var.setLayoutParams(layoutParams);
        qhc qhcVar2 = this.b;
        if (qhcVar2.align_right) {
            i3 = 53;
        } else if (qhcVar2.align_center) {
            i3 = 49;
        } else {
            i3 = 51;
        }
        do9Var.setGravity(i3);
        do9Var.setTypeface(null);
    }

    public final void b(defpackage.qhc r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt9.b(qhc):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        do9 do9Var = this.a;
        if (do9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z2 = false;
            if (x >= do9Var.getLeft() && x < do9Var.getRight()) {
                z = true;
            } else {
                z = false;
            }
            if (y < do9Var.getTop() || y >= do9Var.getBottom()) {
                z2 = true;
            }
            if (z && z2 && do9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - do9Var.getTop(), do9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - do9Var.getLeft(), max);
                boolean onTouchEvent = do9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        do9 do9Var = this.a;
        if (z) {
            do9Var.setPadding(nm.M(5.0f), nm.M(5.0f), nm.M(5.0f), nm.M(5.0f));
            do9Var.setMinHeight(nm.M(18.0f));
            return;
        }
        do9Var.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(9.0f));
        do9Var.setMinHeight(nm.M(36.0f));
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
