package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class yc9 extends FrameLayout {
    public final an a;
    public final zc9 b;

    public yc9(zc9 zc9Var, Context context) {
        super(context);
        this.b = zc9Var;
        TextView k = g59.k(context, 1, 16.0f);
        cke.X(k, aje.A6, zc9Var.getResourceProvider());
        k.setText(ki6.M0(2131751273, null));
        addView(k, nqh.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new an(nm.M(24.0f), this);
    }

    public final void a(boolean z) {
        zc9 zc9Var = this.b;
        String T = sy6.e0(zc9.k0(zc9Var)).T();
        an anVar = this.a;
        if (T != null && T.startsWith("animated_")) {
            try {
                anVar.j(Long.parseLong(T.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        dqb dqbVar = (dqb) sy6.e0(zc9.l0(zc9Var)).r.get(T);
        if (dqbVar != null) {
            anVar.i(dqbVar.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        an anVar = this.a;
        anVar.setBounds((width - anVar.s) - nm.M(21.0f), (getHeight() - anVar.s) / 2, getWidth() - nm.M(21.0f), (getHeight() + anVar.s) / 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        b();
        this.a.draw(canvas);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), 1073741824));
    }
}
