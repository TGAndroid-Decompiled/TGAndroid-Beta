package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zl9 extends FrameLayout {
    public final nn a;
    public final am9 b;

    public zl9(am9 am9Var, Context context) {
        super(context);
        this.b = am9Var;
        TextView k = de9.k(context, 1, 16.0f);
        qsd.X(k, ord.A6, am9Var.getResourceProvider());
        k.setText(qo6.M0(2131751273, null));
        addView(k, tzg.d(-1, -2.0f, 23, 20.0f, 0.0f, 48.0f, 0.0f));
        this.a = new nn(an.M(24.0f), this);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        am9 am9Var = this.b;
        i = ((e) am9Var).currentAccount;
        String T = q57.e0(i).T();
        nn nnVar = this.a;
        if (T != null && T.startsWith("animated_")) {
            try {
                nnVar.j(Long.parseLong(T.substring(9)), z);
                return;
            } catch (Exception unused) {
            }
        }
        i2 = ((e) am9Var).currentAccount;
        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(i2).r.get(T);
        if (tL_availableReaction != null) {
            nnVar.i(tL_availableReaction.static_icon, z);
        }
    }

    public final void b() {
        int width = getWidth();
        nn nnVar = this.a;
        nnVar.setBounds((width - nnVar.s) - an.M(21.0f), (getHeight() - nnVar.s) / 2, getWidth() - an.M(21.0f), (getHeight() + nnVar.s) / 2);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), 1073741824));
    }
}
