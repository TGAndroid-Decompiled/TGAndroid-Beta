package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class zi9 {
    public final tj9 a;
    public final trb b;
    public final yi9 c;
    public boolean d;

    public zi9(Context context, trb trbVar, yi9 yi9Var) {
        this.b = trbVar;
        this.c = yi9Var;
        tj9 tj9Var = new tj9(context, trbVar);
        this.a = tj9Var;
        tj9Var.setPadding(hl.M(2.0f), hl.M(4.0f), hl.M(2.0f), hl.M(2.0f));
        tj9Var.setAllowNewlines(false);
        tj9Var.setInputType(147457);
        tj9Var.setGravity(8388659);
        tj9Var.setTextSize(1, Math.max(8, qia.S0 - 2));
        tj9Var.setHint(xd6.M0(2131754447, null));
        tj9Var.setListener(new wn4(this, yi9Var, false, (byte) 25));
        tj9Var.setDelegate(new rb8(this, yi9Var, (byte) 22));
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
        tj9 tj9Var = this.a;
        tj9Var.updateColors();
        int i = xrb.G6;
        trb trbVar = this.b;
        xrb.v0(i, trbVar);
        vsb.Y(tj9Var, vsb.K(0.5f, i), trbVar);
        rsb K = vsb.K(0.35f, i);
        vsb.n(tj9Var, 1, K.a, -1, 2, K.d, trbVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        mk0 X0 = this.c.X0();
        if (X0 != null && (pageBlock = X0.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = X0.b.caption.text;
            String l = cq9.l(richText);
            tj9 tj9Var = this.a;
            if (!String.valueOf(tj9Var.getText()).equals(l)) {
                tj9Var.setTextSilently(cq9.r(richText, null, true));
                tj9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        yi9 yi9Var = this.c;
        ypb E0 = yi9Var.E0();
        if (E0 != null) {
            tj9 tj9Var = this.a;
            if (tj9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(tj9Var.getPaddingLeft() + tj9Var.getLeft(), tj9Var.getPaddingTop() + tj9Var.getTop());
                E0.Y(canvas, yi9Var.S0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        tj9 tj9Var = this.a;
        Layout layout = tj9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new xi9(this, layout, tj9Var.getPaddingLeft() + tj9Var.getLeft(), tj9Var.getPaddingTop() + tj9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        tj9 tj9Var = this.a;
        Layout layout = tj9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (tj9Var.getPaddingLeft() + tj9Var.getLeft());
        int paddingTop = i2 - (tj9Var.getPaddingTop() + tj9Var.getTop());
        if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
            float f = paddingLeft;
            if (f >= layout.getLineLeft(lineForVertical) && f <= layout.getLineRight(lineForVertical)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i, int i2, int i3, int i4) {
        int M = hl.M(16.0f) + i;
        int max = Math.max(M, (i3 - i2) - hl.M(16.0f));
        tj9 tj9Var = this.a;
        tj9Var.layout(M, i4, max, tj9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (hl.M(16.0f) << 1)), 1073741824);
        tj9 tj9Var = this.a;
        tj9Var.measure(makeMeasureSpec, 0);
        return tj9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        mk0 X0 = this.c.X0();
        if (X0 != null && (pageBlock = X0.b) != null) {
            d(pageBlock);
            X0.b.caption.text = cq9.f(this.a.getText());
        }
    }
}
