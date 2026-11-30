package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class z4c extends odc {
    public final cn3 n3;
    public final mm o3;
    public Drawable p3;
    public int q3;
    public final Paint r3;

    public z4c(Activity activity, int i, w4c w4cVar, r4c r4cVar, r4c r4cVar2, trb trbVar) {
        super(activity, i, 0, false, w4cVar, r4cVar, r4cVar2, trbVar);
        this.n3 = new cn3((byte) 8);
        this.o3 = new mm(320L, this, v43.h);
        this.r3 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.o3.d(canScrollVertically(-1));
        int i = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
        if (i > 0) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        } else {
            canvas2 = canvas;
        }
        float height = getHeight();
        float f = 0.0f;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof i5c) {
                i5c i5cVar = (i5c) childAt;
                if (i5cVar.F) {
                    if (height > i5cVar.getY()) {
                        height = i5cVar.getY();
                        RecyclerView.S(i5cVar);
                    }
                    if (f < i5cVar.getY() + i5cVar.getHeight()) {
                        f = i5cVar.getY() + i5cVar.getHeight();
                        RecyclerView.S(i5cVar);
                    }
                }
            }
        }
        if (f > height) {
            int i3 = xrb.s9;
            trb trbVar = this.o2;
            int v0 = xrb.v0(i3, trbVar);
            Paint paint = this.r3;
            paint.setColor(v0);
            RectF rectF = hl.P;
            rectF.set((getWidth() - hl.M(56.0f)) / 2.0f, height, (hl.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, hl.M(6.0f), hl.M(6.0f), paint);
            if (this.p3 == null) {
                this.p3 = getContext().getResources().getDrawable(2131232209).mutate();
            }
            int v02 = xrb.v0(xrb.b9, trbVar);
            if (this.q3 != v02) {
                Drawable drawable = this.p3;
                this.q3 = v02;
                drawable.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
            }
            this.p3.setBounds((int) (rectF.left + hl.M(4.0f)), (int) (rectF.top + hl.M(2.66f)), (int) (rectF.left + hl.M(13.66f)), (int) (rectF.top + hl.M(12.32f)));
            this.p3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (i > 0) {
            canvas2.save();
            RectF rectF2 = hl.P;
            rectF2.set(0.0f, 0.0f, getWidth(), hl.M(12.0f));
            this.n3.r(canvas2, rectF2, 1, d);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
