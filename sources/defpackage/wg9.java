package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wg9 extends HorizontalScrollView {
    public ol8 a;
    public fh9 b;
    public final z8c c;
    public final Paint d;
    public int e;
    public float f;
    public final kh9 h;

    public wg9(kh9 kh9Var, Activity activity) {
        super(activity);
        this.h = kh9Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        z8c z8cVar = new z8c((byte) 12, activity, this);
        this.c = z8cVar;
        z8cVar.setOrientation(0);
        z8cVar.setGravity(16);
        z8cVar.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
        addView(z8cVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i != this.e && i >= 0) {
            z8c z8cVar = this.c;
            if (i < z8cVar.getChildCount()) {
                this.e = i;
                if (!z) {
                    this.f = Float.NaN;
                }
                View childAt = z8cVar.getChildAt(i);
                int left = childAt.getLeft() - cn.M(30.0f);
                int M = cn.M(30.0f) + childAt.getRight();
                if (left < getScrollX()) {
                    if (z) {
                        smoothScrollTo(left, 0);
                    } else {
                        scrollTo(left, 0);
                    }
                } else {
                    if (M > getWidth() + getScrollX()) {
                        if (z) {
                            smoothScrollTo(M - getWidth(), 0);
                        } else {
                            scrollTo(M - getWidth(), 0);
                        }
                    }
                }
                z8cVar.invalidate();
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        ol8 ol8Var = this.a;
        if (ol8Var != null) {
            canvas2 = canvas;
            ((mh9) ol8Var.b).r0(canvas2, (wg9) ol8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        fh9 fh9Var = this.b;
        if (fh9Var != null) {
            float width = getWidth() + getScrollX();
            mh9 mh9Var = fh9Var.a;
            RectF rectF = mh9Var.t0;
            float f = mh9Var.e0;
            rectF.set(getScrollX() + f, 0.0f + mh9Var.f0, width - f, getHeight() - mh9Var.g0);
            mh9Var.s0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<ug9> arrayList) {
        TLRPC.Document document;
        z8c z8cVar = this.c;
        z8cVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            ug9 ug9Var = arrayList.get(i);
            Context context = getContext();
            byte b = ug9Var.a;
            if (b == 2) {
                document = (TLRPC.Document) ug9Var.c.get(0);
            } else {
                document = null;
            }
            vg9 vg9Var = new vg9(this.h, context, b, document);
            vg9Var.setOnClickListener(new v0(this, i, (byte) 22));
            vg9Var.setContentDescription(ug9Var.b);
            z8cVar.addView(vg9Var, new LinearLayout.LayoutParams(cn.M(34.0f), cn.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
