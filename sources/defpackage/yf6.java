package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;
public class yf6 extends TextView implements hqb {
    public final hf0 a;
    public final zb6 b;
    public int c;
    public final vi6 d;

    public yf6(vi6 vi6Var, Context context) {
        super(context);
        this.d = vi6Var;
        int i = pqb.I6;
        hf0 f0 = pqb.f0(pqb.p1(0.1f, pqb.w0(null, i, false)), 7, -1);
        this.a = f0;
        zb6 zb6Var = new zb6();
        this.b = zb6Var;
        mrb mrbVar = nrb.a;
        this.c = pqb.p1(0.1f, pqb.w0(null, i, false));
        f0.setCallback(this);
        zb6Var.D = true;
        zb6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.I6));
        hashSet.add(Integer.valueOf(pqb.Ce));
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
        i76 i76Var = new i76(true);
        i76Var.q = gl.M(3.0f);
        i76Var.r = gl.M(6.0f);
        int length = text.length();
        i76Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, i76Var);
        RectF rectF = gl.P;
        rectF.set(i76Var.s, i76Var.u, i76Var.t, i76Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        zb6 zb6Var = this.b;
        zb6Var.l(i76Var);
        zb6Var.j(4.0f);
        int themedColor = this.d.getThemedColor(pqb.Ce);
        zb6Var.g(pqb.p1(0.85f, themedColor), pqb.p1(2.0f, themedColor), pqb.p1(3.5f, themedColor), pqb.p1(6.0f, themedColor));
        zb6Var.k();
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
        zb6 zb6Var = this.b;
        if (!a && !zb6Var.d()) {
            return;
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), paddingTop);
        zb6Var.draw(canvas);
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
        hf0 hf0Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            hf0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            hf0Var.setState(new int[]{16842910, 16842919});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            hf0Var.setState(new int[0]);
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
            int p1 = pqb.p1(0.1f, pqb.w0(null, pqb.I6, false));
            hf0 hf0Var = this.a;
            if (hf0Var != null && p1 != this.c) {
                pqb.F1(hf0Var, p1, true);
            }
            this.c = p1;
            zb6 zb6Var = this.b;
            if (zb6Var != null) {
                int themedColor = this.d.getThemedColor(pqb.Ce);
                zb6Var.g(pqb.p1(0.85f, themedColor), pqb.p1(2.0f, themedColor), pqb.p1(3.5f, themedColor), pqb.p1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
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
