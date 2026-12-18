package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;
public final class w1a extends FrameLayout {
    public final yv9 a;
    public TL_iv.pageTableCell b;

    public w1a(Context context, f6c f6cVar) {
        super(context);
        yv9 yv9Var = new yv9(context, f6cVar);
        this.a = yv9Var;
        yv9Var.setTextSize(1, Math.max(8, hwa.S0 - 2));
        yv9Var.setAllowNewlines(true);
        setCompact(false);
        addView(yv9Var, zdf.e(-1, -2, 51));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        yv9 yv9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yv9Var.getLayoutParams();
        TL_iv.pageTableCell pagetablecell = this.b;
        if (pagetablecell.align_right) {
            i = 5;
        } else if (pagetablecell.align_center) {
            i = 1;
        } else {
            i = 3;
        }
        if (pagetablecell.valign_middle) {
            i2 = i | 16;
        } else if (pagetablecell.valign_bottom) {
            i2 = i | 80;
        } else {
            i2 = i | 48;
        }
        layoutParams.gravity = i2;
        yv9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        if (pagetablecell2.align_right) {
            i3 = 53;
        } else if (pagetablecell2.align_center) {
            i3 = 49;
        } else {
            i3 = 51;
        }
        yv9Var.setGravity(i3);
        yv9Var.setTypeface(null);
    }

    public final void b(org.telegram.tgnet.tl.TL_iv.pageTableCell r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w1a.b(org.telegram.tgnet.tl.TL_iv$pageTableCell):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        yv9 yv9Var = this.a;
        if (yv9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z2 = false;
            if (x >= yv9Var.getLeft() && x < yv9Var.getRight()) {
                z = true;
            } else {
                z = false;
            }
            if (y < yv9Var.getTop() || y >= yv9Var.getBottom()) {
                z2 = true;
            }
            if (z && z2 && yv9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - yv9Var.getTop(), yv9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - yv9Var.getLeft(), max);
                boolean onTouchEvent = yv9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        yv9 yv9Var = this.a;
        if (z) {
            yv9Var.setPadding(cm.M(5.0f), cm.M(5.0f), cm.M(5.0f), cm.M(5.0f));
            yv9Var.setMinHeight(cm.M(18.0f));
            return;
        }
        yv9Var.setPadding(cm.M(12.0f), cm.M(8.0f), cm.M(12.0f), cm.M(9.0f));
        yv9Var.setMinHeight(cm.M(36.0f));
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
