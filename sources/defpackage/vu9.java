package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;
public final class vu9 extends FrameLayout {
    public final yo9 a;
    public TL_iv.pageTableCell b;

    public vu9(Context context, yxb yxbVar) {
        super(context);
        yo9 yo9Var = new yo9(context, yxbVar);
        this.a = yo9Var;
        yo9Var.setTextSize(1, Math.max(8, goa.S0 - 2));
        yo9Var.setAllowNewlines(true);
        setCompact(false);
        addView(yo9Var, h3f.e(-1, -2, 51));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        yo9 yo9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) yo9Var.getLayoutParams();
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
        yo9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        if (pagetablecell2.align_right) {
            i3 = 53;
        } else if (pagetablecell2.align_center) {
            i3 = 49;
        } else {
            i3 = 51;
        }
        yo9Var.setGravity(i3);
        yo9Var.setTypeface(null);
    }

    public final void b(org.telegram.tgnet.tl.TL_iv.pageTableCell r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu9.b(org.telegram.tgnet.tl.TL_iv$pageTableCell):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        yo9 yo9Var = this.a;
        if (yo9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z2 = false;
            if (x >= yo9Var.getLeft() && x < yo9Var.getRight()) {
                z = true;
            } else {
                z = false;
            }
            if (y < yo9Var.getTop() || y >= yo9Var.getBottom()) {
                z2 = true;
            }
            if (z && z2 && yo9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - yo9Var.getTop(), yo9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - yo9Var.getLeft(), max);
                boolean onTouchEvent = yo9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        yo9 yo9Var = this.a;
        if (z) {
            yo9Var.setPadding(bm.M(5.0f), bm.M(5.0f), bm.M(5.0f), bm.M(5.0f));
            yo9Var.setMinHeight(bm.M(18.0f));
            return;
        }
        yo9Var.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(9.0f));
        yo9Var.setMinHeight(bm.M(36.0f));
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
