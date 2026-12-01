package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class zj9 {
    public final tk9 a;
    public final vsb b;
    public final yj9 c;
    public boolean d;

    public zj9(Context context, vsb vsbVar, yj9 yj9Var) {
        this.b = vsbVar;
        this.c = yj9Var;
        tk9 tk9Var = new tk9(context, vsbVar);
        this.a = tk9Var;
        tk9Var.setPadding(gl.M(2.0f), gl.M(4.0f), gl.M(2.0f), gl.M(2.0f));
        tk9Var.setAllowNewlines(false);
        tk9Var.setInputType(147457);
        tk9Var.setGravity(8388659);
        tk9Var.setTextSize(1, Math.max(8, sja.S0 - 2));
        tk9Var.setHint(ue6.M0(2131754447, null));
        tk9Var.setListener(new zo4(this, yj9Var, false, (byte) 24));
        tk9Var.setDelegate(new sc8(this, yj9Var, (byte) 22));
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
        tk9 tk9Var = this.a;
        tk9Var.updateColors();
        int i = zsb.G6;
        vsb vsbVar = this.b;
        zsb.v0(i, vsbVar);
        xtb.Y(tk9Var, xtb.K(0.5f, i), vsbVar);
        ttb K = xtb.K(0.35f, i);
        xtb.n(tk9Var, 1, K.a, -1, 2, K.d, vsbVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        xk0 d1 = this.c.d1();
        if (d1 != null && (pageBlock = d1.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = d1.b.caption.text;
            String l = cr9.l(richText);
            tk9 tk9Var = this.a;
            if (!String.valueOf(tk9Var.getText()).equals(l)) {
                tk9Var.setTextSilently(cr9.r(richText, null, true));
                tk9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        yj9 yj9Var = this.c;
        brb H0 = yj9Var.H0();
        if (H0 != null) {
            tk9 tk9Var = this.a;
            if (tk9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(tk9Var.getPaddingLeft() + tk9Var.getLeft(), tk9Var.getPaddingTop() + tk9Var.getTop());
                H0.Y(canvas, yj9Var.Y0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        tk9 tk9Var = this.a;
        Layout layout = tk9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new xj9(this, layout, tk9Var.getPaddingLeft() + tk9Var.getLeft(), tk9Var.getPaddingTop() + tk9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        tk9 tk9Var = this.a;
        Layout layout = tk9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (tk9Var.getPaddingLeft() + tk9Var.getLeft());
        int paddingTop = i2 - (tk9Var.getPaddingTop() + tk9Var.getTop());
        if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
            float f = paddingLeft;
            if (f >= layout.getLineLeft(lineForVertical) && f <= layout.getLineRight(lineForVertical)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i, int i2, int i3, int i4) {
        int M = gl.M(16.0f) + i;
        int max = Math.max(M, (i3 - i2) - gl.M(16.0f));
        tk9 tk9Var = this.a;
        tk9Var.layout(M, i4, max, tk9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (gl.M(16.0f) << 1)), 1073741824);
        tk9 tk9Var = this.a;
        tk9Var.measure(makeMeasureSpec, 0);
        return tk9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        xk0 d1 = this.c.d1();
        if (d1 != null && (pageBlock = d1.b) != null) {
            d(pageBlock);
            d1.b.caption.text = cr9.f(this.a.getText());
        }
    }
}
