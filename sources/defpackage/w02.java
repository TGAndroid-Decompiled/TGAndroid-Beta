package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;
public final class w02 extends su3 {
    public final s12 W;

    public w02(s12 s12Var, Context context, f12 f12Var, kqb kqbVar) {
        super(context, f12Var, null, 1, true, kqbVar);
        this.W = s12Var;
    }

    @Override
    public final void f() {
        super.f();
        x24 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(gl.n);
        }
    }

    @Override
    public final void i(ActionMode actionMode, Menu menu) {
        e eVar = this.W.Z1;
        if (eVar instanceof cv1) {
            cv1.D6(menu, ((cv1) eVar).h, true, true, true, true);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s12 s12Var = this.W;
        w02 w02Var = s12Var.M2;
        if (!s12Var.r3) {
            if (motionEvent.getX() > w02Var.getEditText().getLeft() && motionEvent.getX() < w02Var.getEditText().getRight() && motionEvent.getY() > w02Var.getEditText().getTop() && motionEvent.getY() < w02Var.getEditText().getBottom()) {
                s12Var.d1(w02Var.getEditText(), true);
            } else {
                s12Var.d1(w02Var.getEditText(), false);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.W.M1();
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        s12 s12Var = this.W;
        s12Var.M1();
        if (s12Var.W1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            } else {
                z = false;
            }
            s12Var.x1(z);
        }
    }
}
