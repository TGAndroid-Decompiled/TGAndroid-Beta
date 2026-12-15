package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class zw3 extends yw3 {
    public final int f2;
    public final ayb g2;
    public final boolean h2;
    public final ax3 i2;

    public zw3(ax3 ax3Var, Context context, ayb aybVar, int i, ayb aybVar2, boolean z) {
        super(context, aybVar);
        this.i2 = ax3Var;
        this.f2 = i;
        this.g2 = aybVar2;
        this.h2 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        ax3 ax3Var = this.i2;
        io ioVar = ax3Var.y;
        fm fmVar = ax3Var.w;
        if (ax3Var.x <= 0) {
            i = eyb.j7;
        } else {
            i = eyb.J5;
        }
        ioVar.u(fmVar.a(eyb.u0(i, this.g2), false));
        int min = Math.min(bm.M(52.0f), getHeight());
        ioVar.setBounds(getScrollX(), getHeight() - min, bm.M(42.0f) + ((getWidth() + getScrollX()) - getPaddingRight()), getHeight());
        ioVar.draw(canvas);
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        if (!this.h2 || menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131753658, null));
        spannableStringBuilder.setSpan(new fic(bm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 6, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ii6.M0(2131748808, null));
        spannableStringBuilder2.setSpan(new fic(bm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 7, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(ii6.M0(2131743993, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new ywb(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 8, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 9, ii6.M0(2131745979, null));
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
        ax3 ax3Var = this.i2;
        io ioVar = ax3Var.y;
        if (ioVar != null && this.f2 > 0) {
            ioVar.a();
            ax3Var.c();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.i2.y && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
