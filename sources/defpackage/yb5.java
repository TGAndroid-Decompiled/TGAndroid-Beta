package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yb5 extends tw3 {
    public final td5 d0;

    public yb5(td5 td5Var, LaunchActivity launchActivity, zc5 zc5Var, e eVar, nvb nvbVar) {
        super(launchActivity, zc5Var, eVar, 5, true, nvbVar);
        this.d0 = td5Var;
    }

    @Override
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            td5 td5Var = this.d0;
            td5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - td5Var.m5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g() {
        super.g();
        w44 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.d0.b.getPaddingBottom());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        xa4 xa4Var = this.d0.m5;
        if (xa4Var.f == 0.0f) {
            xa4Var.c(getMeasuredHeight());
        } else {
            xa4Var.a(getMeasuredHeight());
        }
    }

    @Override
    public final void r() {
        int i;
        if (this.e) {
            i = Math.max(0, getEmojiPadding());
        } else if (this.N) {
            i = Math.max(0, getKeyboardHeight());
        } else {
            i = 0;
        }
        ibd ibdVar = this.d0.s3;
        if (i > 0) {
            ibdVar.g(i);
        } else {
            ibdVar.i(false);
        }
    }
}
