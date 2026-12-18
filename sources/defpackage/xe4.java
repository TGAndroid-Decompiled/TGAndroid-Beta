package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class xe4 extends lz3 {
    public final gm i2;
    public int j2;
    public final jo k2;
    public final int l2;
    public final f6c m2;

    public xe4(Activity activity, f6c f6cVar, int i, f6c f6cVar2) {
        super(activity, f6cVar);
        this.l2 = i;
        this.m2 = f6cVar2;
        this.i2 = new gm(this);
        jo joVar = new jo(false, true, true);
        this.k2 = joVar;
        joVar.n(0.2f, 160L, i83.h);
        joVar.w(cm.M(15.33f));
        joVar.setCallback(this);
        joVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.j2 < 0) {
            i = j6c.j7;
        } else {
            i = j6c.J5;
        }
        int a = this.i2.a(j6c.u0(i, this.m2), false);
        jo joVar = this.k2;
        joVar.u(a);
        joVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        joVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new wqc(cm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(on6.M0(2131748772, null));
        spannableStringBuilder2.setSpan(new wqc(cm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        menu.add(2131296498, 2131296500, 8, on6.M0(2131751703, null));
        menu.add(2131296498, 2131296505, 9, on6.M0(2131745943, null));
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        jo joVar = this.k2;
        if (joVar != null) {
            this.j2 = this.l2 - charSequence.length();
            joVar.a();
            if (this.j2 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.j2);
            }
            joVar.t(valueOf, true, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.k2 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
