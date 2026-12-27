package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;
public class xr6 extends TextView implements hrd {
    public final e4a a;
    public final wn6 b;
    public int c;
    public final xu6 d;

    public xr6(xu6 xu6Var, Context context) {
        super(context);
        this.d = xu6Var;
        int i = ord.C6;
        e4a d0 = ord.d0(ord.q1(0.1f, ord.v0(null, i, false)), 7, -1);
        this.a = d0;
        wn6 wn6Var = new wn6();
        this.b = wn6Var;
        psd psdVar = qsd.a;
        this.c = ord.q1(0.1f, ord.v0(null, i, false));
        d0.setCallback(this);
        wn6Var.D = true;
        wn6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.we));
    }

    public boolean b() {
        return true;
    }

    public final void c() {
        CharSequence text;
        Layout layout = getLayout();
        if (layout == null || (text = layout.getText()) == null) {
            return;
        }
        fj6 fj6Var = new fj6(true);
        fj6Var.q = an.M(3.0f);
        fj6Var.r = an.M(6.0f);
        int length = text.length();
        fj6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, fj6Var);
        RectF rectF = an.P;
        rectF.set(fj6Var.s, fj6Var.u, fj6Var.t, fj6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        wn6 wn6Var = this.b;
        wn6Var.m(fj6Var);
        wn6Var.k(4.0f);
        int themedColor = this.d.getThemedColor(ord.we);
        wn6Var.h(ord.q1(0.85f, themedColor), ord.q1(2.0f, themedColor), ord.q1(3.5f, themedColor), ord.q1(6.0f, themedColor));
        wn6Var.l();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float paddingTop;
        canvas.save();
        if ((getGravity() & 16) != 0 && getLayout() != null) {
            paddingTop = ((((getHeight() - getPaddingTop()) - getPaddingBottom()) - getLayout().getHeight()) / 2.0f) + getPaddingTop();
        } else {
            paddingTop = getPaddingTop();
        }
        canvas.translate(getPaddingLeft(), paddingTop);
        this.a.draw(canvas);
        canvas.restore();
        super.onDraw(canvas);
        boolean a = a();
        wn6 wn6Var = this.b;
        if (!a && !wn6Var.d()) {
            return;
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), paddingTop);
        wn6Var.draw(canvas);
        canvas.restore();
        invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        c();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean b = b();
        e4a e4aVar = this.a;
        if (b && motionEvent.getAction() == 0) {
            e4aVar.setHotspot(motionEvent.getX(), motionEvent.getY());
            e4aVar.setState(new int[]{16842910, 16842919});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            e4aVar.setState(new int[0]);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        c();
    }

    @Override
    public final void updateColors() {
        try {
            int q1 = ord.q1(0.1f, ord.v0(null, ord.C6, false));
            e4a e4aVar = this.a;
            if (e4aVar != null && q1 != this.c) {
                ord.G1(e4aVar, q1, true);
            }
            this.c = q1;
            wn6 wn6Var = this.b;
            if (wn6Var != null) {
                int themedColor = this.d.getThemedColor(ord.we);
                wn6Var.h(ord.q1(0.85f, themedColor), ord.q1(2.0f, themedColor), ord.q1(3.5f, themedColor), ord.q1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
