package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zj5 extends e14 {
    public final ul5 g0;

    public zj5(ul5 ul5Var, LaunchActivity launchActivity, bl5 bl5Var, e eVar, z6c z6cVar) {
        super(launchActivity, bl5Var, eVar, 5, true, z6cVar);
        this.g0 = ul5Var;
    }

    @Override
    public final void C() {
        this.g0.b.requestApplyInsets();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            ul5 ul5Var = this.g0;
            ul5Var.z1.getEditText().setTranslationY(view.getMeasuredHeight() - ul5Var.p5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g() {
        super.g();
        n94 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.g0.b.getPaddingBottom());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        gg4 gg4Var = this.g0.p5;
        if (gg4Var.f == 0.0f) {
            gg4Var.c(getMeasuredHeight());
        } else {
            gg4Var.a(getMeasuredHeight());
        }
    }

    @Override
    public final void r() {
        int i;
        if (this.e) {
            i = Math.max(0, getEmojiPadding());
        } else if (this.Q) {
            i = Math.max(0, getKeyboardHeight());
        } else {
            i = 0;
        }
        qpd qpdVar = this.g0.v3;
        if (i > 0) {
            qpdVar.g(i);
        } else {
            qpdVar.i(false);
        }
    }
}
