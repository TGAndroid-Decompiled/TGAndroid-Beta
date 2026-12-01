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
        xtb.O(radioButton, zsb.D5, zsb.E5, null);
        addView(radioButton, rxe.d(22, 22.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView b = r5f.b(context, 16.0f, zsb.G6, true, null);
        b.setText(zt0Var.c);
        addView(b, rxe.t(-1, -2, 7, 62, 9, 8, 0));
        TextView b2 = r5f.b(context, 14.0f, zsb.y6, false, null);
        b2.setText(ue6.a0(null, null, 2131752966, ue6.a0(null, null, 2131742333, ue6.T(zt0Var.d / 1000), ue6.D0().o0().format(new Date(zt0Var.d / 1000)))));
        addView(b2, rxe.t(-1, -2, 7, 62, 32, 8, 0));
        this.c = z;
        setWillNotDraw(!z);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c) {
            canvas.drawLine(gl.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, zsb.j0);
        }
    }
}
