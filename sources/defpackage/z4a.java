package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class z4a extends FrameLayout implements vxb {
    public final View a;
    public final ImageView b;
    public final f7 c;
    public final gu0 d;
    public final yxb e;

    public z4a(Context context, float f, yxb yxbVar) {
        super(context);
        this.e = yxbVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(cyb.Y(bm.M(18.0f), cyb.u0(cyb.I5, yxbVar)));
        addView(view, h3f.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232764);
        ezb.s(imageView, cyb.K5, yxbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, h3f.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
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
        addView(imageView2, h3f.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        imageView2.setOnClickListener(new pu8(this, (byte) 19));
        gu0 gu0Var = new gu0(this, context);
        this.d = gu0Var;
        gu0Var.setTextSize(1, 16.0f);
        ezb.D(gu0Var, cyb.J5, yxbVar);
        ezb.X(gu0Var, cyb.L5, yxbVar);
        gu0Var.setBackgroundDrawable(null);
        gu0Var.setPadding(0, 0, 0, 0);
        gu0Var.setMaxLines(1);
        gu0Var.setLines(1);
        gu0Var.setSingleLine(true);
        gu0Var.setGravity(h3f.y() | 16);
        gu0Var.setImeOptions(268435459);
        ezb.l(gu0Var, 30, cyb.vi, yxbVar);
        gu0Var.setCursorSize(bm.M(20.0f));
        gu0Var.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(gu0Var, h3f.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        gu0Var.addTextChangedListener(new pm6(this, (byte) 10));
        gu0Var.setOnEditorActionListener(new t6(this, (byte) 23));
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
                cyb.A1(cyb.u0(cyb.I5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                bg4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
