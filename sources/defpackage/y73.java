package defpackage;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class y73 extends ImageView {
    public final byte a;
    public Object b;
    public final Object c;

    public y73(Object obj, Context context, Object obj2, byte b) {
        super(context);
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                FrameLayout frameLayout = (FrameLayout) this.b;
                int min = Math.min(View.MeasureSpec.getSize(i), bm.M(360.0f));
                xs5 xs5Var = (xs5) this.c;
                if (xs5Var.a.getHeight() > 0) {
                    min = Math.min(min, Math.max(bm.M(120.0f), ((((xs5Var.a.getHeight() - xs5Var.a.getPaddingTop()) - xs5Var.a.getPaddingBottom()) - frameLayout.getPaddingTop()) - frameLayout.getPaddingBottom()) - bm.M(16.0f)));
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(min, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                a83 a83Var = (a83) this.c;
                if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (a83Var.n || a83Var.f)) {
                    a83Var.n = false;
                    a83Var.f = false;
                    removeCallbacks(a83Var.r);
                    removeCallbacks(a83Var.h);
                }
                super.onTouchEvent(motionEvent);
                return ((GestureDetector) ((pr4) this.b).b).onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    public y73(hf9 hf9Var, Context context) {
        super(context);
        this.a = (byte) 2;
        this.c = hf9Var;
    }
}
