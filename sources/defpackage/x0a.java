package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class x0a extends FrameLayout implements xsb {
    public final View a;
    public final ImageView b;
    public final d7 c;
    public final jt0 d;
    public final atb e;

    public x0a(Context context, float f, atb atbVar) {
        super(context);
        this.e = atbVar;
        View view = new View(context);
        this.a = view;
        view.setBackgroundDrawable(etb.b0(gl.M(18.0f), etb.v0(etb.O5, atbVar)));
        addView(view, vxe.i(-1.0f, 36.0f, 8388659, f, 11.0f, f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131232757);
        cub.s(imageView, etb.Q5, atbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, vxe.i(36.0f, 36.0f, 8388659, f + 2.0f, 11.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        d7 d7Var = new d7(this, (byte) 3);
        this.c = d7Var;
        imageView2.setImageDrawable(d7Var);
        d7Var.f = gl.M(7.0f);
        imageView2.setScaleX(0.1f);
        imageView2.setScaleY(0.1f);
        imageView2.setAlpha(0.0f);
        addView(imageView2, vxe.i(36.0f, 36.0f, 8388661, f, 11.0f, f, 0.0f));
        imageView2.setOnClickListener(new is8(this, (byte) 16));
        jt0 jt0Var = new jt0(this, context);
        this.d = jt0Var;
        jt0Var.setTextSize(1, 16.0f);
        cub.D(jt0Var, etb.P5, atbVar);
        cub.X(jt0Var, etb.R5, atbVar);
        jt0Var.setBackgroundDrawable(null);
        jt0Var.setPadding(0, 0, 0, 0);
        jt0Var.setMaxLines(1);
        jt0Var.setLines(1);
        jt0Var.setSingleLine(true);
        jt0Var.setGravity(vxe.y() | 16);
        jt0Var.setImeOptions(268435459);
        cub.l(jt0Var, 30, etb.Di, atbVar);
        jt0Var.setCursorSize(gl.M(20.0f));
        jt0Var.setCursorWidth(1.5f);
        float f2 = f + 2.0f;
        addView(jt0Var, vxe.i(-1.0f, 40.0f, 8388659, f2 + 38.0f, 9.0f, f2 + 30.0f, 0.0f));
        jt0Var.addTextChangedListener(new uk6(this, (byte) 8));
        jt0Var.setOnEditorActionListener(new j(this, (byte) 22));
    }

    public abstract void a(String str);

    public uk2 getProgressDrawable() {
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
                etb.A1(etb.v0(etb.O5, this.e), view.getBackground());
                view.invalidate();
            } catch (Exception e) {
                zd4.g(e, true);
                return;
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
