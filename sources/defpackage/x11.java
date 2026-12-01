package defpackage;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.widget.FrameLayout;
public final class x11 extends FrameLayout {
    public final h31 E;
    public final l21 a;
    public final Rect b;
    public final GestureDetector c;
    public boolean d;
    public boolean e;
    public float f;
    public float h;
    public float n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public final FrameLayout y;

    public x11(h31 h31Var, l21 l21Var, FrameLayout frameLayout) {
        super(l21Var.getContext());
        this.E = h31Var;
        this.y = frameLayout;
        this.b = new Rect();
        this.a = l21Var;
        GestureDetector gestureDetector = new GestureDetector(l21Var.getContext(), new w21(this, l21Var));
        this.c = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        addView(l21Var);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x11.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
