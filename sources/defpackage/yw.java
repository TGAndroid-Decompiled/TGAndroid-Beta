package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class yw extends View implements ppd, ay {
    public final zu5 a;
    public final bz b;
    public yx c;
    public int d;
    public int e;
    public TL_iv.pageBlockParagraph f;

    public yw(Activity activity, zu5 zu5Var, bz bzVar) {
        super(activity);
        this.a = zu5Var;
        this.b = bzVar;
    }

    @Override
    public final void g(ArrayList arrayList) {
        yx yxVar = this.c;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
    }

    @Override
    public int getBoundLeft() {
        yx yxVar = this.c;
        if (yxVar == null) {
            return -1;
        }
        int i = yxVar.s;
        return g19.i(this.a, 18.0f, yxVar.m() + i);
    }

    @Override
    public int getBoundRight() {
        yx yxVar = this.c;
        if (yxVar == null) {
            return -1;
        }
        int i = yxVar.s;
        return g19.D(this.a, 18.0f, yxVar.n() + i);
    }

    @Override
    public int getLastLineBoundRight() {
        yx yxVar = this.c;
        if (yxVar == null) {
            return -1;
        }
        int i = yxVar.s;
        return g19.D(this.a, 18.0f, yxVar.o() + i);
    }

    public int getMinWidth() {
        return g19.a(this);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f == null) {
            return;
        }
        yx yxVar = this.c;
        zu5 zu5Var = this.a;
        if (yxVar != null) {
            canvas.save();
            canvas.translate(this.d, this.e);
            o.s(zu5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, zu5Var, this.f, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        yx yxVar = this.c;
        if (yxVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.g(this.a, this.b, yxVar));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        Layout.Alignment alignment;
        int D;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockParagraph pageblockparagraph = this.f;
        if (pageblockparagraph != null) {
            int i4 = pageblockparagraph.level;
            zu5 zu5Var = this.a;
            i3 = 0;
            if (i4 == 0) {
                zu5Var.getClass();
                this.e = an.M(8.0f);
                zu5Var.getClass();
                this.d = an.M(18.0f);
            } else {
                this.e = 0;
                zu5Var.getClass();
                this.d = an.M((this.f.level * 14) + 18);
            }
            if (this.f.text instanceof TL_iv.textMath) {
                alignment = Layout.Alignment.ALIGN_CENTER;
            } else {
                bz bzVar = this.b;
                if (bzVar != null && bzVar.K) {
                    alignment = xjb.a();
                } else {
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                }
            }
            Layout.Alignment alignment2 = alignment;
            TL_iv.RichText richText = this.f.text;
            zu5 zu5Var2 = this.a;
            yx n = o.n(zu5Var2, this, null, richText, g19.i(zu5Var2, 18.0f, size) - this.d, this.e, this.f, alignment2, 0, this.b);
            this.c = n;
            if (n != null) {
                int height = n.d.getHeight();
                if (this.f.level > 0) {
                    D = g19.D(zu5Var, 8.0f, height);
                } else {
                    D = g19.D(zu5Var, 16.0f, height);
                }
                i3 = D;
                yx yxVar = this.c;
                yxVar.s = this.d;
                yxVar.w = this.e;
            }
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!o.i(this.a, this.b, motionEvent, this, this.c, this.d, this.e) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockParagraph pageblockparagraph) {
        this.f = pageblockparagraph;
        requestLayout();
    }
}
