package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
public class zua extends FrameLayout implements tie {
    public static final int W = 0;
    public float H;
    public int I;
    public boolean J;
    public final jr5 K;
    public ib L;
    public int M;
    public boolean N;
    public yva O;
    public wua P;
    public xua Q;
    public wua R;
    public boolean S;
    public float T;
    public final vn7 U;
    public final i7a V;
    public final Rect a;
    public Drawable b;
    public boolean c;
    public Drawable d;
    public boolean e;
    public int f;
    public int h;
    public yua n;
    public final ArrayList r;
    public boolean s;
    public itf w;
    public float x;
    public float y;

    public zua(Context context, jr5 jr5Var) {
        super(context);
        this.a = new Rect();
        this.r = new ArrayList();
        this.s = true;
        this.H = 1.0f;
        this.J = true;
        this.T = 1.0f;
        this.U = new Object();
        this.V = new i7a(this, (byte) 28);
        setWillNotDraw(false);
        this.K = jr5Var;
        this.L = null;
    }

    public static void N(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams.width == i && layoutParams.height == i2 && view.getWidth() == i && view.getHeight() == i2) {
            return;
        }
        layoutParams.width = i;
        layoutParams.height = i2;
        view.requestLayout();
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(view.getLeft(), view.getTop(), view.getLeft() + i, view.getTop() + i2);
    }

    public final void E() {
        int i;
        if (this.P != null) {
            Drawable drawable = this.b;
            if ((drawable instanceof wn7) && ((wn7) drawable).l() && this.w == null && this.d == null && this.O == null) {
                i = 2;
            } else {
                i = 0;
            }
            if (this.P.getLayerType() != i) {
                this.P.setLayerType(i, null);
            }
        }
    }

    public final void F() {
        if (!this.e && !this.c) {
            itf itfVar = this.w;
            if (itfVar != null) {
                itfVar.b(false);
                this.w = null;
                this.H = 1.0f;
                this.x = 0.0f;
                this.y = 0.0f;
            }
        } else {
            if (this.w == null) {
                itf itfVar2 = new itf(getContext());
                this.w = itfVar2;
                itfVar2.n = new saa(this, (byte) 7);
                if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
                    itf itfVar3 = this.w;
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    itfVar3.getClass();
                    this.H = itf.a(measuredWidth, measuredHeight);
                }
            }
            if (!this.J) {
                this.w.b(true);
            }
        }
        nm.h3(this.V);
    }

    public final void G(Canvas canvas) {
        if (this.P != null && aje.E1 && crh.e(32)) {
            if (this.O == null) {
                yva yvaVar = new yva(1);
                this.O = yvaVar;
                yvaVar.g = -1;
                yvaVar.c();
            }
            this.O.b(canvas, this.P);
        }
    }

    public boolean H() {
        return !(this instanceof bh1);
    }

    public boolean I() {
        return !(this instanceof bh1);
    }

    public int J() {
        int i;
        View rootView = getRootView();
        Rect rect = this.a;
        getWindowVisibleDisplayFrame(rect);
        if (rect.bottom == 0 && rect.top == 0) {
            return 0;
        }
        int height = rootView.getHeight();
        if (rect.top != 0) {
            i = nm.m;
        } else {
            i = 0;
        }
        int max = Math.max(0, ((height - i) - nm.s1(rootView)) - (rect.bottom - rect.top));
        this.f = max;
        return max;
    }

    public void K() {
        boolean z;
        if (this.w != null) {
            this.H = itf.a(getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.f = J();
        Point point = nm.q;
        if (point.x > point.y) {
            z = true;
        } else {
            z = false;
        }
        post(new dc8(this, z, (byte) 11));
    }

    public final void O(Drawable drawable) {
        if (this.b == drawable) {
            return;
        }
        if (this.P == null) {
            wua wuaVar = new wua(this, getContext(), (byte) 0);
            this.P = wuaVar;
            addView(wuaVar, 0, nqh.c(-1.0f, -1));
            xua xuaVar = new xua(this, getContext());
            this.Q = xuaVar;
            addView(xuaVar, 1, new FrameLayout.LayoutParams(0, 0, 51));
            this.R = this.Q.a;
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof wn7) {
            ((wn7) drawable2).s(null);
            ((wn7) this.b).r(null);
        }
        if (drawable instanceof wn7) {
            wn7 wn7Var = (wn7) drawable;
            wn7Var.t(this.P);
            wn7Var.s(this.V);
            wn7Var.r(this.R);
        }
        if (this.S) {
            Drawable drawable3 = this.b;
            if (drawable3 instanceof v92) {
                ((v92) drawable3).g(this.P);
            }
        }
        this.b = drawable;
        if (this.S && (drawable instanceof v92)) {
            ((v92) drawable).f(this.P);
        }
        if (this.S) {
            Drawable drawable4 = this.b;
            if (drawable4 instanceof wn7) {
                ((wn7) drawable4).n();
            }
        }
        if (this.S) {
            Drawable drawable5 = this.b;
            if (drawable5 instanceof wn7) {
                ((wn7) drawable5).m();
            }
        }
        M(this.b);
        F();
        this.P.invalidate();
        E();
    }

    public boolean P() {
        return !(this instanceof xca);
    }

    public Drawable getBackgroundImage() {
        return this.b;
    }

    public int getBackgroundSizeY() {
        int i;
        if (this.b instanceof v92) {
            i = this.I;
        } else {
            i = 0;
        }
        return getMeasuredHeight() - i;
    }

    public int getBackgroundTranslationY() {
        Drawable drawable = this.b;
        if (drawable instanceof wn7) {
            return this.I;
        }
        if (drawable instanceof v92) {
            return this.I;
        }
        return 0;
    }

    public int getBottomPadding() {
        return 0;
    }

    public int getHeightWithKeyboard() {
        return getMeasuredHeight() + this.f;
    }

    public int getIndexAboveBackground() {
        View childAt;
        int i = 0;
        while (i < getChildCount() && (childAt = getChildAt(i)) != null && (childAt == this.P || childAt == this.Q)) {
            i++;
        }
        return i;
    }

    public int getKeyboardHeight() {
        return this.f;
    }

    public Drawable getNewDrawable() {
        return aje.r0();
    }

    public boolean getNewDrawableMotion() {
        return aje.f0;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.S = true;
        Drawable drawable = this.b;
        if (drawable instanceof wn7) {
            ((wn7) drawable).s(this.V);
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof v92) {
            ((v92) drawable2).f(this.P);
        }
        Drawable drawable3 = this.b;
        if (drawable3 instanceof wn7) {
            ((wn7) drawable3).m();
        }
        Drawable drawable4 = this.d;
        if (drawable4 instanceof v92) {
            ((v92) drawable4).f(this.P);
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof wn7) {
            ((wn7) drawable5).m();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.S = false;
        Drawable drawable = this.b;
        if (drawable instanceof wn7) {
            ((wn7) drawable).s(null);
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof v92) {
            ((v92) drawable2).g(this.P);
        }
        Drawable drawable3 = this.d;
        if (drawable3 instanceof v92) {
            ((v92) drawable3).g(this.P);
        }
        Drawable drawable4 = this.b;
        if (drawable4 instanceof wn7) {
            ((wn7) drawable4).n();
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof wn7) {
            ((wn7) drawable5).n();
        }
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        K();
    }

    public void setBackgroundTranslation(int i) {
        if (i != this.I) {
            this.I = i;
            wua wuaVar = this.P;
            if (wuaVar != null) {
                wuaVar.invalidate();
            }
        }
    }

    public void setBottomClip(int i) {
        if (i != this.h) {
            this.h = i;
            wua wuaVar = this.P;
            if (wuaVar != null) {
                wuaVar.invalidate();
            }
        }
    }

    public void setDelegate(yua yuaVar) {
        this.n = yuaVar;
    }

    public void setEmojiKeyboardHeight(int i) {
        if (this.M != i) {
            this.M = i;
            wua wuaVar = this.P;
            if (wuaVar != null) {
                wuaVar.invalidate();
            }
        }
    }

    public void setOccupyStatusBar(boolean z) {
        this.s = z;
    }

    public void setSkipBackgroundDrawing(boolean z) {
        if (this.N != z) {
            this.N = z;
            wua wuaVar = this.P;
            if (wuaVar != null) {
                wuaVar.invalidate();
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != getBackgroundImage() && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public void L() {
    }

    public void updateColors() {
    }

    public void M(Drawable drawable) {
    }

    public void addColorKeys(HashSet hashSet) {
    }
}
