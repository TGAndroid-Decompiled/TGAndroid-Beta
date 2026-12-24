package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class vw9 {
    public final px9 a;
    public final h8c b;
    public final uw9 c;
    public boolean d;

    public vw9(Context context, h8c h8cVar, uw9 uw9Var) {
        this.b = h8cVar;
        this.c = uw9Var;
        px9 px9Var = new px9(context, h8cVar);
        this.a = px9Var;
        px9Var.setPadding(cn.M(2.0f), cn.M(4.0f), cn.M(2.0f), cn.M(2.0f));
        px9Var.setAllowNewlines(false);
        px9Var.setInputType(147457);
        px9Var.setGravity(8388659);
        px9Var.setTextSize(1, Math.max(8, yxa.S0 - 2));
        px9Var.setHint(xo6.M0(2131754447, null));
        px9Var.setListener(new ct4(this, uw9Var, false, (byte) 26));
        px9Var.setDelegate(new ol8(this, uw9Var, (byte) 25));
        a();
    }

    public static void d(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            TL_iv.PageCaption pageCaption = pageBlock.caption;
            if (pageCaption == null) {
                pageCaption = new TL_iv.PageCaption();
                pageBlock.caption = pageCaption;
            }
            if (pageCaption.text == null) {
                pageCaption.text = new TL_iv.textEmpty();
            }
            TL_iv.PageCaption pageCaption2 = pageBlock.caption;
            if (pageCaption2.credit == null) {
                pageCaption2.credit = new TL_iv.textEmpty();
            }
        }
    }

    public final void a() {
        px9 px9Var = this.a;
        px9Var.updateColors();
        int i = l8c.A6;
        h8c h8cVar = this.b;
        l8c.u0(i, h8cVar);
        n9c.Y(px9Var, n9c.K(0.5f, i), h8cVar);
        j9c K = n9c.K(0.35f, i);
        n9c.n(px9Var, 1, K.a, -1, 2, K.d, h8cVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        nn0 a1 = this.c.a1();
        if (a1 != null && (pageBlock = a1.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = a1.b.caption.text;
            String l = y3a.l(richText);
            px9 px9Var = this.a;
            if (!String.valueOf(px9Var.getText()).equals(l)) {
                px9Var.setTextSilently(y3a.r(richText, null, true));
                px9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        uw9 uw9Var = this.c;
        m6c E0 = uw9Var.E0();
        if (E0 != null) {
            px9 px9Var = this.a;
            if (px9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(px9Var.getPaddingLeft() + px9Var.getLeft(), px9Var.getPaddingTop() + px9Var.getTop());
                E0.Y(canvas, uw9Var.W0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        px9 px9Var = this.a;
        Layout layout = px9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new tw9(this, layout, px9Var.getPaddingLeft() + px9Var.getLeft(), px9Var.getPaddingTop() + px9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        px9 px9Var = this.a;
        Layout layout = px9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (px9Var.getPaddingLeft() + px9Var.getLeft());
        int paddingTop = i2 - (px9Var.getPaddingTop() + px9Var.getTop());
        if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
            float f = paddingLeft;
            if (f >= layout.getLineLeft(lineForVertical) && f <= layout.getLineRight(lineForVertical)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i, int i2, int i3, int i4) {
        int M = cn.M(16.0f) + i;
        int max = Math.max(M, (i3 - i2) - cn.M(16.0f));
        px9 px9Var = this.a;
        px9Var.layout(M, i4, max, px9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (cn.M(16.0f) << 1)), 1073741824);
        px9 px9Var = this.a;
        px9Var.measure(makeMeasureSpec, 0);
        return px9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        nn0 a1 = this.c.a1();
        if (a1 != null && (pageBlock = a1.b) != null) {
            d(pageBlock);
            a1.b.caption.text = y3a.f(this.a.getText());
        }
    }
}
