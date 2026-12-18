package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.Editable;
import android.text.InputFilter;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
public class yz3 extends FrameLayout implements r18, k4b {
    public boolean H;
    public boolean I;
    public boolean J;
    public int K;
    public boolean L;
    public final boolean M;
    public boolean N;
    public final int O;
    public final f6c P;
    public boolean Q;
    public boolean R;
    public final rz3 S;
    public xz3 T;
    public qz3 U;
    public ViewTreeObserver V;
    public int W;
    public final sz3 a;
    public boolean a0;
    public final d61 b;
    public float b0;
    public final xq9 c;
    public final pi3 c0;
    public tz3 d;
    public boolean d0;
    public boolean e;
    public boolean e0;
    public l4b f;
    public int f0;
    public final e h;
    public boolean n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public boolean y;

    public yz3(Context context, l4b l4bVar, e eVar, int i, boolean z, f6c f6cVar) {
        super(context);
        int i2;
        int i3;
        int M;
        float f;
        float f2;
        this.I = true;
        this.S = new rz3(this, (byte) 0);
        this.c0 = new pi3(this, (byte) 20);
        this.f0 = 2;
        this.M = z;
        this.P = f6cVar;
        this.O = i;
        this.h = eVar;
        this.f = l4bVar;
        l4bVar.r.add(this);
        sz3 sz3Var = new sz3(this, context, f6cVar, i);
        this.a = sz3Var;
        sz3Var.setImeOptions(268435456);
        sz3Var.setInputType(sz3Var.getInputType() | 16384);
        sz3Var.setFocusable(sz3Var.isEnabled());
        sz3Var.setCursorSize(cm.M(20.0f));
        sz3Var.setCursorWidth(1.5f);
        int i4 = j6c.A6;
        m7c.l(sz3Var, 30, i4, f6cVar);
        if (i == 0) {
            sz3Var.setTextSize(1, 18.0f);
            sz3Var.setMaxLines(4);
            if (on6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            sz3Var.setGravity(i2 | 16);
            sz3Var.setBackground(null);
            m7c.F(sz3Var, j6c.e6, j6c.f6, j6c.j7, f6cVar);
            m7c.D(sz3Var, j6c.B6, f6cVar);
            m7c.X(sz3Var, i4, f6cVar);
            m7c.l(sz3Var, 36, j6c.gg, f6cVar);
            if (on6.a0) {
                i3 = cm.M(40.0f);
            } else {
                i3 = 0;
            }
            if (on6.a0) {
                M = 0;
            } else {
                M = cm.M(40.0f);
            }
            sz3Var.setPadding(i3, 0, M, cm.M(11.0f));
            boolean z2 = on6.a0;
            if (z2) {
                f = 11.0f;
            } else {
                f = 0.0f;
            }
            if (z2) {
                f2 = 0.0f;
            } else {
                f2 = 11.0f;
            }
            addView(sz3Var, zdf.d(-1, -2.0f, 19, f, 1.0f, f2, 0.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                sz3Var.setTextSize(1, 18.0f);
                sz3Var.setMaxLines(4);
                sz3Var.setGravity(19);
                m7c.D(sz3Var, j6c.n5, f6cVar);
                m7c.X(sz3Var, j6c.d5, f6cVar);
                sz3Var.setBackground(null);
                sz3Var.setPadding(0, cm.M(11.0f), 0, cm.M(12.0f));
                addView(sz3Var, zdf.d(-1, -1.0f, 19, 14.0f, 0.0f, 48.0f, 0.0f));
            } else {
                sz3Var.setTextSize(1, 18.0f);
                sz3Var.setMaxLines(4);
                sz3Var.setGravity(19);
                m7c.D(sz3Var, j6c.n5, f6cVar);
                m7c.X(sz3Var, j6c.d5, f6cVar);
                sz3Var.setBackground(null);
                sz3Var.setPadding(0, cm.M(11.0f), 0, cm.M(12.0f));
                addView(sz3Var, zdf.d(-1, -1.0f, 19, 48.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            sz3Var.setTextSize(1, 16.0f);
            sz3Var.setMaxLines(8);
            sz3Var.setGravity(19);
            sz3Var.setAllowTextEntitiesIntersection(true);
            sz3Var.setHintTextColor(-1929379841);
            sz3Var.setTextColor(-1);
            sz3Var.setCursorColor(-1);
            sz3Var.setBackground(null);
            sz3Var.setClipToPadding(false);
            sz3Var.setPadding(0, cm.M(9.0f), 0, cm.M(9.0f));
            sz3Var.setHandlesColor(-1);
            sz3Var.setHighlightColor(822083583);
            sz3Var.setLinkTextColor(-12147733);
            sz3Var.H = -1;
            sz3Var.setTextIsSelectable(true);
            setClipChildren(false);
            setClipToPadding(false);
            addView(sz3Var, zdf.d(-1, -1.0f, 19, 40.0f, 0.0f, 24.0f, 0.0f));
        }
        d61 d61Var = new d61(this, context);
        this.b = d61Var;
        d61Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        xq9 xq9Var = new xq9(context);
        this.c = xq9Var;
        d61Var.setImageDrawable(xq9Var);
        if (i == 0) {
            m7c.x(this, xq9Var, j6c.Ie, f6cVar, PorterDuff.Mode.MULTIPLY);
            xq9Var.a(2131232774, false);
            addView(d61Var, zdf.d(48, 48.0f, (on6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 0.0f, 5.0f));
        } else if (i != 2 && i != 3) {
            if (i == 4) {
                m7c.x(this, xq9Var, j6c.Ie, f6cVar, PorterDuff.Mode.MULTIPLY);
                xq9Var.a(2131231521, false);
                addView(d61Var, zdf.d(48, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
            } else if (i == 5) {
                m7c.x(this, xq9Var, j6c.Z6, f6cVar, PorterDuff.Mode.MULTIPLY);
                xq9Var.a(2131231521, false);
                addView(d61Var, zdf.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            } else {
                m7c.x(this, xq9Var, j6c.Ie, f6cVar, PorterDuff.Mode.MULTIPLY);
                xq9Var.a(2131231521, false);
                addView(d61Var, zdf.d(48, 48.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            xq9Var.setColorFilter(new PorterDuffColorFilter(-1929379841, PorterDuff.Mode.MULTIPLY));
            xq9Var.a(2131231521, false);
            addView(d61Var, zdf.d(40, 40.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i5 = j6c.c6;
        w2a c0 = j6c.c0(j6c.u0(i5, f6cVar), 1, -1);
        i7c M2 = m7c.M(i5);
        d61Var.setBackground(c0);
        m7c.j(d61Var, c0, null, M2, f6cVar);
        d61Var.setOnClickListener(new b0(this, l4bVar, f6cVar, (byte) 28));
        d61Var.setContentDescription(on6.M0(2131751155, null));
    }

    public final void A(int i, int i2) {
        this.a.setSelection(i, i2);
    }

    public final void B(int i) {
        int i2;
        int i3;
        xq9 xq9Var = this.c;
        if (i == 1) {
            tz3 tz3Var = this.d;
            if (tz3Var != null) {
                tz3Var.getVisibility();
            }
            g();
            this.d.setVisibility(0);
            this.e = true;
            this.b0 = 1.0f;
            tz3 tz3Var2 = this.d;
            xz3 xz3Var = this.T;
            if (xz3Var != null) {
                i3 = ((sud) xz3Var).G(this.y);
            } else {
                if (this.r <= 0) {
                    if (cm.R1()) {
                        this.r = cm.M(150.0f);
                    } else {
                        this.r = ep7.d1().getInt("kbd_height", cm.M(200.0f));
                    }
                }
                int i4 = this.s;
                if (i4 <= 0) {
                    if (cm.R1()) {
                        i4 = cm.M(150.0f);
                        this.s = i4;
                    } else {
                        i4 = ep7.d1().getInt("kbd_height_land3", cm.M(200.0f));
                        this.s = i4;
                    }
                }
                Point point = cm.q;
                if (point.x <= point.y) {
                    i4 = this.r;
                }
                if (this.N) {
                    i2 = cm.n;
                } else {
                    i2 = 0;
                }
                i3 = i4 + i2;
                if (this.y) {
                    i3 = Math.min(cm.M(200.0f) + i3, point.y);
                }
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tz3Var2.getLayoutParams();
            layoutParams.height = i3;
            tz3Var2.setLayoutParams(layoutParams);
            if (this.T != null && (!this.d.isLaidOut() || this.d.getHeight() <= 0)) {
                d();
                this.W = 0;
                ?? r5 = new ViewTreeObserver.OnPreDrawListener() {
                    @Override
                    public final boolean onPreDraw() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz3.onPreDraw():boolean");
                    }
                };
                final ViewTreeObserver.OnPreDrawListener[] onPreDrawListenerArr = {r5};
                this.U = r5;
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                this.V = viewTreeObserver;
                viewTreeObserver.addOnPreDrawListener(this.U);
            } else if (this.T != null || (!cm.E && !cm.R1())) {
                d();
                l();
            }
            l4b l4bVar = this.f;
            if (l4bVar != null) {
                this.x = i3;
                l4bVar.requestLayout();
                xq9Var.a(2131231513, true);
                y();
            }
            r();
            xz3 xz3Var2 = this.T;
            tz3 tz3Var3 = this.d;
            if (xz3Var2 != null) {
                tz3Var3.setAlpha(1.0f);
                this.b0 = 1.0f;
                return;
            }
            tz3Var3.setAlpha(1.0f);
            this.b0 = 1.0f;
            c();
            return;
        }
        d();
        if (this.b != null) {
            if (this.O == 0) {
                xq9Var.a(2131232774, true);
            } else {
                xq9Var.a(2131231521, true);
            }
        }
        if (this.d != null) {
            this.e = false;
            r();
            if (this.T == null && (cm.D || cm.E)) {
                this.d.setVisibility(8);
                this.b0 = 0.0f;
            }
        }
        l4b l4bVar2 = this.f;
        if (l4bVar2 != null) {
            if (i == 0) {
                this.x = 0;
                this.b0 = 0.0f;
            }
            l4bVar2.requestLayout();
            y();
        }
    }

    @Override
    public final void Q(int i, boolean z) {
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (this.T == null && i > cm.M(50.0f) && ((this.w || (i6 = this.O) == 2 || i6 == 3) && !cm.E && !cm.R1())) {
            if (z) {
                this.s = i;
                ep7.d1().edit().putInt("kbd_height_land3", this.s).commit();
            } else {
                this.r = i;
                ep7.d1().edit().putInt("kbd_height", this.r).commit();
            }
        }
        boolean z3 = false;
        if (this.e) {
            xz3 xz3Var = this.T;
            if (xz3Var != null) {
                i4 = ((sud) xz3Var).G(this.y);
            } else {
                if (z) {
                    i2 = this.s;
                } else {
                    i2 = this.r;
                }
                if (this.N) {
                    i3 = cm.n;
                } else {
                    i3 = 0;
                }
                i4 = i2 + i3;
                if (this.y) {
                    i4 = Math.min(cm.M(200.0f) + i4, cm.q.y);
                }
            }
            if (this.T != null) {
                i5 = -1;
            } else {
                i5 = cm.q.x;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams.width != i5 || layoutParams.height != i4) {
                layoutParams.width = i5;
                layoutParams.height = i4;
                this.d.setLayoutParams(layoutParams);
                l4b l4bVar = this.f;
                if (l4bVar != null) {
                    this.x = layoutParams.height;
                    l4bVar.requestLayout();
                    y();
                    if (this.e0 != this.y) {
                        r();
                    }
                }
            }
        }
        this.e0 = this.y;
        if (this.T != null) {
            y();
            return;
        }
        int i7 = this.K;
        boolean z4 = true;
        sz3 sz3Var = this.a;
        if (i7 == i && this.L == z) {
            if (b()) {
                if (sz3Var.isFocused() && i > 0) {
                    z3 = true;
                }
                this.w = z3;
            }
            y();
            return;
        }
        this.K = i;
        this.L = z;
        boolean z5 = this.w;
        if (!sz3Var.isFocused() || i <= 0) {
            z4 = false;
        }
        this.w = z4;
        if (z4 && this.e) {
            B(0);
        }
        if (this.x != 0 && !(z2 = this.w) && z2 != z5 && !this.e) {
            this.x = 0;
            this.f.requestLayout();
        }
        if (this.w && this.Q) {
            this.Q = false;
            cm.r(this.S);
        }
        y();
    }

    public boolean a() {
        int i = this.O;
        if (i != 2 && i != 3 && i != 5) {
            return false;
        }
        return true;
    }

    public boolean b() {
        return this instanceof wi5;
    }

    public final void d() {
        if (this.U != null) {
            ViewTreeObserver viewTreeObserver = this.V;
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                this.V.removeOnPreDrawListener(this.U);
            }
            this.U = null;
            this.V = null;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            tz3 tz3Var = this.d;
            if (tz3Var != null) {
                tz3Var.T.m1();
            }
            sz3 sz3Var = this.a;
            if (sz3Var != null) {
                int currentTextColor = sz3Var.getCurrentTextColor();
                sz3Var.setTextColor(-1);
                sz3Var.setTextColor(currentTextColor);
            }
        }
    }

    public final void e() {
        if (this.T != null && this.Q) {
            this.Q = false;
            cm.r(this.c0);
            cm.r(this.S);
        }
    }

    public void g() {
        boolean z;
        tz3 tz3Var = this.d;
        if (tz3Var != null && tz3Var.g1 != ztc.w0) {
            this.f.removeView(tz3Var);
            tz3Var = null;
            this.d = null;
        }
        if (tz3Var != null) {
            return;
        }
        Context context = getContext();
        boolean b = b();
        int i = this.O;
        if (i != 2 && i != 3 && i != 5) {
            z = true;
        } else {
            z = false;
        }
        tz3 tz3Var2 = new tz3(this, this.h, this.M, context, b, z, this.P, this.d0);
        this.d = tz3Var2;
        tz3Var2.c = this.f0;
        tz3Var2.Y0 = this.a0;
        tz3Var2.setVisibility(8);
        this.b0 = 0.0f;
        if (cm.R1()) {
            this.d.setForseMultiwindowLayout(true);
        }
        this.d.setDelegate(new vz3(this));
        this.f.addView(this.d);
    }

    public lz3 getEditText() {
        return this.a;
    }

    public View getEmojiButton() {
        return this.b;
    }

    public int getEmojiPadding() {
        return this.x;
    }

    public float getEmojiPaddingShown() {
        return this.b0;
    }

    public i84 getEmojiView() {
        return this.d;
    }

    public int getKeyboardHeight() {
        int i;
        int i2;
        xz3 xz3Var = this.T;
        if (xz3Var != null) {
            return ((sud) xz3Var).G(this.y);
        }
        Point point = cm.q;
        if (point.x > point.y) {
            i = this.s;
        } else {
            i = this.r;
        }
        if (this.N) {
            i2 = cm.n;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        if (this.y) {
            return Math.min(cm.M(200.0f) + i3, point.y);
        }
        return i3;
    }

    public Editable getText() {
        return this.a.getText();
    }

    public int i() {
        return rm.f();
    }

    public final void k() {
        tz3 tz3Var;
        if (!this.e && (tz3Var = this.d) != null && tz3Var.getVisibility() != 8) {
            this.d.setVisibility(8);
            this.b0 = 0.0f;
        }
        this.x = 0;
        boolean z = this.y;
        this.y = false;
        if (z) {
            tz3 tz3Var2 = this.d;
            if (tz3Var2 != null) {
                tz3Var2.r(false);
            }
            C();
        }
    }

    public final void l() {
        xz3 xz3Var = this.T;
        sz3 sz3Var = this.a;
        if (xz3Var != null) {
            ((d42) ((sud) xz3Var).b).j(sz3Var);
        } else {
            cm.w1(sz3Var);
        }
    }

    public final void m(boolean z) {
        if (this.e) {
            B(0);
        }
        if (z && this.T == null) {
            tz3 tz3Var = this.d;
            if (tz3Var != null && tz3Var.getVisibility() == 0 && !this.Q) {
                int measuredHeight = this.d.getMeasuredHeight();
                if (this.d.getParent() instanceof ViewGroup) {
                    measuredHeight += ((ViewGroup) this.d.getParent()).getHeight() - this.d.getBottom();
                }
                this.b0 = 1.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, measuredHeight);
                ofFloat.addUpdateListener(new zy0(this, measuredHeight, (byte) 1));
                this.R = true;
                ofFloat.addListener(new bk2(this, (byte) 17));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
            } else {
                k();
            }
        }
        boolean z2 = this.y;
        this.y = false;
        if (z2) {
            tz3 tz3Var2 = this.d;
            if (tz3Var2 != null) {
                tz3Var2.r(false);
            }
            C();
        }
    }

    public final boolean n(View view) {
        if (view == this.d) {
            return true;
        }
        return false;
    }

    public final boolean o() {
        tz3 tz3Var = this.d;
        if (tz3Var != null && tz3Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.e().b(this, v18.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        e();
        v18.e().n(this, v18.n4);
    }

    public final int p() {
        return this.a.length();
    }

    public final void q() {
        this.H = true;
        tz3 tz3Var = this.d;
        if (tz3Var != null) {
            tz3Var.z();
        }
        l4b l4bVar = this.f;
        if (l4bVar != null) {
            l4bVar.r.remove(this);
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        if (this.T != null) {
            boolean z4 = this.w;
            if (this.a.isFocused() && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.w = z2;
            if (z2 && this.e) {
                B(0);
            }
            if (this.x != 0 && !(z3 = this.w) && z3 != z4 && !this.e) {
                this.x = 0;
                l4b l4bVar = this.f;
                if (l4bVar != null) {
                    l4bVar.requestLayout();
                }
            }
            if (this.w) {
                e();
            }
            if (this.f != null) {
                y();
            }
        }
    }

    public void setEmojiViewCacheType(int i) {
        this.f0 = i;
        tz3 tz3Var = this.d;
        if (tz3Var != null) {
            tz3Var.c = i;
        }
    }

    @Override
    public void setEnabled(boolean z) {
        int i;
        float f;
        int i2;
        int M;
        sz3 sz3Var = this.a;
        sz3Var.setEnabled(z);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.b.setVisibility(i);
        if (this.O == 0) {
            f = 11.0f;
        } else {
            f = 8.0f;
        }
        int M2 = cm.M(f);
        if (z) {
            if (on6.a0) {
                i2 = cm.M(40.0f);
            } else {
                i2 = 0;
            }
            if (on6.a0) {
                M = 0;
            } else {
                M = cm.M(40.0f);
            }
            sz3Var.setPadding(i2, 0, M, M2);
            return;
        }
        sz3Var.setPadding(0, 0, 0, M2);
    }

    public void setFilters(InputFilter[] inputFilterArr) {
        this.a.setFilters(inputFilterArr);
    }

    @Override
    public void setFocusable(boolean z) {
        this.a.setFocusable(z);
    }

    public void setHint(CharSequence charSequence) {
        this.a.setHint(charSequence);
    }

    public void setKeyboardHost(xz3 xz3Var) {
        this.T = xz3Var;
    }

    public void setMaxLines(int i) {
        this.a.setMaxLines(i);
    }

    public void setSelection(int i) {
        this.a.setSelection(i);
    }

    public void setSizeNotifierLayout(l4b l4bVar) {
        l4b l4bVar2 = this.f;
        if (l4bVar2 != null) {
            l4bVar2.r.remove(this);
        }
        this.f = l4bVar;
        l4bVar.r.add(this);
    }

    public void setSuggestionsEnabled(boolean z) {
        int i;
        sz3 sz3Var = this.a;
        int inputType = sz3Var.getInputType();
        if (!z) {
            i = inputType | 524288;
        } else {
            i = inputType & (-524289);
        }
        if (sz3Var.getInputType() != i) {
            sz3Var.setInputType(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public final void u() {
        this.I = true;
        l();
    }

    public final void v() {
        this.I = false;
        if (this.J) {
            this.J = false;
            sz3 sz3Var = this.a;
            sz3Var.requestFocus();
            xz3 xz3Var = this.T;
            if (xz3Var != null) {
                ((d42) ((sud) xz3Var).b).v(sz3Var);
            } else {
                cm.H3(sz3Var);
            }
            if (!cm.D && !this.w && !cm.E && !cm.R1()) {
                this.Q = true;
                x();
                rz3 rz3Var = this.S;
                cm.r(rz3Var);
                cm.g3(rz3Var, 100L);
            }
        }
    }

    public boolean w(int i) {
        return true;
    }

    public final void y() {
        this.f.getHeight();
    }

    public final void z() {
        int i;
        x();
        boolean z = false;
        if (!cm.D && !this.I) {
            i = 2;
        } else {
            i = 0;
        }
        B(i);
        sz3 sz3Var = this.a;
        sz3Var.requestFocus();
        xz3 xz3Var = this.T;
        if (xz3Var != null) {
            ((d42) ((sud) xz3Var).b).v(sz3Var);
        } else {
            cm.H3(sz3Var);
        }
        if (this.I) {
            this.J = true;
            return;
        }
        xz3 xz3Var2 = this.T;
        rz3 rz3Var = this.S;
        if (xz3Var2 != null) {
            if (sz3Var.isFocused() && ((d42) ((sud) this.T).b).J) {
                z = true;
            }
            this.w = z;
            if (!cm.D && !z) {
                this.Q = true;
                pi3 pi3Var = this.c0;
                cm.r(pi3Var);
                cm.g3(pi3Var, 1500L);
                if (!cm.E && !cm.R1()) {
                    cm.r(rz3Var);
                    cm.g3(rz3Var, 100L);
                }
            }
        } else if (!cm.D && !this.w && !cm.E && !cm.R1()) {
            this.Q = true;
            cm.r(rz3Var);
            cm.g3(rz3Var, 100L);
        }
    }

    public void C() {
    }

    public void c() {
    }

    public void f() {
    }

    public void r() {
    }

    public void x() {
    }

    public void setDelegate(wz3 wz3Var) {
    }

    public void h(Canvas canvas, tz3 tz3Var) {
    }

    public void j(ActionMode actionMode, Menu menu) {
    }

    public void t(int i, int i2) {
    }

    public yz3(Context context, f01 f01Var, ic2 ic2Var) {
        this(context, f01Var, ic2Var, 0, false, null);
    }
}
