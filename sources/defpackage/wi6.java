package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.MotionEvent;
import android.widget.TextView;
import java.util.HashSet;
public class wi6 extends TextView implements ptb {
    public final fg0 a;
    public final we6 b;
    public int c;
    public final tl6 d;

    public wi6(tl6 tl6Var, Context context) {
        super(context);
        this.d = tl6Var;
        int i = wtb.I6;
        fg0 f0 = wtb.f0(wtb.p1(0.1f, wtb.w0(null, i, false)), 7, -1);
        this.a = f0;
        we6 we6Var = new we6();
        this.b = we6Var;
        tub tubVar = uub.a;
        this.c = wtb.p1(0.1f, wtb.w0(null, i, false));
        f0.setCallback(this);
        we6Var.D = true;
        we6Var.u = 0.8f;
    }

    public boolean a() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.I6));
        hashSet.add(Integer.valueOf(wtb.Ce));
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
        ea6 ea6Var = new ea6(true);
        ea6Var.q = pl.M(3.0f);
        ea6Var.r = pl.M(6.0f);
        int length = text.length();
        ea6Var.d(layout, 0, 0.0f);
        layout.getSelectionPath(0, length, ea6Var);
        RectF rectF = pl.P;
        rectF.set(ea6Var.s, ea6Var.u, ea6Var.t, ea6Var.v);
        this.a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        we6 we6Var = this.b;
        we6Var.l(ea6Var);
        we6Var.j(4.0f);
        int themedColor = this.d.getThemedColor(wtb.Ce);
        we6Var.g(wtb.p1(0.85f, themedColor), wtb.p1(2.0f, themedColor), wtb.p1(3.5f, themedColor), wtb.p1(6.0f, themedColor));
        we6Var.k();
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
        we6 we6Var = this.b;
        if (!a && !we6Var.d()) {
            return;
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), paddingTop);
        we6Var.draw(canvas);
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
        fg0 fg0Var = this.a;
        if (b && motionEvent.getAction() == 0) {
            fg0Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            fg0Var.setState(new int[]{16842910, 16842919});
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 1) {
            fg0Var.setState(new int[0]);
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
            int p1 = wtb.p1(0.1f, wtb.w0(null, wtb.I6, false));
            fg0 fg0Var = this.a;
            if (fg0Var != null && p1 != this.c) {
                wtb.F1(fg0Var, p1, true);
            }
            this.c = p1;
            we6 we6Var = this.b;
            if (we6Var != null) {
                int themedColor = this.d.getThemedColor(wtb.Ce);
                we6Var.g(wtb.p1(0.85f, themedColor), wtb.p1(2.0f, themedColor), wtb.p1(3.5f, themedColor), wtb.p1(6.0f, themedColor));
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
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
