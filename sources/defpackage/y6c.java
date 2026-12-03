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
public final class y6c extends pfc {
    public final no3 n3;
    public final tm o3;
    public Drawable p3;
    public int q3;
    public final Paint r3;

    public y6c(Activity activity, int i, v6c v6cVar, q6c q6cVar, q6c q6cVar2, rtb rtbVar) {
        super(activity, i, 0, false, v6cVar, q6cVar, q6cVar2, rtbVar);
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
            if (childAt instanceof h7c) {
                h7c h7cVar = (h7c) childAt;
                if (h7cVar.F) {
                    if (height > h7cVar.getY()) {
                        height = h7cVar.getY();
                        RecyclerView.S(h7cVar);
                    }
                    if (f < h7cVar.getY() + h7cVar.getHeight()) {
                        f = h7cVar.getY() + h7cVar.getHeight();
                        RecyclerView.S(h7cVar);
                    }
                }
            }
        }
        if (f > height) {
            int i3 = wtb.s9;
            rtb rtbVar = this.o2;
            int v0 = wtb.v0(i3, rtbVar);
            Paint paint = this.r3;
            paint.setColor(v0);
            RectF rectF = ol.P;
            rectF.set((getWidth() - ol.M(56.0f)) / 2.0f, height, (ol.M(56.0f) + getWidth()) / 2.0f, f);
            canvas2.drawRoundRect(rectF, ol.M(6.0f), ol.M(6.0f), paint);
            if (this.p3 == null) {
                this.p3 = getContext().getResources().getDrawable(2131232209).mutate();
            }
            int v02 = wtb.v0(wtb.b9, rtbVar);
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
