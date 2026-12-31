package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
public final class wp9 extends FrameLayout {
    public final gk9 a;
    public kmc b;

    public wp9(Context context, wue wueVar) {
        super(context);
        gk9 gk9Var = new gk9(context, wueVar);
        this.a = gk9Var;
        gk9Var.setTextSize(1, Math.max(8, oia.S0 - 2));
        gk9Var.setAllowNewlines(true);
        setCompact(false);
        addView(gk9Var, g2i.e(-1, -2, 51));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        gk9 gk9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gk9Var.getLayoutParams();
        kmc kmcVar = this.b;
        if (kmcVar.align_right) {
            i = 5;
        } else if (kmcVar.align_center) {
            i = 1;
        } else {
            i = 3;
        }
        if (kmcVar.valign_middle) {
            i2 = i | 16;
        } else if (kmcVar.valign_bottom) {
            i2 = i | 80;
        } else {
            i2 = i | 48;
        }
        layoutParams.gravity = i2;
        gk9Var.setLayoutParams(layoutParams);
        kmc kmcVar2 = this.b;
        if (kmcVar2.align_right) {
            i3 = 53;
        } else if (kmcVar2.align_center) {
            i3 = 49;
        } else {
            i3 = 51;
        }
        gk9Var.setGravity(i3);
        gk9Var.setTypeface(null);
    }

    public final void b(defpackage.kmc r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wp9.b(kmc):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        gk9 gk9Var = this.a;
        if (gk9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z2 = false;
            if (x >= gk9Var.getLeft() && x < gk9Var.getRight()) {
                z = true;
            } else {
                z = false;
            }
            if (y < gk9Var.getTop() || y >= gk9Var.getBottom()) {
                z2 = true;
            }
            if (z && z2 && gk9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - gk9Var.getTop(), gk9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - gk9Var.getLeft(), max);
                boolean onTouchEvent = gk9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        gk9 gk9Var = this.a;
        if (z) {
            gk9Var.setPadding(pm.M(5.0f), pm.M(5.0f), pm.M(5.0f), pm.M(5.0f));
            gk9Var.setMinHeight(pm.M(18.0f));
            return;
        }
        gk9Var.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(9.0f));
        gk9Var.setMinHeight(pm.M(36.0f));
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
