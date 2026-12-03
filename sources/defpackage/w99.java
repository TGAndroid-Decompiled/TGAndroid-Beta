package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class w99 extends FrameLayout {
    public final cm a;
    public final x99 b;

    public w99(x99 x99Var, Context context) {
        super(context);
        this.b = x99Var;
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        uub.X(textView, wtb.G6, x99Var.getResourceProvider());
        textView.setText(qf6.M0(2131751307, null));
        addView(textView, sye.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new cm(pl.M(24.0f), this);
    }

    public final void a(boolean z) {
        x99 x99Var = this.b;
        String S = iw6.d0(x99.c0(x99Var)).S();
        cm cmVar = this.a;
        if (S != null && S.startsWith("animated_")) {
            try {
                cmVar.j(Long.parseLong(S.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iw6.d0(x99.d0(x99Var)).r.get(S);
        if (tL_availableReaction != null) {
            cmVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        cm cmVar = this.a;
        cmVar.setBounds((width - cmVar.s) - pl.M(21.0f), (getHeight() - cmVar.s) / 2, getWidth() - pl.M(21.0f), (getHeight() + cmVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), 1073741824));
    }
}
