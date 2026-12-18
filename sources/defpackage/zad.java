package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class zad extends EditTextBoldCursor {
    public int Q1;
    public final gm R1;
    public final jo S1;
    public final f6c T1;

    public zad(Context context, f6c f6cVar) {
        super(context);
        this.T1 = f6cVar;
        this.Q1 = 960;
        this.R1 = new gm(this);
        jo joVar = new jo(false, true, true);
        this.S1 = joVar;
        joVar.n(0.2f, 160L, i83.h);
        joVar.w(cm.M(15.33f));
        joVar.b = 5;
        joVar.setCallback(this);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.Q1 <= 0) {
            i = j6c.j7;
        } else {
            i = j6c.J5;
        }
        int a = this.R1.a(j6c.u0(i, this.T1), false);
        jo joVar = this.S1;
        joVar.u(a);
        int scrollX = getScrollX();
        int M = cm.M(48.0f) + ((getWidth() + scrollX) - getPaddingRight());
        int height = getHeight() + getScrollY();
        joVar.setBounds(M - cm.M(48.0f), height - Math.min(cm.M(44.0f), getHeight()), M, height);
        joVar.draw(canvas);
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
        jo joVar = this.S1;
        if (joVar == null) {
            return;
        }
        this.Q1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        joVar.a();
        int i4 = this.Q1;
        if (i4 <= 100) {
            str = Integer.toString(i4);
        } else {
            str = "";
        }
        joVar.t(str, isAttachedToWindow(), true);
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
