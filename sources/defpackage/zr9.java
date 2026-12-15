package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class zr9 extends rn9 implements oxb, xvb {
    public mq9 E;
    public boolean F;
    public final int[] G;
    public final rxb n;
    public final Paint r;
    public final HorizontalScrollView s;
    public final ImageView w;
    public Bitmap x;
    public int y;

    public zr9(Context context, rxb rxbVar) {
        super(context);
        this.r = new Paint(1);
        this.y = 0;
        this.G = new int[4];
        this.n = rxbVar;
        setWillNotDraw(false);
        f(bm.M(16.0f), bm.M(6.0f), bm.M(16.0f), bm.M(6.0f));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setPadding(0, 0, 0, 0);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        addView(horizontalScrollView, x2f.e(-1, -2, 16));
        updateColors();
    }

    private String getSource() {
        wl0 wl0Var = this.a;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockMath) {
                return ((TL_iv.pageBlockMath) pageBlock).source;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.fg));
        hashSet.add(Integer.valueOf(vxb.A6));
    }

    public final void g(wl0 wl0Var, mq9 mq9Var) {
        b66 a;
        this.a = wl0Var;
        this.E = mq9Var;
        c(wl0Var);
        this.x = null;
        this.s.scrollTo(0, 0);
        String source = getSource();
        if (!TextUtils.isEmpty(source) && (a = b66.a(source, bm.M(doa.S0 + 4), false)) != null) {
            this.x = a.a;
        }
        this.w.setImageBitmap(this.x);
        invalidate();
    }

    public wl0 getRow() {
        return this.a;
    }

    public final void h(int[] iArr) {
        int max;
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (this.x != null && this.w.getWidth() > this.s.getWidth()) {
            iArr[0] = getPaddingLeft();
            iArr[1] = paddingTop;
            iArr[2] = getWidth() - getPaddingRight();
            iArr[3] = height;
            return;
        }
        Bitmap bitmap = this.x;
        if (bitmap != null) {
            max = bitmap.getWidth();
        } else {
            max = Math.max(1, getWidth() / 2);
        }
        int width = (getWidth() - max) / 2;
        iArr[0] = width - bm.M(4.0f);
        iArr[1] = paddingTop;
        iArr[2] = bm.M(4.0f) + width + max;
        iArr[3] = height;
    }

    @Override
    public final void j(ArrayList arrayList) {
        int[] iArr = this.G;
        h(iArr);
        arrayList.add(t8f.a(iArr[0], iArr[1], iArr[2], iArr[3]));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        mq9 mq9Var;
        yvb textSelectionHelper;
        if (this.y != vxb.u0(vxb.A6, this.n)) {
            updateColors();
        }
        if (this.x != null && (mq9Var = this.E) != null && (textSelectionHelper = mq9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int T = RecyclerView.T(this);
            if (T >= 0 && T >= textSelectionHelper.p0 && T <= textSelectionHelper.s0) {
                int[] iArr = this.G;
                h(iArr);
                canvas.drawRoundRect(iArr[0], iArr[1], iArr[2], iArr[3], bm.M(4.0f), bm.M(4.0f), this.r);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    @Override
    public final void updateColors() {
        int i = vxb.fg;
        rxb rxbVar = this.n;
        this.r.setColor(vxb.u0(i, rxbVar));
        int u0 = vxb.u0(vxb.A6, rxbVar);
        if (!this.F || u0 != this.y) {
            this.F = true;
            this.y = u0;
            this.w.setColorFilter(new PorterDuffColorFilter(this.y, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}
