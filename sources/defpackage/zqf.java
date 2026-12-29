package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class zqf extends EditTextBoldCursor {
    public int Q1;
    public final rm R1;
    public final uo S1;
    public final ule T1;

    public zqf(Context context, ule uleVar) {
        super(context);
        this.T1 = uleVar;
        this.Q1 = 960;
        this.R1 = new rm(this);
        uo uoVar = new uo(false, true, true);
        this.S1 = uoVar;
        uoVar.n(0.2f, 160L, i63.h);
        uoVar.w(nm.M(15.33f));
        uoVar.b = 5;
        uoVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.Q1 <= 0) {
            i = yle.j7;
        } else {
            i = yle.J5;
        }
        int a = this.R1.a(yle.u0(i, this.T1), false);
        uo uoVar = this.S1;
        uoVar.u(a);
        int scrollX = getScrollX();
        int M = nm.M(48.0f) + ((getWidth() + scrollX) - getPaddingRight());
        int height = getHeight() + getScrollY();
        uoVar.setBounds(M - nm.M(48.0f), height - Math.min(nm.M(44.0f), getHeight()), M, height);
        uoVar.draw(canvas);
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
        String str;
        super.onTextChanged(charSequence, i, i2, i3);
        uo uoVar = this.S1;
        if (uoVar == null) {
            return;
        }
        this.Q1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        uoVar.a();
        int i4 = this.Q1;
        if (i4 <= 100) {
            str = Integer.toString(i4);
        } else {
            str = "";
        }
        uoVar.t(str, isAttachedToWindow(), true);
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.S1 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
