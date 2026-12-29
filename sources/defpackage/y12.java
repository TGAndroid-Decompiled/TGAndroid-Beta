package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class y12 extends ay3 {
    public final w22 g0;

    public y12(w22 w22Var, Context context, g22 g22Var, ule uleVar) {
        super(context, g22Var, null, 1, true, uleVar);
        this.g0 = w22Var;
    }

    @Override
    public final void g() {
        super.g();
        u54 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.g0.W.e);
        }
    }

    @Override
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.g0.n1;
        if (eVar instanceof yv1) {
            yv1.M6(menu, ((yv1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        w22 w22Var = this.g0;
        y12 y12Var = w22Var.b2;
        if (!w22Var.D2) {
            if (motionEvent.getX() > y12Var.getEditText().getLeft() && motionEvent.getX() < y12Var.getEditText().getRight() && motionEvent.getY() > y12Var.getEditText().getTop() && motionEvent.getY() < y12Var.getEditText().getBottom()) {
                w22Var.A0(y12Var.getEditText(), true);
            } else {
                w22Var.A0(y12Var.getEditText(), false);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.g0.w1();
    }

    @Override
    public final void r() {
        this.g0.i1();
    }

    @Override
    public final void t(int i, int i2) {
        boolean z;
        w22 w22Var = this.g0;
        w22Var.w1();
        if (w22Var.k1) {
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
        this.g0.t3 = true;
    }
}
