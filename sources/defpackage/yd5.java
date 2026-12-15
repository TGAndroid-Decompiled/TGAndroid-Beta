package defpackage;

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yd5 extends jx3 {
    public final sf5 d0;

    public yd5(sf5 sf5Var, LaunchActivity launchActivity, ze5 ze5Var, e eVar, rxb rxbVar) {
        super(launchActivity, ze5Var, eVar, 5, true, rxbVar);
        this.d0 = sf5Var;
    }

    @Override
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == getEditText()) {
            canvas.save();
            sf5 sf5Var = this.d0;
            sf5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - sf5Var.m5.f);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void g() {
        super.g();
        m54 emojiView = getEmojiView();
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
        ob4 ob4Var = this.d0.m5;
        if (ob4Var.f == 0.0f) {
            ob4Var.c(getMeasuredHeight());
        } else {
            ob4Var.a(getMeasuredHeight());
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
        mdd mddVar = this.d0.s3;
        if (i > 0) {
            mddVar.g(i);
        } else {
            mddVar.i(false);
        }
    }
}
