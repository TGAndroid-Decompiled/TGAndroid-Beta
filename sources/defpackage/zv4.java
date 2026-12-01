package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
public abstract class zv4 extends FrameLayout implements jr7 {
    public static final ir6 m0 = new ir6();
    public final TextView E;
    public final Drawable F;
    public final k62 G;
    public final r7 H;
    public final ImageView I;
    public final LinearLayout J;
    public final o51 K;
    public boolean L;
    public final boolean M;
    public final boolean N;
    public int O;
    public final float P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final lm T;
    public boolean U;
    public boolean V;
    public Runnable W;
    public final int a;
    public lhc a0;
    public final d73 b;
    public nhc b0;
    public final Paint c;
    public final ArrayList c0;
    public final eu d;
    public boolean d0;
    public final lr0 e;
    public boolean e0;
    public final tv4 f;
    public ir6 f0;
    public List g0;
    public final FrameLayout h;
    public final dp h0;
    public final lw4 i0;
    public ArrayList j0;
    public final ArrayList k0;
    public b6 l0;
    public final tb9 n;
    public final rv4 r;
    public final z7b s;
    public final t06 w;
    public boolean x;
    public final a y;

    public zv4(int i, Context context, d73 d73Var, ir6 ir6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        float f2;
        kw4 kw4Var;
        ir6 ir6Var2 = ir6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.O = -2;
        this.T = new lm(this, 0L, 350L, q53.h);
        this.V = true;
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.h0 = new dp((byte) 4);
        this.i0 = new lw4(new WeakReference(this), new kk4((byte) 19));
        this.k0 = new ArrayList();
        this.P = f;
        this.a = i;
        this.b = d73Var;
        this.M = z;
        this.N = z2;
        this.Q = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(gl.M(2.33f), 0.0f, gl.M(-0.4f), 134217728);
        eu euVar = new eu(this, context, d73Var, (byte) 22);
        this.d = euVar;
        euVar.setItemSelectorColorProvider(new kk4((byte) 21));
        tv4 tv4Var = new tv4(this);
        this.f = tv4Var;
        euVar.setAdapter(tv4Var);
        lr0 lr0Var = new lr0(this, (byte) 3);
        this.e = lr0Var;
        euVar.setLayoutManager(lr0Var);
        euVar.setFastScrollEnabled(1);
        euVar.setFastScrollVisible(true);
        euVar.getFastScroll().setAlpha(0.0f);
        lr0Var.O = new nr1(this, (byte) 6);
        euVar.i(new or1((byte) 6));
        euVar.setClipToPadding(false);
        addView(euVar, uxe.e(-1, -1, 119));
        euVar.setOnItemClickListener(new hb9(this) {
            public final zv4 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i2, View view) {
                lhc lhcVar;
                byte b = r2;
                Bitmap bitmap = null;
                zv4 zv4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = zv4Var.k0;
                        ArrayList arrayList3 = zv4Var.c0;
                        if (i2 >= 2 && zv4Var.a0 != null && (view instanceof vv4)) {
                            vv4 vv4Var = (vv4) view;
                            int i3 = i2 - 2;
                            if (zv4Var.d0) {
                                if (i3 == 0) {
                                    zv4Var.f(zv4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (zv4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    cdb cdbVar = (cdb) arrayList3.get(i3);
                                    lhc lhcVar2 = zv4Var.a0;
                                    if (cdbVar.K) {
                                        bitmap = zv4.e(vv4Var);
                                    }
                                    lhcVar2.a(cdbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < zv4Var.g0.size()) {
                                sr6 sr6Var = (sr6) zv4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !zv4Var.R) {
                                    lhc lhcVar3 = zv4Var.a0;
                                    if (sr6Var.b && !sr6Var.d()) {
                                        bitmap = zv4.e(vv4Var);
                                    }
                                    lhcVar3.a(sr6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(sr6Var)) {
                                    arrayList2.remove(sr6Var);
                                } else if (arrayList2.size() + 1 > zv4Var.S) {
                                    int i4 = -zv4Var.O;
                                    zv4Var.O = i4;
                                    gl.B3(i4, vv4Var, null);
                                    jx0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(sr6Var);
                                }
                                gl.W3(zv4Var.d);
                                zv4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        rv4 rv4Var = zv4Var.r;
                        r7 r7Var = zv4Var.H;
                        if (r7Var != null) {
                            gl.u1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < rv4Var.c.size() && (lhcVar = zv4Var.a0) != null) {
                            lhcVar.a(rv4Var.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        euVar.setOnItemLongClickListener(new pv3(this, (byte) 25));
        euVar.setOnScrollListener(new qv4(this, (byte) 0));
        a aVar = new a(context, d73Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(2131231246);
        aVar.K(436207615, false);
        aVar.L(-1, false);
        aVar.L(-1, true);
        addView(aVar, uxe.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new ro2(this, (byte) 18));
        r6 x = aVar.x();
        k62 k62Var = new k62(this, context, x, d73Var, (byte) 1);
        this.G = k62Var;
        k62Var.setSubMenuOpenSide(1);
        if (gl.P1()) {
            f2 = 64.0f;
        } else {
            f2 = 56.0f;
        }
        aVar.addView(k62Var, 0, uxe.d(-2, -1.0f, 51, f2, 0.0f, 40.0f, 0.0f));
        k62Var.setOnClickListener(new View.OnClickListener(this) {
            public final zv4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zv4 zv4Var = this.b;
                switch (b) {
                    case 0:
                        if (zv4Var.J.getAlpha() >= 0.25f) {
                            zv4Var.g(true);
                            return;
                        }
                        return;
                    case 1:
                        zv4Var.g(false);
                        return;
                    case 2:
                        zv4Var.G.U(null, null);
                        return;
                    default:
                        if (zv4Var.J.getAlpha() >= 0.25f) {
                            zv4Var.g(false);
                            return;
                        }
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        textView.setTypeface(gl.o());
        Drawable mutate = context.getResources().getDrawable(2131231259).mutate();
        this.F = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(gl.M(4.0f));
        textView.setPadding(0, gl.m, gl.M(10.0f), 0);
        k62Var.addView(textView, uxe.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, uxe.e(-1, -1, 119));
        tb9 tb9Var = new tb9(context, d73Var);
        this.n = tb9Var;
        tb9Var.setLayoutManager(new s85(3));
        rv4 rv4Var = new rv4(this);
        this.r = rv4Var;
        tb9Var.setAdapter(rv4Var);
        tb9Var.setOnScrollListener(new qv4(this, (byte) 1));
        tb9Var.setClipToPadding(true);
        float f3 = 10.0f;
        tb9Var.i(new or1((byte) 5));
        frameLayout.addView(tb9Var, uxe.e(-1, -1, 119));
        um2 um2Var = new um2(context, d73Var, (byte) 1);
        um2Var.setViewType(2);
        um2Var.setAlpha(0.0f);
        um2Var.setVisibility(8);
        frameLayout.addView(um2Var, uxe.e(-1, -1, 119));
        z7b z7bVar = new z7b(context, um2Var, 11, d73Var);
        this.s = z7bVar;
        z7bVar.d.setTextSize(1, 16.0f);
        aub.X(z7bVar.d, ctb.y6, d73Var);
        z7bVar.d.setTypeface(null);
        z7bVar.d.setText(ve6.M0(2131745480, null));
        this.w = new t06(this, false, new dl3(this, (byte) 10));
        frameLayout.addView(z7bVar, uxe.e(-1, -1, 119));
        tb9Var.setEmptyView(z7bVar);
        r7 a = x.a(0, 2131232505);
        a.N();
        a.I = new nm0(this);
        this.H = a;
        a.setVisibility(8);
        a.setSearchFieldHint(ve6.M0(2131745481, null));
        tb9Var.setOnItemClickListener(new hb9(this) {
            public final zv4 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i2, View view) {
                lhc lhcVar;
                byte b = r2;
                Bitmap bitmap = null;
                zv4 zv4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = zv4Var.k0;
                        ArrayList arrayList3 = zv4Var.c0;
                        if (i2 >= 2 && zv4Var.a0 != null && (view instanceof vv4)) {
                            vv4 vv4Var = (vv4) view;
                            int i3 = i2 - 2;
                            if (zv4Var.d0) {
                                if (i3 == 0) {
                                    zv4Var.f(zv4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (zv4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    cdb cdbVar = (cdb) arrayList3.get(i3);
                                    lhc lhcVar2 = zv4Var.a0;
                                    if (cdbVar.K) {
                                        bitmap = zv4.e(vv4Var);
                                    }
                                    lhcVar2.a(cdbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < zv4Var.g0.size()) {
                                sr6 sr6Var = (sr6) zv4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !zv4Var.R) {
                                    lhc lhcVar3 = zv4Var.a0;
                                    if (sr6Var.b && !sr6Var.d()) {
                                        bitmap = zv4.e(vv4Var);
                                    }
                                    lhcVar3.a(sr6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(sr6Var)) {
                                    arrayList2.remove(sr6Var);
                                } else if (arrayList2.size() + 1 > zv4Var.S) {
                                    int i4 = -zv4Var.O;
                                    zv4Var.O = i4;
                                    gl.B3(i4, vv4Var, null);
                                    jx0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(sr6Var);
                                }
                                gl.W3(zv4Var.d);
                                zv4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        rv4 rv4Var2 = zv4Var.r;
                        r7 r7Var = zv4Var.H;
                        if (r7Var != null) {
                            gl.u1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < rv4Var2.c.size() && (lhcVar = zv4Var.a0) != null) {
                            lhcVar.a(rv4Var2.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = fg7.s1(i).O1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                cdb cdbVar = (cdb) obj;
                if (!cdbVar.g && !cdbVar.w) {
                    this.c0.add(cdbVar);
                }
            }
        }
        if (z2) {
            this.I = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.J = linearLayout;
            linearLayout.setOrientation(1);
            aub.h(ctb.h5, d73Var, linearLayout);
            linearLayout.setPadding(gl.M(10.0f), gl.M(10.0f), gl.M(10.0f), gl.M(gl.n > 0 ? 0.0f : f3) + gl.n);
            addView(linearLayout, uxe.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(gl.M(32.0f));
            linearLayout.setVisibility(8);
            o51 o51Var = new o51(d73Var, context, true);
            o51Var.setRoundRadius(24);
            this.K = o51Var;
            o51Var.i(ve6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(o51Var, uxe.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                o51Var.setOnClickListener(new View.OnClickListener(this) {
                    public final zv4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        zv4 zv4Var = this.b;
                        switch (b) {
                            case 0:
                                if (zv4Var.J.getAlpha() >= 0.25f) {
                                    zv4Var.g(true);
                                    return;
                                }
                                return;
                            case 1:
                                zv4Var.g(false);
                                return;
                            case 2:
                                zv4Var.G.U(null, null);
                                return;
                            default:
                                if (zv4Var.J.getAlpha() >= 0.25f) {
                                    zv4Var.g(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            o51 o51Var2 = new o51(d73Var, context, z3);
            o51Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            zn2 zn2Var = new zn2(2131231948, 0);
            zn2Var.r = -gl.M(1.33f);
            zn2Var.s = gl.M(0.66f);
            spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ve6.M0(2131744428, null));
            o51Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(o51Var2, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            o51Var2.setOnClickListener(new View.OnClickListener(this) {
                public final zv4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    zv4 zv4Var = this.b;
                    switch (b) {
                        case 0:
                            if (zv4Var.J.getAlpha() >= 0.25f) {
                                zv4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            zv4Var.g(false);
                            return;
                        case 2:
                            zv4Var.G.U(null, null);
                            return;
                        default:
                            if (zv4Var.J.getAlpha() >= 0.25f) {
                                zv4Var.g(false);
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            this.J = null;
            this.K = null;
            ImageView imageView = new ImageView(context);
            this.I = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231201);
            int M = gl.M(56.0f);
            int i3 = ctb.Fi;
            ShapeDrawable K = ctb.K(M, ctb.v0(i3, d73Var));
            wtb M2 = aub.M(i3);
            imageView.setBackground(K);
            aub.j(imageView, K, M2, null, d73Var);
            f4f.b(imageView, 0.1f, 1.5f);
            addView(imageView, uxe.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            imageView.setOnClickListener(new View.OnClickListener(this) {
                public final zv4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    zv4 zv4Var = this.b;
                    switch (b) {
                        case 0:
                            if (zv4Var.J.getAlpha() >= 0.25f) {
                                zv4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            zv4Var.g(false);
                            return;
                        case 2:
                            zv4Var.G.U(null, null);
                            return;
                        default:
                            if (zv4Var.J.getAlpha() >= 0.25f) {
                                zv4Var.g(false);
                                return;
                            }
                            return;
                    }
                }
            });
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.7f);
            imageView.setScaleY(0.7f);
        }
        dp dpVar = this.h0;
        if (ow4.n != null) {
            kw4Var = ow4.n.d;
        } else {
            kw4Var = null;
        }
        dpVar.q(kw4Var, new kk4((byte) 20));
        if (ir6Var2 != null && ir6Var2 != m0) {
            ir6Var2 = this.h0.f(ir6Var2);
        }
        i();
        if (ir6Var2 != null && (ir6Var2 != m0 || this.c0.size() > 0)) {
            this.f0 = ir6Var2;
        } else {
            ArrayList arrayList3 = this.j0;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                ir6Var2 = (ir6) this.j0.get(0);
                this.f0 = ir6Var2;
            } else {
                ir6Var2 = (ir6) this.h0.f;
                this.f0 = ir6Var2;
            }
        }
        this.g0 = b(ir6Var2);
        j();
        ir6 ir6Var3 = this.f0;
        if (ir6Var3 == ((ir6) this.h0.f)) {
            this.E.setText(ve6.M0(2131752195, null));
            return;
        }
        ir6 ir6Var4 = m0;
        TextView textView2 = this.E;
        if (ir6Var3 == ir6Var4) {
            textView2.setText(ve6.M0(2131744325, null));
        } else {
            textView2.setText(ir6Var3.c);
        }
    }

    public static void d(zv4 zv4Var, kw4 kw4Var) {
        dp dpVar = zv4Var.h0;
        ArrayList arrayList = zv4Var.k0;
        if (dpVar.q(kw4Var, new kk4((byte) 18))) {
            zv4Var.i();
            ir6 ir6Var = zv4Var.f0;
            if (ir6Var == null) {
                ArrayList arrayList2 = zv4Var.j0;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    ir6Var = (ir6) zv4Var.j0.get(0);
                    zv4Var.f0 = ir6Var;
                } else {
                    ir6Var = (ir6) dpVar.f;
                    zv4Var.f0 = ir6Var;
                }
            } else if (ir6Var != m0) {
                ir6Var = dpVar.f(ir6Var);
                if (ir6Var == null) {
                    ir6Var = (ir6) dpVar.f;
                }
                zv4Var.f0 = ir6Var;
            }
            zv4Var.g0 = zv4Var.b(ir6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof sr6) && ((fo3) dpVar.a).J((sr6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            zv4Var.j();
            tv4 tv4Var = zv4Var.f;
            if (tv4Var != null) {
                tv4Var.f();
            }
        }
    }

    public static Bitmap e(vv4 vv4Var) {
        Bitmap bitmap;
        if (vv4Var != null && (bitmap = vv4Var.a) != null && !bitmap.isRecycled()) {
            return Utilities.E(6.0f, bitmap);
        }
        return null;
    }

    public final List b(ir6 ir6Var) {
        if (ir6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = ir6Var.e;
        iv4 iv4Var = ir6Var.f;
        boolean z = this.M;
        int i = 0;
        if (iv4Var != null) {
            if (!z) {
                return abstractList;
            }
            lv4[] lv4VarArr = iv4Var.e;
            lv4[] lv4VarArr2 = new lv4[lv4VarArr.length];
            int length = lv4VarArr.length;
            int i2 = 0;
            while (i < length) {
                lv4 lv4Var = lv4VarArr[i];
                if (!lv4Var.c) {
                    lv4VarArr2[i2] = lv4Var;
                    i2++;
                }
                i++;
            }
            fo3 fo3Var = (fo3) this.h0.a;
            if (i2 != lv4VarArr.length) {
                lv4VarArr = (lv4[]) Arrays.copyOf(lv4VarArr2, i2);
            }
            return new bw4(lv4VarArr, fo3Var);
        }
        ArrayList arrayList = new ArrayList();
        while (i < abstractList.size()) {
            sr6 sr6Var = (sr6) abstractList.get(i);
            if (!z || !sr6Var.b) {
                arrayList.add(sr6Var);
            }
            i++;
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.B5) {
            ArrayList arrayList = this.c0;
            arrayList.clear();
            if (!this.M) {
                ArrayList arrayList2 = fg7.s1(this.a).O1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    cdb cdbVar = (cdb) obj;
                    if (!cdbVar.g && !cdbVar.w) {
                        arrayList.add(cdbVar);
                    }
                }
            }
            i();
            j();
            tv4 tv4Var = this.f;
            if (tv4Var != null) {
                tv4Var.f();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float h = h();
        int i = 0;
        if (h <= m00.d(32.0f, a.getCurrentActionBarHeight() + gl.m, 0)) {
            z = true;
        } else {
            z = false;
        }
        float d = this.T.d(z);
        float S1 = gl.S1(h, 0.0f, d);
        if (z != this.x) {
            this.x = z;
            c(z);
            ViewPropertyAnimator animate = this.d.getFastScroll().animate();
            if (this.x) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).start();
        }
        a aVar = this.y;
        if (aVar != null) {
            aVar.setAlpha(d);
            if (d <= 0.0f) {
                i = 8;
            }
            if (aVar.getVisibility() != i) {
                aVar.setVisibility(i);
            }
        }
        b6 b6Var = this.l0;
        if (b6Var != null) {
            b6Var.setAlpha(1.0f - d);
        }
        RectF rectF = gl.P;
        rectF.set(0.0f, S1, getWidth(), gl.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, gl.M(14.0f), gl.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, S1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(ir6 ir6Var, boolean z) {
        this.f0 = ir6Var;
        this.g0 = b(ir6Var);
        this.k0.clear();
        j();
        ir6 ir6Var2 = this.f0;
        ir6 ir6Var3 = (ir6) this.h0.f;
        TextView textView = this.E;
        if (ir6Var2 == ir6Var3) {
            textView.setText(ve6.M0(2131752195, null));
        } else if (ir6Var2 == m0) {
            textView.setText(ve6.M0(2131744325, null));
        } else {
            textView.setText(ir6Var2.c);
        }
        this.f.f();
        lr0 lr0Var = this.e;
        if (z) {
            d86 d86Var = new d86(getContext(), 2);
            d86Var.a = 1;
            d86Var.p = gl.M(16.0f) + (-a.getCurrentActionBarHeight());
            lr0Var.v0(d86Var);
            return;
        }
        lr0Var.g1(1, gl.M(16.0f) + (-a.getCurrentActionBarHeight()));
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        vv4 vv4Var;
        if (this.b0 != null) {
            ArrayList arrayList = this.k0;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    this.a0.a((sr6) arrayList.get(0), null);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    eu euVar = this.d;
                    if (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        sr6 sr6Var = (sr6) obj;
                        if (sr6Var.b && !sr6Var.d()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < euVar.getChildCount()) {
                                    View childAt = euVar.getChildAt(i2);
                                    if (childAt instanceof vv4) {
                                        vv4Var = (vv4) childAt;
                                        if (vv4Var.T == sr6Var) {
                                            break;
                                        }
                                    }
                                    i2++;
                                } else {
                                    vv4Var = null;
                                    break;
                                }
                            }
                            bitmap = e(vv4Var);
                        } else {
                            bitmap = null;
                        }
                        arrayList2.add(bitmap);
                    } else {
                        this.b0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                        arrayList.clear();
                        gl.W3(euVar);
                        k();
                        return;
                    }
                }
            }
        }
    }

    public int getPadding() {
        return (int) (gl.q.y * 0.35f);
    }

    public ir6 getSelectedAlbum() {
        return this.f0;
    }

    public String getTitle() {
        int i;
        if (this.M) {
            i = 2131754421;
        } else {
            i = 2131752078;
        }
        return ve6.M0(i, null);
    }

    public final int h() {
        int padding;
        eu euVar = this.d;
        if (euVar != null && euVar.getChildCount() > 0) {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < euVar.getChildCount(); i2++) {
                View childAt = euVar.getChildAt(i2);
                if (RecyclerView.S(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        } else {
            padding = getPadding();
        }
        if (euVar == null) {
            return padding;
        }
        return gl.V1(euVar.getAlpha(), 0, padding);
    }

    public final void i() {
        kc kcVar;
        k62 k62Var = this.G;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = k62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.h0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.j0 = arrayList2;
        Collections.sort(arrayList2, new nv4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.c0;
        boolean isEmpty = arrayList3.isEmpty();
        ir6 ir6Var = m0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.j0;
            arrayList4.add(!arrayList4.isEmpty(), ir6Var);
        }
        boolean isEmpty2 = this.j0.isEmpty();
        TextView textView = this.E;
        if (isEmpty2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.F, (Drawable) null);
        int size = this.j0.size();
        for (int i = 0; i < size; i++) {
            ir6 ir6Var2 = (ir6) this.j0.get(i);
            d73 d73Var = this.b;
            if (ir6Var2 == ir6Var) {
                kcVar = new kc(getContext(), ir6Var2.d, ve6.N0("StoryDraftsAlbum"), arrayList3.size(), d73Var);
            } else {
                List b = b(ir6Var2);
                if (!b.isEmpty()) {
                    kcVar = new kc(getContext(), ir6Var2.d, ir6Var2.c, b.size(), d73Var);
                }
            }
            k62Var.getPopupLayout().addView(kcVar);
            kcVar.setOnClickListener(new pf3(this, ir6Var2, (byte) 18));
        }
    }

    public final void j() {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2 = this.j0;
        boolean z2 = true;
        if (arrayList2 != null && !arrayList2.isEmpty() && this.j0.get(0) == this.f0 && this.c0.size() > 2) {
            z = true;
        } else {
            z = false;
        }
        this.d0 = z;
        if (z || (this.f0 != m0 && ((arrayList = this.j0) == null || arrayList.isEmpty() || this.j0.get(0) != this.f0))) {
            z2 = false;
        }
        this.e0 = z2;
    }

    public final void k() {
        float f;
        float f2;
        int M;
        ArrayList arrayList = this.k0;
        boolean isEmpty = arrayList.isEmpty();
        boolean z = !isEmpty;
        float f3 = 0.0f;
        float f4 = 1.0f;
        ImageView imageView = this.I;
        if (imageView != null) {
            ViewPropertyAnimator animate = imageView.animate();
            if (!isEmpty) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            float f5 = 0.7f;
            if (!isEmpty) {
                f2 = 1.0f;
            } else {
                f2 = 0.7f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (!isEmpty) {
                f5 = 1.0f;
            }
            ViewPropertyAnimator scaleY = scaleX.scaleY(f5);
            if (!isEmpty) {
                M = -gl.n;
            } else {
                M = gl.M(8.0f);
            }
            yo8.t(scaleY.translationY(M), q53.h, 320L);
        }
        LinearLayout linearLayout = this.J;
        if (linearLayout != null) {
            o51 o51Var = this.K;
            if (o51Var != null) {
                o51Var.i(ve6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            float f6 = 10.0f;
            int M2 = gl.M(10.0f);
            int M3 = gl.M(10.0f);
            int M4 = gl.M(10.0f);
            if (gl.n > 0) {
                f6 = 0.0f;
            }
            linearLayout.setPadding(M2, M3, M4, gl.M(f6) + gl.n);
            if (this.U != z) {
                this.U = z;
                linearLayout.setVisibility(0);
                ViewPropertyAnimator animate2 = linearLayout.animate();
                if (isEmpty) {
                    f4 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f4);
                if (isEmpty) {
                    f3 = gl.M(32.0f);
                }
                alpha2.translationY(f3).setInterpolator(q53.h).setDuration(320L).setListener(new fh4((byte) 3, this, z)).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        ow4 a = ow4.a();
        ArrayList arrayList = a.c;
        lw4 lw4Var = this.i0;
        if (!arrayList.contains(lw4Var)) {
            arrayList.add(lw4Var);
        }
        kw4 kw4Var = a.d;
        if (kw4Var != null) {
            d(this, kw4Var);
        }
        nr7.f(this.a).b(this, nr7.B5);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ow4.a().c(this.i0);
        nr7.f(this.a).n(this, nr7.B5);
        vv4.f0.clear();
        vv4.g0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = vv4.d0;
            if (i < arrayList.size()) {
                ((bq3) arrayList.get(i)).cleanupQueue();
                ((bq3) arrayList.get(i)).recycle();
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int M;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + gl.m;
        eu euVar = this.d;
        euVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int M2 = gl.M(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + gl.m;
        int M3 = gl.M(1.0f);
        LinearLayout linearLayout = this.J;
        if (linearLayout == null) {
            M = 0;
        } else {
            if (gl.n > 0) {
                i3 = 0;
            } else {
                i3 = 10;
            }
            M = gl.M(i3 + 114);
        }
        euVar.setPadding(M2, currentActionBarHeight2, M3, M + gl.n);
        ImageView imageView = this.I;
        if (imageView != null) {
            imageView.setTranslationY(-gl.n);
        }
        if (linearLayout != null) {
            int M4 = gl.M(10.0f);
            int M5 = gl.M(10.0f);
            int M6 = gl.M(10.0f);
            if (gl.n > 0) {
                f2 = 0.0f;
            } else {
                f2 = 10.0f;
            }
            linearLayout.setPadding(M4, M5, M6, gl.M(f2) + gl.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + gl.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = gl.n;
        int i4 = gl.m;
        int M7 = gl.M(10.0f);
        TextView textView = this.E;
        textView.setPadding(0, i4, M7, 0);
        if (!gl.P1()) {
            Point point = gl.q;
            if (point.x > point.y) {
                f = 18.0f;
                textView.setTextSize(f);
                super.onMeasure(i, i2);
            }
        }
        f = 20.0f;
        textView.setTextSize(f);
        super.onMeasure(i, i2);
    }

    public void setMaxCount(int i) {
        this.S = i;
    }

    public void setMultipleOnClick(boolean z) {
        if (this.R != z) {
            this.R = z;
            gl.W3(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.W = runnable;
    }

    public void setOnSelectListener(lhc lhcVar) {
        this.a0 = lhcVar;
    }

    public void setOnSelectMultipleListener(nhc nhcVar) {
        this.b0 = nhcVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
