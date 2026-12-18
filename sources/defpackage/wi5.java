package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class wi5 extends yz3 {
    public final rk5 g0;

    public wi5(rk5 rk5Var, LaunchActivity launchActivity, xj5 xj5Var, e eVar, f6c f6cVar) {
        super(launchActivity, xj5Var, eVar, 5, true, f6cVar);
        this.g0 = rk5Var;
    }

    @Override
    public final void C() {
        this.g0.b.requestApplyInsets();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            rk5 rk5Var = this.g0;
            rk5Var.z1.getEditText().setTranslationY(view.getMeasuredHeight() - rk5Var.p5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g() {
        super.g();
        i84 emojiView = getEmojiView();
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
        ef4 ef4Var = this.g0.p5;
        if (ef4Var.f == 0.0f) {
            ef4Var.c(getMeasuredHeight());
        } else {
            ef4Var.a(getMeasuredHeight());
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
        kod kodVar = this.g0.v3;
        if (i > 0) {
            kodVar.g(i);
        } else {
            kodVar.i(false);
        }
    }
}
