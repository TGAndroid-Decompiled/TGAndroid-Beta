package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class y32 extends e14 {
    public final y42 g0;

    public y32(y42 y42Var, Context context, h42 h42Var, z6c z6cVar) {
        super(context, h42Var, null, 1, true, z6cVar);
        this.g0 = y42Var;
    }

    @Override
    public final void g() {
        super.g();
        n94 emojiView = getEmojiView();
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
        if (eVar instanceof wx1) {
            wx1.L6(menu, ((wx1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        y42 y42Var = this.g0;
        y32 y32Var = y42Var.b2;
        if (!y42Var.D2) {
            if (motionEvent.getX() > y32Var.getEditText().getLeft() && motionEvent.getX() < y32Var.getEditText().getRight() && motionEvent.getY() > y32Var.getEditText().getTop() && motionEvent.getY() < y32Var.getEditText().getBottom()) {
                y42Var.A0(y32Var.getEditText(), true);
            } else {
                y42Var.A0(y32Var.getEditText(), false);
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
        y42 y42Var = this.g0;
        y42Var.w1();
        if (y42Var.k1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            } else {
                z = false;
            }
            y42Var.Z0(z);
        }
    }

    @Override
    public final void x() {
        this.g0.t3 = true;
    }
}
