package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class x12 extends ow3 {
    public final x22 d0;

    public x12(x22 x22Var, Context context, g22 g22Var, stb stbVar) {
        super(context, g22Var, null, 1, true, stbVar);
        this.d0 = x22Var;
    }

    @Override
    public final void g() {
        super.g();
        s44 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.d0.T.e);
        }
    }

    @Override
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.d0.k1;
        if (eVar instanceof cw1) {
            cw1.E6(menu, ((cw1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        x22 x22Var = this.d0;
        x12 x12Var = x22Var.Y1;
        if (!x22Var.A2) {
            if (motionEvent.getX() > x12Var.getEditText().getLeft() && motionEvent.getX() < x12Var.getEditText().getRight() && motionEvent.getY() > x12Var.getEditText().getTop() && motionEvent.getY() < x12Var.getEditText().getBottom()) {
                x22Var.A0(x12Var.getEditText(), true);
            } else {
                x22Var.A0(x12Var.getEditText(), false);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d0.w1();
    }

    @Override
    public final void r() {
        this.d0.i1();
    }

    @Override
    public final void t(int i, int i2) {
        boolean z;
        x22 x22Var = this.d0;
        x22Var.w1();
        if (x22Var.h1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            } else {
                z = false;
            }
            x22Var.Z0(z);
        }
    }

    @Override
    public final void x() {
        this.d0.q3 = true;
    }
}
