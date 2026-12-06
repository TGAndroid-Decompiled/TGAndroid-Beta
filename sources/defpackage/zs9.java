package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_iv;
public final class zs9 extends FrameLayout {
    public final en9 a;
    public TL_iv.pageTableCell b;

    public zs9(Context context, nvb nvbVar) {
        super(context);
        en9 en9Var = new en9(context, nvbVar);
        this.a = en9Var;
        en9Var.setTextSize(1, Math.max(8, fma.R0 - 2));
        en9Var.setAllowNewlines(true);
        setCompact(false);
        addView(en9Var, n0f.e(-1, -2, 51));
    }

    public final void a() {
        int i;
        int i2;
        int i3;
        en9 en9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) en9Var.getLayoutParams();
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
        en9Var.setLayoutParams(layoutParams);
        TL_iv.pageTableCell pagetablecell2 = this.b;
        if (pagetablecell2.align_right) {
            i3 = 53;
        } else if (pagetablecell2.align_center) {
            i3 = 49;
        } else {
            i3 = 51;
        }
        en9Var.setGravity(i3);
        en9Var.setTypeface(null);
    }

    public final void b(org.telegram.tgnet.tl.TL_iv.pageTableCell r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs9.b(org.telegram.tgnet.tl.TL_iv$pageTableCell):void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        en9 en9Var = this.a;
        if (en9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z2 = false;
            if (x >= en9Var.getLeft() && x < en9Var.getRight()) {
                z = true;
            } else {
                z = false;
            }
            if (y < en9Var.getTop() || y >= en9Var.getBottom()) {
                z2 = true;
            }
            if (z && z2 && en9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - en9Var.getTop(), en9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - en9Var.getLeft(), max);
                boolean onTouchEvent = en9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        en9 en9Var = this.a;
        if (z) {
            en9Var.setPadding(ul.M(5.0f), ul.M(5.0f), ul.M(5.0f), ul.M(5.0f));
            en9Var.setMinHeight(ul.M(18.0f));
            return;
        }
        en9Var.setPadding(ul.M(12.0f), ul.M(8.0f), ul.M(12.0f), ul.M(9.0f));
        en9Var.setMinHeight(ul.M(36.0f));
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
