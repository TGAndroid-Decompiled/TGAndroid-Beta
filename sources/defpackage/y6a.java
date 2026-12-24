package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class y6a extends FrameLayout implements h0c {
    public final View a;
    public final ImageView b;
    public final f7 c;
    public final cu0 d;
    public final k0c e;

    public y6a(Context context, float f, k0c k0cVar) {
        super(context);
        this.e = k0cVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(p0c.Z(bm.M(18.0f), p0c.u0(p0c.I5, k0cVar)));
        addView(view, n6f.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232768);
        r1c.s(imageView, p0c.K5, k0cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, n6f.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this, (byte) 4);
        this.c = f7Var;
        imageView2.setImageDrawable(f7Var);
        f7Var.f = bm.M(7.0f);
        imageView2.setScaleX(0.1f);
        imageView2.setScaleY(0.1f);
        imageView2.setAlpha(0.0f);
        addView(imageView2, n6f.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        imageView2.setOnClickListener(new aw8(this, (byte) 20));
        cu0 cu0Var = new cu0(this, context);
        this.d = cu0Var;
        cu0Var.setTextSize(1, 16.0f);
        r1c.D(cu0Var, p0c.J5, k0cVar);
        r1c.X(cu0Var, p0c.L5, k0cVar);
        cu0Var.setBackgroundDrawable(null);
        cu0Var.setPadding(0, 0, 0, 0);
        cu0Var.setMaxLines(1);
        cu0Var.setLines(1);
        cu0Var.setSingleLine(true);
        cu0Var.setGravity(n6f.y() | 16);
        cu0Var.setImeOptions(268435459);
        r1c.l(cu0Var, 30, p0c.vi, k0cVar);
        cu0Var.setCursorSize(bm.M(20.0f));
        cu0Var.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(cu0Var, n6f.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        cu0Var.addTextChangedListener(new fn6(this, (byte) 10));
        cu0Var.setOnEditorActionListener(new t6(this, (byte) 23));
    }

    public abstract void a(String str);

    public cm2 getProgressDrawable() {
        return this.c;
    }

    public View getSearchBackground() {
        return this.a;
    }

    public EditTextBoldCursor getSearchEditText() {
        return this.d;
    }

    public void setHint(String str) {
        this.d.setHint(str);
    }

    @Override
    public final void updateColors() {
        View view = this.a;
        if (view != null) {
            try {
                p0c.A1(p0c.u0(p0c.I5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                zf4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
