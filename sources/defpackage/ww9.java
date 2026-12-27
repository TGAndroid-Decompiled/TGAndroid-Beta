package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.AnimatedArrowDrawable;
public final class ww9 extends FrameLayout implements hrd, ppd {
    public final krd a;
    public final u79 b;
    public final AnimatedArrowDrawable c;
    public final ix9 d;
    public final Paint e;
    public jn0 f;
    public dz9 h;
    public boolean n;

    public ww9(Context context, krd krdVar) {
        super(context);
        this.e = new Paint();
        this.a = krdVar;
        setClipToPadding(false);
        setWillNotDraw(false);
        AnimatedArrowDrawable animatedArrowDrawable = new AnimatedArrowDrawable(ord.u0(ord.ml, krdVar));
        this.c = animatedArrowDrawable;
        animatedArrowDrawable.setCallback(new jp(this, (byte) 9));
        u79 u79Var = new u79((byte) 2, context, this);
        this.b = u79Var;
        u79Var.setOnClickListener(new pz8(this, (byte) 15));
        addView(u79Var, tzg.e(53, -1, 51));
        ix9 ix9Var = new ix9(context, krdVar);
        this.d = ix9Var;
        ix9Var.setAllowNewlines(false);
        ix9Var.setTextSize(1, pxa.S0);
        ix9Var.setHint(qo6.M0(2131753971, null));
        ix9Var.setPadding(0, an.M(14.0f), 0, an.M(12.66f));
        ix9Var.setListener(new tw9(this));
        ix9Var.setDelegate(new ui9(this, (byte) 7));
        addView(ix9Var, tzg.d(-1, -2.0f, 51, 53.0f, 0.0f, 16.0f, 0.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.ml));
        hashSet.add(Integer.valueOf(ord.ol));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        qpd qpdVar;
        dz9 dz9Var = this.h;
        if (dz9Var != null) {
            qpdVar = dz9Var.a.getTextSelectionHelper();
        } else {
            qpdVar = null;
        }
        if (qpdVar != null) {
            ix9 ix9Var = this.d;
            if (ix9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(ix9Var.getPaddingLeft() + ix9Var.getLeft(), ix9Var.getPaddingTop() + ix9Var.getTop());
                qpdVar.Y(canvas, this, 0);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void g(ArrayList arrayList) {
        ix9 ix9Var = this.d;
        Layout layout = ix9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new uw9(this, layout, ix9Var.getPaddingLeft() + ix9Var.getLeft(), ix9Var.getPaddingTop() + ix9Var.getTop()));
    }

    public ix9 getEditText() {
        return this.d;
    }

    public jn0 getRow() {
        return this.f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        jn0 jn0Var = this.f;
        if (jn0Var != null) {
            TL_iv.PageBlock pageBlock = jn0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockDetails) && ((TL_iv.pageBlockDetails) pageBlock).open) {
                return;
            }
        }
        int measuredHeight = getMeasuredHeight();
        canvas.drawRect(0.0f, measuredHeight - 1, getMeasuredWidth(), measuredHeight, this.e);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setLocked(boolean z) {
        this.d.setLocked(z);
    }

    @Override
    public final void updateColors() {
        this.d.updateColors();
        int i = ord.ml;
        krd krdVar = this.a;
        int u0 = ord.u0(i, krdVar);
        AnimatedArrowDrawable animatedArrowDrawable = this.c;
        animatedArrowDrawable.a.setColor(u0);
        animatedArrowDrawable.invalidateSelf();
        this.e.setColor(ord.u0(ord.ol, krdVar));
    }
}
