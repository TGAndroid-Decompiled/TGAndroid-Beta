package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class yv3 extends xv3 {
    public final int i2;
    public final wue j2;
    public final boolean k2;
    public final zv3 l2;

    public yv3(zv3 zv3Var, Context context, wue wueVar, int i, wue wueVar2, boolean z) {
        super(context, wueVar);
        this.l2 = zv3Var;
        this.i2 = i;
        this.j2 = wueVar2;
        this.k2 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        zv3 zv3Var = this.l2;
        wo woVar = zv3Var.y;
        tm tmVar = zv3Var.w;
        if (zv3Var.x <= 0) {
            i = ave.j7;
        } else {
            i = ave.J5;
        }
        woVar.u(tmVar.a(ave.u0(i, this.j2), false));
        int min = Math.min(pm.M(52.0f), getHeight());
        woVar.setBounds(getScrollX(), getHeight() - min, pm.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        woVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (!this.k2 || menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131753626, null));
        spannableStringBuilder.setSpan(new xef(pm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(rf6.M0(2131748729, null));
        spannableStringBuilder2.setSpan(new xef(pm.r1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(rf6.M0(2131743850, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new rte(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 8, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 9, rf6.M0(2131745868, null));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        zv3 zv3Var = this.l2;
        wo woVar = zv3Var.y;
        if (woVar != null && this.i2 > 0) {
            woVar.a();
            zv3Var.c();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.l2.y && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
