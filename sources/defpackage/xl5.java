package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class xl5 extends FrameLayout implements hrd {
    public vg0 a;
    public i5b b;
    public i5b c;
    public ImageView d;
    public je0 e;
    public TLRPC.User f;
    public Paint h;
    public int n;
    public boolean r;
    public int s;

    public final void a(int i, int i2) {
        this.n = i;
        ImageView imageView = this.d;
        imageView.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        this.c.setTextColor(i2);
        ord.G1(imageView.getDrawable(), i2 & 620756991, true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float M;
        int i;
        if (this.r) {
            if (qo6.a0) {
                M = 0.0f;
            } else {
                M = an.M(68.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                i = an.M(68.0f);
            } else {
                i = 0;
            }
            canvas2 = canvas;
            canvas2.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, this.h);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    public CharSequence getName() {
        return this.b.getText();
    }

    public TLRPC.User getUser() {
        return this.f;
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(58.0f), 1073741824));
    }

    public void setDrawDivider(boolean z) {
        this.r = z;
        invalidate();
    }

    @Override
    public final void updateColors() {
        int v0;
        try {
            this.h.setColor(ord.v0(null, ord.Pg, false));
            if (this.d != null && this.c != null && (v0 = ord.v0(null, this.n, false)) != this.s) {
                this.s = v0;
                a(this.n, v0);
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
