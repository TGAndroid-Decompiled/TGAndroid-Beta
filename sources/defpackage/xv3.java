package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.ActionMode;
import android.view.Menu;
public final class xv3 extends xw3 {
    public final iwb d0;
    public final boolean e0;
    public final aw3 f0;

    public xv3(aw3 aw3Var, Context context, hva hvaVar, iwb iwbVar, boolean z) {
        super(context, hvaVar, null, 4, true, null);
        this.f0 = aw3Var;
        this.d0 = iwbVar;
        this.e0 = z;
    }

    @Override
    public final boolean a() {
        if (this.f0.r && super.a()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        return this.f0.s;
    }

    @Override
    public final int i() {
        return this.f0.a();
    }

    @Override
    public final void j(ActionMode actionMode, Menu menu) {
        if (menu.findItem(2131296493) != null) {
            return;
        }
        menu.removeItem(16908341);
        menu.add(2131296498, 2131296510, 6, kh6.M0(2131744852, null));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131753657, null));
        spannableStringBuilder.setSpan(new pgc(bm.o()), 0, spannableStringBuilder.length(), 33);
        menu.add(2131296498, 2131296493, 7, spannableStringBuilder);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(kh6.M0(2131748825, null));
        spannableStringBuilder2.setSpan(new pgc(bm.q1("fonts/rmediumitalic.ttf")), 0, spannableStringBuilder2.length(), 33);
        menu.add(2131296498, 2131296499, 8, spannableStringBuilder2);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(kh6.M0(2131744023, null));
        ?? obj = new Object();
        obj.a |= 8;
        spannableStringBuilder3.setSpan(new gvb(obj, 0), 0, spannableStringBuilder3.length(), 33);
        menu.add(2131296498, 2131296511, 9, spannableStringBuilder3);
        menu.add(2131296498, 2131296505, 10, kh6.M0(2131746003, null));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int i;
        canvas.save();
        int i2 = 0;
        canvas.clipRect(getPaddingLeft() + getScrollX(), 0, (getWidth() + getScrollX()) - getPaddingRight(), getHeight());
        super.onDraw(canvas);
        canvas.restore();
        aw3 aw3Var = this.f0;
        ho hoVar = aw3Var.y;
        fm fmVar = aw3Var.w;
        if (fmVar != null) {
            if (aw3Var.x <= 0) {
                i = nwb.p7;
            } else {
                i = nwb.P5;
            }
            hoVar.u(fmVar.a(nwb.w0(i, this.d0), false));
        }
        int min = Math.min(bm.M(48.0f), getHeight());
        boolean z = this.e0;
        if (z) {
            f = 0.0f;
        } else {
            f = -bm.M(1.0f);
        }
        float scrollX = getScrollX();
        float height = (getHeight() + f) - min;
        int width = getWidth() + getScrollX();
        if (!z) {
            i2 = 44;
        }
        hoVar.o(scrollX, height, width - bm.M(i2 + 12), f + getHeight());
        hoVar.draw(canvas);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.f0.y && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
