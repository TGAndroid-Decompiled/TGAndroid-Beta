package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public abstract class yb5 extends e {
    public at0 H;
    public int I;
    public ug6 J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public final Paint O;
    public int P;
    public boolean Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final vb5 a;
    public final vb5 b;
    public bn9 c;
    public Drawable d;
    public wcb e;
    public boolean f;
    public boolean h;
    public float n;
    public int r;
    public xb5 s;
    public float w;
    public final Canvas x;
    public float y;

    public yb5() {
        super(null);
        int i = j6c.yk;
        int i2 = j6c.zk;
        int i3 = j6c.Ak;
        int i4 = j6c.Bk;
        this.a = new vb5(i, i2, i3, i4, null, (byte) 0);
        vb5 vb5Var = new vb5(i, i2, i3, i4, null, (byte) 1);
        this.b = vb5Var;
        this.x = new Canvas(Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888));
        this.I = -1;
        this.K = true;
        this.O = new Paint();
        vb5Var.n = true;
        this.T = -1;
    }

    public void C0() {
        View view;
        int i;
        bn9 bn9Var = this.c;
        if (bn9Var != null && bn9Var.getChildCount() > 0) {
            int i2 = 0;
            while (true) {
                if (i2 < this.c.getChildCount()) {
                    view = this.c.getChildAt(i2);
                    this.c.getClass();
                    i = RecyclerView.U(view);
                    if (i >= 0 && view.getTop() < Integer.MAX_VALUE) {
                        view.getTop();
                        break;
                    }
                    i2++;
                } else {
                    view = null;
                    i = -1;
                    break;
                }
            }
            if (view != null) {
                this.T = i;
                this.U = view.getTop();
            }
        }
    }

    public final Paint D0(float f, float f2) {
        int measuredWidth = this.s.getMeasuredWidth();
        int measuredHeight = this.s.getMeasuredHeight();
        vb5 vb5Var = this.b;
        vb5Var.d(0, (-f) - ((this.s.getMeasuredWidth() * 0.1f) * this.n), 0, measuredWidth, -f2, measuredHeight);
        return vb5Var.f;
    }

    public final void E0() {
        if (this.s.getMeasuredWidth() != 0 && this.s.getMeasuredHeight() != 0 && this.H != null) {
            int measuredWidth = this.s.getMeasuredWidth();
            int measuredHeight = this.s.getMeasuredHeight();
            vb5 vb5Var = this.a;
            vb5Var.d(0, 0.0f, 0, measuredWidth, 0.0f, measuredHeight);
            Canvas canvas = this.x;
            canvas.save();
            canvas.scale(100.0f / this.s.getMeasuredWidth(), 100.0f / this.s.getMeasuredHeight());
            canvas.drawRect(0.0f, 0.0f, this.s.getMeasuredWidth(), this.s.getMeasuredHeight(), vb5Var.f);
            canvas.restore();
        }
    }

    public final void F0() {
        if (this.H != null) {
            if (this.actionBar != null || this.simpleActionBar != null) {
                this.O.setColor(getThemedColor(j6c.b5));
                if (this.actionBar != null) {
                    int v0 = j6c.v0(null, j6c.Ck, false);
                    if (v0 != this.R) {
                        this.R = v0;
                        this.actionBar.J(v0, false);
                    }
                    int o = lq2.o(v0, 60);
                    a aVar = this.actionBar;
                    if (aVar.t0 != o) {
                        aVar.I(o, false);
                    }
                }
                this.e.a.g();
                at0 at0Var = this.H;
                if (at0Var != null) {
                    boolean z = this.Q;
                    TextView textView = (TextView) at0Var.b;
                    if (z) {
                        int i = j6c.A6;
                        textView.setTextColor(j6c.v0(null, i, false));
                        ((mi6) this.H.c).setTextColor(j6c.v0(null, i, false));
                        ((mi6) this.H.c).setLinkTextColor(j6c.v0(null, j6c.Rc, false));
                    } else {
                        int i2 = j6c.Ck;
                        textView.setTextColor(j6c.v0(null, i2, false));
                        ((mi6) this.H.c).setTextColor(j6c.v0(null, i2, false));
                        ((mi6) this.H.c).setLinkTextColor(j6c.v0(null, j6c.Rc, false));
                    }
                }
                E0();
            }
        }
    }

    public final void G0(boolean z) {
        if (z != this.f) {
            this.f = z;
            this.e.setPaused(z);
            this.s.invalidate();
        }
    }

    public boolean H0() {
        return this instanceof fhb;
    }

    @Override
    public View createView(Context context) {
        int i;
        this.hasOwnBackground = true;
        Rect rect = new Rect();
        Drawable mutate = context.getDrawable(2131232759).mutate();
        this.d = mutate;
        int themedColor = getThemedColor(j6c.b5);
        this.S = themedColor;
        mutate.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        this.d.getPadding(rect);
        aw5 aw5Var = this.parentLayout;
        if (aw5Var != null && ((ActionBarLayout) aw5Var).W0) {
            i = 0;
        } else {
            i = cm.m;
        }
        this.M = i;
        this.s = new xb5(this, getParentActivity());
        if (this.simpleActionBar == null) {
            aw5 aw5Var2 = this.parentLayout;
            if (aw5Var2 != null && ((ActionBarLayout) aw5Var2).W0) {
                this.actionBar.setOccupyStatusBar(false);
            }
            this.actionBar.setAddToContainer(false);
        }
        this.c = new bn9(context, null);
        ug6 s0 = s0(context);
        this.J = s0;
        this.c.setLayoutManager(s0);
        ug6 ug6Var = this.J;
        if (ug6Var instanceof il4) {
            ((il4) ug6Var).R = true;
        }
        gn9 r0 = r0();
        this.c.setAdapter(r0);
        boolean z = r0 instanceof ksc;
        bn9 bn9Var = this.c;
        if (z) {
            f42 f42Var = new f42(this, (byte) 2);
            int M = cm.M(12.0f);
            float M2 = cm.M(16.0f);
            bn9Var.getClass();
            SparseIntArray sparseIntArray = new SparseIntArray();
            Pair pair = new Pair(new q(bn9Var, f42Var, sparseIntArray, (byte) 3), new f42(sparseIntArray, (byte) 8));
            bn9Var.A1((zvc) pair.first, (zvc) pair.second, M, M2, true);
        } else {
            bn9Var.setSections(true);
        }
        this.c.setClipToPadding(false);
        this.c.l(new gs2(this, (byte) 17));
        this.H = new at0(context);
        xb5 xb5Var = this.s;
        wcb t0 = t0();
        this.e = t0;
        xb5Var.addView(t0, zdf.c(-2.0f, -1));
        this.s.addView(this.H, zdf.c(-2.0f, -1));
        p0();
        this.s.addView(w0());
        this.fragmentView = this.s;
        xj2 xj2Var = new xj2(this, (byte) 22);
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            z2bVar.setBackground(null);
            this.simpleActionBar.setBackButtonImage(2131231248);
            this.simpleActionBar.setActionBarMenuOnItemClick(xj2Var);
            this.simpleActionBar.setForceSkipTouches(true);
        } else {
            this.actionBar.setBackground(null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setBackButtonImage(2131231248);
            this.actionBar.setActionBarMenuOnItemClick(xj2Var);
            this.actionBar.setForceSkipTouches(true);
        }
        F0();
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return dlf.a(new l20(this, (byte) 7), j6c.uk, j6c.vk, j6c.wk, j6c.xk, j6c.yk, j6c.zk, j6c.Ak, j6c.Bk, j6c.Ck, j6c.Ek, j6c.Fk, j6c.Dk, j6c.Ik);
    }

    @Override
    public final boolean isActionBarCrossfadeEnabled() {
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (this.Q && !j6c.I.o()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return true;
    }

    public void o0() {
        bn9 bn9Var = this.c;
        if (bn9Var != null && this.J != null && this.T >= 0) {
            int i = this.U;
            bn9Var.N(0);
            this.J.g1(this.T, i);
            this.T = -1;
        }
    }

    @Override
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        G0(false);
    }

    @Override
    public void onInsets(int i, int i2, int i3, int i4) {
        this.c.setPadding(0, 0, 0, i4);
    }

    @Override
    public void onPause() {
        super.onPause();
        wcb wcbVar = this.e;
        if (wcbVar != null) {
            wcbVar.setPaused(true);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        this.e.setPaused(false);
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            int themedColor = getThemedColor(j6c.b5);
            Drawable drawable = this.d;
            if (drawable != null && themedColor != this.S) {
                this.S = themedColor;
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
            }
            wcb wcbVar = this.e;
            if (wcbVar != null && wcbVar.a != null && this.s != null) {
                F0();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public void p0() {
        this.s.addView(this.c, zdf.c(-1.0f, -1));
    }

    public final void q0(String str, CharSequence charSequence, FrameLayout frameLayout, hq0 hq0Var) {
        at0 at0Var = this.H;
        FrameLayout frameLayout2 = (FrameLayout) at0Var.e;
        ((TextView) at0Var.b).setText(str);
        mi6 mi6Var = (mi6) at0Var.c;
        mi6Var.setText(charSequence);
        mi6Var.setMaxWidth(pr5.a(mi6Var.getText(), mi6Var.getPaint()));
        FrameLayout frameLayout3 = (FrameLayout) at0Var.d;
        if (frameLayout != null) {
            frameLayout3.removeAllViews();
            frameLayout3.addView(frameLayout, zdf.e(-1, -2, 1));
            frameLayout3.setClickable(frameLayout.isClickable());
        } else {
            frameLayout3.setClickable(false);
        }
        if (hq0Var != null) {
            frameLayout2.removeAllViews();
            frameLayout2.addView(hq0Var, zdf.e(-1, -2, 1));
            frameLayout2.setClickable(hq0Var.isClickable());
        } else {
            frameLayout2.setClickable(false);
        }
        at0Var.requestLayout();
    }

    public abstract gn9 r0();

    public ug6 s0(Context context) {
        if (this.K) {
            return new il4((cm.M(68.0f) + this.M) - cm.M(16.0f), this.c);
        }
        return new ug6();
    }

    @Override
    public final Dialog showDialog(Dialog dialog) {
        boolean z;
        Dialog showDialog = super.showDialog(dialog);
        if (showDialog != null) {
            z = true;
        } else {
            z = false;
        }
        G0(z);
        return showDialog;
    }

    public wcb t0() {
        return new yb(getParentActivity(), (byte) 3);
    }

    public boolean u0() {
        return !(this instanceof fhb);
    }

    public View v0(Context context) {
        wb wbVar = new wb((byte) 14, (Activity) context, this);
        wbVar.setTag(-33024);
        return wbVar;
    }

    public final FrameLayout w0() {
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            return z2bVar;
        }
        return this.actionBar;
    }

    public float x0() {
        return 0.0f;
    }

    public View y0() {
        return this.c;
    }

    public void A0(boolean z) {
    }

    public void B0(float f) {
    }
}
