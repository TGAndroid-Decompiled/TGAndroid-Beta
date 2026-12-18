package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class zca extends EditTextBoldCursor {
    public final gm Q1;
    public int R1;
    public final jo S1;
    public final f6c T1;

    public zca(Context context, f6c f6cVar) {
        super(context);
        this.T1 = f6cVar;
        this.Q1 = new gm(this);
        jo joVar = new jo(false, true, true);
        this.S1 = joVar;
        joVar.n(0.2f, 160L, i83.h);
        joVar.w(cm.M(15.33f));
        joVar.setCallback(this);
        joVar.b = 5;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        super.dispatchDraw(canvas);
        if (this.R1 < 0) {
            i = j6c.j7;
        } else {
            i = j6c.J5;
        }
        int a = this.Q1.a(j6c.u0(i, this.T1), false);
        jo joVar = this.S1;
        joVar.u(a);
        joVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        joVar.draw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(36.0f), 1073741824));
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String valueOf;
        super.onTextChanged(charSequence, i, i2, i3);
        jo joVar = this.S1;
        if (joVar != null) {
            this.R1 = 12 - charSequence.length();
            joVar.a();
            if (this.R1 > 4) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(this.R1);
            }
            joVar.t(valueOf, true, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.S1 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
