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
public final class wf9 extends HorizontalScrollView {
    public nk8 a;
    public eg9 b;
    public final r7c c;
    public final Paint d;
    public int e;
    public float f;
    public final lg9 h;

    public wf9(lg9 lg9Var, Activity activity) {
        super(activity);
        this.h = lg9Var;
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = -1;
        this.f = Float.NaN;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setFillViewport(true);
        setWillNotDraw(false);
        r7c r7cVar = new r7c((byte) 12, activity, this);
        this.c = r7cVar;
        r7cVar.setOrientation(0);
        r7cVar.setGravity(16);
        r7cVar.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
        addView(r7cVar, new FrameLayout.LayoutParams(-2, -1));
        paint.setColor(1560281087);
    }

    public final void a(int i, boolean z) {
        if (i != this.e && i >= 0) {
            r7c r7cVar = this.c;
            if (i < r7cVar.getChildCount()) {
                this.e = i;
                if (!z) {
                    this.f = Float.NaN;
                }
                View childAt = r7cVar.getChildAt(i);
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
                r7cVar.invalidate();
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        nk8 nk8Var = this.a;
        if (nk8Var != null) {
            canvas2 = canvas;
            ((ng9) nk8Var.b).r0(canvas2, (wf9) nk8Var.c, getScrollX(), getWidth() + getScrollX(), getHeight());
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
        eg9 eg9Var = this.b;
        if (eg9Var != null) {
            float width = getWidth() + getScrollX();
            ng9 ng9Var = eg9Var.a;
            RectF rectF = ng9Var.t0;
            float f = ng9Var.e0;
            rectF.set(getScrollX() + f, 0.0f + ng9Var.f0, width - f, getHeight() - ng9Var.g0);
            ng9Var.s0.a(rectF.height() / 2.0f, 1.0f, 0, canvas2, rectF);
        }
    }

    public void setSections(ArrayList<uf9> arrayList) {
        TLRPC.Document document;
        r7c r7cVar = this.c;
        r7cVar.removeAllViews();
        for (int i = 0; i < arrayList.size(); i++) {
            uf9 uf9Var = arrayList.get(i);
            Context context = getContext();
            byte b = uf9Var.a;
            if (b == 2) {
                document = (TLRPC.Document) uf9Var.c.get(0);
            } else {
                document = null;
            }
            vf9 vf9Var = new vf9(this.h, context, b, document);
            vf9Var.setOnClickListener(new v0(this, i, (byte) 22));
            vf9Var.setContentDescription(uf9Var.b);
            r7cVar.addView(vf9Var, new LinearLayout.LayoutParams(cn.M(34.0f), cn.M(30.0f)));
        }
        this.e = -1;
        this.f = Float.NaN;
    }
}
