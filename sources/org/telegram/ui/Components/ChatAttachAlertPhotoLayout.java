package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public class ChatAttachAlertPhotoLayout extends k12 implements hq7 {
    public static boolean x1;
    public boolean A0;
    public float B0;
    public float C0;
    public boolean D0;
    public final Drawable E;
    public boolean E0;
    public final n52 F;
    public final Rect F0;
    public final ar0 G;
    public float G0;
    public final b62 H;
    public boolean H0;
    public final n34 I;
    public boolean I0;
    public final yb9 J;
    public boolean J0;
    public int K;
    public boolean K0;
    public boolean L;
    public int L0;
    public byte M;
    public int M0;
    public int N;
    public byte N0;
    public boolean O;
    public boolean O0;
    public AnimatorSet P;
    public boolean P0;
    public x52 Q;
    public boolean Q0;
    public final y52 R;
    public boolean R0;
    public final v52 S;
    public boolean S0;
    public final ImageView[] T;
    public int T0;
    public boolean U;
    public lu4 U0;
    public final float[] V;
    public lu4 V0;
    public final int[] W;
    public ArrayList W0;
    public nv4 X0;
    public nv4 Y0;
    public final e52 Z0;
    public float a0;
    public final z52 a1;
    public float b0;
    public float b1;
    public boolean c0;
    public boolean c1;
    public boolean d0;
    public final a8 d1;
    public boolean e0;
    public final a8 e1;
    public float f0;
    public final a8 f1;
    public final int[] g0;
    public final a8 g1;
    public int h0;
    public final a8 h1;
    public k52 i0;
    public final a87 i1;
    public final DecelerateInterpolator j0;
    public final boolean j1;
    public final zc k0;
    public final pn k1;
    public final ShutterButton l0;
    public boolean l1;
    public final g8d m0;
    public final q52 m1;
    public final boolean n;
    public AnimatorSet n0;
    public final bh n1;
    public Runnable o0;
    public uq6 o1;
    public Boolean p0;
    public boolean p1;
    public final TextView q0;
    public float q1;
    public final n52 r;
    public final TextView r0;
    public float r1;
    public final zr s;
    public final ImageView s0;
    public float s1;
    public boolean t0;
    public float t1;
    public boolean u0;
    public float u1;
    public boolean v0;
    public ViewPropertyAnimator v1;
    public final b62 w;
    public boolean w0;
    public int w1;
    public final s52 x;
    public boolean x0;
    public final TextView y;
    public boolean y0;
    public boolean z0;
    public static final ArrayList y1 = new ArrayList();
    public static final HashMap z1 = new HashMap();
    public static final ArrayList A1 = new ArrayList();
    public static int B1 = -1;
    public static final zh4 C1 = new zh4((byte) 4);

    public ChatAttachAlertPhotoLayout(s12 s12Var, Context context, boolean z, boolean z2, trb trbVar) {
        super(s12Var, trbVar, context);
        boolean z3;
        this.T = new ImageView[2];
        this.V = new float[2];
        this.W = new int[2];
        this.g0 = new int[5];
        this.j0 = new DecelerateInterpolator(1.5f);
        this.p0 = null;
        this.F0 = new Rect();
        int M = hl.M(80.0f);
        this.L0 = M;
        this.M0 = M;
        this.N0 = (byte) 3;
        this.Z0 = new e52(this, (byte) 5);
        z52 z52Var = new z52(this);
        this.a1 = z52Var;
        this.c1 = true;
        this.k1 = new pn((int[]) null);
        this.m1 = new q52(this);
        this.j1 = z;
        this.n = z2;
        ArrayList arrayList = rv4.a().c;
        if (!arrayList.contains(z52Var)) {
            arrayList.add(z52Var);
        }
        lq7.e().b(this, lq7.o4);
        ex0 ex0Var = s12Var.c;
        s12 s12Var2 = this.b;
        if (s12Var2.N2 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.l1 = z3;
        s52 s52Var = new s52(this, context, s12Var2.U2.t(), trbVar, (byte) 0);
        this.x = s52Var;
        s52Var.setSubMenuOpenSide(1);
        FrameLayout.LayoutParams d = rwe.d(-2, -1.0f, 51, 60.0f, 0.0f, 40.0f, 0.0f);
        d.topMargin = hl.m;
        this.b.U2.addView(s52Var, 0, d);
        s52Var.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                x52 x52Var;
                x52 x52Var2;
                byte b = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.x1;
                        if (!chatAttachAlertPhotoLayout.U && (x52Var = chatAttachAlertPhotoLayout.Q) != null && x52Var.isInited() && chatAttachAlertPhotoLayout.c0) {
                            String currentFlashMode = chatAttachAlertPhotoLayout.Q.getCameraSession().getCurrentFlashMode();
                            String nextFlashMode = chatAttachAlertPhotoLayout.Q.getCameraSession().getNextFlashMode();
                            if (!currentFlashMode.equals(nextFlashMode)) {
                                chatAttachAlertPhotoLayout.Q.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                chatAttachAlertPhotoLayout.U = true;
                                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.T;
                                ImageView imageView = imageViewArr[0];
                                if (imageView == view) {
                                    imageView = imageViewArr[1];
                                }
                                imageView.setVisibility(0);
                                ChatAttachAlertPhotoLayout.s0(imageView, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, 0.0f, hl.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, property, -hl.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(v43.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView));
                                animatorSet.start();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = ChatAttachAlertPhotoLayout.x1;
                        chatAttachAlertPhotoLayout.x.U(null, null);
                        return;
                    case 2:
                        boolean z6 = ChatAttachAlertPhotoLayout.x1;
                        if (chatAttachAlertPhotoLayout.Q != null) {
                            chatAttachAlertPhotoLayout.n0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.Q.getCameraSessionObject());
                            return;
                        }
                        return;
                    default:
                        boolean z7 = ChatAttachAlertPhotoLayout.x1;
                        if (!chatAttachAlertPhotoLayout.t0 && (x52Var2 = chatAttachAlertPhotoLayout.Q) != null && x52Var2.isInited()) {
                            chatAttachAlertPhotoLayout.d0 = false;
                            chatAttachAlertPhotoLayout.Q.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new m52(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = xrb.j5;
        vsb.X(textView, i, trbVar);
        textView.setText(xd6.M0(2131752195, null));
        textView.setTypeface(hl.o());
        Drawable e = b00.e(context, 2131231259);
        this.E = e;
        vsb.x(this, e, i, trbVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, hl.M(10.0f), 0);
        s52Var.addView(textView, rwe.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        V(false);
        a87 a87Var = new a87(context, 2131624141, xd6.M0(2131752533, null), 2131624140, xd6.M0(2131752532, null), trbVar);
        this.i1 = a87Var;
        a87Var.a(!this.b.W1, false);
        this.h1 = this.b.X2.e(7, 2131232428, xd6.M0(2131753942, null));
        this.b.X2.a(5);
        this.b.X2.e(4, 2131232273, xd6.M0(2131747515, null));
        this.e1 = this.b.X2.e(1, 2131232140, xd6.M0(2131745305, null));
        this.b.X2.e(0, 2131232419, xd6.M0(2131745304, null));
        this.b.X2.a(6);
        this.d1 = this.b.X2.e(3, 2131232384, xd6.M0(2131751111, null));
        this.f1 = this.b.X2.e(2, 2131231872, xd6.M0(2131745341, null));
        r7 r7Var = this.b.X2;
        r7Var.q();
        a87Var.setMinimumWidth(hl.M(196.0f));
        a87Var.setTag(8);
        r7Var.b.addView(a87Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a87Var.getLayoutParams();
        if (xd6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = hl.M(48.0f);
        a87Var.setLayoutParams(layoutParams);
        a87Var.setOnClickListener(new s6(r7Var, (byte) 3));
        this.g1 = this.b.X2.e(9, 2131231816, xd6.M0(2131747449, null));
        this.b.X2.setFitSubItems(true);
        n52 n52Var = new n52(this, context, trbVar, (byte) 1);
        this.F = n52Var;
        n52Var.setFastScrollEnabled(1);
        n52Var.setFastScrollVisible(true);
        n52Var.getFastScroll().setAlpha(0.0f);
        n52Var.getFastScroll().a = false;
        n52Var.getFastScroll().i0 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
        b62 b62Var = new b62(this, context, z2);
        this.H = b62Var;
        n52Var.setAdapter(b62Var);
        lb9 b = n52Var.getRecycledViewPool().b(0);
        b.b = (byte) 64;
        ArrayList arrayList2 = b.a;
        while (arrayList2.size() > 64) {
            se4.w(1, arrayList2);
        }
        n52 n52Var2 = this.F;
        y52 y52Var = new y52(this, n52Var2);
        this.R = y52Var;
        n52Var2.i(y52Var);
        b62 b62Var2 = this.H;
        for (int i2 = 0; i2 < 8; i2++) {
            b62Var2.h.add(b62Var2.L());
        }
        b62Var2.getClass();
        this.F.setClipToPadding(false);
        this.F.setItemAnimator(null);
        this.F.setLayoutAnimation(null);
        this.F.setVerticalScrollBarEnabled(false);
        vsb.H(this.F, xrb.A5, trbVar);
        addView(this.F, rwe.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.F.setOnScrollListener(new t52(this, (byte) 0));
        ar0 ar0Var = new ar0(this, this.L0, (byte) 2);
        this.G = ar0Var;
        ar0Var.O = new cr1(this, (byte) 2);
        this.F.setLayoutManager(ar0Var);
        n52 n52Var3 = this.F;
        bh bhVar = new bh(this, z2, trbVar, (byte) 5);
        this.n1 = bhVar;
        n52Var3.setOnItemClickListener(bhVar);
        this.F.setOnItemLongClickListener(new a52(this, (byte) 2));
        yb9 yb9Var = new yb9(new rq9(this, (byte) 20));
        this.J = yb9Var;
        this.F.F.add(yb9Var);
        setBlur3Capture(this.F);
        this.d = this.F;
        this.f = true;
        n34 n34Var = new n34(context, trbVar);
        this.I = n34Var;
        n34Var.setText(xd6.M0(2131747903, null));
        n34Var.setOnTouchListener(null);
        n34Var.setTextSize(16);
        addView(n34Var, rwe.c(-2.0f, -1));
        if (this.c1) {
            n34Var.b();
        } else {
            n34Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        v52 v52Var = new v52(context, paint);
        this.S = v52Var;
        hl.U3(v52Var, false, 1.0f, true, false);
        v52Var.setBackgroundResource(2131232797);
        v52Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        v52Var.setTextSize(1, 15.0f);
        v52Var.setTypeface(hl.o());
        v52Var.setAlpha(0.0f);
        v52Var.setTextColor(-1);
        v52Var.setPadding(hl.M(24.0f), hl.M(5.0f), hl.M(10.0f), hl.M(5.0f));
        ex0Var.addView(v52Var, rwe.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        zc zcVar = new zc((byte) 11, context, this);
        this.k0 = zcVar;
        zcVar.setVisibility(8);
        zcVar.setAlpha(0.0f);
        ex0Var.addView(zcVar, rwe.e(-1, 126, 83));
        TextView textView2 = new TextView(context);
        this.q0 = textView2;
        textView2.setBackgroundResource(2131232555);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(hl.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 2131232553, 0);
        textView2.setCompoundDrawablePadding(hl.M(4.0f));
        textView2.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        ex0Var.addView(textView2, rwe.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                x52 x52Var;
                x52 x52Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.x1;
                        if (!chatAttachAlertPhotoLayout.U && (x52Var = chatAttachAlertPhotoLayout.Q) != null && x52Var.isInited() && chatAttachAlertPhotoLayout.c0) {
                            String currentFlashMode = chatAttachAlertPhotoLayout.Q.getCameraSession().getCurrentFlashMode();
                            String nextFlashMode = chatAttachAlertPhotoLayout.Q.getCameraSession().getNextFlashMode();
                            if (!currentFlashMode.equals(nextFlashMode)) {
                                chatAttachAlertPhotoLayout.Q.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                chatAttachAlertPhotoLayout.U = true;
                                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.T;
                                ImageView imageView = imageViewArr[0];
                                if (imageView == view) {
                                    imageView = imageViewArr[1];
                                }
                                imageView.setVisibility(0);
                                ChatAttachAlertPhotoLayout.s0(imageView, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, 0.0f, hl.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, property, -hl.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(v43.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView));
                                animatorSet.start();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = ChatAttachAlertPhotoLayout.x1;
                        chatAttachAlertPhotoLayout.x.U(null, null);
                        return;
                    case 2:
                        boolean z6 = ChatAttachAlertPhotoLayout.x1;
                        if (chatAttachAlertPhotoLayout.Q != null) {
                            chatAttachAlertPhotoLayout.n0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.Q.getCameraSessionObject());
                            return;
                        }
                        return;
                    default:
                        boolean z7 = ChatAttachAlertPhotoLayout.x1;
                        if (!chatAttachAlertPhotoLayout.t0 && (x52Var2 = chatAttachAlertPhotoLayout.Q) != null && x52Var2.isInited()) {
                            chatAttachAlertPhotoLayout.d0 = false;
                            chatAttachAlertPhotoLayout.Q.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new m52(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        g8d g8dVar = new g8d(context);
        this.m0 = g8dVar;
        g8dVar.setVisibility(8);
        g8dVar.setAlpha(0.0f);
        ex0Var.addView(g8dVar, rwe.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        g8dVar.setDelegate(new a52(this, (byte) 3));
        ?? view = new View(context);
        view.b = new DecelerateInterpolator();
        view.x = new wk7(view, (byte) 29);
        view.a = view.getResources().getDrawable(2131230931);
        Paint paint2 = new Paint(1);
        view.c = paint2;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        paint2.setColor(-1);
        Paint paint3 = new Paint(1);
        view.d = paint3;
        paint3.setStyle(style);
        paint3.setColor(-3324089);
        view.f = koa.a;
        this.l0 = view;
        zcVar.addView((View) view, rwe.e(84, 84, 17));
        view.setDelegate(new l52(this, trbVar, ex0Var));
        view.setFocusable(true);
        view.setContentDescription(xd6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.s0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        zcVar.addView(imageView, rwe.e(48, 48, 21));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                x52 x52Var;
                x52 x52Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.x1;
                        if (!chatAttachAlertPhotoLayout.U && (x52Var = chatAttachAlertPhotoLayout.Q) != null && x52Var.isInited() && chatAttachAlertPhotoLayout.c0) {
                            String currentFlashMode = chatAttachAlertPhotoLayout.Q.getCameraSession().getCurrentFlashMode();
                            String nextFlashMode = chatAttachAlertPhotoLayout.Q.getCameraSession().getNextFlashMode();
                            if (!currentFlashMode.equals(nextFlashMode)) {
                                chatAttachAlertPhotoLayout.Q.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                chatAttachAlertPhotoLayout.U = true;
                                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.T;
                                ImageView imageView2 = imageViewArr[0];
                                if (imageView2 == view2) {
                                    imageView2 = imageViewArr[1];
                                }
                                imageView2.setVisibility(0);
                                ChatAttachAlertPhotoLayout.s0(imageView2, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, hl.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -hl.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(v43.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view2, imageView2));
                                animatorSet.start();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = ChatAttachAlertPhotoLayout.x1;
                        chatAttachAlertPhotoLayout.x.U(null, null);
                        return;
                    case 2:
                        boolean z6 = ChatAttachAlertPhotoLayout.x1;
                        if (chatAttachAlertPhotoLayout.Q != null) {
                            chatAttachAlertPhotoLayout.n0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.Q.getCameraSessionObject());
                            return;
                        }
                        return;
                    default:
                        boolean z7 = ChatAttachAlertPhotoLayout.x1;
                        if (!chatAttachAlertPhotoLayout.t0 && (x52Var2 = chatAttachAlertPhotoLayout.Q) != null && x52Var2.isInited()) {
                            chatAttachAlertPhotoLayout.d0 = false;
                            chatAttachAlertPhotoLayout.Q.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new m52(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setContentDescription(xd6.M0(2131754747, null));
        for (int i3 = 0; i3 < 2; i3++) {
            this.T[i3] = new ImageView(context);
            this.T[i3].setScaleType(ImageView.ScaleType.CENTER);
            this.T[i3].setVisibility(4);
            this.k0.addView(this.T[i3], rwe.e(48, 48, 51));
            this.T[i3].setOnClickListener(new View.OnClickListener(this) {
                public final ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    x52 x52Var;
                    x52 x52Var2;
                    byte b2 = r2;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    switch (b2) {
                        case 0:
                            boolean z4 = ChatAttachAlertPhotoLayout.x1;
                            if (!chatAttachAlertPhotoLayout.U && (x52Var = chatAttachAlertPhotoLayout.Q) != null && x52Var.isInited() && chatAttachAlertPhotoLayout.c0) {
                                String currentFlashMode = chatAttachAlertPhotoLayout.Q.getCameraSession().getCurrentFlashMode();
                                String nextFlashMode = chatAttachAlertPhotoLayout.Q.getCameraSession().getNextFlashMode();
                                if (!currentFlashMode.equals(nextFlashMode)) {
                                    chatAttachAlertPhotoLayout.Q.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                    chatAttachAlertPhotoLayout.U = true;
                                    ImageView[] imageViewArr = chatAttachAlertPhotoLayout.T;
                                    ImageView imageView2 = imageViewArr[0];
                                    if (imageView2 == view2) {
                                        imageView2 = imageViewArr[1];
                                    }
                                    imageView2.setVisibility(0);
                                    ChatAttachAlertPhotoLayout.s0(imageView2, nextFlashMode);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    Property property = View.TRANSLATION_Y;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, hl.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -hl.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(v43.f);
                                    animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view2, imageView2));
                                    animatorSet.start();
                                    return;
                                }
                                return;
                            }
                            return;
                        case 1:
                            boolean z5 = ChatAttachAlertPhotoLayout.x1;
                            chatAttachAlertPhotoLayout.x.U(null, null);
                            return;
                        case 2:
                            boolean z6 = ChatAttachAlertPhotoLayout.x1;
                            if (chatAttachAlertPhotoLayout.Q != null) {
                                chatAttachAlertPhotoLayout.n0(null, false, false);
                                CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.Q.getCameraSessionObject());
                                return;
                            }
                            return;
                        default:
                            boolean z7 = ChatAttachAlertPhotoLayout.x1;
                            if (!chatAttachAlertPhotoLayout.t0 && (x52Var2 = chatAttachAlertPhotoLayout.Q) != null && x52Var2.isInited()) {
                                chatAttachAlertPhotoLayout.d0 = false;
                                chatAttachAlertPhotoLayout.Q.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new m52(chatAttachAlertPhotoLayout, (byte) 0));
                                duration.start();
                                return;
                            }
                            return;
                    }
                }
            });
            this.T[i3].setContentDescription("flash mode " + i3);
        }
        TextView textView3 = new TextView(context);
        this.r0 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setText(xd6.M0(2131743915, null));
        textView3.setShadowLayer(hl.M(3.33333f), 0.0f, hl.M(0.666f), 1275068416);
        textView3.setPadding(hl.M(6.0f), 0, hl.M(6.0f), 0);
        this.k0.addView(textView3, rwe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        n52 n52Var4 = new n52(this, context, trbVar, (byte) 0);
        this.r = n52Var4;
        n52Var4.setVerticalScrollBarEnabled(true);
        b62 b62Var3 = new b62(this, context, false);
        this.w = b62Var3;
        n52Var4.setAdapter(b62Var3);
        for (int i4 = 0; i4 < 8; i4++) {
            b62Var3.h.add(b62Var3.L());
        }
        n52Var4.setClipToPadding(false);
        n52Var4.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        n52Var4.setItemAnimator(null);
        n52Var4.setLayoutAnimation(null);
        n52Var4.setOverScrollMode(2);
        n52Var4.setVisibility(4);
        n52Var4.setAlpha(0.0f);
        ex0Var.addView(n52Var4, rwe.c(80.0f, -1));
        zr zrVar = new zr((byte) 3, 0, false);
        this.s = zrVar;
        n52Var4.setLayoutManager(zrVar);
        n52Var4.setOnItemClickListener(new m5((byte) 2));
    }

    public static boolean T() {
        HashMap hashMap = z1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                if (entry.getValue() instanceof uq6) {
                    uq6 uq6Var = (uq6) entry.getValue();
                    if (uq6Var.d() && uq6Var.i()) {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean U() {
        CharSequence charSequence;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = A1;
            if (i >= arrayList.size()) {
                break;
            }
            Object obj = z1.get(arrayList.get(i));
            if (obj instanceof uq6) {
                charSequence = ((uq6) obj).a;
            } else if (obj instanceof yq6) {
                charSequence = ((yq6) obj).I;
            } else {
                charSequence = null;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                i2++;
            }
            i++;
        }
        if (i2 > 1) {
            return false;
        }
        return true;
    }

    public static boolean f0() {
        HashMap hashMap = z1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                if ((entry.getValue() instanceof uq6) && ((uq6) entry.getValue()).d()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int getTopScrollOffset() {
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + hl.M(7.0f) + this.w1;
    }

    public static void i0() {
        if (rv4.a().d == null) {
            MediaController.R();
        }
    }

    public static void s0(ImageView imageView, String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case 3551:
                if (str.equals("on")) {
                    c = 0;
                    break;
                }
                break;
            case 109935:
                if (str.equals("off")) {
                    c = 1;
                    break;
                }
                break;
            case 3005871:
                if (str.equals("auto")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                imageView.setImageResource(2131231200);
                imageView.setContentDescription(xd6.M0(2131754909, null));
                return;
            case 1:
                imageView.setImageResource(2131231199);
                imageView.setContentDescription(xd6.M0(2131754910, null));
                return;
            case 2:
                imageView.setImageResource(2131231198);
                imageView.setContentDescription(xd6.M0(2131754911, null));
                return;
            default:
                return;
        }
    }

    public void setAlertKeepScreenOn(boolean z) {
        Window window = this.b.getWindow();
        if (window != null) {
            View peekDecorView = window.peekDecorView();
            if (peekDecorView != null && !peekDecorView.isAttachedToWindow()) {
                return;
            }
            if (z) {
                window.addFlags(128);
            } else {
                window.clearFlags(128);
            }
        }
    }

    @Override
    public final void A() {
        ShutterButton shutterButton = this.l0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.R0;
        x52 x52Var = this.Q;
        koa koaVar = koa.a;
        koa koaVar2 = koa.b;
        if (!z) {
            if (x52Var != null && shutterButton.getState() == koaVar2) {
                p0();
                CameraController.getInstance().stopVideoRecording(this.Q.getCameraSession(), false);
                shutterButton.a(koaVar);
            }
            if (this.c0) {
                c0(false);
            }
            g0(true);
            return;
        }
        if (x52Var != null && shutterButton.getState() == koaVar2) {
            shutterButton.a(koaVar);
        }
        this.R0 = false;
    }

    public final void A0() {
        ArrayList arrayList;
        if (this.b.Z1 instanceof cv1) {
            n52 n52Var = this.F;
            int childCount = n52Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = A1;
                if (i >= childCount) {
                    break;
                }
                View childAt = n52Var.getChildAt(i);
                if (childAt instanceof ib8) {
                    ib8 ib8Var = (ib8) childAt;
                    uq6 e0 = e0(((Integer) ib8Var.getTag()).intValue());
                    if (e0 != null) {
                        ib8Var.setNum(arrayList.indexOf(Integer.valueOf(e0.C)));
                    }
                }
                i++;
            }
            n52 n52Var2 = this.r;
            int childCount2 = n52Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = n52Var2.getChildAt(i2);
                if (childAt2 instanceof ib8) {
                    ib8 ib8Var2 = (ib8) childAt2;
                    uq6 e02 = e0(((Integer) ib8Var2.getTag()).intValue());
                    if (e02 != null) {
                        ib8Var2.setNum(arrayList.indexOf(Integer.valueOf(e02.C)));
                    }
                }
            }
        }
    }

    public final void B0() {
        ArrayList arrayList;
        b62 b62Var;
        HashMap hashMap;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        s12 s12Var = this.b;
        org.telegram.ui.ActionBar.e eVar = s12Var.Z1;
        org.telegram.ui.ActionBar.e eVar2 = s12Var.Z1;
        if (eVar instanceof cv1) {
            n52 n52Var = this.F;
            int childCount = n52Var.getChildCount();
            int i2 = 0;
            while (true) {
                arrayList = A1;
                b62Var = this.H;
                hashMap = z1;
                int i3 = -1;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = n52Var.getChildAt(i2);
                if (childAt instanceof ib8) {
                    ib8 ib8Var = (ib8) childAt;
                    int S = RecyclerView.S(childAt);
                    if (b62Var.f && S > this.N0) {
                        S--;
                    }
                    if (b62Var.d && this.U0 == this.V0) {
                        S--;
                    }
                    uq6 e0 = e0(S);
                    if (e0 != null && e0.M) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    ib8Var.setHasSpoiler(z5);
                    if (e0 != null && e0.c()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    ib8Var.setHighQuality(z6);
                    if ((eVar2 instanceof cv1) && s12Var.Q3) {
                        if (e0 != null) {
                            i3 = arrayList.indexOf(Integer.valueOf(e0.C));
                        }
                        if (e0 != null && hashMap.containsKey(Integer.valueOf(e0.C))) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        ib8Var.b(i3, z8, true);
                    } else {
                        if (e0 != null && hashMap.containsKey(Integer.valueOf(e0.C))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        ib8Var.b(-1, z7, true);
                    }
                }
                i2++;
            }
            n52 n52Var2 = this.r;
            int childCount2 = n52Var2.getChildCount();
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = n52Var2.getChildAt(i4);
                if (childAt2 instanceof ib8) {
                    ib8 ib8Var2 = (ib8) childAt2;
                    int S2 = RecyclerView.S(childAt2);
                    if (b62Var.f && S2 > this.N0) {
                        S2--;
                    }
                    if (b62Var.d && this.U0 == this.V0) {
                        S2--;
                    }
                    uq6 e02 = e0(S2);
                    if (e02 != null && e02.M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ib8Var2.setHasSpoiler(z);
                    if (e02 != null && e02.c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ib8Var2.setHighQuality(z2);
                    if ((eVar2 instanceof cv1) && s12Var.Q3) {
                        if (e02 != null) {
                            i = arrayList.indexOf(Integer.valueOf(e02.C));
                        } else {
                            i = -1;
                        }
                        if (e02 != null && hashMap.containsKey(Integer.valueOf(e02.C))) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ib8Var2.b(i, z4, true);
                    } else {
                        if (e02 != null && hashMap.containsKey(Integer.valueOf(e02.C))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ib8Var2.b(-1, z3, true);
                    }
                }
            }
        }
    }

    @Override
    public final void C(int r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.C(int, int):void");
    }

    public final void C0(boolean z) {
        boolean z2;
        TextView textView = this.q0;
        if (textView != null) {
            s12 s12Var = this.b;
            byte b = s12Var.N2;
            TextView textView2 = s12Var.g3;
            if (b == 0 && !s12Var.Q2 && !s12Var.B1) {
                HashMap hashMap = z1;
                Iterator it = hashMap.entrySet().iterator();
                int i = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (true) {
                    z2 = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((uq6) ((Map.Entry) it.next()).getValue()).b) {
                        z3 = true;
                    } else {
                        z4 = true;
                    }
                    if (z3 && z4) {
                        break;
                    }
                }
                int max = Math.max(1, hashMap.size());
                if (z3) {
                    if (z4) {
                        textView.setText(xd6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                        if (max != this.N || z) {
                            textView2.setText(xd6.G(max, "MediaSelected", new Object[0]));
                        }
                    } else {
                        textView.setText(xd6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                        if (max != this.N || z) {
                            textView2.setText(xd6.G(max, "VideosSelected", new Object[0]));
                        }
                    }
                } else {
                    textView.setText(xd6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                    if (max != this.N || z) {
                        textView2.setText(xd6.G(max, "PhotosSelected", new Object[0]));
                    }
                }
                if (max <= 1) {
                    z2 = false;
                }
                s12Var.G1 = z2;
                s12Var.j3.setVisibility((!z2 || s12Var.N2 == 2) ? 8 : 8);
                this.N = max;
            }
        }
    }

    @Override
    public final void D() {
        s12 s12Var = this.b;
        if (s12Var.isShowing() && !s12Var.J && !PhotoViewer.r0().V0()) {
            V(false);
        }
    }

    @Override
    public final void E(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.E(int):void");
    }

    @Override
    public final boolean G(int i) {
        if (this.c0) {
            if (i == 24 || i == 25 || i == 79 || i == 85) {
                ((l52) this.l0.getDelegate()).a();
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void H(k12 k12Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.v1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.x.setVisibility(0);
        boolean z = k12Var instanceof j62;
        TextView textView = this.y;
        if (!z) {
            b0();
            textView.setAlpha(1.0f);
        } else {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(v43.j);
            this.v1 = interpolator;
            interpolator.start();
        }
        this.b.U2.setTitle("");
        this.G.g1(0, 0);
        if (z) {
            this.F.post(new gy1(this, k12Var, (byte) 19));
        }
        W();
        q0();
    }

    @Override
    public final void I() {
        this.O = false;
        x52 x52Var = this.Q;
        if (x52Var != null) {
            x52Var.setVisibility(0);
        }
        if (this.v0) {
            this.v0 = false;
            V(true);
        }
    }

    @Override
    public final void J() {
        this.F.B0(0);
    }

    public final int Q(uq6 uq6Var, int i) {
        boolean z;
        Integer valueOf = Integer.valueOf(uq6Var.C);
        HashMap hashMap = z1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = A1;
        if (containsKey) {
            uq6Var.N = 0L;
            uq6Var.M = false;
            uq6Var.O = null;
            uq6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            C0(false);
            A0();
            if (i >= 0) {
                uq6Var.e();
                this.m1.X(i);
            }
            return indexOf;
        }
        uq6Var.N = getStarsPrice();
        if (getStarsPrice() > 0) {
            z = true;
        } else {
            z = false;
        }
        uq6Var.M = z;
        uq6Var.R = false;
        if (f0()) {
            uq6Var.O = Boolean.valueOf(!T());
        }
        uq6Var.z = Boolean.valueOf(uq6Var.c());
        boolean Y = Y(true);
        hashMap.put(valueOf, uq6Var);
        arrayList.add(valueOf);
        if (Y) {
            B0();
            return -1;
        }
        C0(true);
        return -1;
    }

    public final void R() {
        x52 x52Var = this.Q;
        if (x52Var != null) {
            if (!this.c0) {
                x52Var.setTranslationX(this.V[0]);
            }
            int i = this.L0;
            int M = hl.M(2.0f) + (i << 1);
            if (!this.c0) {
                this.Q.setClipTop((int) this.a0);
                this.Q.setClipBottom((int) this.b0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
                if (layoutParams.height != M || layoutParams.width != i) {
                    layoutParams.width = i;
                    layoutParams.height = M;
                    this.Q.setLayoutParams(layoutParams);
                    hl.d3(new gy1(this, layoutParams, (byte) 20));
                }
            }
        }
    }

    public final void S() {
        boolean z;
        View view;
        ou4 ou4Var;
        int i;
        lu4 lu4Var;
        boolean z2;
        boolean z3;
        int i2;
        lu4 lu4Var2;
        lu4 lu4Var3;
        lu4 lu4Var4;
        if (this.Y0 == null) {
            return;
        }
        if (PhotoViewer.r0().V0() && !MediaController.Z1) {
            hl.e3(this.Z0, 500L);
            return;
        }
        nv4 nv4Var = this.Y0;
        pn pnVar = null;
        this.Y0 = null;
        lu4 lu4Var5 = this.U0;
        if (lu4Var5 == this.V0) {
            z = true;
        } else {
            z = false;
        }
        b62 b62Var = this.H;
        Object[] N = b62Var.N();
        ar0 ar0Var = this.G;
        int K0 = ar0Var.K0();
        if (K0 != -1) {
            view = ar0Var.m(K0);
        } else {
            view = null;
        }
        n52 n52Var = this.F;
        if (view != null) {
            i = fb9.y(view) - n52Var.getPaddingTop();
            if (K0 < N.length) {
                Object obj = N[K0];
                if ((obj instanceof ou4) && (lu4Var4 = this.U0) != null) {
                    ou4[] ou4VarArr = lu4Var4.e;
                    if (ou4VarArr.length > 0 && obj != ou4VarArr[0]) {
                        ou4Var = (ou4) obj;
                    }
                }
            }
            ou4Var = null;
        } else {
            ou4Var = null;
            i = 0;
            K0 = -1;
        }
        this.X0 = nv4Var;
        C1.Z(nv4Var, new h22((byte) 8));
        if (nv4Var == null) {
            lu4Var = null;
        } else if (u0()) {
            lu4Var = nv4Var.e;
        } else {
            lu4Var = nv4Var.f;
        }
        this.V0 = lu4Var;
        lu4 lu4Var6 = this.U0;
        s12 s12Var = this.b;
        if (lu4Var6 != null && !z && (s12Var == null || !s12Var.A1)) {
            lu4 c = nv4Var.c(lu4Var6);
            if (c != null) {
                lu4Var3 = c;
            } else {
                lu4Var3 = this.V0;
            }
            this.U0 = lu4Var3;
            if (c == null) {
                this.y.setText(xd6.M0(2131752195, null));
            }
        } else {
            this.U0 = lu4Var;
        }
        this.c1 = false;
        this.I.c();
        if (lu4Var5 != null && (lu4Var2 = this.U0) != null && lu4Var5.a == lu4Var2.a && lu4Var5.b == lu4Var2.b) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (n52Var.H && s12Var.isShowing() && s12Var.v2 == this) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && z3) {
            ou4[] ou4VarArr2 = lu4Var5.e;
            ou4[] ou4VarArr3 = this.U0.e;
            ?? obj2 = new Object();
            obj2.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= ou4VarArr2.length && i4 >= ou4VarArr3.length) {
                    break;
                } else if (i3 < ou4VarArr2.length && i4 < ou4VarArr3.length) {
                    ou4 ou4Var2 = ou4VarArr2[i3];
                    ou4 ou4Var3 = ou4VarArr3[i4];
                    if (ou4Var2 != ou4Var3) {
                        int a = ou4.a(ou4Var2, ou4Var3);
                        if (a == 0) {
                            if (!ou4Var2.c(ou4Var3)) {
                                obj2.a(2, i4, 1);
                            }
                        } else if (a < 0) {
                            obj2.a(0, i4, 1);
                            i3++;
                        } else {
                            obj2.a(1, i4, 1);
                            i4++;
                        }
                    }
                    i3++;
                    i4++;
                } else if (i3 < ou4VarArr2.length) {
                    obj2.a(0, i4, ou4VarArr2.length - i3);
                    i3 = ou4VarArr2.length;
                } else {
                    obj2.a(1, i4, ou4VarArr3.length - i4);
                    i4 = ou4VarArr3.length;
                }
            }
            pnVar = new pn(obj2.a, obj2.b, obj2.c, (int[]) obj2.e);
        }
        Object[] N2 = b62Var.N();
        if (pnVar != null && pnVar.d + pnVar.e <= 300) {
            i2 = 0;
            g18.a(new p52(N, N2), false).c(b62Var);
            b62Var.l(0, b62Var.b());
        } else {
            i2 = 0;
            b62Var.f();
        }
        if (K0 != -1 && z2 && z3) {
            if (ou4Var != null) {
                while (true) {
                    if (i2 >= N2.length) {
                        break;
                    }
                    Object obj3 = N2[i2];
                    if (obj3 instanceof ou4) {
                        ou4 ou4Var4 = (ou4) obj3;
                        if (ou4Var4.a == ou4Var.a && ou4Var4.c == ou4Var.c) {
                            K0 = i2;
                            break;
                        }
                    }
                    i2++;
                }
            }
            if (K0 < N2.length) {
                ar0Var.g1(K0, i);
            }
        }
        this.w.f();
        y0();
    }

    public final void V(boolean z) {
        org.telegram.ui.ActionBar.e eVar;
        boolean z2;
        b62 b62Var;
        s12 s12Var = this.b;
        boolean z3 = s12Var.P1;
        org.telegram.ui.ActionBar.e eVar2 = s12Var.Z1;
        if (!z3 && this.n) {
            boolean z4 = this.O0;
            boolean z5 = this.P0;
            if (eVar2 == null) {
                eVar = LaunchActivity.Q();
            } else {
                eVar = eVar2;
            }
            if (eVar != null && eVar.getParentActivity() != null) {
                boolean z6 = false;
                if (!qia.v0) {
                    this.O0 = false;
                } else {
                    if (eVar.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.P0 = z2;
                    if (z2) {
                        if (z) {
                            try {
                                eVar2.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE"}, 17);
                            } catch (Exception unused) {
                            }
                        }
                        this.O0 = false;
                    } else {
                        if (z || qia.L0) {
                            CameraController.getInstance().initCamera(null);
                        }
                        z6 = CameraController.getInstance().isCameraInitied();
                        this.O0 = z6;
                    }
                }
                if ((z4 != z6 || z5 != this.P0) && (b62Var = this.H) != null) {
                    b62Var.f();
                }
                if (!s12Var.P1 && s12Var.isShowing() && this.O0 && ((Paint) s12Var.Z.b).getAlpha() != 0 && !this.c0) {
                    w0();
                }
            }
        }
    }

    public final void W() {
        ub9 L;
        float[] fArr;
        int i;
        float f;
        int systemWindowInsetTop;
        if (!PhotoViewer.C0() || PhotoViewer.r0().o5 == null || !PhotoViewer.r0().o5.W) {
            x52 x52Var = this.Q;
            if (x52Var != null) {
                x52Var.invalidateOutline();
            }
            n52 n52Var = this.F;
            ub9 L2 = n52Var.L(this.N0 - 1);
            if (L2 != null) {
                L2.a.invalidateOutline();
            }
            if ((!this.H.d || !this.O0 || this.U0 != this.V0) && (L = n52Var.L(0)) != null) {
                L.a.invalidateOutline();
            }
            x52 x52Var2 = this.Q;
            if (x52Var2 != null) {
                x52Var2.invalidate();
            }
            v52 v52Var = this.S;
            if (v52Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v52Var.getLayoutParams();
                if (getRootWindowInsets() == null) {
                    systemWindowInsetTop = hl.M(16.0f);
                } else {
                    systemWindowInsetTop = getRootWindowInsets().getSystemWindowInsetTop() + hl.M(2.0f);
                }
                marginLayoutParams.topMargin = systemWindowInsetTop;
            }
            if (!this.O0) {
                return;
            }
            int childCount = n52Var.getChildCount();
            int i2 = 0;
            while (true) {
                fArr = this.V;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = n52Var.getChildAt(i2);
                if (childAt instanceof cb8) {
                    if (childAt.isAttachedToWindow()) {
                        float y = getY() + n52Var.getY() + childAt.getY();
                        s12 s12Var = this.b;
                        ViewGroup viewGroup = s12Var.b;
                        r02 r02Var = s12Var.v3;
                        q02 q02Var = s12Var.L2;
                        float y2 = viewGroup.getY() + y;
                        float x = (s12Var.b.getX() + (getX() + (n52Var.getX() + childAt.getX()))) - getRootWindowInsets().getSystemWindowInsetLeft();
                        if (!s12Var.a2) {
                            i = hl.m;
                        } else {
                            i = 0;
                        }
                        float alpha = (q02Var.getAlpha() * q02Var.getMeasuredHeight()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
                        ob1 ob1Var = s12Var.B4;
                        if (ob1Var != null && ob1Var.g()) {
                            alpha = Math.max(alpha, (s12Var.B4.e() + s12Var.B4.getY()) - s12Var.i4);
                        }
                        if (y < alpha) {
                            f = alpha - y;
                        } else {
                            f = 0.0f;
                        }
                        if (f != this.a0) {
                            this.a0 = f;
                            x52 x52Var3 = this.Q;
                            if (x52Var3 != null) {
                                x52Var3.invalidateOutline();
                                this.Q.invalidate();
                            }
                        }
                        float translationY = (int) (r02Var.getTranslationY() + (s12Var.b.getMeasuredHeight() - r02Var.getMeasuredHeight()));
                        ob1 ob1Var2 = s12Var.B4;
                        if (ob1Var2 != null) {
                            translationY -= ob1Var2.d() - hl.M(6.0f);
                        }
                        if (childAt.getMeasuredHeight() + y > translationY) {
                            this.b0 = Math.min(-hl.M(5.0f), y - translationY) + childAt.getMeasuredHeight();
                        } else {
                            this.b0 = 0.0f;
                        }
                        fArr[0] = x;
                        fArr[1] = y2;
                        R();
                        return;
                    }
                } else {
                    i2++;
                }
            }
            if (this.a0 != 0.0f) {
                this.a0 = 0.0f;
                x52 x52Var4 = this.Q;
                if (x52Var4 != null) {
                    x52Var4.invalidateOutline();
                    this.Q.invalidate();
                }
            }
            fArr[0] = hl.M(-400.0f);
            fArr[1] = 0.0f;
            R();
        }
    }

    public final boolean Y(boolean z) {
        if (getStarsPrice() <= 0) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            HashMap hashMap = z1;
            if (hashMap.size() <= 10 - (z ? 1 : 0)) {
                break;
            }
            ArrayList arrayList = A1;
            if (!arrayList.isEmpty()) {
                Object obj = hashMap.get(arrayList.get(0));
                if (!(obj instanceof uq6)) {
                    break;
                }
                Q((uq6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean Z(uq6 uq6Var) {
        boolean z = this.x0;
        trb trbVar = this.a;
        s12 s12Var = this.b;
        if (!z && uq6Var.b) {
            if (!s12Var.G0()) {
                irb.y(null, 2131749301, new e31(s12Var.o3, trbVar), null);
                return true;
            }
        } else if (!this.y0 && !uq6Var.b) {
            if (!s12Var.G0()) {
                irb.y(null, 2131749305, new e31(s12Var.o3, trbVar), null);
                return true;
            }
        } else {
            return false;
        }
        return true;
    }

    @Override
    public final void a(Editable editable) {
        uq6 uq6Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = A1;
            if (i < arrayList.size()) {
                if (i == 0) {
                    Object obj = arrayList.get(i);
                    HashMap hashMap = z1;
                    Object obj2 = hashMap.get(obj);
                    if (obj2 instanceof uq6) {
                        uq6 clone = ((uq6) obj2).clone();
                        CharSequence[] charSequenceArr = {editable};
                        clone.n = qu6.d0(wec.t0).Y(charSequenceArr, false, true);
                        clone.a = charSequenceArr[0];
                        uq6Var = clone;
                    } else {
                        boolean z = obj2 instanceof yq6;
                        uq6Var = obj2;
                        if (z) {
                            yq6 clone2 = ((yq6) obj2).clone();
                            CharSequence[] charSequenceArr2 = {editable};
                            clone2.n = qu6.d0(wec.t0).Y(charSequenceArr2, false, true);
                            clone2.I = charSequenceArr2[0];
                            uq6Var = clone2;
                        }
                    }
                    hashMap.put(obj, uq6Var);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void a0() {
        if (this.Q0) {
            boolean h0 = h0();
            this.Q0 = h0;
            if (!h0) {
                i0();
            }
            this.H.f();
            this.w.f();
        }
    }

    @Override
    public final boolean b() {
        return !this.c0;
    }

    public final void b0() {
        String M0 = xd6.M0(2131751111, null);
        a8 a8Var = this.d1;
        a8Var.setText(M0);
        a8Var.setAnimatedIcon(2131624134);
        this.b.X2.S(1);
        HashMap hashMap = z1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                ((uq6) entry.getValue()).e();
            }
            hashMap.clear();
            A1.clear();
        }
        ArrayList arrayList = y1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                uq6 uq6Var = (uq6) arrayList.get(i);
                new File(uq6Var.I).delete();
                if (uq6Var.h != null) {
                    new File(uq6Var.h).delete();
                }
                if (uq6Var.c != null) {
                    new File(uq6Var.c).delete();
                }
            }
            arrayList.clear();
        }
        this.H.f();
        this.w.f();
    }

    @Override
    public final boolean c() {
        for (Map.Entry entry : z1.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof uq6) {
                if (((uq6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof yq6) && ((yq6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final void c0(boolean z) {
        boolean z2;
        x52 x52Var;
        if (!this.t0 && this.Q != null) {
            int i = this.L0;
            int[] iArr = this.g0;
            iArr[1] = i;
            iArr[2] = hl.M(2.0f) + (i << 1);
            Runnable runnable = this.o0;
            if (runnable != null) {
                hl.r(runnable);
                this.o0 = null;
            }
            if (hl.B(xrb.v0(xrb.a7, this.a)) > 0.721d) {
                z2 = true;
            } else {
                z2 = false;
            }
            hl.j3(this.b, z2);
            TextView textView = this.q0;
            n52 n52Var = this.r;
            zc zcVar = this.k0;
            n52 n52Var2 = this.F;
            ImageView[] imageViewArr = this.T;
            g8d g8dVar = this.m0;
            if (z) {
                this.q1 = this.Q.getTranslationY();
                this.e0 = true;
                if (n52Var2 != null) {
                    n52Var2.invalidate();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(zcVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(g8dVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(n52Var, property, 0.0f));
                int i2 = 0;
                while (true) {
                    if (i2 >= 2) {
                        break;
                    } else if (imageViewArr[i2].getVisibility() == 0) {
                        arrayList.add(ObjectAnimator.ofFloat(imageViewArr[i2], property, 0.0f));
                        break;
                    } else {
                        i2++;
                    }
                }
                this.k1.d();
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayList);
                animatorSet.setDuration(220L);
                animatorSet.setInterpolator(v43.f);
                animatorSet.addListener(new m52(this, (byte) 3));
                animatorSet.start();
            } else {
                this.p1 = false;
                setAlertKeepScreenOn(false);
                setCameraOpenProgress(0.0f);
                iArr[0] = 0;
                setCameraOpenProgress(0.0f);
                zcVar.setAlpha(0.0f);
                zcVar.setVisibility(8);
                g8dVar.setAlpha(0.0f);
                g8dVar.setTag(null);
                g8dVar.setVisibility(8);
                n52Var.setAlpha(0.0f);
                textView.setAlpha(0.0f);
                n52Var.setVisibility(8);
                int i3 = 0;
                while (true) {
                    if (i3 >= 2) {
                        break;
                    } else if (imageViewArr[i3].getVisibility() == 0) {
                        imageViewArr[i3].setAlpha(0.0f);
                        break;
                    } else {
                        i3++;
                    }
                }
                this.c0 = false;
                x52 x52Var2 = this.Q;
                if (x52Var2 != null) {
                    x52Var2.setFpsLimit(30);
                    this.Q.setSystemUiVisibility(1024);
                }
                if (n52Var2 != null) {
                    n52Var2.invalidate();
                }
            }
            x52 x52Var3 = this.Q;
            if (x52Var3 != null) {
                x52Var3.setImportantForAccessibility(0);
            }
            n52Var2.setImportantForAccessibility(0);
            if (!oa6.e(360928) && (x52Var = this.Q) != null) {
                x52Var.showTexture(false, z);
            }
        }
    }

    @Override
    public final void d() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z = this.j1;
        if (z) {
            i = xrb.Yg;
        } else {
            i = xrb.j5;
        }
        int i5 = xrb.c7;
        trb trbVar = this.a;
        this.I.setTextColor(xrb.v0(i5, trbVar));
        int i6 = xrb.A5;
        n52 n52Var = this.F;
        vsb.H(n52Var, i6, trbVar);
        n52Var.L(0);
        vsb.X(this.y, i, trbVar);
        if (z) {
            i2 = xrb.Yg;
        } else {
            i2 = xrb.E8;
        }
        int v0 = xrb.v0(i2, trbVar);
        s52 s52Var = this.x;
        s52Var.O(v0, false);
        if (z) {
            i3 = xrb.Yg;
        } else {
            i3 = xrb.E8;
        }
        s52Var.O(xrb.v0(i3, trbVar), true);
        if (z) {
            i4 = xrb.ah;
        } else {
            i4 = xrb.G8;
        }
        s52Var.I(xrb.v0(i4, trbVar));
        xrb.A1(xrb.v0(i, trbVar), this.E);
    }

    public final ib8 d0(int i) {
        n52 n52Var = this.F;
        int childCount = n52Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = n52Var.getChildAt(i2);
            if (childAt.getTop() < n52Var.getMeasuredHeight() - this.b.U0() && (childAt instanceof ib8)) {
                ib8 ib8Var = (ib8) childAt;
                if (ib8Var.getImageView().getTag() != null && ((Integer) ib8Var.getImageView().getTag()).intValue() == i) {
                    return ib8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.o4) {
            V(false);
        }
    }

    public final uq6 e0(int i) {
        if (i >= 0) {
            ArrayList arrayList = y1;
            int size = arrayList.size();
            if (i < size) {
                return (uq6) arrayList.get(i);
            }
            int i2 = i - size;
            lu4 lu4Var = this.U0;
            if (lu4Var != null) {
                ou4[] ou4VarArr = lu4Var.e;
                if (i2 < ou4VarArr.length) {
                    return C1.M(ou4VarArr[i2]);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final void g0(boolean z) {
        if (this.O0 && this.Q != null) {
            r0();
            this.R.i();
            this.Q.destroy(z, null);
            AnimatorSet animatorSet = this.P;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.P = null;
            }
            hl.e3(new e52(this, (byte) 0), 300L);
            this.d0 = false;
        }
    }

    public List<Object> getAllPhotosArray() {
        lu4 lu4Var = this.U0;
        ArrayList arrayList = y1;
        if (lu4Var != null) {
            return new dv4(arrayList, this.U0.e, C1);
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        return new ArrayList(0);
    }

    @Override
    public int getButtonsHideOffset() {
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + super.getButtonsHideOffset();
    }

    public float getCameraOpenProgress() {
        return this.f0;
    }

    @Override
    public int getCurrentItemTop() {
        n52 n52Var = this.F;
        int childCount = n52Var.getChildCount();
        n34 n34Var = this.I;
        if (childCount <= 0) {
            n52Var.setTopGlowOffset(n52Var.getPaddingTop());
            n34Var.setTranslationY(0.0f);
            return Integer.MAX_VALUE;
        }
        View childAt = n52Var.getChildAt(0);
        ba9 ba9Var = (ba9) n52Var.H(childAt);
        int top = childAt.getTop() - this.w1;
        int M = hl.M(7.0f);
        if (top < hl.M(7.0f) || ba9Var == null || ba9Var.b() != 0) {
            top = M;
        }
        n34Var.setTranslationY(((((getMeasuredHeight() - top) - hl.M(50.0f)) - n34Var.getMeasuredHeight()) / 2.0f) + top);
        n52Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return hl.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.F.getPaddingTop();
    }

    @Override
    public int getSelectedItemsCount() {
        return A1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return z1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : z1.values()) {
            if (obj instanceof uq6) {
                uq6 uq6Var = (uq6) obj;
                if (!uq6Var.b && uq6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : z1.values()) {
            if (obj instanceof uq6) {
                uq6 uq6Var = (uq6) obj;
                if (uq6Var.c() && !uq6Var.b && uq6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public ArrayList<Object> getSelectedPhotosOrder() {
        return A1;
    }

    public long getStarsPrice() {
        Iterator it = z1.entrySet().iterator();
        if (it.hasNext()) {
            return ((uq6) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    public final boolean h0() {
        Activity X = hl.X(getContext());
        if (X == null) {
            X = this.b.Z1.getParentActivity();
        }
        if (X != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (X.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && X.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) {
                    return false;
                }
                return true;
            } else if (X.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
                return false;
            } else {
                return true;
            }
        }
        return true;
    }

    @Override
    public final int j() {
        return 1;
    }

    public final int j0() {
        s12 s12Var = this.b;
        org.telegram.ui.ActionBar.e eVar = s12Var.Z1;
        if ((eVar instanceof cv1) && ((cv1) eVar).g4 == 5) {
            return eVar.getMessagesController().l4.q0.f() - ((cv1) s12Var.Z1).M6.size();
        }
        return Integer.MAX_VALUE;
    }

    public final void k0(int r13, android.content.Intent r14, java.lang.String r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.k0(int, android.content.Intent, java.lang.String):void");
    }

    @Override
    public final void l() {
        W();
        invalidate();
    }

    public final void l0(boolean z) {
        x52 x52Var;
        x52 x52Var2 = this.Q;
        if (x52Var2 != null && this.P == null) {
            s12 s12Var = this.b;
            if (!s12Var.J) {
                x52Var2.initTexture();
                boolean u0 = u0();
                int i = 0;
                TextView textView = this.r0;
                if (u0) {
                    textView.setVisibility(0);
                } else {
                    textView.setVisibility(8);
                }
                boolean isEmpty = y1.isEmpty();
                TextView textView2 = this.q0;
                n52 n52Var = this.r;
                if (isEmpty) {
                    textView2.setVisibility(4);
                    n52Var.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    n52Var.setVisibility(0);
                }
                if (s12Var.V0().w && isFocusable()) {
                    s12Var.V0().d();
                }
                g8d g8dVar = this.m0;
                g8dVar.setVisibility(0);
                g8dVar.setAlpha(0.0f);
                zc zcVar = this.k0;
                zcVar.setVisibility(0);
                zcVar.setTag(null);
                int[] iArr = this.g0;
                iArr[0] = 0;
                int i2 = this.L0;
                iArr[1] = i2;
                iArr[2] = hl.M(2.0f) + (i2 << 1);
                this.q1 = 0.0f;
                this.p1 = true;
                x52 x52Var3 = this.Q;
                if (x52Var3 != null) {
                    x52Var3.setFpsLimit(-1);
                }
                hl.u1(this);
                hl.j3(s12Var, false);
                setAlertKeepScreenOn(true);
                n52 n52Var2 = this.F;
                ImageView[] imageViewArr = this.T;
                if (z) {
                    setCameraOpenProgress(0.0f);
                    this.e0 = true;
                    if (n52Var2 != null) {
                        n52Var2.invalidate();
                    }
                    this.k1.d();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(zcVar, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(n52Var, property, 1.0f));
                    int i3 = 0;
                    while (true) {
                        if (i3 >= 2) {
                            break;
                        } else if (imageViewArr[i3].getVisibility() == 0) {
                            arrayList.add(ObjectAnimator.ofFloat(imageViewArr[i3], property, 1.0f));
                            break;
                        } else {
                            i3++;
                        }
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(arrayList);
                    animatorSet.setDuration(350L);
                    animatorSet.setInterpolator(v43.f);
                    animatorSet.addListener(new m52(this, (byte) 2));
                    animatorSet.start();
                } else {
                    setCameraOpenProgress(1.0f);
                    zcVar.setAlpha(1.0f);
                    textView2.setAlpha(1.0f);
                    n52Var.setAlpha(1.0f);
                    while (true) {
                        if (i >= 2) {
                            break;
                        } else if (imageViewArr[i].getVisibility() == 0) {
                            imageViewArr[i].setAlpha(1.0f);
                            break;
                        } else {
                            i++;
                        }
                    }
                    s12Var.W3.m0();
                    x52 x52Var4 = this.Q;
                    if (x52Var4 != null) {
                        x52Var4.setSystemUiVisibility(1028);
                    }
                }
                this.c0 = true;
                x52 x52Var5 = this.Q;
                if (x52Var5 != null) {
                    x52Var5.setImportantForAccessibility(2);
                }
                n52Var2.setImportantForAccessibility(4);
                n52Var2.invalidate();
                if (!oa6.e(360928) && (x52Var = this.Q) != null && x52Var.isInited()) {
                    this.Q.showTexture(true, z);
                }
            }
        }
    }

    @Override
    public final void m(float f) {
        this.b1 = f;
        W();
        x52 x52Var = this.Q;
        if (x52Var != null) {
            x52Var.invalidateOutline();
            this.Q.invalidate();
        }
        invalidate();
    }

    public final void m0() {
        if (qia.v0) {
            l0(true);
            return;
        }
        s12 s12Var = this.b;
        q12 q12Var = s12Var.W3;
        if (q12Var != null) {
            q12Var.H0(0, false, true, 0, 0, 0L, s12Var.b1(), false, 0L);
        }
    }

    public final void n0(uq6 uq6Var, boolean z, boolean z2) {
        int i;
        cv1 cv1Var;
        cv1 cv1Var2;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2 = y1;
        s12 s12Var = this.b;
        if (uq6Var != null) {
            int i3 = uq6Var.C;
            arrayList2.add(uq6Var);
            z1.put(Integer.valueOf(i3), uq6Var);
            A1.add(Integer.valueOf(i3));
            s12Var.G1(0);
            this.H.f();
            this.w.f();
            if (!z2 && arrayList2.size() > 1) {
                C0(false);
                if (this.Q != null) {
                    this.m0.b(false, 0.0f);
                    this.C0 = 0.0f;
                    this.Q.setZoom(0.0f);
                    CameraController.getInstance().startPreview(this.Q.getCameraSessionObject());
                    return;
                }
                return;
            }
        }
        if (!arrayList2.isEmpty()) {
            this.u0 = true;
            org.telegram.ui.ActionBar.e eVar = s12Var.Z1;
            org.telegram.ui.ActionBar.e eVar2 = s12Var.Z1;
            if (eVar == null) {
                eVar = LaunchActivity.Q();
            }
            if (eVar != null) {
                PhotoViewer.r0().T1(eVar.getParentActivity(), null, this.a);
                PhotoViewer.r0().U1(s12Var);
                PhotoViewer r0 = PhotoViewer.r0();
                int i4 = s12Var.P3;
                boolean z3 = s12Var.Q3;
                r0.h = i4;
                r0.n = z3;
                if (s12Var.z1 && s12Var.A1) {
                    cv1Var = (cv1) eVar2;
                    i = 11;
                } else {
                    if (s12Var.N2 != 0) {
                        i = 1;
                    } else if (eVar2 instanceof cv1) {
                        cv1Var = (cv1) eVar2;
                        i = 2;
                    } else {
                        i = 5;
                    }
                    cv1Var = null;
                }
                boolean z4 = s12Var.B1;
                if (z4) {
                    i = 13;
                    cv1Var2 = null;
                } else {
                    cv1Var2 = cv1Var;
                }
                int i5 = i;
                if (s12Var.N2 == 0 && !z4) {
                    List<Object> allPhotosArray = getAllPhotosArray();
                    i2 = arrayList2.size() - 1;
                    arrayList = allPhotosArray;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(uq6Var);
                    i2 = 0;
                    arrayList = arrayList3;
                }
                List<Object> list = arrayList;
                aq5 aq5Var = s12Var.K1;
                if (aq5Var != null && uq6Var != null) {
                    aq5Var.e = uq6Var.b;
                }
                PhotoViewer.r0().o1(list, i2, i5, false, new o52(this, z), cv1Var2);
                PhotoViewer.r0().G1(s12Var.K1);
                if (s12Var.A1) {
                    PhotoViewer.r0().U(null, null, false, s12Var.D1);
                    PhotoViewer.r0().u1();
                }
            }
        }
    }

    @Override
    public final boolean o(MotionEvent motionEvent) {
        int[] iArr;
        x52 x52Var;
        if (!this.e0) {
            if (this.c0 && motionEvent != null) {
                boolean z = this.H0;
                g8d g8dVar = this.m0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.F0;
                    g8dVar.getHitRect(rect);
                    if (g8dVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        if (!this.t0 && !this.J0) {
                            if (motionEvent.getPointerCount() == 2) {
                                this.B0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                this.D0 = true;
                            } else {
                                this.I0 = true;
                                this.G0 = motionEvent.getY();
                                this.D0 = false;
                            }
                            this.E0 = false;
                            this.H0 = true;
                            return true;
                        }
                    }
                } else if (this.H0) {
                    int actionMasked = motionEvent.getActionMasked();
                    n52 n52Var = this.r;
                    TextView textView = this.q0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.T;
                    zc zcVar = this.k0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.D0 && motionEvent.getPointerCount() == 2 && !this.J0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (!this.E0) {
                                if (Math.abs(hypot - this.B0) >= hl.a1(false, 0.4f)) {
                                    this.B0 = hypot;
                                    this.E0 = true;
                                    return true;
                                }
                            } else if (this.Q != null) {
                                this.B0 = hypot;
                                float M = this.C0 + ((hypot - this.B0) / hl.M(100.0f));
                                this.C0 = M;
                                if (M < 0.0f) {
                                    this.C0 = 0.0f;
                                    f = 0.0f;
                                } else if (M > 1.0f) {
                                    this.C0 = 1.0f;
                                } else {
                                    f = M;
                                }
                                g8dVar.b(false, f);
                                this.b.b.invalidate();
                                this.Q.setZoom(this.C0);
                                x0(true);
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f2 = y - this.G0;
                            if (this.I0) {
                                if (Math.abs(f2) > hl.a1(false, 0.4f)) {
                                    this.I0 = false;
                                    this.J0 = true;
                                    return true;
                                }
                            } else if (this.J0 && (x52Var = this.Q) != null) {
                                x52Var.setTranslationY(x52Var.getTranslationY() + f2);
                                this.G0 = y;
                                g8dVar.setTag(null);
                                Runnable runnable = this.o0;
                                if (runnable != null) {
                                    hl.r(runnable);
                                    this.o0 = null;
                                }
                                if (zcVar.getTag() == null) {
                                    zcVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(zcVar, property, 0.0f), ObjectAnimator.ofFloat(g8dVar, property, 0.0f), ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 0.0f), ObjectAnimator.ofFloat(n52Var, property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(v43.f);
                                    animatorSet.start();
                                    return true;
                                }
                            }
                        }
                    } else if (motionEvent.getActionMasked() == 3 || motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 6) {
                        this.H0 = false;
                        this.D0 = false;
                        if (this.J0) {
                            this.J0 = false;
                            x52 x52Var2 = this.Q;
                            if (x52Var2 != null) {
                                if (Math.abs(x52Var2.getTranslationY()) > this.Q.getMeasuredHeight() / 6.0f) {
                                    c0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.Q, View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(zcVar, property, 1.0f), ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(n52Var, property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.j0);
                                animatorSet2.start();
                                zcVar.setTag(null);
                                return true;
                            }
                        } else {
                            x52 x52Var3 = this.Q;
                            if (x52Var3 != null && !this.E0) {
                                x52Var3.getLocationOnScreen(this.W);
                                this.Q.focusToPoint((int) (motionEvent.getRawX() - iArr[0]), (int) (motionEvent.getRawY() - iArr[1]));
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void o0() {
        try {
            if (this.Q != null) {
                CameraController.getInstance().stopPreview(this.Q.getCameraSessionObject());
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.T0 != i5) {
            this.T0 = i5;
            b62 b62Var = this.H;
            if (b62Var != null) {
                b62Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        W();
    }

    @Override
    public final void p() {
        lq7.e().n(this, lq7.o4);
        rv4.a().c(this.a1);
        hl.r(this.Z0);
        this.Y0 = null;
    }

    public final void p0() {
        if (this.b.P1) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.T[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(v43.f).start();
        }
        ViewPropertyAnimator duration = this.s0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        v43 v43Var = v43.f;
        duration.setInterpolator(v43Var).start();
        this.r0.animate().alpha(1.0f).setDuration(150L).setInterpolator(v43Var).start();
        hl.S3(this.S, false);
        hl.r(this.i0);
        this.i0 = null;
        hl.L3(hl.X(getContext()));
    }

    @Override
    public final boolean q() {
        if (this.e0) {
            return true;
        }
        if (this.c0) {
            c0(true);
            return true;
        }
        g0(true);
        return false;
    }

    public final void q0() {
        try {
            V(false);
            if (this.Q != null) {
                CameraController.getInstance().startPreview(this.Q.getCameraSessionObject());
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void r(int i) {
        boolean z;
        if (i != 0 && i != 2) {
            z = true;
        } else {
            z = false;
        }
        g0(z);
    }

    public final void r0() {
        if (this.d0) {
            try {
                Bitmap bitmap = this.Q.getTextureView().getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), this.Q.getMatrix(), true);
                    bitmap.recycle();
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 80, (int) (createBitmap.getHeight() / (createBitmap.getWidth() / 80.0f)), true);
                    if (createScaledBitmap != null) {
                        if (createScaledBitmap != createBitmap) {
                            createBitmap.recycle();
                        }
                        Utilities.blurBitmap(createScaledBitmap, 7);
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(org.telegram.messenger.a.h(), "cthumb.jpg"));
                        createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        createScaledBitmap.recycle();
                        fileOutputStream.close();
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.S0) {
            return;
        }
        super.requestLayout();
    }

    public void setCameraOpenProgress(float f) {
        int i;
        int i2;
        if (this.Q == null) {
            return;
        }
        this.f0 = f;
        int[] iArr = this.g0;
        float f2 = iArr[1];
        float f3 = iArr[2];
        int i3 = hl.q.x;
        s12 s12Var = this.b;
        float width = s12Var.c.getWidth();
        float height = s12Var.c.getHeight();
        float[] fArr = this.V;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.q1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
        float textureHeight = this.Q.getTextureHeight(f2, f3) / this.Q.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.p1;
        x52 x52Var = this.Q;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            x52Var.getTextureView().setScaleX(f10);
            this.Q.getTextureView().setScaleY(f10);
            float f11 = f4 * f9;
            this.Q.setTranslationX(((0.0f * f) + f11) - (((1.0f - ((f8 * f9) + f)) * width) / 2.0f));
            float f12 = f5 * f9;
            this.Q.setTranslationY(((f6 * f) + f12) - (((1.0f - ((f7 * f9) + f)) * height) / 2.0f));
            this.r1 = f12 - this.Q.getTranslationY();
            this.s1 = (height * f) + (((f5 + f3) * f9) - this.Q.getTranslationY());
            this.u1 = f11 - this.Q.getTranslationX();
            this.t1 = (width * f) + (((f4 + f2) * f9) - this.Q.getTranslationX());
        } else {
            i = (int) f2;
            i2 = (int) f3;
            x52Var.getTextureView().setScaleX(1.0f);
            this.Q.getTextureView().setScaleY(1.0f);
            this.r1 = 0.0f;
            this.s1 = height;
            this.u1 = 0.0f;
            this.t1 = width;
            this.Q.setTranslationX(f4);
            this.Q.setTranslationY(f5);
        }
        if (layoutParams.width != i || layoutParams.height != i2) {
            layoutParams.width = i;
            layoutParams.height = i2;
            this.Q.requestLayout();
        }
        this.Q.invalidateOutline();
        this.Q.invalidate();
    }

    public void setCheckCameraWhenShown(boolean z) {
        this.v0 = z;
    }

    public void setIncludeVideosInGallery(boolean z) {
        this.z0 = z;
    }

    public void setStarsPrice(long j) {
        boolean z;
        HashMap hashMap = z1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                uq6 uq6Var = (uq6) entry.getValue();
                uq6Var.N = j;
                if (j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                uq6Var.M = z;
                uq6Var.R = false;
            }
        }
        E(getSelectedItemsCount());
        if (Y(false)) {
            B0();
        }
    }

    @Override
    public void setTranslationY(float f) {
        s12 s12Var = this.b;
        if (s12Var.B0 == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            n52 n52Var = this.F;
            int childCount = n52Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = n52Var.getChildAt(i);
                if (childAt instanceof ib8) {
                    ib8 ib8Var = (ib8) childAt;
                    float f3 = 1.0f + f2;
                    ib8Var.getCheckBox().setScaleX(f3);
                    ib8Var.getCheckBox().setScaleY(f3);
                }
            }
        }
        super.setTranslationY(f);
        s12Var.b.invalidate();
        invalidate();
    }

    @Override
    public final void t() {
        x52 x52Var = this.Q;
        if (x52Var != null) {
            x52Var.setVisibility(8);
        }
        for (Map.Entry entry : z1.entrySet()) {
            if (entry.getValue() instanceof uq6) {
                ((uq6) entry.getValue()).getClass();
            }
        }
        this.H.f();
    }

    public final void t0(int i, final boolean z) {
        PhotoViewer r0 = PhotoViewer.r0();
        if (i == -1) {
            i = r0.O4;
        }
        AbstractList abstractList = r0.g7;
        if (abstractList != null && !abstractList.isEmpty() && i < abstractList.size() && (abstractList.get(i) instanceof uq6) && ((uq6) abstractList.get(i)).M) {
            final uq6 uq6Var = (uq6) abstractList.get(i);
            this.F.N(new yt2() {
                @Override
                public final void accept(Object obj) {
                    View view = (View) obj;
                    boolean z2 = ChatAttachAlertPhotoLayout.x1;
                    if (view instanceof ib8) {
                        ib8 ib8Var = (ib8) view;
                        if (ib8Var.getPhotoEntry() == uq6Var) {
                            ib8Var.c(z, Float.valueOf(250.0f));
                            long starsPrice = ChatAttachAlertPhotoLayout.this.getStarsPrice();
                            boolean z3 = true;
                            if (ChatAttachAlertPhotoLayout.z1.size() <= 1) {
                                z3 = false;
                            }
                            ib8Var.f(starsPrice, z3);
                        }
                    }
                }
            });
        }
    }

    @Override
    public final void u() {
        this.O = true;
        n52 n52Var = this.F;
        int childCount = n52Var.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            } else if (n52Var.getChildAt(i) instanceof cb8) {
                r0();
                break;
            } else {
                this.R.i();
                i++;
            }
        }
        ViewPropertyAnimator viewPropertyAnimator = this.v1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator withEndAction = this.y.animate().alpha(0.0f).setDuration(150L).setInterpolator(v43.j).withEndAction(new e52(this, (byte) 1));
        this.v1 = withEndAction;
        withEndAction.start();
        o0();
    }

    public final boolean u0() {
        if (!this.z0) {
            s12 s12Var = this.b;
            if (!s12Var.z1) {
                if (!(s12Var.Z1 instanceof cv1) && !s12Var.Q2 && s12Var.N2 != 2) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void v(float f) {
        x52 x52Var = this.Q;
        if (x52Var != null) {
            x52Var.setAlpha(f);
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i != 0 && this.Q.getVisibility() != 0) {
                this.Q.setVisibility(0);
            } else if (i == 0 && this.Q.getVisibility() != 4) {
                this.Q.setVisibility(4);
            }
        }
    }

    public final void v0(qb0 qb0Var, TLRPC.VideoSize videoSize, long j) {
        boolean z;
        s12 s12Var = this.b;
        ob0 ob0Var = new ob0(s12Var.O1, s12Var.K1);
        aq5 aq5Var = s12Var.K1;
        if (aq5Var != null && aq5Var.c == 2) {
            z = false;
        } else {
            z = true;
        }
        ob0Var.R = z;
        s12Var.Z1.presentFragment(ob0Var);
        if (qb0Var != null) {
            ob0Var.p0(qb0Var);
        }
        if (videoSize != null) {
            ob0Var.q0(videoSize);
        }
        if (j != 0) {
            ob0Var.o0(j);
        }
        ob0Var.J = new i01(this, ob0Var, (byte) 25);
    }

    @Override
    public final void w(int i) {
        TLRPC.Chat T0;
        boolean z;
        boolean z2;
        boolean z3 = true;
        s12 s12Var = this.b;
        if (i == 8) {
            s12Var.r1(!s12Var.W1, true);
            this.i1.a(!s12Var.W1, true);
        } else if ((i == 0 || i == 1) && s12Var.P3 > 0 && A1.size() > 1 && (T0 = s12Var.T0()) != null && !gd2.N(T0) && T0.slowmode_enabled) {
            jj.L(getContext(), xd6.M0(2131745030, null), xd6.M0(2131745022, null), null, null, this.a).o();
        } else {
            trb trbVar = this.a;
            HashMap hashMap = z1;
            if (i == 0) {
                a77 a77Var = s12Var.E3;
                org.telegram.ui.ActionBar.e eVar = s12Var.Z1;
                if (a77Var == null && (eVar instanceof cv1) && ((cv1) eVar).V7()) {
                    jj.J(getContext(), ((cv1) eVar).a(), new a52(this, (byte) 0), trbVar);
                } else {
                    jj.X(s12Var.G3, s12Var.W0(), s12Var.S0() + hashMap.size(), new ngc(this) {
                        public final ChatAttachAlertPhotoLayout b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                            Long l = (Long) obj;
                            switch (b) {
                                case 0:
                                    boolean z4 = ChatAttachAlertPhotoLayout.x1;
                                    s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                                    s12Var2.F0();
                                    s12Var2.W3.H0(7, false, true, 0, 0, 0L, s12Var2.b1(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.x1;
                                    s12 s12Var3 = chatAttachAlertPhotoLayout.b;
                                    s12Var3.F0();
                                    s12Var3.W3.H0(4, true, true, 0, 0, 0L, s12Var3.b1(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else if (i == 1) {
                a77 a77Var2 = s12Var.E3;
                org.telegram.ui.ActionBar.e eVar2 = s12Var.Z1;
                if (a77Var2 == null && (eVar2 instanceof cv1) && ((cv1) eVar2).V7()) {
                    jj.J(getContext(), ((cv1) eVar2).a(), new a52(this, (byte) 1), trbVar);
                } else {
                    jj.X(s12Var.G3, s12Var.W0(), s12Var.S0() + hashMap.size(), new ngc(this) {
                        public final ChatAttachAlertPhotoLayout b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                            Long l = (Long) obj;
                            switch (b) {
                                case 0:
                                    boolean z4 = ChatAttachAlertPhotoLayout.x1;
                                    s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                                    s12Var2.F0();
                                    s12Var2.W3.H0(7, false, true, 0, 0, 0L, s12Var2.b1(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.x1;
                                    s12 s12Var3 = chatAttachAlertPhotoLayout.b;
                                    s12Var3.F0();
                                    s12Var3.W3.H0(4, true, true, 0, 0, 0L, s12Var3.b1(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else {
                b62 b62Var = this.H;
                n52 n52Var = this.F;
                if (i == 3) {
                    j62 j62Var = s12Var.k2;
                    if (j62Var != null) {
                        j62Var.O();
                    }
                    Iterator it = hashMap.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((uq6) ((Map.Entry) it.next()).getValue()).M) {
                                z2 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                    final boolean z4 = !z2;
                    hl.e3(new Runnable(this) {
                        public final ChatAttachAlertPhotoLayout b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            int i2;
                            int i3;
                            byte b = r3;
                            boolean z5 = z4;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                            switch (b) {
                                case 0:
                                    boolean z6 = ChatAttachAlertPhotoLayout.x1;
                                    s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                                    a8 a8Var = chatAttachAlertPhotoLayout.d1;
                                    if (z5) {
                                        i2 = 2131751387;
                                    } else {
                                        i2 = 2131751111;
                                    }
                                    a8Var.setText(xd6.M0(i2, null));
                                    if (z5) {
                                        a8Var.setIcon(2131232385);
                                        s12Var2.X2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            s12Var2.X2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    a8Var.setAnimatedIcon(2131624134);
                                    s12Var2.X2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        s12Var2.X2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.x1;
                                    a8 a8Var2 = chatAttachAlertPhotoLayout.f1;
                                    if (z5) {
                                        i3 = 2131745340;
                                    } else {
                                        i3 = 2131745341;
                                    }
                                    a8Var2.setText(xd6.M0(i3, null));
                                    if (z5) {
                                        a8Var2.setIcon(2131231875);
                                        return;
                                    } else {
                                        a8Var2.setIcon(2131231872);
                                        return;
                                    }
                            }
                        }
                    }, 200L);
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : hashMap.entrySet()) {
                        if (entry.getValue() instanceof uq6) {
                            uq6 uq6Var = (uq6) entry.getValue();
                            uq6Var.M = z4;
                            uq6Var.R = false;
                            arrayList.add(Integer.valueOf(uq6Var.C));
                        }
                    }
                    n52Var.N(new d52((byte) 0, arrayList, z4));
                    if (s12Var.v2 != this) {
                        b62Var.f();
                    }
                    j62 j62Var2 = s12Var.k2;
                    if (j62Var2 != null) {
                        j62Var2.w.invalidate();
                    }
                } else if (i == 2) {
                    j62 j62Var3 = s12Var.k2;
                    if (j62Var3 != null) {
                        j62Var3.O();
                    }
                    Iterator it2 = hashMap.entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((uq6) ((Map.Entry) it2.next()).getValue()).c()) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    final boolean z5 = !z;
                    hl.e3(new Runnable(this) {
                        public final ChatAttachAlertPhotoLayout b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            int i2;
                            int i3;
                            byte b = r3;
                            boolean z52 = z5;
                            ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                            switch (b) {
                                case 0:
                                    boolean z6 = ChatAttachAlertPhotoLayout.x1;
                                    s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                                    a8 a8Var = chatAttachAlertPhotoLayout.d1;
                                    if (z52) {
                                        i2 = 2131751387;
                                    } else {
                                        i2 = 2131751111;
                                    }
                                    a8Var.setText(xd6.M0(i2, null));
                                    if (z52) {
                                        a8Var.setIcon(2131232385);
                                        s12Var2.X2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            s12Var2.X2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    a8Var.setAnimatedIcon(2131624134);
                                    s12Var2.X2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        s12Var2.X2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.x1;
                                    a8 a8Var2 = chatAttachAlertPhotoLayout.f1;
                                    if (z52) {
                                        i3 = 2131745340;
                                    } else {
                                        i3 = 2131745341;
                                    }
                                    a8Var2.setText(xd6.M0(i3, null));
                                    if (z52) {
                                        a8Var2.setIcon(2131231875);
                                        return;
                                    } else {
                                        a8Var2.setIcon(2131231872);
                                        return;
                                    }
                            }
                        }
                    }, 200L);
                    ArrayList arrayList2 = new ArrayList();
                    for (Map.Entry entry2 : hashMap.entrySet()) {
                        if (entry2.getValue() instanceof uq6) {
                            uq6 uq6Var2 = (uq6) entry2.getValue();
                            uq6Var2.z = Boolean.valueOf(z5);
                            uq6Var2.R = false;
                            arrayList2.add(Integer.valueOf(uq6Var2.C));
                        }
                    }
                    n52Var.N(new d52((byte) 1, arrayList2, z5));
                    if (s12Var.v2 != this) {
                        b62Var.f();
                    }
                    j62 j62Var4 = s12Var.k2;
                    if (j62Var4 != null) {
                        j62Var4.w.invalidate();
                    }
                } else if (i == 4) {
                    try {
                        if (u0()) {
                            Intent intent = new Intent();
                            intent.setType("video/*");
                            intent.setAction("android.intent.action.GET_CONTENT");
                            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
                            Intent intent2 = new Intent("android.intent.action.PICK");
                            intent2.setType("image/*");
                            Intent createChooser = Intent.createChooser(intent2, null);
                            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
                            byte b = s12Var.N2;
                            org.telegram.ui.ActionBar.e eVar3 = s12Var.Z1;
                            if (b != 0) {
                                eVar3.startActivityForResult(createChooser, 14);
                            } else {
                                eVar3.startActivityForResult(createChooser, 1);
                            }
                        } else {
                            Intent intent3 = new Intent("android.intent.action.PICK");
                            intent3.setType("image/*");
                            byte b2 = s12Var.N2;
                            org.telegram.ui.ActionBar.e eVar4 = s12Var.Z1;
                            if (b2 != 0) {
                                eVar4.startActivityForResult(intent3, 14);
                            } else {
                                eVar4.startActivityForResult(intent3, 1);
                            }
                        }
                        s12Var.a(true);
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                } else if (i == 7) {
                    if (s12Var.v2 == s12Var.k2) {
                        z3 = false;
                    }
                    s12Var.K1(z3);
                } else if (i == 9) {
                    h3b.j1(getContext(), getStarsPrice(), true, new defpackage.c(this, (byte) 28), this.a);
                } else if (i >= 10) {
                    lu4 lu4Var = (lu4) this.W0.get(i - 10);
                    this.U0 = lu4Var;
                    lu4 lu4Var2 = this.V0;
                    TextView textView = this.y;
                    if (lu4Var == lu4Var2) {
                        textView.setText(xd6.M0(2131752195, null));
                    } else {
                        textView.setText(lu4Var.c);
                    }
                    b62Var.f();
                    this.w.f();
                    this.G.g1(0, -(n52Var.getPaddingTop() - getTopScrollOffset()));
                }
            }
        }
    }

    public final void w0() {
        boolean z;
        boolean z2;
        float f;
        s12 s12Var = this.b;
        if (!s12Var.c4 && this.w0 && CameraView.isCameraAllowed()) {
            if (this.Q == null) {
                boolean z3 = !oa6.e(360928);
                Context context = getContext();
                Boolean bool = this.p0;
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    z = s12Var.R3;
                }
                x52 x52Var = new x52(this, context, z, z3);
                this.Q = x52Var;
                org.telegram.ui.ActionBar.e eVar = s12Var.Z1;
                if ((eVar instanceof cv1) && ((cv1) eVar).x()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                x52Var.setRecordFile(hl.t0(z2));
                this.Q.setFocusable(true);
                this.Q.setFpsLimit(30);
                this.Q.setOutlineProvider(new dl0(this, (byte) 4));
                this.Q.setClipToOutline(true);
                this.Q.setContentDescription(xd6.M0(2131754847, null));
                ex0 ex0Var = s12Var.c;
                x52 x52Var2 = this.Q;
                int i = this.L0;
                ex0Var.addView(x52Var2, 1, new FrameLayout.LayoutParams(i, i));
                this.Q.setDelegate(new r52(this));
                x52 x52Var3 = this.Q;
                if (this.w0) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                x52Var3.setAlpha(f);
                this.Q.setEnabled(this.w0);
                if (this.O) {
                    this.Q.setVisibility(8);
                }
                if (!this.c0) {
                    W();
                }
                n52 n52Var = this.F;
                if (n52Var != null) {
                    n52Var.invalidate();
                }
                invalidate();
            }
            g8d g8dVar = this.m0;
            if (g8dVar != null) {
                g8dVar.b(false, 0.0f);
                this.C0 = 0.0f;
            }
            if (!this.c0) {
                this.Q.setTranslationX(this.V[0]);
            }
        }
    }

    @Override
    public final void x() {
        boolean z;
        s12 s12Var = this.b;
        if (s12Var != null && (s12Var.Z1 instanceof cv1)) {
            z = true;
        } else {
            z = false;
        }
        V(z);
    }

    public final void x0(boolean z) {
        Integer num;
        float f;
        g8d g8dVar = this.m0;
        if (g8dVar.getTag() != null && z) {
            Runnable runnable = this.o0;
            if (runnable != null) {
                hl.r(runnable);
            }
            e52 e52Var = new e52(this, (byte) 2);
            this.o0 = e52Var;
            hl.e3(e52Var, 2000L);
        } else if (g8dVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.n0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            g8dVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.n0 = animatorSet2;
            animatorSet2.setDuration(180L);
            AnimatorSet animatorSet3 = this.n0;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(g8dVar, View.ALPHA, f));
            this.n0.addListener(new m52(this, (byte) 1));
            this.n0.start();
            if (z) {
                e52 e52Var2 = new e52(this, (byte) 3);
                this.o0 = e52Var2;
                hl.e3(e52Var2, 2000L);
            }
        }
    }

    public final void y0() {
        List list;
        s52 s52Var = this.x;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = s52Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.w0) {
            if (this.X0 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean u0 = u0();
                nv4 nv4Var = this.X0;
                if (u0) {
                    list = nv4Var.h;
                } else {
                    list = nv4Var.i;
                }
            }
            ArrayList arrayList = new ArrayList(list);
            this.W0 = arrayList;
            Collections.sort(arrayList, new kz0(list, (byte) 2));
        } else {
            this.W0 = new ArrayList();
        }
        boolean isEmpty = this.W0.isEmpty();
        TextView textView = this.y;
        if (isEmpty) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.E, (Drawable) null);
        int size = this.W0.size();
        for (int i = 0; i < size; i++) {
            lu4 lu4Var = (lu4) this.W0.get(i);
            lc lcVar = new lc(getContext(), C1.M(lu4Var.d), lu4Var.c, lu4Var.e.length, this.a);
            s52Var.getPopupLayout().addView(lcVar);
            lcVar.setOnClickListener(new w0(this, i + 10, (byte) 4));
        }
    }

    @Override
    public final void z(int i, boolean z) {
        W();
        x52 x52Var = this.Q;
        if (x52Var != null) {
            x52Var.invalidateOutline();
            this.Q.invalidate();
        }
    }

    public final void z0() {
        n52 n52Var = this.F;
        if (n52Var != null) {
            for (int i = 0; i < n52Var.getChildCount(); i++) {
                View childAt = n52Var.getChildAt(i);
                if (childAt instanceof ib8) {
                    ((ib8) childAt).a.invalidate();
                }
            }
        }
    }
}
