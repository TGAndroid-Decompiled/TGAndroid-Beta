package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
public final class zj9 extends gj9 implements tue, zse {
    public final wue n;
    public final Paint r;
    public final Paint s;
    public ol9 w;
    public boolean x;

    public zj9(Context context, wue wueVar) {
        super(context);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.n = wueVar;
        setWillNotDraw(false);
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.el));
        hashSet.add(Integer.valueOf(ave.fg));
    }

    @Override
    public final void e(int i) {
        invalidate();
    }

    @Override
    public final void f(ArrayList arrayList) {
        int i;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int h = (h() - i) / 4;
        arrayList.add(b8i.a((i + h) - pm.M(12.0f), 0, pm.M(12.0f) + (h() - h), pm.M(12.0f)));
    }

    public hm0 getRow() {
        return this.a;
    }

    public final int h() {
        int i;
        int measuredWidth = getMeasuredWidth();
        if (this.x) {
            i = this.c;
        } else {
            i = 0;
        }
        return measuredWidth - i;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        Canvas canvas2;
        ate textSelectionHelper;
        if (this.x) {
            i = 0;
        } else {
            i = this.c;
        }
        int h = (h() - i) / 4;
        int i2 = i + h;
        int h2 = h() - h;
        ol9 ol9Var = this.w;
        if (ol9Var != null && (textSelectionHelper = ol9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U >= textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas2 = canvas;
                canvas2.drawRoundRect(i2 - pm.M(12.0f), 0.0f, pm.M(12.0f) + h2, pm.M(12.0f), pm.M(6.0f), pm.M(6.0f), this.s);
                float M = (pm.M(12.0f) - pm.M(1.0f)) / 2.0f;
                RectF rectF = pm.P;
                rectF.set(i2, M, h2, pm.M(1.0f) + M);
                canvas2.drawRoundRect(rectF, pm.M(0.5f), pm.M(0.5f), this.r);
            }
        }
        canvas2 = canvas;
        float M2 = (pm.M(12.0f) - pm.M(1.0f)) / 2.0f;
        RectF rectF2 = pm.P;
        rectF2.set(i2, M2, h2, pm.M(1.0f) + M2);
        canvas2.drawRoundRect(rectF2, pm.M(0.5f), pm.M(0.5f), this.r);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(12.0f));
    }

    @Override
    public final void updateColors() {
        int i = ave.el;
        wue wueVar = this.n;
        this.r.setColor(ave.u0(i, wueVar));
        this.s.setColor(ave.u0(ave.fg, wueVar));
    }
}
