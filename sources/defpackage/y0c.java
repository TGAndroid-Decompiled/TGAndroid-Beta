package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class y0c extends e {
    public ValueAnimator E;
    public float F;
    public RadialProgressView G;
    public int H;
    public final int I;
    public final mqa J;
    public final h79 K;
    public final dxb L;
    public PorterDuffColorFilter M;
    public int N;
    public int O;
    public boolean P;
    public ra9 a;
    public ra9 b;
    public TextView c;
    public v0c d;
    public x0c e;
    public final ArrayList f;
    public final ArrayList h;
    public xu8 n;
    public n34 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public z0c y;

    public y0c(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.I = hl.M(64.0f);
        this.J = new mqa(this, (byte) 8);
        this.K = new h79(this, (byte) 23);
        this.L = new dxb(this, (byte) 1);
        this.arguments = uv6.j(i, "type");
    }

    public final void Y() {
        int w0;
        if (this.c != null && ((w0 = xrb.w0(null, xrb.Fi, false)) != this.O || this.P != xrb.I.o())) {
            this.P = xrb.I.o();
            this.O = w0;
            xrb.F1(this.c.getBackground(), w0, false);
            xrb.F1(this.c.getBackground(), prb.b(w0), true);
        }
        RadialProgressView radialProgressView = this.G;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(xrb.w0(null, xrb.h6, false));
        }
    }

    public final void Z() {
        try {
            if (this.a != null) {
                int w0 = xrb.w0(null, xrb.b7, false);
                if (this.M == null || this.N != w0) {
                    this.N = w0;
                    this.M = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof kga) && (childAt.getBackground() instanceof jn2)) {
                        xrb.z1(childAt.getBackground(), xrb.w0(null, xrb.a7, false), false);
                        Drawable drawable = ((jn2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.M);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.p7));
        hashSet.add(Integer.valueOf(xrb.Hi));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.a7));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.g9));
        hashSet.add(Integer.valueOf(xrb.m9));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.H = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(xd6.M0(2131748724, null));
        this.actionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 22));
        r7 a = this.actionBar.t().a(0, 2131232505);
        a.N();
        a.I = new t0c(this);
        a.setContentDescription(xd6.M0(2131745556, null));
        a.setSearchFieldHint(xd6.M0(2131745556, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ra9 ra9Var = new ra9(context, null);
        this.a = ra9Var;
        ra9Var.setLayoutManager(new e76());
        ra9 ra9Var2 = this.a;
        v0c v0cVar = new v0c(this);
        this.d = v0cVar;
        ra9Var2.setAdapter(v0cVar);
        this.a.setClipToPadding(false);
        ra9 ra9Var3 = this.a;
        h79 h79Var = this.K;
        ra9Var3.setOnItemClickListener(h79Var);
        ra9 ra9Var4 = this.a;
        dxb dxbVar = this.L;
        ra9Var4.setOnItemLongClickListener(dxbVar);
        ra9 ra9Var5 = new ra9(context, null);
        this.b = ra9Var5;
        ra9Var5.setLayoutManager(new e76());
        ra9 ra9Var6 = this.b;
        x0c x0cVar = new x0c(this);
        this.e = x0cVar;
        ra9Var6.setAdapter(x0cVar);
        this.b.setOnItemClickListener(h79Var);
        this.b.setOnItemLongClickListener(dxbVar);
        this.b.setOnScrollListener(new c8b(this, (byte) 4));
        n34 n34Var = new n34(context, null);
        this.r = n34Var;
        n34Var.setShowAtCenter(true);
        this.r.setText(xd6.M0(2131747890, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G = radialProgressView;
        frameLayout.addView(radialProgressView, rwe.c(-2.0f, -2));
        this.d.E();
        this.G.setVisibility(8);
        frameLayout.addView(this.a);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.addView(this.b);
        this.s.addView(this.r);
        this.s.setVisibility(8);
        frameLayout.addView(this.s);
        this.d.f();
        this.F = 0.0f;
        hl.e3(this.J, 500L);
        getConnectionsManager().sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new pt9(this, (byte) 14));
        View view = this.fragmentView;
        int i = xrb.d6;
        vsb.h(i, null, view);
        xu8 xu8Var = new xu8(context, (byte) 17);
        this.n = xu8Var;
        xu8Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        vsb.X(textView, xrb.Ji, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(hl.o());
        this.c.setBackground(prb.f(xrb.Fi, 4.0f));
        frameLayout.addView(this.n, rwe.e(-1, 64, 80));
        vsb.h(i, null, this.n);
        this.n.addView(this.c, rwe.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new iwa(this, (byte) 20));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        t00 t00Var = new t00(this, (byte) 23);
        arrayList.add(new xsb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.C8));
        arrayList.add(new xsb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.D8));
        int i = xrb.Ri;
        arrayList.add(new xsb(this.a, 4, new Class[]{df5.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, i));
        int i2 = xrb.i7;
        arrayList.add(new xsb(this.a, 4, new Class[]{df5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i2));
        int i3 = xrb.j7;
        arrayList.add(new xsb(this.a, 4, new Class[]{df5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i3));
        int i4 = xrb.k7;
        arrayList.add(new xsb(this.a, 4, new Class[]{df5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i4));
        arrayList.add(new xsb(this.b, 4, new Class[]{df5.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.b, 4, new Class[]{df5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.b, 4, new Class[]{df5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i3));
        arrayList.add(new xsb(this.b, 4, new Class[]{df5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i4));
        arrayList.add(new xsb(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.c7));
        arrayList.add(new xsb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, xrb.Fi));
        arrayList.add(new xsb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, xrb.Hi));
        return arrayList;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            Y();
            Z();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
