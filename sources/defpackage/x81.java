package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class x81 extends FrameLayout {
    public final mi2 a;
    public final FrameLayout b;
    public final TextView c;
    public boolean d;
    public byte e;
    public final byte f;
    public final s81 h;

    public x81(s81 s81Var, Context context, byte b) {
        super(context);
        this.f = b;
        this.h = s81Var;
        mi2 mi2Var = new mi2(21, null, context);
        this.a = mi2Var;
        mi2Var.setDrawBackgroundAsArc(14);
        mi2Var.b(nwb.i7, nwb.g7, nwb.k7);
        View view = new View(getContext());
        view.setOnClickListener(new u81(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        lxb.X(textView, nwb.n6, null);
        if (kh6.a0) {
            addView(mi2Var, k1f.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            addView(view, k1f.d(40, 40.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
            addView(frameLayout, k1f.d(-1, -2.0f, 0, 90.0f, 0.0f, 40.0f, 0.0f));
            addView(textView, k1f.d(69, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        addView(mi2Var, k1f.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        addView(view, k1f.d(40, 40.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, k1f.d(-1, -2.0f, 0, 48.0f, 0.0f, 90.0f, 0.0f));
        addView(textView, k1f.d(69, -2.0f, 21, 0.0f, 0.0f, 21.0f, 0.0f));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            if (kh6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - bm.M(48.0f), getMeasuredHeight() - 1, nwb.j0);
            } else {
                canvas.drawLine(getMeasuredWidth() - bm.M(90.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, nwb.j0);
            }
        }
    }
}
