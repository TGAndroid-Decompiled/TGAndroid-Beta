package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class vv9 {
    public final pw9 a;
    public final z6c b;
    public final uv9 c;
    public boolean d;

    public vv9(Context context, z6c z6cVar, uv9 uv9Var) {
        this.b = z6cVar;
        this.c = uv9Var;
        pw9 pw9Var = new pw9(context, z6cVar);
        this.a = pw9Var;
        pw9Var.setPadding(cn.M(2.0f), cn.M(4.0f), cn.M(2.0f), cn.M(2.0f));
        pw9Var.setAllowNewlines(false);
        pw9Var.setInputType(147457);
        pw9Var.setGravity(8388659);
        pw9Var.setTextSize(1, Math.max(8, xwa.S0 - 2));
        pw9Var.setHint(uo6.M0(2131754447, null));
        pw9Var.setListener(new at4(this, uv9Var, false, (byte) 26));
        pw9Var.setDelegate(new nk8(this, uv9Var, (byte) 25));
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
        pw9 pw9Var = this.a;
        pw9Var.updateColors();
        int i = d7c.A6;
        z6c z6cVar = this.b;
        d7c.u0(i, z6cVar);
        f8c.Y(pw9Var, f8c.K(0.5f, i), z6cVar);
        b8c K = f8c.K(0.35f, i);
        f8c.n(pw9Var, 1, K.a, -1, 2, K.d, z6cVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        mn0 Z0 = this.c.Z0();
        if (Z0 != null && (pageBlock = Z0.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = Z0.b.caption.text;
            String l = x2a.l(richText);
            pw9 pw9Var = this.a;
            if (!String.valueOf(pw9Var.getText()).equals(l)) {
                pw9Var.setTextSilently(x2a.r(richText, null, true));
                pw9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        uv9 uv9Var = this.c;
        f5c D0 = uv9Var.D0();
        if (D0 != null) {
            pw9 pw9Var = this.a;
            if (pw9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(pw9Var.getPaddingLeft() + pw9Var.getLeft(), pw9Var.getPaddingTop() + pw9Var.getTop());
                D0.Y(canvas, uv9Var.V0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        pw9 pw9Var = this.a;
        Layout layout = pw9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new tv9(this, layout, pw9Var.getPaddingLeft() + pw9Var.getLeft(), pw9Var.getPaddingTop() + pw9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        pw9 pw9Var = this.a;
        Layout layout = pw9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (pw9Var.getPaddingLeft() + pw9Var.getLeft());
        int paddingTop = i2 - (pw9Var.getPaddingTop() + pw9Var.getTop());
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
        pw9 pw9Var = this.a;
        pw9Var.layout(M, i4, max, pw9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (cn.M(16.0f) << 1)), 1073741824);
        pw9 pw9Var = this.a;
        pw9Var.measure(makeMeasureSpec, 0);
        return pw9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        mn0 Z0 = this.c.Z0();
        if (Z0 != null && (pageBlock = Z0.b) != null) {
            d(pageBlock);
            Z0.b.caption.text = x2a.f(this.a.getText());
        }
    }
}
