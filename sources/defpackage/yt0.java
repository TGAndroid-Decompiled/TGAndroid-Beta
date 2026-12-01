package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.ui.Components.RadioButton;
public final class yt0 extends FrameLayout {
    public final String a;
    public final RadioButton b;
    public final boolean c;

    public yt0(zt0 zt0Var, boolean z, Context context) {
        super(context);
        this.a = zt0Var.a;
        RadioButton radioButton = new RadioButton(context);
        this.b = radioButton;
        radioButton.setSize(gl.M(20.0f));
        aub.O(radioButton, ctb.D5, ctb.E5, null);
        addView(radioButton, uxe.d(22, 22.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView b = u5f.b(context, 16.0f, ctb.G6, true, null);
        b.setText(zt0Var.c);
        addView(b, uxe.t(-1, -2, 7, 62, 9, 8, 0));
        TextView b2 = u5f.b(context, 14.0f, ctb.y6, false, null);
        b2.setText(ve6.a0(null, null, 2131752966, ve6.a0(null, null, 2131742333, ve6.T(zt0Var.d / 1000), ve6.D0().o0().format(new Date(zt0Var.d / 1000)))));
        addView(b2, uxe.t(-1, -2, 7, 62, 32, 8, 0));
        this.c = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c) {
            canvas.drawLine(gl.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, ctb.j0);
        }
    }
}
