package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class x12 extends zx3 {
    public final v22 g0;

    public x12(v22 v22Var, Context context, f22 f22Var, wie wieVar) {
        super(context, f22Var, null, 1, true, wieVar);
        this.g0 = v22Var;
    }

    @Override
    public final void g() {
        super.g();
        t54 emojiView = getEmojiView();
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
        v22 v22Var = this.g0;
        x12 x12Var = v22Var.b2;
        if (!v22Var.D2) {
            if (motionEvent.getX() > x12Var.getEditText().getLeft() && motionEvent.getX() < x12Var.getEditText().getRight() && motionEvent.getY() > x12Var.getEditText().getTop() && motionEvent.getY() < x12Var.getEditText().getBottom()) {
                v22Var.A0(x12Var.getEditText(), true);
            } else {
                v22Var.A0(x12Var.getEditText(), false);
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
        v22 v22Var = this.g0;
        v22Var.w1();
        if (v22Var.k1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            } else {
                z = false;
            }
            v22Var.Z0(z);
        }
    }

    @Override
    public final void x() {
        this.g0.t3 = true;
    }
}
