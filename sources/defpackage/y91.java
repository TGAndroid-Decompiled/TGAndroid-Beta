package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class y91 extends e implements qv7 {
    public long E;
    public boolean F;
    public boolean G;
    public boolean H;
    public pe0 I;
    public int J;
    public int K;
    public int L;
    public js M;
    public c09 N;
    public gw1 O;
    public xm5 P;
    public int Q;
    public int R;
    public ValueAnimator S;
    public final SparseArray T;
    public boolean U;
    public int V;
    public int W;
    public int X;
    public final byte Y;
    public boolean Z;
    public m91 a;
    public final int a0;
    public cv b;
    public final int b0;
    public qb6 c;
    public p91 c0;
    public final TextPaint d;
    public int d0;
    public final TextPaint e;
    public boolean e0;
    public final TextPaint f;
    public int f0;
    public xfb g0;
    public TextView h;
    public ekd h0;
    public int i0;
    public mh0 j0;
    public n91 k0;
    public View l0;
    private Path m0;
    public TextView n;
    public final fza n0;
    public int o0;
    public boolean p0;
    public int q0;
    public final Paint r;
    public int r0;
    public final Paint s;
    public int s0;
    public wb w;
    public final Paint x;
    public long y;

    public y91(int i, int i2, Bundle bundle) {
        super(bundle);
        this.d = new TextPaint(1);
        this.e = new TextPaint(1);
        this.f = new TextPaint(1);
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.x = new Paint(1);
        this.T = new SparseArray();
        this.V = 0;
        this.m0 = new Path();
        this.n0 = new fza();
        this.Y = i;
        if (i2 != 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(i2 * 1000);
            this.a0 = calendar.get(1);
            this.b0 = calendar.get(2);
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(bm.M(2.0f));
    }

    public static ir5 m0(y91 y91Var) {
        return y91Var.parentLayout;
    }

    public static ir5 n0(y91 y91Var) {
        return y91Var.parentLayout;
    }

    public static ir5 o0(y91 y91Var) {
        return y91Var.parentLayout;
    }

    public static ir5 p0(y91 y91Var) {
        return y91Var.parentLayout;
    }

    public static ir5 q0(y91 y91Var) {
        return y91Var.parentLayout;
    }

    public static ir5 r0(y91 y91Var) {
        return y91Var.parentLayout;
    }

    public final void A0() {
        this.e.setColor(-1);
        int i = gyb.A6;
        this.d.setColor(gyb.v0(null, i, false));
        this.f.setColor(gyb.v0(null, i, false));
        this.I.a(gyb.v0(null, i, false));
    }

    public final void B0() {
        this.F = this.g0.k();
        Calendar calendar = Calendar.getInstance();
        SparseArray sparseArray = this.T;
        sparseArray.clear();
        this.d0 = Integer.MAX_VALUE;
        for (int i = 0; i < this.g0.i.size(); i++) {
            db7 db7Var = (db7) this.g0.i.get(i);
            this.d0 = Math.min(this.d0, db7Var.k.date);
            calendar.setTimeInMillis(db7Var.k.date * 1000);
            int i2 = calendar.get(2) + (calendar.get(1) * 100);
            SparseArray sparseArray2 = (SparseArray) sparseArray.get(i2);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray();
                sparseArray.put(i2, sparseArray2);
            }
            int i3 = calendar.get(5) - 1;
            w91 w91Var = (w91) sparseArray2.get(i3);
            if (w91Var == null) {
                w91Var = new w91();
                w91Var.b = new ArrayList();
            }
            w91Var.b.add(Integer.valueOf(db7Var.f1()));
            w91Var.a = db7Var;
            w91Var.h = (int) (calendar.getTimeInMillis() / 1000);
            sparseArray2.put(i3, w91Var);
            int i4 = this.X;
            if (i2 < i4 || i4 == 0) {
                this.X = i2;
            }
        }
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        for (int i5 = this.d0; i5 < currentTimeMillis; i5 += 86400) {
            calendar.setTimeInMillis(i5 * 1000);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            calendar.set(14, 0);
            int i6 = calendar.get(2) + (calendar.get(1) * 100);
            SparseArray sparseArray3 = (SparseArray) sparseArray.get(i6);
            if (sparseArray3 == null) {
                sparseArray3 = new SparseArray();
                sparseArray.put(i6, sparseArray3);
            }
            int i7 = calendar.get(5) - 1;
            if (sparseArray3.get(i7, null) == null) {
                w91 w91Var2 = new w91();
                w91Var2.g = false;
                w91Var2.h = (int) (calendar.getTimeInMillis() / 1000);
                sparseArray3.put(i7, w91Var2);
            }
        }
        this.U = this.g0.r;
        if (this.Z) {
            this.G = true;
        }
        this.b.invalidate();
        int timeInMillis = ((int) (((calendar.getTimeInMillis() / 1000) - this.d0) / 2629800)) + 1;
        this.M.m(0, this.L);
        int i8 = this.L;
        if (timeInMillis > i8) {
            this.M.p(i8 + 1, timeInMillis);
            this.L = timeInMillis;
        }
        if (this.U) {
            resumeDelayedFragmentAnimation();
        }
    }

    public final void C0(v91 v91Var, boolean z) {
        int i;
        int i2;
        if (this.Q != 0 && this.R != 0) {
            if (v91Var.n != null) {
                if (!z) {
                    SparseArray sparseArray = v91Var.x;
                    for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                        v91Var.a(sparseArray.keyAt(i3), 0, 0, false, false);
                    }
                }
                int i4 = v91Var.e;
                int i5 = -1;
                int i6 = -1;
                int i7 = 0;
                for (int i8 = 0; i8 < v91Var.d; i8++) {
                    w91 w91Var = (w91) v91Var.n.get(i8, null);
                    if (w91Var != null && (i2 = w91Var.h) >= this.Q && i2 <= this.R) {
                        if (i5 == -1) {
                            i5 = i4;
                        }
                        i6 = i4;
                    }
                    i4++;
                    if (i4 >= 7) {
                        if (i5 != -1 && i6 != -1) {
                            i = i7;
                            v91Var.a(i, i5, i6, true, z);
                        } else {
                            i = i7;
                            v91Var.a(i, 0, 0, false, z);
                        }
                        i7 = i + 1;
                        i5 = -1;
                        i6 = -1;
                        i4 = 0;
                    }
                }
                int i9 = i7;
                if (i5 != -1 && i6 != -1) {
                    v91Var.a(i9, i5, i6, true, z);
                    return;
                } else {
                    v91Var.a(i9, 0, 0, false, z);
                    return;
                }
            }
            return;
        }
        SparseArray sparseArray2 = v91Var.x;
        for (int i10 = 0; i10 < sparseArray2.size(); i10++) {
            v91Var.a(sparseArray2.keyAt(i10), 0, 0, false, z);
        }
    }

    public final void D0() {
        int abs;
        boolean z;
        String M0;
        TextView textView;
        xm5 xm5Var;
        if (!this.e0) {
            this.simpleActionBar.setTitle(ki6.M0(2131752617, null));
            this.I.c(true, 0.0f);
            return;
        }
        int i = this.Q;
        int i2 = this.R;
        if (i == i2 && i == 0) {
            abs = 0;
        } else {
            abs = (Math.abs(i - i2) / 86400) + 1;
        }
        boolean z2 = this.p0;
        int i3 = this.o0;
        if (abs == i3 && z2 == this.H) {
            return;
        }
        if (i3 > abs) {
            z = true;
        } else {
            z = false;
        }
        this.o0 = abs;
        boolean z3 = this.H;
        this.p0 = z3;
        float f = 1.0f;
        if (abs > 0) {
            M0 = ki6.G(abs, "Days", new Object[0]);
            this.I.c(true, 1.0f);
        } else if (z3) {
            M0 = ki6.M0(2131745294, null);
            this.I.c(true, 1.0f);
        } else {
            M0 = ki6.M0(2131752617, null);
            this.I.c(true, 0.0f);
        }
        String str = M0;
        if (abs > 1) {
            this.n.setText(ki6.a0("ClearHistoryForTheseDays", null, 2131752046, new Object[0]));
        } else if (abs > 0 || this.H) {
            this.n.setText(ki6.a0("ClearHistoryForThisDay", null, 2131752045, new Object[0]));
        }
        p91 p91Var = this.c0;
        if (abs <= 0 && !this.H) {
            textView = this.h;
        } else {
            textView = this.n;
        }
        p91Var.a(textView, true);
        eva evaVar = this.simpleActionBar;
        evaVar.getClass();
        f73 f73Var = f73.h;
        if (!evaVar.N()) {
            evaVar.setTitle(str);
        } else {
            evaVar.c.f(str, z, 150L, f73Var);
        }
        if ((!this.H || abs > 0) && (xm5Var = this.P) != null) {
            xm5Var.f(true);
        }
        if (abs <= 0 && !this.H) {
            if (this.h.getVisibility() == 8) {
                this.h.setAlpha(0.0f);
                this.h.setTranslationY(bm.M(20.0f));
            }
            this.h.setVisibility(0);
            this.h.animate().setListener(null).cancel();
            this.n.animate().setListener(null).cancel();
            this.h.animate().alpha(1.0f).translationY(0.0f).start();
            this.n.animate().alpha(0.0f).translationY(-bm.M(20.0f)).setDuration(150L).setListener(new gj4(this.n)).start();
            this.h.setEnabled(true);
            this.n.setEnabled(false);
            return;
        }
        if (this.n.getVisibility() == 8) {
            this.n.setAlpha(0.0f);
            this.n.setTranslationY(-bm.M(20.0f));
        }
        this.n.setVisibility(0);
        this.h.animate().setListener(null).cancel();
        this.n.animate().setListener(null).cancel();
        this.h.animate().alpha(0.0f).translationY(bm.M(20.0f)).setDuration(150L).setListener(new gj4(this.h)).start();
        ViewPropertyAnimator animate = this.n.animate();
        if (abs == 0) {
            f = 0.5f;
        }
        animate.alpha(f).translationY(0.0f).start();
        this.h.setEnabled(false);
        this.n.setEnabled(true);
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        float f;
        TextPaint textPaint = this.d;
        textPaint.setTextSize(bm.M(16.0f));
        Paint.Align align = Paint.Align.CENTER;
        textPaint.setTextAlign(align);
        TextPaint textPaint2 = this.f;
        textPaint2.setTextSize(bm.M(11.0f));
        textPaint2.setTextAlign(align);
        textPaint2.setTypeface(bm.o());
        TextPaint textPaint3 = this.e;
        textPaint3.setTextSize(bm.M(16.0f));
        textPaint3.setTypeface(bm.o());
        textPaint3.setTextAlign(align);
        m91 m91Var = new m91(this, context);
        this.a = m91Var;
        m91Var.setBackgroundColor(getThemedColor(gyb.U6));
        this.a.addView(this.simpleActionBar);
        this.simpleActionBar.setTitle(ki6.M0(2131752617, null));
        cv cvVar = new cv((byte) 4, context, this);
        this.b = cvVar;
        qb6 qb6Var = new qb6();
        this.c = qb6Var;
        cvVar.setLayoutManager(qb6Var);
        this.c.j1(true);
        cv cvVar2 = this.b;
        js jsVar = new js(this, (byte) 2);
        this.M = jsVar;
        cvVar2.setAdapter(jsVar);
        this.b.k(new y(this, (byte) 12));
        if (this.f0 == 0 && this.e0) {
            z = true;
        } else {
            z = false;
        }
        m91 m91Var2 = this.a;
        cv cvVar3 = this.b;
        if (z) {
            f = 48.0f;
        } else {
            f = 0.0f;
        }
        m91Var2.addView(cvVar3, l3f.d(-1, -1.0f, 0, 0.0f, 36.0f, 0.0f, f));
        n91 n91Var = new n91(this, context, new String[]{ki6.M0(2131752615, null), ki6.M0(2131752611, null), ki6.M0(2131752610, null), ki6.M0(2131752612, null), ki6.M0(2131752616, null), ki6.M0(2131752614, null), ki6.M0(2131752613, null)}, (byte) 0);
        this.k0 = n91Var;
        n91Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        n91 n91Var2 = this.k0;
        rm0 c = getBaseSimpleGlass().c.c(this.k0, null, false);
        c.q(u4e.l(this.resourceProvider));
        c.r(bm.M(9.66f));
        c.s(bm.M(18.0f));
        n91Var2.setBackground(c);
        this.k0.setTranslationY(oh0.h(0) - bm.M(9.66f));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 16));
        this.fragmentView = this.a;
        Calendar calendar = Calendar.getInstance();
        this.J = calendar.get(1);
        int i = calendar.get(2);
        this.K = i;
        int i2 = this.a0;
        if (i2 != 0) {
            int l = ds1.l(this.J, i2, 12, i) - this.b0;
            this.L = l + 1;
            this.c.g1(l, bm.M(120.0f));
        }
        if (this.L < 3) {
            this.L = 3;
        }
        pe0 pe0Var = new pe0(false);
        this.I = pe0Var;
        this.simpleActionBar.setBackButtonDrawable(pe0Var);
        this.I.c(false, 0.0f);
        y0();
        A0();
        textPaint3.setColor(-1);
        if (z) {
            this.c0 = new p91(this, context);
            TextView textView = new TextView(context);
            this.h = textView;
            textView.setGravity(17);
            this.h.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
            this.h.setSingleLine();
            this.h.setTextSize(1, 15.0f);
            this.h.setTypeface(bm.o());
            this.h.setOnClickListener(new View.OnClickListener(this) {
                public final y91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    switch (r2) {
                        case 0:
                            y91 y91Var = this.b;
                            y91Var.H = true;
                            y91Var.D0();
                            return;
                        default:
                            y91 y91Var2 = this.b;
                            int i3 = y91Var2.o0;
                            if (i3 == 0) {
                                if (y91Var2.P == null) {
                                    xm5 xm5Var = new xm5(y91Var2.a.getContext(), 3);
                                    xm5Var.q(true);
                                    xm5Var.h = bm.M(310.0f);
                                    xm5Var.d = 2300L;
                                    xm5Var.U = true;
                                    xm5Var.e = true;
                                    xm5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                                    xm5Var.v0 = -bm.M(10.0f);
                                    y91Var2.P = xm5Var;
                                    xm5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                                    y91Var2.P.l(y91Var2.getBaseSimpleGlass().c);
                                    y91Var2.a.addView(y91Var2.P, l3f.e(-1, 150, 55));
                                    y91Var2.P.u(ki6.M0(2131745293, null));
                                }
                                y91Var2.P.y(y91Var2.c0, true);
                                return;
                            }
                            dk.q(y91Var2, i3, y91Var2.getMessagesController().X1(Long.valueOf(y91Var2.y)), null, false, new bw9(y91Var2, (byte) 15), null);
                            return;
                    }
                }
            });
            this.h.setText(ki6.M0(2131745294, null));
            this.c0.addView(this.h, l3f.e(-2, 38, 17));
            TextView textView2 = new TextView(context);
            this.n = textView2;
            textView2.setGravity(17);
            this.n.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
            this.n.setSingleLine();
            this.n.setTextSize(1, 15.0f);
            this.n.setTypeface(bm.o());
            this.n.setOnClickListener(new View.OnClickListener(this) {
                public final y91 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    switch (r2) {
                        case 0:
                            y91 y91Var = this.b;
                            y91Var.H = true;
                            y91Var.D0();
                            return;
                        default:
                            y91 y91Var2 = this.b;
                            int i3 = y91Var2.o0;
                            if (i3 == 0) {
                                if (y91Var2.P == null) {
                                    xm5 xm5Var = new xm5(y91Var2.a.getContext(), 3);
                                    xm5Var.q(true);
                                    xm5Var.h = bm.M(310.0f);
                                    xm5Var.d = 2300L;
                                    xm5Var.U = true;
                                    xm5Var.e = true;
                                    xm5Var.n(11.0f, 6.0f, 11.0f, 7.0f);
                                    xm5Var.v0 = -bm.M(10.0f);
                                    y91Var2.P = xm5Var;
                                    xm5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                                    y91Var2.P.l(y91Var2.getBaseSimpleGlass().c);
                                    y91Var2.a.addView(y91Var2.P, l3f.e(-1, 150, 55));
                                    y91Var2.P.u(ki6.M0(2131745293, null));
                                }
                                y91Var2.P.y(y91Var2.c0, true);
                                return;
                            }
                            dk.q(y91Var2, i3, y91Var2.getMessagesController().X1(Long.valueOf(y91Var2.y)), null, false, new bw9(y91Var2, (byte) 15), null);
                            return;
                    }
                }
            });
            this.n.setVisibility(8);
            this.c0.addView(this.n, l3f.e(-2, 38, 17));
            this.a.addView(this.c0, l3f.e(-1, 50, 80));
            this.c0.a(this.h, false);
            int M = bm.M(19.0f);
            TextView textView3 = this.h;
            int i3 = gyb.mf;
            izb.R(textView3, gyb.V(hp2.o(gyb.v0(null, i3, false), 51), M, M), null, izb.g(i3, 51), null);
            TextView textView4 = this.n;
            int i4 = gyb.k7;
            izb.R(textView4, gyb.V(hp2.o(gyb.v0(null, i4, false), 51), M, M), null, izb.g(i4, 51), null);
            izb.X(this.h, i3, null);
            izb.X(this.n, i4, null);
        }
        View view = new View(context);
        this.l0 = view;
        this.a.addView(view, l3f.e(-1, 0, 48));
        this.l0.getLayoutParams().height = bm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.addView(this.k0, l3f.d(-1, 56.0f, 0, -4.0f, 0.0f, -4.0f, 0.0f));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.C5 && this.g0 == ((xfb) objArr[0])) {
            B0();
        }
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        int i = gyb.a;
        int i2 = gyb.a;
        int i3 = gyb.a;
        return super.getThemeDescriptions();
    }

    @Override
    public final boolean isLightStatusBar() {
        if (hp2.h(gyb.v0(null, gyb.X5, true)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.H) {
            if (z) {
                this.H = false;
                this.R = 0;
                this.Q = 0;
                D0();
                u0();
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        this.y = getArguments().getLong("dialog_id");
        this.E = getArguments().getLong("topic_id");
        int i = getArguments().getInt("type");
        this.f0 = i;
        if (i == 2) {
            this.g0 = oj7.s1(this.currentAccount).O1().z(0, -1, this.y, true);
        } else if (i == 3) {
            this.g0 = oj7.s1(this.currentAccount).O1().z(1, -1, this.y, true);
        }
        xfb xfbVar = this.g0;
        if (xfbVar != null) {
            this.h0 = new ekd(this);
        }
        if (this.y >= 0) {
            this.e0 = true;
        } else {
            this.e0 = false;
        }
        if (xfbVar != null) {
            uv7.f(this.currentAccount).b(this, uv7.C5);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.g0 != null) {
            uv7.f(this.currentAccount).n(this, uv7.C5);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0.getLayoutParams().height = bm.M(44.0f) + a.getCurrentActionBarHeight() + i2;
        this.k0.setTranslationY(oh0.h(i2) - bm.M(9.66f));
        w0(i2, i4);
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        if (this.actionBar != null && this.I != null && this.d != null && this.f != null && this.e != null) {
            int v0 = gyb.v0(null, gyb.X5, false);
            int v02 = gyb.v0(null, gyb.A6, false);
            int v03 = gyb.v0(null, gyb.c6, false);
            if (v0 != this.q0 || v02 != this.r0 || v03 != this.s0) {
                this.q0 = v0;
                this.r0 = v02;
                this.s0 = v03;
                A0();
            }
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        wb wbVar;
        if (z && (wbVar = this.w) != null && wbVar.getVisibility() == 0) {
            this.w.setVisibility(8);
            this.w.setBackground(null);
        }
    }

    @Override
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        wb wbVar = this.w;
        if (wbVar != null && wbVar.getVisibility() == 0) {
            wb wbVar2 = this.w;
            if (z) {
                wbVar2.setAlpha(1.0f - f);
            } else {
                wbVar2.setAlpha(f);
            }
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        this.Z = true;
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        this.l0.setBackground(this.simpleActionBar.getBackground());
        this.simpleActionBar.setBackground(null);
        xw5 xw5Var = this.mSystemInsets;
        w0(xw5Var.b, xw5Var.d);
    }

    public final void u0() {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.setInterpolator(f73.f);
        duration.addUpdateListener(new g0(this, (byte) 24));
        duration.addListener(new o91(this, (byte) 0));
        duration.start();
        this.S = duration;
        for (int i = 0; i < this.b.getChildCount(); i++) {
            C0((v91) this.b.getChildAt(i), true);
        }
        for (int i2 = 0; i2 < this.b.getCachedChildCount(); i2++) {
            v91 v91Var = (v91) this.b.R(i2);
            C0(v91Var, false);
            int i3 = this.Q;
            int i4 = this.R;
            int i5 = v91.E;
            v91Var.c(i3, i4);
            v91Var.b(1.0f);
        }
        for (int i6 = 0; i6 < this.b.getHiddenChildCount(); i6++) {
            v91 v91Var2 = (v91) this.b.Y(i6);
            C0(v91Var2, false);
            int i7 = this.Q;
            int i8 = this.R;
            int i9 = v91.E;
            v91Var2.c(i7, i8);
            v91Var2.b(1.0f);
        }
        for (int i10 = 0; i10 < this.b.getAttachedScrapChildCount(); i10++) {
            v91 v91Var3 = (v91) this.b.Q(i10);
            C0(v91Var3, false);
            int i11 = this.Q;
            int i12 = this.R;
            int i13 = v91.E;
            v91Var3.c(i11, i12);
            v91Var3.b(1.0f);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        if (!this.F && !this.U) {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < this.b.getChildCount(); i2++) {
                View childAt = this.b.getChildAt(i2);
                if (childAt instanceof v91) {
                    v91 v91Var = (v91) childAt;
                    int i3 = (v91Var.b * 100) + v91Var.c;
                    if (i3 < i) {
                        i = i3;
                    }
                }
            }
            int i4 = this.X;
            if ((i4 % 100) + ((i4 / 100) * 12) + 3 >= (i % 100) + ((i / 100) * 12)) {
                y0();
            }
        }
    }

    public final void w0(int i, int i2) {
        int i3;
        if (this.c0 != null) {
            i3 = bm.M(50.0f);
        } else {
            i3 = 0;
        }
        oh0.i(this.b, i, i2, bm.M(42.0f) + a.getCurrentActionBarHeight(), i3);
        p91 p91Var = this.c0;
        if (p91Var != null) {
            p91Var.setTranslationY((-i2) - bm.M(6.0f));
        }
    }

    public final void x0(TLRPC.TL_error tL_error, TLObject tLObject, Calendar calendar) {
        SparseArray sparseArray;
        long j;
        long j2;
        if (tL_error == null) {
            TLRPC.TL_messages_searchResultsCalendar tL_messages_searchResultsCalendar = (TLRPC.TL_messages_searchResultsCalendar) tLObject;
            int i = 0;
            while (true) {
                int size = tL_messages_searchResultsCalendar.periods.size();
                sparseArray = this.T;
                j = 1000;
                if (i >= size) {
                    break;
                }
                calendar.setTimeInMillis(tL_messages_searchResultsCalendar.periods.get(i).date * 1000);
                int i2 = calendar.get(2) + (calendar.get(1) * 100);
                SparseArray sparseArray2 = (SparseArray) sparseArray.get(i2);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    sparseArray.put(i2, sparseArray2);
                }
                w91 w91Var = new w91();
                w91Var.a = new db7(this.currentAccount, tL_messages_searchResultsCalendar.messages.get(i), false, false);
                w91Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i3 = this.V + tL_messages_searchResultsCalendar.periods.get(i).count;
                this.V = i3;
                w91Var.c = i3;
                int i4 = calendar.get(5) - 1;
                if (sparseArray2.get(i4, null) == null || !((w91) sparseArray2.get(i4, null)).g) {
                    sparseArray2.put(i4, w91Var);
                }
                int i5 = this.X;
                if (i2 < i5 || i5 == 0) {
                    this.X = i2;
                }
                i++;
            }
            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            int i6 = tL_messages_searchResultsCalendar.min_date;
            this.d0 = i6;
            while (true) {
                calendar.setTimeInMillis(i6 * j);
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                j2 = j;
                if (calendar.getTimeInMillis() / j > currentTimeMillis) {
                    break;
                }
                int i7 = calendar.get(2) + (calendar.get(1) * 100);
                SparseArray sparseArray3 = (SparseArray) sparseArray.get(i7);
                if (sparseArray3 == null) {
                    sparseArray3 = new SparseArray();
                    sparseArray.put(i7, sparseArray3);
                }
                int i8 = calendar.get(5) - 1;
                if (sparseArray3.get(i8, null) == null) {
                    w91 w91Var2 = new w91();
                    w91Var2.g = false;
                    w91Var2.h = (int) (calendar.getTimeInMillis() / j2);
                    sparseArray3.put(i8, w91Var2);
                }
                i6 += 86400;
                j = j2;
            }
            this.F = false;
            if (!tL_messages_searchResultsCalendar.messages.isEmpty()) {
                this.W = ((TLRPC.Message) o40.h(1, tL_messages_searchResultsCalendar.messages)).id;
                this.U = false;
                v0();
            } else {
                this.U = true;
            }
            if (this.Z) {
                this.G = true;
            }
            this.b.invalidate();
            int timeInMillis = ((int) (((calendar.getTimeInMillis() / j2) - tL_messages_searchResultsCalendar.min_date) / 2629800)) + 1;
            this.M.m(0, this.L);
            int i9 = this.L;
            if (timeInMillis > i9) {
                this.M.p(i9 + 1, timeInMillis);
                this.L = timeInMillis;
            }
            if (this.U) {
                resumeDelayedFragmentAnimation();
            }
        }
    }

    public final void y0() {
        if (!this.F && !this.U) {
            if (this.g0 != null) {
                B0();
                this.g0.p(100, false);
                this.F = this.g0.k();
                return;
            }
            this.F = true;
            TLRPC.TL_messages_getSearchResultsCalendar tL_messages_getSearchResultsCalendar = new TLRPC.TL_messages_getSearchResultsCalendar();
            byte b = this.Y;
            if (b == 1) {
                tL_messages_getSearchResultsCalendar.filter = new TLRPC.TL_inputMessagesFilterPhotos();
            } else if (b == 2) {
                tL_messages_getSearchResultsCalendar.filter = new TLRPC.TL_inputMessagesFilterVideo();
            } else {
                tL_messages_getSearchResultsCalendar.filter = new TLRPC.TL_inputMessagesFilterPhotoVideo();
            }
            tL_messages_getSearchResultsCalendar.peer = getMessagesController().j1(this.y);
            if (this.E != 0 && this.y == getUserConfig().e()) {
                tL_messages_getSearchResultsCalendar.flags |= 4;
                tL_messages_getSearchResultsCalendar.saved_peer_id = getMessagesController().j1(this.E);
            }
            tL_messages_getSearchResultsCalendar.offset_id = this.W;
            Calendar calendar = Calendar.getInstance();
            this.b.setItemAnimator(null);
            getConnectionsManager().sendRequest(tL_messages_getSearchResultsCalendar, new km(this, calendar, (byte) 9));
        }
    }

    public final void z0() {
        if (this.w == null) {
            return;
        }
        int measuredWidth = (int) (this.parentLayout.getView().getMeasuredWidth() / 6.0f);
        int measuredHeight = (int) (this.parentLayout.getView().getMeasuredHeight() / 6.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.16666667f, 0.16666667f);
        this.parentLayout.getView().draw(canvas);
        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / 180));
        this.w.setBackground(new BitmapDrawable(createBitmap));
        this.w.setAlpha(0.0f);
        this.w.setVisibility(0);
    }
}
