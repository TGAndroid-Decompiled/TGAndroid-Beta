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
public final class z6c extends qfc {
    public final no3 n3;
    public final tm o3;
    public Drawable p3;
    public int q3;
    public final Paint r3;

    public z6c(Activity activity, int i, w6c w6cVar, r6c r6cVar, r6c r6cVar2, stb stbVar) {
        super(activity, i, 0, false, w6cVar, r6cVar, r6cVar2, stbVar);
        this.n3 = new no3((byte) 8);
        this.o3 = new tm(320L, this, j63.h);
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
            if (childAt instanceof i7c) {
                i7c i7cVar = (i7c) childAt;
                if (i7cVar.F) {
                    if (height > i7cVar.getY()) {
                        height = i7cVar.getY();
                        RecyclerView.S(i7cVar);
                    }
                    if (f < i7cVar.getY() + i7cVar.getHeight()) {
                        f = i7cVar.getY() + i7cVar.getHeight();
                        RecyclerView.S(i7cVar);
                    }
                }
            }
        }
        if (f > height) {
            int i3 = xtb.s9;
            stb stbVar = this.o2;
            int v0 = xtb.v0(i3, stbVar);
            Paint paint = this.r3;
            paint.setColor(v0);
            RectF rectF = ol.P;
            rectF.set((getWidth() - ol.M(56.0f)) / 2.0f, height, (ol.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), paint);
            if (this.p3 == null) {
                this.p3 = getContext().getResources().getDrawable(2131232209).mutate();
            }
            int v02 = xtb.v0(xtb.b9, stbVar);
            if (this.q3 != v02) {
                Drawable drawable = this.p3;
                this.q3 = v02;
                drawable.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
            }
            this.p3.setBounds((int) (rectF.left + ol.M(4.0f)), (int) (rectF.top + ol.M(2.66f)), (int) (rectF.left + ol.M(13.66f)), (int) (rectF.top + ol.M(12.32f)));
            this.p3.draw(canvas2);
        }
        super.dispatchDraw(canvas2);
        if (i > 0) {
            canvas2.save();
            RectF rectF2 = ol.P;
            rectF2.set(0.0f, 0.0f, getWidth(), ol.M(12.0f));
            this.n3.r(canvas2, rectF2, 1, d);
            canvas2.restore();
            canvas2.restore();
        }
    }
}
