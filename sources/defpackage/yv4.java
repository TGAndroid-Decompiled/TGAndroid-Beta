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
public abstract class yv4 extends FrameLayout implements kr7 {
    public static final hr6 m0 = new hr6();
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
    public ohc a0;
    public final d73 b;
    public qhc b0;
    public final Paint c;
    public final ArrayList c0;
    public final eu d;
    public boolean d0;
    public final lr0 e;
    public boolean e0;
    public final sv4 f;
    public hr6 f0;
    public List g0;
    public final FrameLayout h;
    public final dp h0;
    public final kw4 i0;
    public ArrayList j0;
    public final ArrayList k0;
    public b6 l0;
    public final ub9 n;
    public final qv4 r;
    public final a8b s;
    public final s06 w;
    public boolean x;
    public final a y;

    public yv4(int i, Context context, d73 d73Var, hr6 hr6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        float f2;
        jw4 jw4Var;
        hr6 hr6Var2 = hr6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.O = -2;
        this.T = new lm(this, 0L, 350L, q53.h);
        this.V = true;
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.h0 = new dp((byte) 4);
        this.i0 = new kw4(new WeakReference(this), new kk4((byte) 19));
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
        sv4 sv4Var = new sv4(this);
        this.f = sv4Var;
        euVar.setAdapter(sv4Var);
        lr0 lr0Var = new lr0(this, (byte) 3);
        this.e = lr0Var;
        euVar.setLayoutManager(lr0Var);
        euVar.setFastScrollEnabled(1);
        euVar.setFastScrollVisible(true);
        euVar.getFastScroll().setAlpha(0.0f);
        lr0Var.O = new nr1(this, (byte) 6);
        euVar.i(new or1((byte) 6));
        euVar.setClipToPadding(false);
        addView(euVar, vxe.e(-1, -1, 119));
        euVar.setOnItemClickListener(new ib9(this) {
            public final yv4 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i2, View view) {
                ohc ohcVar;
                byte b = r2;
                Bitmap bitmap = null;
                yv4 yv4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = yv4Var.k0;
                        ArrayList arrayList3 = yv4Var.c0;
                        if (i2 >= 2 && yv4Var.a0 != null && (view instanceof uv4)) {
                            uv4 uv4Var = (uv4) view;
                            int i3 = i2 - 2;
                            if (yv4Var.d0) {
                                if (i3 == 0) {
                                    yv4Var.f(yv4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (yv4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    ddb ddbVar = (ddb) arrayList3.get(i3);
                                    ohc ohcVar2 = yv4Var.a0;
                                    if (ddbVar.K) {
                                        bitmap = yv4.e(uv4Var);
                                    }
                                    ohcVar2.a(ddbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < yv4Var.g0.size()) {
                                rr6 rr6Var = (rr6) yv4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !yv4Var.R) {
                                    ohc ohcVar3 = yv4Var.a0;
                                    if (rr6Var.b && !rr6Var.d()) {
                                        bitmap = yv4.e(uv4Var);
                                    }
                                    ohcVar3.a(rr6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(rr6Var)) {
                                    arrayList2.remove(rr6Var);
                                } else if (arrayList2.size() + 1 > yv4Var.S) {
                                    int i4 = -yv4Var.O;
                                    yv4Var.O = i4;
                                    gl.B3(i4, uv4Var, null);
                                    jx0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(rr6Var);
                                }
                                gl.W3(yv4Var.d);
                                yv4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        qv4 qv4Var = yv4Var.r;
                        r7 r7Var = yv4Var.H;
                        if (r7Var != null) {
                            gl.u1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < qv4Var.c.size() && (ohcVar = yv4Var.a0) != null) {
                            ohcVar.a(qv4Var.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        euVar.setOnItemLongClickListener(new ov3(this, (byte) 25));
        euVar.setOnScrollListener(new pv4(this, (byte) 0));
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
        addView(aVar, vxe.e(-1, -2, 55));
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
        aVar.addView(k62Var, 0, vxe.d(-2, -1.0f, 51, f2, 0.0f, 40.0f, 0.0f));
        k62Var.setOnClickListener(new View.OnClickListener(this) {
            public final yv4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yv4 yv4Var = this.b;
                switch (b) {
                    case 0:
                        if (yv4Var.J.getAlpha() >= 0.25f) {
                            yv4Var.g(true);
                            return;
                        }
                        return;
                    case 1:
                        yv4Var.g(false);
                        return;
                    case 2:
                        yv4Var.G.U(null, null);
                        return;
                    default:
                        if (yv4Var.J.getAlpha() >= 0.25f) {
                            yv4Var.g(false);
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
        k62Var.addView(textView, vxe.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, vxe.e(-1, -1, 119));
        ub9 ub9Var = new ub9(context, d73Var);
        this.n = ub9Var;
        ub9Var.setLayoutManager(new r85(3));
        qv4 qv4Var = new qv4(this);
        this.r = qv4Var;
        ub9Var.setAdapter(qv4Var);
        ub9Var.setOnScrollListener(new pv4(this, (byte) 1));
        ub9Var.setClipToPadding(true);
        float f3 = 10.0f;
        ub9Var.i(new or1((byte) 5));
        frameLayout.addView(ub9Var, vxe.e(-1, -1, 119));
        um2 um2Var = new um2(context, d73Var, (byte) 1);
        um2Var.setViewType(2);
        um2Var.setAlpha(0.0f);
        um2Var.setVisibility(8);
        frameLayout.addView(um2Var, vxe.e(-1, -1, 119));
        a8b a8bVar = new a8b(context, um2Var, 11, d73Var);
        this.s = a8bVar;
        a8bVar.d.setTextSize(1, 16.0f);
        cub.X(a8bVar.d, etb.y6, d73Var);
        a8bVar.d.setTypeface(null);
        a8bVar.d.setText(ue6.M0(2131745478, null));
        this.w = new s06(this, false, new dl3(this, (byte) 10));
        frameLayout.addView(a8bVar, vxe.e(-1, -1, 119));
        ub9Var.setEmptyView(a8bVar);
        r7 a = x.a(0, 2131232506);
        a.N();
        a.I = new nm0(this);
        this.H = a;
        a.setVisibility(8);
        a.setSearchFieldHint(ue6.M0(2131745479, null));
        ub9Var.setOnItemClickListener(new ib9(this) {
            public final yv4 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i2, View view) {
                ohc ohcVar;
                byte b = r2;
                Bitmap bitmap = null;
                yv4 yv4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = yv4Var.k0;
                        ArrayList arrayList3 = yv4Var.c0;
                        if (i2 >= 2 && yv4Var.a0 != null && (view instanceof uv4)) {
                            uv4 uv4Var = (uv4) view;
                            int i3 = i2 - 2;
                            if (yv4Var.d0) {
                                if (i3 == 0) {
                                    yv4Var.f(yv4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (yv4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    ddb ddbVar = (ddb) arrayList3.get(i3);
                                    ohc ohcVar2 = yv4Var.a0;
                                    if (ddbVar.K) {
                                        bitmap = yv4.e(uv4Var);
                                    }
                                    ohcVar2.a(ddbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < yv4Var.g0.size()) {
                                rr6 rr6Var = (rr6) yv4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !yv4Var.R) {
                                    ohc ohcVar3 = yv4Var.a0;
                                    if (rr6Var.b && !rr6Var.d()) {
                                        bitmap = yv4.e(uv4Var);
                                    }
                                    ohcVar3.a(rr6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(rr6Var)) {
                                    arrayList2.remove(rr6Var);
                                } else if (arrayList2.size() + 1 > yv4Var.S) {
                                    int i4 = -yv4Var.O;
                                    yv4Var.O = i4;
                                    gl.B3(i4, uv4Var, null);
                                    jx0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(rr6Var);
                                }
                                gl.W3(yv4Var.d);
                                yv4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        qv4 qv4Var2 = yv4Var.r;
                        r7 r7Var = yv4Var.H;
                        if (r7Var != null) {
                            gl.u1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < qv4Var2.c.size() && (ohcVar = yv4Var.a0) != null) {
                            ohcVar.a(qv4Var2.c.get(i2), null);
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
                ddb ddbVar = (ddb) obj;
                if (!ddbVar.g && !ddbVar.w) {
                    this.c0.add(ddbVar);
                }
            }
        }
        if (z2) {
            this.I = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.J = linearLayout;
            linearLayout.setOrientation(1);
            cub.h(etb.h5, d73Var, linearLayout);
            linearLayout.setPadding(gl.M(10.0f), gl.M(10.0f), gl.M(10.0f), gl.M(gl.n > 0 ? 0.0f : f3) + gl.n);
            addView(linearLayout, vxe.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(gl.M(32.0f));
            linearLayout.setVisibility(8);
            o51 o51Var = new o51(d73Var, context, true);
            o51Var.setRoundRadius(24);
            this.K = o51Var;
            o51Var.i(ue6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(o51Var, vxe.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                o51Var.setOnClickListener(new View.OnClickListener(this) {
                    public final yv4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        yv4 yv4Var = this.b;
                        switch (b) {
                            case 0:
                                if (yv4Var.J.getAlpha() >= 0.25f) {
                                    yv4Var.g(true);
                                    return;
                                }
                                return;
                            case 1:
                                yv4Var.g(false);
                                return;
                            case 2:
                                yv4Var.G.U(null, null);
                                return;
                            default:
                                if (yv4Var.J.getAlpha() >= 0.25f) {
                                    yv4Var.g(false);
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ue6.M0(2131744426, null));
            o51Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(o51Var2, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            o51Var2.setOnClickListener(new View.OnClickListener(this) {
                public final yv4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    yv4 yv4Var = this.b;
                    switch (b) {
                        case 0:
                            if (yv4Var.J.getAlpha() >= 0.25f) {
                                yv4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            yv4Var.g(false);
                            return;
                        case 2:
                            yv4Var.G.U(null, null);
                            return;
                        default:
                            if (yv4Var.J.getAlpha() >= 0.25f) {
                                yv4Var.g(false);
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
            int i3 = etb.Fi;
            ShapeDrawable K = etb.K(M, etb.v0(i3, d73Var));
            ytb M2 = cub.M(i3);
            imageView.setBackground(K);
            cub.j(imageView, K, M2, null, d73Var);
            g4f.b(imageView, 0.1f, 1.5f);
            addView(imageView, vxe.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            imageView.setOnClickListener(new View.OnClickListener(this) {
                public final yv4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    yv4 yv4Var = this.b;
                    switch (b) {
                        case 0:
                            if (yv4Var.J.getAlpha() >= 0.25f) {
                                yv4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            yv4Var.g(false);
                            return;
                        case 2:
                            yv4Var.G.U(null, null);
                            return;
                        default:
                            if (yv4Var.J.getAlpha() >= 0.25f) {
                                yv4Var.g(false);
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
        if (nw4.n != null) {
            jw4Var = nw4.n.d;
        } else {
            jw4Var = null;
        }
        dpVar.q(jw4Var, new kk4((byte) 20));
        if (hr6Var2 != null && hr6Var2 != m0) {
            hr6Var2 = this.h0.f(hr6Var2);
        }
        i();
        if (hr6Var2 != null && (hr6Var2 != m0 || this.c0.size() > 0)) {
            this.f0 = hr6Var2;
        } else {
            ArrayList arrayList3 = this.j0;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                hr6Var2 = (hr6) this.j0.get(0);
                this.f0 = hr6Var2;
            } else {
                hr6Var2 = (hr6) this.h0.f;
                this.f0 = hr6Var2;
            }
        }
        this.g0 = b(hr6Var2);
        j();
        hr6 hr6Var3 = this.f0;
        if (hr6Var3 == ((hr6) this.h0.f)) {
            this.E.setText(ue6.M0(2131752195, null));
            return;
        }
        hr6 hr6Var4 = m0;
        TextView textView2 = this.E;
        if (hr6Var3 == hr6Var4) {
            textView2.setText(ue6.M0(2131744323, null));
        } else {
            textView2.setText(hr6Var3.c);
        }
    }

    public static void d(yv4 yv4Var, jw4 jw4Var) {
        dp dpVar = yv4Var.h0;
        ArrayList arrayList = yv4Var.k0;
        if (dpVar.q(jw4Var, new kk4((byte) 18))) {
            yv4Var.i();
            hr6 hr6Var = yv4Var.f0;
            if (hr6Var == null) {
                ArrayList arrayList2 = yv4Var.j0;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    hr6Var = (hr6) yv4Var.j0.get(0);
                    yv4Var.f0 = hr6Var;
                } else {
                    hr6Var = (hr6) dpVar.f;
                    yv4Var.f0 = hr6Var;
                }
            } else if (hr6Var != m0) {
                hr6Var = dpVar.f(hr6Var);
                if (hr6Var == null) {
                    hr6Var = (hr6) dpVar.f;
                }
                yv4Var.f0 = hr6Var;
            }
            yv4Var.g0 = yv4Var.b(hr6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof rr6) && ((eo3) dpVar.a).J((rr6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            yv4Var.j();
            sv4 sv4Var = yv4Var.f;
            if (sv4Var != null) {
                sv4Var.f();
            }
        }
    }

    public static Bitmap e(uv4 uv4Var) {
        Bitmap bitmap;
        if (uv4Var != null && (bitmap = uv4Var.a) != null && !bitmap.isRecycled()) {
            return Utilities.E(6.0f, bitmap);
        }
        return null;
    }

    public final List b(hr6 hr6Var) {
        if (hr6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = hr6Var.e;
        hv4 hv4Var = hr6Var.f;
        boolean z = this.M;
        int i = 0;
        if (hv4Var != null) {
            if (!z) {
                return abstractList;
            }
            kv4[] kv4VarArr = hv4Var.e;
            kv4[] kv4VarArr2 = new kv4[kv4VarArr.length];
            int length = kv4VarArr.length;
            int i2 = 0;
            while (i < length) {
                kv4 kv4Var = kv4VarArr[i];
                if (!kv4Var.c) {
                    kv4VarArr2[i2] = kv4Var;
                    i2++;
                }
                i++;
            }
            eo3 eo3Var = (eo3) this.h0.a;
            if (i2 != kv4VarArr.length) {
                kv4VarArr = (kv4[]) Arrays.copyOf(kv4VarArr2, i2);
            }
            return new aw4(kv4VarArr, eo3Var);
        }
        ArrayList arrayList = new ArrayList();
        while (i < abstractList.size()) {
            rr6 rr6Var = (rr6) abstractList.get(i);
            if (!z || !rr6Var.b) {
                arrayList.add(rr6Var);
            }
            i++;
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.B5) {
            ArrayList arrayList = this.c0;
            arrayList.clear();
            if (!this.M) {
                ArrayList arrayList2 = fg7.s1(this.a).O1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    ddb ddbVar = (ddb) obj;
                    if (!ddbVar.g && !ddbVar.w) {
                        arrayList.add(ddbVar);
                    }
                }
            }
            i();
            j();
            sv4 sv4Var = this.f;
            if (sv4Var != null) {
                sv4Var.f();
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

    public final void f(hr6 hr6Var, boolean z) {
        this.f0 = hr6Var;
        this.g0 = b(hr6Var);
        this.k0.clear();
        j();
        hr6 hr6Var2 = this.f0;
        hr6 hr6Var3 = (hr6) this.h0.f;
        TextView textView = this.E;
        if (hr6Var2 == hr6Var3) {
            textView.setText(ue6.M0(2131752195, null));
        } else if (hr6Var2 == m0) {
            textView.setText(ue6.M0(2131744323, null));
        } else {
            textView.setText(hr6Var2.c);
        }
        this.f.f();
        lr0 lr0Var = this.e;
        if (z) {
            c86 c86Var = new c86(getContext(), 2);
            c86Var.a = 1;
            c86Var.p = gl.M(16.0f) + (-a.getCurrentActionBarHeight());
            lr0Var.v0(c86Var);
            return;
        }
        lr0Var.g1(1, gl.M(16.0f) + (-a.getCurrentActionBarHeight()));
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        uv4 uv4Var;
        if (this.b0 != null) {
            ArrayList arrayList = this.k0;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    this.a0.a((rr6) arrayList.get(0), null);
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
                        rr6 rr6Var = (rr6) obj;
                        if (rr6Var.b && !rr6Var.d()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < euVar.getChildCount()) {
                                    View childAt = euVar.getChildAt(i2);
                                    if (childAt instanceof uv4) {
                                        uv4Var = (uv4) childAt;
                                        if (uv4Var.T == rr6Var) {
                                            break;
                                        }
                                    }
                                    i2++;
                                } else {
                                    uv4Var = null;
                                    break;
                                }
                            }
                            bitmap = e(uv4Var);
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

    public hr6 getSelectedAlbum() {
        return this.f0;
    }

    public String getTitle() {
        int i;
        if (this.M) {
            i = 2131754421;
        } else {
            i = 2131752078;
        }
        return ue6.M0(i, null);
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
        Collections.sort(arrayList2, new mv4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.c0;
        boolean isEmpty = arrayList3.isEmpty();
        hr6 hr6Var = m0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.j0;
            arrayList4.add(!arrayList4.isEmpty(), hr6Var);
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
            hr6 hr6Var2 = (hr6) this.j0.get(i);
            d73 d73Var = this.b;
            if (hr6Var2 == hr6Var) {
                kcVar = new kc(getContext(), hr6Var2.d, ue6.N0("StoryDraftsAlbum"), arrayList3.size(), d73Var);
            } else {
                List b = b(hr6Var2);
                if (!b.isEmpty()) {
                    kcVar = new kc(getContext(), hr6Var2.d, hr6Var2.c, b.size(), d73Var);
                }
            }
            k62Var.getPopupLayout().addView(kcVar);
            kcVar.setOnClickListener(new pf3(this, hr6Var2, (byte) 18));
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
            zo8.t(scaleY.translationY(M), q53.h, 320L);
        }
        LinearLayout linearLayout = this.J;
        if (linearLayout != null) {
            o51 o51Var = this.K;
            if (o51Var != null) {
                o51Var.i(ue6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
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
                alpha2.translationY(f3).setInterpolator(q53.h).setDuration(320L).setListener(new eh4((byte) 3, this, z)).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        nw4 a = nw4.a();
        ArrayList arrayList = a.c;
        kw4 kw4Var = this.i0;
        if (!arrayList.contains(kw4Var)) {
            arrayList.add(kw4Var);
        }
        jw4 jw4Var = a.d;
        if (jw4Var != null) {
            d(this, jw4Var);
        }
        or7.f(this.a).b(this, or7.B5);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw4.a().c(this.i0);
        or7.f(this.a).n(this, or7.B5);
        uv4.f0.clear();
        uv4.g0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = uv4.d0;
            if (i < arrayList.size()) {
                ((aq3) arrayList.get(i)).cleanupQueue();
                ((aq3) arrayList.get(i)).recycle();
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

    public void setOnSelectListener(ohc ohcVar) {
        this.a0 = ohcVar;
    }

    public void setOnSelectMultipleListener(qhc qhcVar) {
        this.b0 = qhcVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
