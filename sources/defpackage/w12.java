package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class w12 extends nw3 {
    public final w22 d0;

    public w12(w22 w22Var, Context context, f22 f22Var, stb stbVar) {
        super(context, f22Var, null, 1, true, stbVar);
        this.d0 = w22Var;
    }

    @Override
    public final void g() {
        super.g();
        r44 emojiView = getEmojiView();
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
        if (eVar instanceof bw1) {
            bw1.E6(menu, ((bw1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        w22 w22Var = this.d0;
        w12 w12Var = w22Var.Y1;
        if (!w22Var.A2) {
            if (motionEvent.getX() > w12Var.getEditText().getLeft() && motionEvent.getX() < w12Var.getEditText().getRight() && motionEvent.getY() > w12Var.getEditText().getTop() && motionEvent.getY() < w12Var.getEditText().getBottom()) {
                w22Var.A0(w12Var.getEditText(), true);
            } else {
                w22Var.A0(w12Var.getEditText(), false);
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
        w22 w22Var = this.d0;
        w22Var.w1();
        if (w22Var.h1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            } else {
                z = false;
            }
            w22Var.Z0(z);
        }
    }

    @Override
    public final void x() {
        this.d0.q3 = true;
    }
}
