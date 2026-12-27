package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
public final class zz9 extends FrameLayout implements hrd {
    public final LinearLayout H;
    public final ImageView I;
    public final jo3 J;
    public final csd K;
    public final FrameLayout L;
    public final tj9 M;
    public final LinearLayout N;
    public int O;
    public final LinearLayout P;
    public final LinearLayout Q;
    public final LinearLayout R;
    public final zx9 S;
    public final zx9 T;
    public final zx9 U;
    public final zx9 V;
    public final zx9 W;
    public final xv6 a;
    public final ArrayList a0;
    public final krd b;
    public final ArrayList b0;
    public final View c;
    public final ArrayList c0;
    public final View d;
    public boolean d0;
    public final FrameLayout e;
    public int e0;
    public final ImageView f;
    public int f0;
    public boolean g0;
    public final LinearLayout h;
    public final GradientDrawable h0;
    public final GradientDrawable i0;
    public final ArrayList j0;
    public final ArrayList k0;
    public final ArrayList l0;
    public final ArrayList m0;
    public final ImageView n;
    public final ArrayList n0;
    public int o0;
    public boolean p0;
    public int q0;
    public final ImageView r;
    public boolean r0;
    public final FrameLayout s;
    public final FrameLayout w;
    public final LinearLayout x;
    public final h22 y;

    public zz9(Context context, final xv6 xv6Var) {
        super(context);
        int i;
        int i2;
        this.O = Integer.MAX_VALUE;
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.e0 = -1;
        this.f0 = 0;
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.l0 = new ArrayList();
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.a = xv6Var;
        krd krdVar = ((ib2) xv6Var.a).c;
        this.b = krdVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = ord.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{ord.u0(i3, krdVar), ord.q1(0.0f, ord.u0(i3, krdVar))});
        this.h0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, tzg.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{ord.q1(0.0f, ord.u0(i3, krdVar)), ord.u0(i3, krdVar)});
        this.i0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, tzg.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, tzg.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231249);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i4 = ord.Hl;
        int u0 = ord.u0(i4, krdVar);
        int u02 = ord.u0(i4, krdVar);
        int i5 = ord.c6;
        e4a X = ord.X(u0, ord.s(u02, ord.u0(i5, krdVar)), an.M(22.0f), an.M(22.0f));
        f(imageView, i4, X);
        imageView.setBackground(new dy9(X));
        int i6 = ord.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qsd.s(imageView, i6, krdVar, mode);
        m6h.a(imageView);
        imageView.setContentDescription(qo6.M0(2131754874, null));
        imageView.setOnClickListener(new o30(xv6Var, (byte) 15));
        frameLayout.addView(imageView, tzg.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        ShapeDrawable Z = ord.Z(an.M(22.0f), ord.u0(i4, krdVar));
        f(linearLayout, i4, Z);
        linearLayout.setBackground(new dy9(Z));
        frameLayout.addView(linearLayout, tzg.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(2131231608);
        imageView2.setScaleType(scaleType);
        e4a d0 = ord.d0(ord.u0(i5, krdVar), 1, -1);
        msd M = qsd.M(i5);
        imageView2.setBackground(d0);
        qsd.j(imageView2, d0, null, M, krdVar);
        qsd.s(imageView2, i6, krdVar, mode);
        m6h.a(imageView2);
        imageView2.setContentDescription("Undo");
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                xv6 xv6Var2 = xv6Var;
                switch (b) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        return;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        return;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        return;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        return;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        return;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        return;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        return;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView2, tzg.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(2131231591);
        imageView3.setScaleType(scaleType);
        e4a d02 = ord.d0(ord.u0(i5, krdVar), 1, -1);
        msd M2 = qsd.M(i5);
        imageView3.setBackground(d02);
        qsd.j(imageView3, d02, null, M2, krdVar);
        qsd.s(imageView3, i6, krdVar, mode);
        m6h.a(imageView3);
        imageView3.setContentDescription("Redo");
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                xv6 xv6Var2 = xv6Var;
                switch (b) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        return;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        return;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        return;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        return;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        return;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        return;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        return;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView3, tzg.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, tzg.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, tzg.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        frameLayout3.addView(linearLayout2, tzg.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new ud(context));
        imageView4.setScaleType(scaleType);
        qsd.s(imageView4, i6, krdVar, mode);
        e4a X2 = ord.X(ord.u0(i4, krdVar), ord.s(ord.u0(i4, krdVar), ord.u0(i5, krdVar)), an.M(22.0f), an.M(22.0f));
        f(imageView4, i4, X2);
        imageView4.setBackground(new dy9(X2));
        linearLayout2.addView(imageView4, tzg.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        m6h.a(imageView4);
        imageView4.setContentDescription("AI");
        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                xv6 xv6Var2 = xv6Var;
                switch (b) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        return;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        return;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        return;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        return;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        return;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        return;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        return;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        ShapeDrawable Z2 = ord.Z(an.M(22.0f), ord.u0(i3, krdVar));
        f(frameLayout5, i3, Z2);
        frameLayout5.setBackground(new dy9(Z2));
        frameLayout4.addView(frameLayout5, tzg.e(-2, 44, 81));
        hh4 hh4Var = new hh4(context, (byte) 2);
        hh4Var.setClipToOutline(true);
        hh4Var.setOutlineProvider(new sk((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        hh4Var.addView(linearLayout3);
        frameLayout5.addView(hh4Var, tzg.c(-1.0f, -1));
        h22 h22Var = new h22(context, 24);
        this.y = h22Var;
        h22Var.setPadding(an.M(7.0f), an.M(7.0f), an.M(7.0f), an.M(7.0f));
        qsd.s(h22Var, i6, krdVar, mode);
        e4a X3 = ord.X(ord.u0(i3, krdVar), ord.u0(i5, krdVar), an.M(20.0f), an.M(20.0f));
        msd M3 = qsd.M(i3);
        msd M4 = qsd.M(i5);
        h22Var.setBackground(X3);
        qsd.j(h22Var, X3, M3, M4, krdVar);
        h22Var.j(f22.e, false);
        linearLayout3.addView(h22Var, tzg.r(38, 38, 16));
        m6h.a(h22Var);
        h22Var.setContentDescription("Emoji");
        h22Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                xv6 xv6Var2 = xv6Var;
                switch (b) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        return;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        return;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        return;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        return;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        return;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        return;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        return;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        return;
                }
            }
        });
        a(2131231605, 1, false);
        a(2131231577, 2, true);
        a(2131231594, 4, true);
        a(2131231579, 7, true);
        ImageView imageView5 = new ImageView(context);
        this.I = imageView5;
        imageView5.setImageResource(2131232520);
        imageView5.setScaleType(scaleType);
        qsd.s(imageView5, i6, krdVar, mode);
        e4a X4 = ord.X(ord.u0(i3, krdVar), ord.u0(i5, krdVar), an.M(20.0f), an.M(20.0f));
        msd M5 = qsd.M(i3);
        msd M6 = qsd.M(i5);
        imageView5.setBackground(X4);
        qsd.j(imageView5, X4, M5, M6, krdVar);
        linearLayout3.addView(imageView5, tzg.t(38, 38, 16, 2, 0, 0, 0));
        m6h.a(imageView5);
        imageView5.setContentDescription("Attach");
        imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                xv6 xv6Var2 = xv6Var;
                switch (b) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        return;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        return;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        return;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        return;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        return;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        return;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        return;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout2.addView(frameLayout4, tzg.l(1.0f, 0, 44));
        csd csdVar = new csd((byte) 14, context, this);
        this.K = csdVar;
        csdVar.setOrientation(0);
        csdVar.setClipToPadding(false);
        csdVar.setClipChildren(false);
        csdVar.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        frameLayout2.addView(csdVar, tzg.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.L = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        frameLayout2.addView(frameLayout6, tzg.e(80, 60, 81));
        ?? imageView6 = new ImageView(context);
        this.M = imageView6;
        imageView6.f(2131624059, an.M(16.0f), an.M(16.0f), null);
        qj9 animatedDrawable = imageView6.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        imageView6.setScaleType(scaleType);
        imageView6.setColorFilter(new PorterDuffColorFilter(ord.u0(i6, krdVar), mode));
        ShapeDrawable Z3 = ord.Z(an.M(22.0f), ord.u0(i4, krdVar));
        f(imageView6, i4, Z3);
        imageView6.setBackground(new dy9(Z3));
        frameLayout6.addView((View) imageView6, tzg.e(-1, -1, 119));
        FrameLayout frameLayout7 = new FrameLayout(context);
        ShapeDrawable Z4 = ord.Z(an.M(22.0f), ord.u0(i4, krdVar));
        f(frameLayout7, i4, Z4);
        frameLayout7.setBackground(new dy9(Z4));
        csdVar.addView(frameLayout7, tzg.c(44.0f, -2));
        yz9 yz9Var = new yz9(this, context, (byte) 0);
        yz9Var.setHorizontalScrollBarEnabled(false);
        yz9Var.setClipToOutline(true);
        yz9Var.setOutlineProvider(new sk((byte) 14));
        frameLayout7.addView(yz9Var, tzg.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.N = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        yz9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(2131231208, 1, false);
        b(2131231210, 2, false);
        b(2131231216, 16, false);
        b(2131231215, 8, false);
        b(2131231214, 256, false);
        b(2131231561, 4, false);
        b(2131231592, 16384, true);
        b(2131231593, 32768, true);
        zx9 zx9Var = new zx9(2131231590, krdVar, context);
        this.W = zx9Var;
        zx9Var.c(i4);
        zx9Var.setContentDescription(qo6.M0(2131746004, null));
        zx9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                xv6 xv6Var2 = xv6Var;
                switch (b) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        return;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        return;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        return;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        return;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        return;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        return;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        return;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i = 0;
        } else {
            i = 2;
        }
        linearLayout4.addView(zx9Var, tzg.t(38, 38, 16, i, 0, 0, 0));
        zx9 zx9Var2 = new zx9(2131231558, krdVar, context);
        this.T = zx9Var2;
        zx9Var2.c(i4);
        zx9Var2.setContentDescription(qo6.M0(2131745572, null));
        zx9Var2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                xv6 xv6Var2 = xv6Var;
                switch (b) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        return;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        return;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        return;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        return;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        return;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        return;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        return;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        linearLayout4.addView(zx9Var2, tzg.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.Q = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        ShapeDrawable Z5 = ord.Z(an.M(22.0f), ord.u0(i4, krdVar));
        f(linearLayout5, i4, Z5);
        linearLayout5.setBackground(new dy9(Z5));
        csdVar.addView(linearLayout5, tzg.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        zx9 zx9Var3 = new zx9(2131231758, krdVar, context);
        this.S = zx9Var3;
        zx9Var3.c(i4);
        zx9Var3.setContentDescription(qo6.M0(2131751667, null));
        zx9Var3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                xv6 xv6Var2 = xv6Var;
                switch (b) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        return;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        return;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        return;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        return;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        return;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        return;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        return;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(zx9Var3, tzg.r(38, 38, 16));
        zx9 zx9Var4 = new zx9(2131232092, krdVar, context);
        this.U = zx9Var4;
        zx9Var4.c(i4);
        zx9Var4.setContentDescription(qo6.M0(2131754857, null));
        zx9Var4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                xv6 xv6Var2 = xv6Var;
                switch (b) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        return;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        return;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        return;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        return;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        return;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        return;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        return;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(zx9Var4, tzg.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        ShapeDrawable Z6 = ord.Z(an.M(22.0f), ord.u0(i4, krdVar));
        f(linearLayout6, i4, Z6);
        linearLayout6.setBackground(new dy9(Z6));
        csdVar.addView(linearLayout6, tzg.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        zx9 zx9Var5 = new zx9(2131231579, krdVar, context);
        this.V = zx9Var5;
        zx9Var5.c(i4);
        zx9Var5.d();
        arrayList.add(zx9Var5);
        zx9Var5.setContentDescription(qo6.M0(2131754859, null));
        zx9Var5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                xv6 xv6Var2 = xv6Var;
                switch (b) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        return;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        return;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        return;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        return;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        return;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        return;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        return;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout6.addView(zx9Var5, tzg.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.P = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        ShapeDrawable Z7 = ord.Z(an.M(22.0f), ord.u0(i4, krdVar));
        f(linearLayout7, i4, Z7);
        linearLayout7.setBackground(new dy9(Z7));
        csdVar.addView(linearLayout7, 0, tzg.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        zx9 zx9Var6 = new zx9(2131231502, krdVar, context);
        zx9Var6.setImageDrawable(new ud(context));
        zx9Var6.c(i4);
        zx9Var6.setContentDescription(qo6.M0(2131755003, null));
        zx9Var6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                xv6 xv6Var2 = xv6Var;
                switch (b) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        return;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        return;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        return;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        return;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        return;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        return;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        return;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout7.addView(zx9Var6, tzg.r(38, 38, 16));
        jo3 jo3Var = new jo3(this, context, krdVar);
        this.J = jo3Var;
        int i7 = ord.Je;
        ShapeDrawable Z8 = ord.Z(an.M(22.0f), ord.u0(i7, krdVar));
        f(jo3Var, i7, Z8);
        jo3Var.setBackground(new dy9(Z8));
        m6h.a(jo3Var);
        linearLayout2.addView(jo3Var, tzg.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        jo3Var.setContentDescription("Send");
        jo3Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                xv6 xv6Var2 = xv6Var;
                switch (b) {
                    case 0:
                        ib2 ib2Var = (ib2) xv6Var2.a;
                        ib2Var.N.c5();
                        ib2Var.u0();
                        return;
                    case 1:
                        ((ib2) xv6Var2.a).N.i4(view3);
                        return;
                    case 2:
                        ((ib2) xv6Var2.a).N.j4();
                        return;
                    case 3:
                        ((ib2) xv6Var2.a).N.g4();
                        return;
                    case 4:
                        ((ib2) xv6Var2.a).N.k4();
                        return;
                    case 5:
                        ib2 ib2Var2 = (ib2) xv6Var2.a;
                        lz9 l2 = ib2Var2.N.l2();
                        if (l2 != null) {
                            r7c a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ib2Var2.getContext(), ib2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new yi2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((ib2) xv6Var2.a).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        iy9 iy9Var = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var != null) {
                            iy9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        iy9 iy9Var2 = ((ib2) xv6Var2.a).N.U3;
                        if (iy9Var2 != null) {
                            iy9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ib2 ib2Var3 = (ib2) xv6Var2.a;
                        new cw9(ib2Var3.M, ib2Var3.c, new yi2(xv6Var2, (byte) 21), ib2Var3.getContext()).show();
                        return;
                    case 10:
                        ((ib2) xv6Var2.a).r0();
                        return;
                    default:
                        ib2 ib2Var4 = (ib2) xv6Var2.a;
                        ib2Var4.N.m4 = null;
                        ib2Var4.l0(90, 0);
                        return;
                }
            }
        });
        jo3Var.setOnLongClickListener(new yu(xv6Var, (byte) 15));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        int i3;
        LinearLayout linearLayout = this.H;
        zx9 zx9Var = new zx9(i, this.b, linearLayout.getContext());
        zx9Var.c(ord.X5);
        if (z) {
            zx9Var.d();
            this.c0.add(zx9Var);
        }
        zx9Var.setTag(Integer.valueOf(i2));
        zx9Var.setContentDescription(ey9.l0(i2));
        zx9Var.setOnClickListener(new lb(this, i2, (byte) 6));
        this.a0.add(zx9Var);
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(zx9Var, tzg.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        int i3;
        zx9 zx9Var = new zx9(i, this.b, getContext());
        zx9Var.c(ord.Hl);
        if (z) {
            zx9Var.d();
            this.c0.add(zx9Var);
        }
        zx9Var.setTag(Integer.valueOf(i2));
        zx9Var.setContentDescription(ey9.n0(i2));
        zx9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ((ib2) zz9.this.a.a).N.h4(i2);
            }
        });
        this.b0.add(zx9Var);
        LinearLayout linearLayout = this.N;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(zx9Var, tzg.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zx9 zx9Var = (zx9) obj;
            int intValue = ((Integer) zx9Var.getTag()).intValue();
            if ((i & intValue) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            zx9Var.setSelected(z6);
            if (intValue == 1 || intValue == 2) {
                zx9Var.setEnabled(z5);
            }
        }
        zx9 zx9Var2 = this.S;
        zx9Var2.setSelected(z);
        zx9 zx9Var3 = this.U;
        zx9Var3.setSelected(z2);
        zx9Var2.setEnabled(z3);
        this.T.setEnabled(z4);
        zx9Var3.setEnabled(z3);
        this.V.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        boolean z;
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            zx9 zx9Var = (zx9) obj;
            if (i == ((Integer) zx9Var.getTag()).intValue()) {
                z = true;
            } else {
                z = false;
            }
            zx9Var.setSelected(z);
            if (z && i2 != 0) {
                zx9Var.e(i2);
            } else {
                zx9Var.a();
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        float f;
        int i;
        if (this.g0 != z || !z2) {
            this.g0 = z;
            if (z) {
                f = 1.15f;
            } else {
                f = 1.0f;
            }
            tj9 tj9Var = this.M;
            if (z2) {
                tj9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(d93.h).start();
            } else {
                tj9Var.animate().cancel();
                tj9Var.setScaleX(f);
                tj9Var.setScaleY(f);
            }
            if (z) {
                i = ord.k7;
            } else {
                i = ord.A6;
            }
            tj9Var.setColorFilter(new PorterDuffColorFilter(ord.u0(i, this.b), PorterDuff.Mode.SRC_IN));
            qj9 animatedDrawable = tj9Var.getAnimatedDrawable();
            if (animatedDrawable != null) {
                if (z) {
                    if (animatedDrawable.e0 > 34) {
                        animatedDrawable.J(0, false, false);
                    }
                    animatedDrawable.L(33);
                } else {
                    animatedDrawable.L(0);
                }
                animatedDrawable.start();
            }
        }
    }

    public final void f(View view, int i, Drawable drawable) {
        int i2;
        this.j0.add(view);
        this.k0.add(drawable);
        this.l0.add(Integer.valueOf(i));
        krd krdVar = this.b;
        this.m0.add(Integer.valueOf(ord.u0(i, krdVar)));
        if (drawable instanceof RippleDrawable) {
            i2 = ord.s(ord.u0(i, krdVar), ord.u0(ord.c6, krdVar));
        } else {
            i2 = 0;
        }
        this.n0.add(Integer.valueOf(i2));
    }

    public final void g(int i, boolean z) {
        int i2;
        float f;
        float f2;
        float f3;
        float M;
        int i3;
        float f4;
        float f5;
        float f6;
        float M2;
        float f7;
        float f8;
        float f9;
        float f10;
        float M3;
        float f11;
        float f12;
        float f13;
        float M4;
        float f14;
        if (this.e0 == i) {
            return;
        }
        this.e0 = i;
        FrameLayout frameLayout = this.L;
        int i4 = 0;
        LinearLayout linearLayout = this.x;
        csd csdVar = this.K;
        float f15 = 0.0f;
        float f16 = 0.8f;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator animate = linearLayout.animate();
            if (i == 0) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f8);
            if (i == 0) {
                f9 = 1.0f;
            } else {
                f9 = 0.8f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f9);
            if (i == 0) {
                f10 = 1.0f;
            } else {
                f10 = 0.8f;
            }
            ViewPropertyAnimator scaleY = scaleX.scaleY(f10);
            if (i == 0) {
                M3 = 0.0f;
            } else {
                M3 = an.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            d93 d93Var = d93.h;
            duration.setInterpolator(d93Var).withEndAction(new Runnable(this) {
                public final zz9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    zz9 zz9Var = this.b;
                    switch (b) {
                        case 0:
                            if (zz9Var.e0 != 0) {
                                zz9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (zz9Var.e0 != 1) {
                                zz9Var.K.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (zz9Var.e0 != 2) {
                                zz9Var.L.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            csdVar.setVisibility(0);
            ViewPropertyAnimator animate2 = csdVar.animate();
            if (i == 1) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            ViewPropertyAnimator alpha2 = animate2.alpha(f11);
            if (i == 1) {
                f12 = 1.0f;
            } else {
                f12 = 0.8f;
            }
            ViewPropertyAnimator scaleX2 = alpha2.scaleX(f12);
            if (i == 1) {
                f13 = 1.0f;
            } else {
                f13 = 0.8f;
            }
            ViewPropertyAnimator scaleY2 = scaleX2.scaleY(f13);
            if (i == 1) {
                M4 = 0.0f;
            } else {
                M4 = an.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(d93Var).withEndAction(new Runnable(this) {
                public final zz9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    zz9 zz9Var = this.b;
                    switch (b) {
                        case 0:
                            if (zz9Var.e0 != 0) {
                                zz9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (zz9Var.e0 != 1) {
                                zz9Var.K.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (zz9Var.e0 != 2) {
                                zz9Var.L.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            ViewPropertyAnimator animate3 = frameLayout.animate();
            if (i == 2) {
                f15 = 1.0f;
            }
            ViewPropertyAnimator alpha3 = animate3.alpha(f15);
            if (i == 2) {
                f14 = 1.0f;
            } else {
                f14 = 0.8f;
            }
            ViewPropertyAnimator scaleX3 = alpha3.scaleX(f14);
            if (i == 2) {
                f16 = 1.0f;
            }
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(d93Var).withEndAction(new Runnable(this) {
                public final zz9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    zz9 zz9Var = this.b;
                    switch (b) {
                        case 0:
                            if (zz9Var.e0 != 0) {
                                zz9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (zz9Var.e0 != 1) {
                                zz9Var.K.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (zz9Var.e0 != 2) {
                                zz9Var.L.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
        if (i == 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        linearLayout.setAlpha(f);
        if (i == 0) {
            f2 = 1.0f;
        } else {
            f2 = 0.8f;
        }
        linearLayout.setScaleX(f2);
        if (i == 0) {
            f3 = 1.0f;
        } else {
            f3 = 0.8f;
        }
        linearLayout.setScaleY(f3);
        if (i == 0) {
            M = 0.0f;
        } else {
            M = an.M(30.0f);
        }
        linearLayout.setTranslationY(M);
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        csdVar.setVisibility(i3);
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        csdVar.setAlpha(f4);
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        csdVar.setScaleX(f5);
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        csdVar.setScaleY(f6);
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = an.M(30.0f);
        }
        csdVar.setTranslationY(M2);
        if (i != 2) {
            i4 = 8;
        }
        frameLayout.setVisibility(i4);
        if (i == 2) {
            f15 = 1.0f;
        }
        frameLayout.setAlpha(f15);
        if (i == 2) {
            f7 = 1.0f;
        } else {
            f7 = 0.8f;
        }
        frameLayout.setScaleX(f7);
        if (i == 2) {
            f16 = 1.0f;
        }
        frameLayout.setScaleY(f16);
    }

    public ImageView getAddButton() {
        return this.I;
    }

    public FrameLayout getBottomContainer() {
        return this.s;
    }

    public FrameLayout getBottomInnerContainer() {
        return this.w;
    }

    public LinearLayout getBottomPanel() {
        return this.x;
    }

    public View getEmojiButton() {
        return this.y;
    }

    public z12 getSendButton() {
        return this.J;
    }

    public void setBackVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.f.setVisibility(i);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        f22 f22Var;
        String str;
        if (z) {
            f22Var = f22.d;
        } else {
            f22Var = f22.e;
        }
        h22 h22Var = this.y;
        h22Var.j(f22Var, true);
        if (z) {
            str = "Keyboard";
        } else {
            str = "Emoji";
        }
        h22Var.setContentDescription(str);
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((zx9) obj).setPremiumLocked(z);
        }
    }

    public void setQuoteState(boolean z) {
        this.W.setSelected(z);
    }

    public void setSelectedBlockType(int i) {
        d(i, 0);
    }

    public void setSendEditing(boolean z) {
        int i;
        if (z) {
            i = 2131231511;
        } else {
            i = 2131232725;
        }
        this.J.setResourceId(i);
    }

    public void setSendEnabled(boolean z) {
        float f;
        jo3 jo3Var = this.J;
        if (jo3Var.isEnabled() == z) {
            return;
        }
        jo3Var.setEnabled(z);
        ViewPropertyAnimator animate = jo3Var.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        g19.t(animate, f, 150L);
    }

    public void setSendLoading(boolean z) {
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        this.J.invalidate();
    }

    public void setTopButtonsOffset(int i) {
        LinearLayout linearLayout = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.topMargin != i) {
            layoutParams.topMargin = i;
            linearLayout.setLayoutParams(layoutParams);
        }
        ImageView imageView = this.f;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        if (layoutParams2.topMargin != i) {
            layoutParams2.topMargin = i;
            imageView.setLayoutParams(layoutParams2);
        }
    }

    public void setTopButtonsTranslationY(float f) {
        this.h.setTranslationY(f);
        this.f.setTranslationY(f);
    }

    public void setTopGradientVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.c.setVisibility(i);
    }

    public void setTopPanelVisible(boolean z) {
        int i;
        int i2 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.e.setVisibility(i);
        if (z) {
            i2 = 0;
        }
        this.c.setVisibility(i2);
    }

    @Override
    public final void updateColors() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz9.updateColors():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
