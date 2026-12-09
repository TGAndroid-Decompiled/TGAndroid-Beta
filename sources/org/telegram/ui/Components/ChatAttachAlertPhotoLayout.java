package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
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
public class ChatAttachAlertPhotoLayout extends t22 implements zu7 {
    public static boolean J1;
    public static final ArrayList K1 = new ArrayList();
    public static final HashMap L1 = new HashMap();
    public static final ArrayList M1 = new ArrayList();
    public static int N1 = -1;
    public static final tm4 O1 = new tm4((byte) 3);
    public Boolean A0;
    public ObjectAnimator A1;
    public final TextView B0;
    public boolean B1;
    public final TextView C0;
    public float C1;
    public final ImageView D0;
    public float D1;
    public boolean E0;
    public float E1;
    public boolean F0;
    public float F1;
    public boolean G0;
    public float G1;
    public boolean H0;
    public ViewPropertyAnimator H1;
    public boolean I0;
    public int I1;
    public final boolean J;
    public boolean J0;
    public final b72 K;
    public boolean K0;
    public final xs L;
    public boolean L0;
    public final q72 M;
    public float M0;
    public final g72 N;
    public float N0;
    public final TextView O;
    public boolean O0;
    public final Drawable P;
    public boolean P0;
    public final b72 Q;
    public final Rect Q0;
    public final is0 R;
    public float R0;
    public final q72 S;
    public boolean S0;
    public final n54 T;
    public boolean T0;
    public final mg9 U;
    public boolean U0;
    public int V;
    public boolean V0;
    public boolean W;
    public int W0;
    public int X0;
    public byte Y0;
    public boolean Z0;
    public byte a0;
    public boolean a1;
    public int b0;
    public boolean b1;
    public boolean c0;
    public boolean c1;
    public AnimatorSet d0;
    public boolean d1;
    public l72 e0;
    public int e1;
    public final m72 f0;
    public uw4 f1;
    public final j72 g0;
    public uw4 g1;
    public final ImageView[] h0;
    public ArrayList h1;
    public boolean i0;
    public xx4 i1;
    public final float[] j0;
    public xx4 j1;
    public final int[] k0;
    public final o62 k1;
    public float l0;
    public final n72 l1;
    public float m0;
    public boolean m1;
    public boolean n0;
    public final c8 n1;
    public boolean o0;
    public final c8 o1;
    public boolean p0;
    public final c8 p1;
    public float q0;
    public final c8 q1;
    public final int[] r0;
    public final c8 r1;
    public int s0;
    public final qb7 s1;
    public y62 t0;
    public final boolean t1;
    public final DecelerateInterpolator u0;
    public final po u1;
    public final kd v0;
    public boolean v1;
    public final ShutterButton w0;
    public final e72 w1;
    public final wcd x0;
    public final vh x1;
    public AnimatorSet y0;
    public hu6 y1;
    public Runnable z0;
    public final o62 z1;

    public ChatAttachAlertPhotoLayout(f32 f32Var, Context context, boolean z, boolean z2, iwb iwbVar) {
        super(f32Var, iwbVar, context);
        boolean z3;
        this.h0 = new ImageView[2];
        this.j0 = new float[2];
        this.k0 = new int[2];
        this.r0 = new int[5];
        this.u0 = new DecelerateInterpolator(1.5f);
        this.A0 = null;
        this.Q0 = new Rect();
        int M = bm.M(80.0f);
        this.W0 = M;
        this.X0 = M;
        this.Y0 = (byte) 3;
        this.k1 = new o62(this, (byte) 4);
        n72 n72Var = new n72(this);
        this.l1 = n72Var;
        this.m1 = true;
        this.u1 = new po((int[]) null);
        this.w1 = new e72(this);
        this.z1 = new o62(this, (byte) 5);
        this.t1 = z;
        this.J = z2;
        ArrayList arrayList = by4.a().c;
        if (!arrayList.contains(n72Var)) {
            arrayList.add(n72Var);
        }
        dv7.e().b(this, dv7.q4);
        fz fzVar = f32Var.b;
        f32 f32Var2 = this.d;
        if (f32Var2.Z1 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.v1 = z3;
        g72 g72Var = new g72(this, context, f32Var2.g2.x(), iwbVar, (byte) 0);
        this.N = g72Var;
        g72Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = nwb.j5;
        lxb.X(textView, i, iwbVar);
        textView.setText(kh6.M0(2131752196, null));
        textView.setTypeface(bm.o());
        Drawable e = k10.e(context, 2131231259);
        this.P = e;
        lxb.x(this, e, i, iwbVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, bm.M(10.0f), 0);
        g72Var.addView(textView, k1f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.F(true);
        j0(false);
        qb7 qb7Var = new qb7(context, 2131624142, kh6.M0(2131752534, null), 2131624141, kh6.M0(2131752533, null), iwbVar);
        this.s1 = qb7Var;
        qb7Var.a(!this.d.h1, false);
        this.r1 = this.d.q2.e(7, 2131232430, kh6.M0(2131753942, null));
        this.d.q2.a(5);
        this.d.q2.e(4, 2131232275, kh6.M0(2131747462, null));
        this.o1 = this.d.q2.e(1, 2131232142, kh6.M0(2131745249, null));
        this.d.q2.e(0, 2131232421, kh6.M0(2131745248, null));
        this.d.q2.a(6);
        this.n1 = this.d.q2.e(3, 2131232386, kh6.M0(2131751112, null));
        this.p1 = this.d.q2.e(2, 2131231873, kh6.M0(2131745285, null));
        t7 t7Var = this.d.q2;
        t7Var.q();
        qb7Var.setMinimumWidth(bm.M(196.0f));
        qb7Var.setTag(8);
        t7Var.b.addView(qb7Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) qb7Var.getLayoutParams();
        if (kh6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = bm.M(48.0f);
        qb7Var.setLayoutParams(layoutParams);
        qb7Var.setOnClickListener(new u6(t7Var, (byte) 3));
        this.q1 = this.d.q2.e(9, 2131231817, kh6.M0(2131747396, null));
        this.d.q2.setFitSubItems(true);
        b72 b72Var = new b72(this, context, iwbVar, (byte) 1);
        this.Q = b72Var;
        b72Var.setFastScrollEnabled(1);
        b72Var.setFastScrollVisible(true);
        b72Var.getFastScroll().setAlpha(0.0f);
        b72Var.getFastScroll().a = false;
        b72Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        b72Var.getFastScroll().setClipToOutline(true);
        b72Var.getFastScroll().i0 = this.d.N0();
        q72 q72Var = new q72(this, context, z2);
        this.S = q72Var;
        b72Var.setAdapter(q72Var);
        zf9 b = b72Var.getRecycledViewPool().b(0);
        b.b = (byte) 64;
        ArrayList arrayList2 = b.a;
        while (arrayList2.size() > 64) {
            bh4.v(1, arrayList2);
        }
        this.Q.i(new o72(this));
        b72 b72Var2 = this.Q;
        m72 m72Var = new m72(this, b72Var2);
        this.f0 = m72Var;
        b72Var2.i(m72Var);
        q72 q72Var2 = this.S;
        for (int i2 = 0; i2 < 8; i2++) {
            q72Var2.h.add(q72Var2.L());
        }
        q72Var2.getClass();
        this.Q.setClipToPadding(false);
        this.Q.setItemAnimator(null);
        this.Q.setLayoutAnimation(null);
        this.Q.setVerticalScrollBarEnabled(false);
        lxb.H(this.Q, nwb.A5, iwbVar);
        addView(this.Q, k1f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.Q.setOnScrollListener(new h72(this, (byte) 0));
        is0 is0Var = new is0(this, this.W0, (byte) 2);
        this.R = is0Var;
        is0Var.O = new ls1(this, (byte) 2);
        this.Q.setLayoutManager(is0Var);
        b72 b72Var3 = this.Q;
        vh vhVar = new vh(this, z2, iwbVar, (byte) 5);
        this.x1 = vhVar;
        b72Var3.setOnItemClickListener(vhVar);
        this.Q.setOnItemLongClickListener(new p62(this, (byte) 2));
        mg9 mg9Var = new mg9(new a55(this, (byte) 16));
        this.U = mg9Var;
        this.Q.F.add(mg9Var);
        setBlur3Capture(this.Q);
        this.n = true;
        n54 n54Var = new n54(context, iwbVar);
        this.T = n54Var;
        n54Var.setText(kh6.M0(2131747850, null));
        n54Var.setOnTouchListener(null);
        n54Var.setTextSize(16);
        addView(n54Var, k1f.c(-2.0f, -1));
        if (this.m1) {
            n54Var.b();
        } else {
            n54Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        j72 j72Var = new j72(context, paint);
        this.g0 = j72Var;
        bm.W3(j72Var, false, 1.0f, true, false);
        j72Var.setBackgroundResource(2131232805);
        j72Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        j72Var.setTextSize(1, 15.0f);
        j72Var.setTypeface(bm.o());
        j72Var.setAlpha(0.0f);
        j72Var.setTextColor(-1);
        j72Var.setPadding(bm.M(24.0f), bm.M(5.0f), bm.M(10.0f), bm.M(5.0f));
        fzVar.addView(j72Var, k1f.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        kd kdVar = new kd((byte) 11, context, this);
        this.v0 = kdVar;
        kdVar.setVisibility(8);
        kdVar.setAlpha(0.0f);
        fzVar.addView(kdVar, k1f.e(-1, 126, 83));
        TextView textView2 = new TextView(context);
        this.B0 = textView2;
        textView2.setBackgroundResource(2131232562);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(bm.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 2131232560, 0);
        textView2.setCompoundDrawablePadding(bm.M(4.0f));
        textView2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        fzVar.addView(textView2, k1f.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                l72 l72Var;
                l72 l72Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.i0 && (l72Var = chatAttachAlertPhotoLayout.e0) != null && l72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
                            String currentFlashMode = chatAttachAlertPhotoLayout.e0.getCameraSession().getCurrentFlashMode();
                            String nextFlashMode = chatAttachAlertPhotoLayout.e0.getCameraSession().getNextFlashMode();
                            if (!currentFlashMode.equals(nextFlashMode)) {
                                chatAttachAlertPhotoLayout.e0.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                chatAttachAlertPhotoLayout.i0 = true;
                                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.h0;
                                ImageView imageView = imageViewArr[0];
                                if (imageView == view) {
                                    imageView = imageViewArr[1];
                                }
                                imageView.setVisibility(0);
                                ChatAttachAlertPhotoLayout.H0(imageView, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, 0.0f, bm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, property, -bm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(t63.f);
                                animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView));
                                animatorSet.start();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = ChatAttachAlertPhotoLayout.J1;
                        if (chatAttachAlertPhotoLayout.e0 != null) {
                            chatAttachAlertPhotoLayout.C0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.e0.getCameraSessionObject());
                            return;
                        }
                        return;
                    default:
                        boolean z6 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.E0 && (l72Var2 = chatAttachAlertPhotoLayout.e0) != null && l72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new a72(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        wcd wcdVar = new wcd(context);
        this.x0 = wcdVar;
        wcdVar.setVisibility(8);
        wcdVar.setAlpha(0.0f);
        fzVar.addView(wcdVar, k1f.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        wcdVar.setDelegate(new p62(this, (byte) 3));
        ?? view = new View(context);
        view.b = new DecelerateInterpolator();
        view.x = new fsa((Object) view, (byte) 1);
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
        view.f = xsa.a;
        this.w0 = view;
        kdVar.addView((View) view, k1f.e(84, 84, 17));
        view.setDelegate(new z62(this, iwbVar, fzVar));
        view.setFocusable(true);
        view.setContentDescription(kh6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        kdVar.addView(imageView, k1f.e(48, 48, 21));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                l72 l72Var;
                l72 l72Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.i0 && (l72Var = chatAttachAlertPhotoLayout.e0) != null && l72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
                            String currentFlashMode = chatAttachAlertPhotoLayout.e0.getCameraSession().getCurrentFlashMode();
                            String nextFlashMode = chatAttachAlertPhotoLayout.e0.getCameraSession().getNextFlashMode();
                            if (!currentFlashMode.equals(nextFlashMode)) {
                                chatAttachAlertPhotoLayout.e0.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                chatAttachAlertPhotoLayout.i0 = true;
                                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.h0;
                                ImageView imageView2 = imageViewArr[0];
                                if (imageView2 == view2) {
                                    imageView2 = imageViewArr[1];
                                }
                                imageView2.setVisibility(0);
                                ChatAttachAlertPhotoLayout.H0(imageView2, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, bm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -bm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(t63.f);
                                animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view2, imageView2));
                                animatorSet.start();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = ChatAttachAlertPhotoLayout.J1;
                        if (chatAttachAlertPhotoLayout.e0 != null) {
                            chatAttachAlertPhotoLayout.C0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.e0.getCameraSessionObject());
                            return;
                        }
                        return;
                    default:
                        boolean z6 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.E0 && (l72Var2 = chatAttachAlertPhotoLayout.e0) != null && l72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new a72(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setContentDescription(kh6.M0(2131754747, null));
        int i3 = 0;
        for (int i4 = 2; i3 < i4; i4 = 2) {
            this.h0[i3] = new ImageView(context);
            this.h0[i3].setScaleType(ImageView.ScaleType.CENTER);
            this.h0[i3].setVisibility(4);
            this.v0.addView(this.h0[i3], k1f.e(48, 48, 51));
            this.h0[i3].setOnClickListener(new View.OnClickListener(this) {
                public final ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    l72 l72Var;
                    l72 l72Var2;
                    byte b2 = r2;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    switch (b2) {
                        case 0:
                            boolean z4 = ChatAttachAlertPhotoLayout.J1;
                            if (!chatAttachAlertPhotoLayout.i0 && (l72Var = chatAttachAlertPhotoLayout.e0) != null && l72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
                                String currentFlashMode = chatAttachAlertPhotoLayout.e0.getCameraSession().getCurrentFlashMode();
                                String nextFlashMode = chatAttachAlertPhotoLayout.e0.getCameraSession().getNextFlashMode();
                                if (!currentFlashMode.equals(nextFlashMode)) {
                                    chatAttachAlertPhotoLayout.e0.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                    chatAttachAlertPhotoLayout.i0 = true;
                                    ImageView[] imageViewArr = chatAttachAlertPhotoLayout.h0;
                                    ImageView imageView2 = imageViewArr[0];
                                    if (imageView2 == view2) {
                                        imageView2 = imageViewArr[1];
                                    }
                                    imageView2.setVisibility(0);
                                    ChatAttachAlertPhotoLayout.H0(imageView2, nextFlashMode);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    Property property = View.TRANSLATION_Y;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, bm.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -bm.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(t63.f);
                                    animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view2, imageView2));
                                    animatorSet.start();
                                    return;
                                }
                                return;
                            }
                            return;
                        case 1:
                            boolean z5 = ChatAttachAlertPhotoLayout.J1;
                            if (chatAttachAlertPhotoLayout.e0 != null) {
                                chatAttachAlertPhotoLayout.C0(null, false, false);
                                CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.e0.getCameraSessionObject());
                                return;
                            }
                            return;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.J1;
                            if (!chatAttachAlertPhotoLayout.E0 && (l72Var2 = chatAttachAlertPhotoLayout.e0) != null && l72Var2.isInited()) {
                                chatAttachAlertPhotoLayout.o0 = false;
                                chatAttachAlertPhotoLayout.e0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new a72(chatAttachAlertPhotoLayout, (byte) 0));
                                duration.start();
                                return;
                            }
                            return;
                    }
                }
            });
            this.h0[i3].setContentDescription("flash mode " + i3);
            i3++;
        }
        TextView textView3 = new TextView(context);
        this.C0 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setText(kh6.M0(2131743856, null));
        textView3.setShadowLayer(bm.M(3.33333f), 0.0f, bm.M(0.666f), 1275068416);
        textView3.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        this.v0.addView(textView3, k1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        b72 b72Var4 = new b72(this, context, iwbVar, (byte) 0);
        this.K = b72Var4;
        b72Var4.setVerticalScrollBarEnabled(true);
        q72 q72Var3 = new q72(this, context, false);
        this.M = q72Var3;
        b72Var4.setAdapter(q72Var3);
        for (int i5 = 0; i5 < 8; i5++) {
            q72Var3.h.add(q72Var3.L());
        }
        b72Var4.setClipToPadding(false);
        b72Var4.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        b72Var4.setItemAnimator(null);
        b72Var4.setLayoutAnimation(null);
        b72Var4.setOverScrollMode(2);
        b72Var4.setVisibility(4);
        b72Var4.setAlpha(0.0f);
        fzVar.addView(b72Var4, k1f.c(80.0f, -1));
        xs xsVar = new xs((byte) 3, 0, false);
        this.L = xsVar;
        b72Var4.setLayoutManager(xsVar);
        b72Var4.setOnItemClickListener(new m5((byte) 2));
    }

    public static void H0(ImageView imageView, String str) {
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
                imageView.setContentDescription(kh6.M0(2131754909, null));
                return;
            case 1:
                imageView.setImageResource(2131231199);
                imageView.setContentDescription(kh6.M0(2131754910, null));
                return;
            case 2:
                imageView.setImageResource(2131231198);
                imageView.setContentDescription(kh6.M0(2131754911, null));
                return;
            default:
                return;
        }
    }

    public int getTopScrollOffset() {
        return this.d.l0() + this.I1;
    }

    public static boolean h0() {
        HashMap hashMap = L1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                if (entry.getValue() instanceof hu6) {
                    hu6 hu6Var = (hu6) entry.getValue();
                    if (hu6Var.d() && hu6Var.i()) {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean i0() {
        CharSequence charSequence;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = M1;
            if (i >= arrayList.size()) {
                break;
            }
            Object obj = L1.get(arrayList.get(i));
            if (obj instanceof hu6) {
                charSequence = ((hu6) obj).a;
            } else if (obj instanceof lu6) {
                charSequence = ((lu6) obj).I;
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

    public void setAlertKeepScreenOn(boolean z) {
        Window window = this.d.getWindow();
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

    public static boolean u0() {
        HashMap hashMap = L1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                if ((entry.getValue() instanceof hu6) && ((hu6) entry.getValue()).d()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static void x0() {
        if (by4.a().d == null) {
            MediaController.R();
        }
    }

    public final void A0(boolean z) {
        l72 l72Var;
        l72 l72Var2 = this.e0;
        if (l72Var2 != null && this.d0 == null) {
            f32 f32Var = this.d;
            if (!f32Var.N) {
                l72Var2.initTexture();
                boolean J0 = J0();
                int i = 0;
                TextView textView = this.C0;
                if (J0) {
                    textView.setVisibility(0);
                } else {
                    textView.setVisibility(8);
                }
                boolean isEmpty = K1.isEmpty();
                TextView textView2 = this.B0;
                b72 b72Var = this.K;
                if (isEmpty) {
                    textView2.setVisibility(4);
                    b72Var.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    b72Var.setVisibility(0);
                }
                if (f32Var.j0().w && isFocusable()) {
                    f32Var.j0().l();
                }
                wcd wcdVar = this.x0;
                wcdVar.setVisibility(0);
                wcdVar.setAlpha(0.0f);
                kd kdVar = this.v0;
                kdVar.setVisibility(0);
                kdVar.setTag(null);
                int[] iArr = this.r0;
                iArr[0] = 0;
                int i2 = this.W0;
                iArr[1] = i2;
                iArr[2] = bm.M(2.0f) + (i2 << 1);
                this.C1 = 0.0f;
                this.B1 = true;
                l72 l72Var3 = this.e0;
                if (l72Var3 != null) {
                    l72Var3.setFpsLimit(-1);
                }
                f32Var.j(this);
                bm.l3(f32Var, false);
                setAlertKeepScreenOn(true);
                b72 b72Var2 = this.Q;
                ImageView[] imageViewArr = this.h0;
                if (z) {
                    setCameraOpenProgress(0.0f);
                    this.p0 = true;
                    if (b72Var2 != null) {
                        b72Var2.invalidate();
                    }
                    this.u1.d();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(kdVar, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(b72Var, property, 1.0f));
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
                    animatorSet.setInterpolator(t63.f);
                    animatorSet.addListener(new a72(this, (byte) 2));
                    animatorSet.start();
                } else {
                    setCameraOpenProgress(1.0f);
                    kdVar.setAlpha(1.0f);
                    textView2.setAlpha(1.0f);
                    b72Var.setAlpha(1.0f);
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
                    f32Var.d3.I();
                    l72 l72Var4 = this.e0;
                    if (l72Var4 != null) {
                        l72Var4.setSystemUiVisibility(1028);
                    }
                }
                this.n0 = true;
                m72 m72Var = this.f0;
                if (m72Var != null) {
                    m72Var.e = -1;
                }
                l72 l72Var5 = this.e0;
                if (l72Var5 != null) {
                    l72Var5.setImportantForAccessibility(2);
                }
                b72Var2.setImportantForAccessibility(4);
                b72Var2.invalidate();
                if (!be6.e(360928) && (l72Var = this.e0) != null && l72Var.isInited()) {
                    this.e0.showTexture(true, z);
                }
            }
        }
    }

    @Override
    public final void B() {
        l72 l72Var = this.e0;
        if (l72Var != null) {
            l72Var.setVisibility(8);
        }
        for (Map.Entry entry : L1.entrySet()) {
            if (entry.getValue() instanceof hu6) {
                ((hu6) entry.getValue()).getClass();
            }
        }
        this.S.f();
    }

    public final void B0() {
        if (bna.u0) {
            A0(true);
            return;
        }
        f32 f32Var = this.d;
        z22 z22Var = f32Var.d3;
        if (z22Var != null) {
            z22Var.x0(0, false, true, 0, 0, 0L, f32Var.w0(), false, 0L);
        }
    }

    @Override
    public final void C() {
        boolean z;
        this.c0 = true;
        if (!(this.d.I1 instanceof y72) && !this.n0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            b72 b72Var = this.Q;
            int childCount = b72Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                } else if (b72Var.getChildAt(i) instanceof rf8) {
                    G0();
                    break;
                } else {
                    this.f0.j();
                    i++;
                }
            }
        }
        ViewPropertyAnimator viewPropertyAnimator = this.H1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator withEndAction = this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(t63.j).withEndAction(new o62(this, (byte) 0));
        this.H1 = withEndAction;
        withEndAction.start();
        if (z) {
            l72 l72Var = this.e0;
            v0(true);
            if (l72Var != null) {
                l72Var.setVisibility(4);
                return;
            }
            return;
        }
        D0();
    }

    public final void C0(hu6 hu6Var, boolean z, boolean z2) {
        int i;
        kw1 kw1Var;
        kw1 kw1Var2;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2 = K1;
        f32 f32Var = this.d;
        if (hu6Var != null) {
            int i3 = hu6Var.C;
            arrayList2.add(hu6Var);
            L1.put(Integer.valueOf(i3), hu6Var);
            M1.add(Integer.valueOf(i3));
            f32Var.m1(0);
            this.S.f();
            this.M.f();
            if (!z2 && arrayList2.size() > 1) {
                R0(false);
                if (this.e0 != null) {
                    this.x0.b(false, 0.0f);
                    this.N0 = 0.0f;
                    this.e0.setZoom(0.0f);
                    CameraController.getInstance().startPreview(this.e0.getCameraSessionObject());
                    return;
                }
                return;
            }
        }
        if (!arrayList2.isEmpty()) {
            this.F0 = true;
            org.telegram.ui.ActionBar.e eVar = f32Var.k1;
            org.telegram.ui.ActionBar.e eVar2 = f32Var.k1;
            if (eVar == null) {
                eVar = LaunchActivity.Q();
            }
            if (eVar != null) {
                PhotoViewer.r0().T1(eVar.getParentActivity(), null, this.c);
                PhotoViewer.r0().U1(f32Var);
                PhotoViewer r0 = PhotoViewer.r0();
                int i4 = f32Var.W2;
                boolean z3 = f32Var.X2;
                r0.h = i4;
                r0.n = z3;
                if (f32Var.G0 && f32Var.H0) {
                    kw1Var = (kw1) eVar2;
                    i = 11;
                } else {
                    if (f32Var.Z1 != 0) {
                        i = 1;
                    } else if (eVar2 instanceof kw1) {
                        kw1Var = (kw1) eVar2;
                        i = 2;
                    } else {
                        i = 5;
                    }
                    kw1Var = null;
                }
                boolean z4 = f32Var.I0;
                if (z4) {
                    i = 13;
                    kw1Var2 = null;
                } else {
                    kw1Var2 = kw1Var;
                }
                int i5 = i;
                if (f32Var.Z1 == 0 && !z4) {
                    List<Object> allPhotosArray = getAllPhotosArray();
                    i2 = arrayList2.size() - 1;
                    arrayList = allPhotosArray;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(hu6Var);
                    i2 = 0;
                    arrayList = arrayList3;
                }
                List<Object> list = arrayList;
                kt5 kt5Var = f32Var.R0;
                if (kt5Var != null && hu6Var != null) {
                    kt5Var.e = hu6Var.b;
                }
                PhotoViewer.r0().o1(list, i2, i5, false, new c72(this, z), kw1Var2);
                PhotoViewer.r0().G1(f32Var.R0);
                if (f32Var.H0) {
                    PhotoViewer.r0().V(null, null, false, f32Var.K0);
                    PhotoViewer.r0().u1();
                }
            }
        }
    }

    public final void D0() {
        try {
            if (this.e0 != null) {
                CameraController.getInstance().stopPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void E(float f) {
        l72 l72Var = this.e0;
        if (l72Var != null) {
            l72Var.setAlpha(f);
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i != 0 && this.e0.getVisibility() != 0) {
                this.e0.setVisibility(0);
            } else if (i == 0 && this.e0.getVisibility() != 4) {
                this.e0.setVisibility(4);
            }
        }
    }

    public final void E0() {
        if (this.d.W0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.h0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(t63.f).start();
        }
        ViewPropertyAnimator duration = this.D0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        t63 t63Var = t63.f;
        duration.setInterpolator(t63Var).start();
        this.C0.animate().alpha(1.0f).setDuration(150L).setInterpolator(t63Var).start();
        bm.U3(this.g0, false);
        bm.r(this.t0);
        this.t0 = null;
        bm.N3(bm.X(getContext()));
    }

    public final void F0() {
        try {
            j0(false);
            if (this.e0 != null) {
                CameraController.getInstance().startPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void G0() {
        if (this.o0) {
            try {
                Bitmap bitmap = this.e0.getTextureView().getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), this.e0.getMatrix(), true);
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
    public final void I(boolean z) {
        k0();
        l72 l72Var = this.e0;
        if (l72Var != null) {
            l72Var.invalidateOutline();
            this.e0.invalidate();
        }
    }

    public final void I0(int i, final boolean z) {
        PhotoViewer r0 = PhotoViewer.r0();
        if (i == -1) {
            i = r0.O4;
        }
        AbstractList abstractList = r0.g7;
        if (abstractList != null && !abstractList.isEmpty() && i < abstractList.size() && (abstractList.get(i) instanceof hu6) && ((hu6) abstractList.get(i)).M) {
            final hu6 hu6Var = (hu6) abstractList.get(i);
            this.Q.N(new vv2() {
                @Override
                public final void accept(Object obj) {
                    View view = (View) obj;
                    boolean z2 = ChatAttachAlertPhotoLayout.J1;
                    if (view instanceof xf8) {
                        xf8 xf8Var = (xf8) view;
                        if (xf8Var.getPhotoEntry() == hu6Var) {
                            xf8Var.d(z, Float.valueOf(250.0f));
                            long starsPrice = ChatAttachAlertPhotoLayout.this.getStarsPrice();
                            boolean z3 = true;
                            if (ChatAttachAlertPhotoLayout.L1.size() <= 1) {
                                z3 = false;
                            }
                            xf8Var.g(starsPrice, z3);
                        }
                    }
                }
            });
        }
    }

    @Override
    public final void J(int i) {
        TLRPC.Chat h0;
        boolean z;
        boolean z2;
        boolean z3 = true;
        f32 f32Var = this.d;
        if (i == 8) {
            f32Var.T0(!f32Var.h1, true);
            this.s1.a(!f32Var.h1, true);
            xta xtaVar = f32Var.h2;
            if (xtaVar != null) {
                xtaVar.w(true);
            }
            t7 t7Var = f32Var.q2;
            if (t7Var != null) {
                t7Var.p();
            }
        } else if ((i == 0 || i == 1) && f32Var.W2 > 0 && M1.size() > 1 && (h0 = f32Var.h0()) != null && !we2.N(h0) && h0.slowmode_enabled) {
            dk.L(getContext(), kh6.M0(2131744974, null), kh6.M0(2131744966, null), null, null, this.c).o();
        } else {
            iwb iwbVar = this.c;
            HashMap hashMap = L1;
            if (i == 0) {
                pa7 pa7Var = f32Var.L2;
                org.telegram.ui.ActionBar.e eVar = f32Var.k1;
                if (pa7Var == null && (eVar instanceof kw1) && ((kw1) eVar).W7()) {
                    dk.I(getContext(), ((kw1) eVar).a(), new p62(this, (byte) 0), iwbVar);
                } else {
                    dk.X(f32Var.N2, f32Var.k0(), f32Var.f0() + hashMap.size(), new glc(this) {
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
                                    boolean z4 = ChatAttachAlertPhotoLayout.J1;
                                    f32 f32Var2 = chatAttachAlertPhotoLayout.d;
                                    f32Var2.C();
                                    f32Var2.d3.x0(7, false, true, 0, 0, 0L, f32Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.J1;
                                    f32 f32Var3 = chatAttachAlertPhotoLayout.d;
                                    f32Var3.C();
                                    f32Var3.d3.x0(4, true, true, 0, 0, 0L, f32Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else if (i == 1) {
                pa7 pa7Var2 = f32Var.L2;
                org.telegram.ui.ActionBar.e eVar2 = f32Var.k1;
                if (pa7Var2 == null && (eVar2 instanceof kw1) && ((kw1) eVar2).W7()) {
                    dk.I(getContext(), ((kw1) eVar2).a(), new p62(this, (byte) 1), iwbVar);
                } else {
                    dk.X(f32Var.N2, f32Var.k0(), f32Var.f0() + hashMap.size(), new glc(this) {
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
                                    boolean z4 = ChatAttachAlertPhotoLayout.J1;
                                    f32 f32Var2 = chatAttachAlertPhotoLayout.d;
                                    f32Var2.C();
                                    f32Var2.d3.x0(7, false, true, 0, 0, 0L, f32Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.J1;
                                    f32 f32Var3 = chatAttachAlertPhotoLayout.d;
                                    f32Var3.C();
                                    f32Var3.d3.x0(4, true, true, 0, 0, 0L, f32Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else {
                q72 q72Var = this.S;
                b72 b72Var = this.Q;
                if (i == 3) {
                    y72 y72Var = f32Var.w1;
                    if (y72Var != null) {
                        y72Var.g0();
                    }
                    Iterator it = hashMap.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((hu6) ((Map.Entry) it.next()).getValue()).M) {
                                z2 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                    final boolean z4 = !z2;
                    bm.g3(new Runnable(this) {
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
                                    boolean z6 = ChatAttachAlertPhotoLayout.J1;
                                    f32 f32Var2 = chatAttachAlertPhotoLayout.d;
                                    c8 c8Var = chatAttachAlertPhotoLayout.n1;
                                    if (z5) {
                                        i2 = 2131751388;
                                    } else {
                                        i2 = 2131751112;
                                    }
                                    c8Var.setText(kh6.M0(i2, null));
                                    if (z5) {
                                        c8Var.setIcon(2131232387);
                                        f32Var2.q2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            f32Var2.q2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    c8Var.setAnimatedIcon(2131624135);
                                    f32Var2.q2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        f32Var2.q2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.J1;
                                    c8 c8Var2 = chatAttachAlertPhotoLayout.p1;
                                    if (z5) {
                                        i3 = 2131745284;
                                    } else {
                                        i3 = 2131745285;
                                    }
                                    c8Var2.setText(kh6.M0(i3, null));
                                    if (z5) {
                                        c8Var2.setIcon(2131231876);
                                        return;
                                    } else {
                                        c8Var2.setIcon(2131231873);
                                        return;
                                    }
                            }
                        }
                    }, 200L);
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : hashMap.entrySet()) {
                        if (entry.getValue() instanceof hu6) {
                            hu6 hu6Var = (hu6) entry.getValue();
                            hu6Var.M = z4;
                            hu6Var.R = false;
                            arrayList.add(Integer.valueOf(hu6Var.C));
                        }
                    }
                    b72Var.N(new s62((byte) 0, arrayList, z4));
                    if (f32Var.H1 != this) {
                        q72Var.f();
                    }
                    y72 y72Var2 = f32Var.w1;
                    if (y72Var2 != null) {
                        y72Var2.M.invalidate();
                    }
                } else if (i == 2) {
                    y72 y72Var3 = f32Var.w1;
                    if (y72Var3 != null) {
                        y72Var3.g0();
                    }
                    Iterator it2 = hashMap.entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((hu6) ((Map.Entry) it2.next()).getValue()).c()) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    final boolean z5 = !z;
                    bm.g3(new Runnable(this) {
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
                                    boolean z6 = ChatAttachAlertPhotoLayout.J1;
                                    f32 f32Var2 = chatAttachAlertPhotoLayout.d;
                                    c8 c8Var = chatAttachAlertPhotoLayout.n1;
                                    if (z52) {
                                        i2 = 2131751388;
                                    } else {
                                        i2 = 2131751112;
                                    }
                                    c8Var.setText(kh6.M0(i2, null));
                                    if (z52) {
                                        c8Var.setIcon(2131232387);
                                        f32Var2.q2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            f32Var2.q2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    c8Var.setAnimatedIcon(2131624135);
                                    f32Var2.q2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        f32Var2.q2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.J1;
                                    c8 c8Var2 = chatAttachAlertPhotoLayout.p1;
                                    if (z52) {
                                        i3 = 2131745284;
                                    } else {
                                        i3 = 2131745285;
                                    }
                                    c8Var2.setText(kh6.M0(i3, null));
                                    if (z52) {
                                        c8Var2.setIcon(2131231876);
                                        return;
                                    } else {
                                        c8Var2.setIcon(2131231873);
                                        return;
                                    }
                            }
                        }
                    }, 200L);
                    ArrayList arrayList2 = new ArrayList();
                    for (Map.Entry entry2 : hashMap.entrySet()) {
                        if (entry2.getValue() instanceof hu6) {
                            hu6 hu6Var2 = (hu6) entry2.getValue();
                            hu6Var2.z = Boolean.valueOf(z5);
                            hu6Var2.R = false;
                            arrayList2.add(Integer.valueOf(hu6Var2.C));
                        }
                    }
                    b72Var.N(new s62((byte) 1, arrayList2, z5));
                    if (f32Var.H1 != this) {
                        q72Var.f();
                    }
                    y72 y72Var4 = f32Var.w1;
                    if (y72Var4 != null) {
                        y72Var4.M.invalidate();
                    }
                } else if (i == 4) {
                    try {
                        if (J0()) {
                            Intent intent = new Intent();
                            intent.setType("video/*");
                            intent.setAction("android.intent.action.GET_CONTENT");
                            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
                            Intent intent2 = new Intent("android.intent.action.PICK");
                            intent2.setType("image/*");
                            Intent createChooser = Intent.createChooser(intent2, null);
                            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
                            byte b = f32Var.Z1;
                            org.telegram.ui.ActionBar.e eVar3 = f32Var.k1;
                            if (b != 0) {
                                eVar3.startActivityForResult(createChooser, 14);
                            } else {
                                eVar3.startActivityForResult(createChooser, 1);
                            }
                        } else {
                            Intent intent3 = new Intent("android.intent.action.PICK");
                            intent3.setType("image/*");
                            byte b2 = f32Var.Z1;
                            org.telegram.ui.ActionBar.e eVar4 = f32Var.k1;
                            if (b2 != 0) {
                                eVar4.startActivityForResult(intent3, 14);
                            } else {
                                eVar4.startActivityForResult(intent3, 1);
                            }
                        }
                        f32Var.W(true);
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                } else if (i == 7) {
                    if (f32Var.H1 == f32Var.w1) {
                        z3 = false;
                    }
                    f32Var.s1(z3);
                } else if (i == 9) {
                    y7b.k1(getContext(), getStarsPrice(), true, new defpackage.c(this, (byte) 28), this.c);
                } else if (i >= 10) {
                    uw4 uw4Var = (uw4) this.h1.get(i - 10);
                    this.f1 = uw4Var;
                    uw4 uw4Var2 = this.g1;
                    TextView textView = this.O;
                    if (uw4Var == uw4Var2) {
                        textView.setText(kh6.M0(2131752196, null));
                    } else {
                        textView.setText(uw4Var.c);
                    }
                    f32Var.F(true);
                    q72Var.f();
                    this.M.f();
                    this.R.g1(0, -(b72Var.getPaddingTop() - getTopScrollOffset()));
                }
            }
        }
    }

    public final boolean J0() {
        if (!this.K0) {
            f32 f32Var = this.d;
            if (!f32Var.G0) {
                if (!(f32Var.k1 instanceof kw1) && !f32Var.c2 && f32Var.Z1 != 2) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void K() {
        boolean z;
        f32 f32Var = this.d;
        if (f32Var != null && (f32Var.k1 instanceof kw1)) {
            z = true;
        } else {
            z = false;
        }
        j0(z);
    }

    public final void K0(yc0 yc0Var, TLRPC.VideoSize videoSize, long j) {
        boolean z;
        f32 f32Var = this.d;
        wc0 wc0Var = new wc0(f32Var.V0, f32Var.R0);
        kt5 kt5Var = f32Var.R0;
        if (kt5Var != null && kt5Var.c == 2) {
            z = false;
        } else {
            z = true;
        }
        wc0Var.R = z;
        f32Var.k1.presentFragment(wc0Var);
        if (yc0Var != null) {
            wc0Var.q0(yc0Var);
        }
        if (videoSize != null) {
            wc0Var.r0(videoSize);
        }
        if (j != 0) {
            wc0Var.p0(j);
        }
        wc0Var.J = new q11(this, wc0Var, (byte) 25);
    }

    @Override
    public final void L() {
        ShutterButton shutterButton = this.w0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.c1;
        l72 l72Var = this.e0;
        xsa xsaVar = xsa.a;
        xsa xsaVar2 = xsa.b;
        if (!z) {
            if (l72Var != null && shutterButton.getState() == xsaVar2) {
                E0();
                CameraController.getInstance().stopVideoRecording(this.e0.getCameraSession(), false);
                shutterButton.a(xsaVar);
            }
            if (this.n0) {
                p0(false);
            }
            v0(true);
            return;
        }
        if (l72Var != null && shutterButton.getState() == xsaVar2) {
            shutterButton.a(xsaVar);
        }
        this.c1 = false;
    }

    public final void L0() {
        boolean z;
        boolean z2;
        float f;
        f32 f32Var = this.d;
        if (!f32Var.g3 && this.H0 && CameraView.isCameraAllowed()) {
            if (this.e0 == null) {
                boolean z3 = !be6.e(360928);
                Context context = getContext();
                Boolean bool = this.A0;
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    z = f32Var.Y2;
                }
                l72 l72Var = new l72(this, context, z, z3);
                this.e0 = l72Var;
                org.telegram.ui.ActionBar.e eVar = f32Var.k1;
                if ((eVar instanceof kw1) && ((kw1) eVar).z()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                l72Var.setRecordFile(bm.t0(z2));
                this.e0.setFocusable(true);
                this.e0.setFpsLimit(30);
                this.e0.setOutlineProvider(new km0(this, (byte) 4));
                this.e0.setClipToOutline(true);
                this.e0.setContentDescription(kh6.M0(2131754847, null));
                fz fzVar = f32Var.b;
                int i = this.W0;
                fzVar.addView(this.e0, fzVar.indexOfChild(f32Var.d) + 1, new FrameLayout.LayoutParams(i, i));
                this.e0.setDelegate(new f72(this));
                l72 l72Var2 = this.e0;
                if (this.H0) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                l72Var2.setAlpha(f);
                this.e0.setEnabled(this.H0);
                if (this.c0) {
                    this.e0.setVisibility(8);
                }
                if (!this.n0) {
                    k0();
                }
                b72 b72Var = this.Q;
                if (b72Var != null) {
                    b72Var.invalidate();
                }
                invalidate();
            }
            wcd wcdVar = this.x0;
            if (wcdVar != null) {
                wcdVar.b(false, 0.0f);
                this.N0 = 0.0f;
            }
            if (!this.n0) {
                this.e0.setTranslationX(this.j0[0]);
            }
        }
    }

    public final void M0(boolean z) {
        Integer num;
        float f;
        wcd wcdVar = this.x0;
        if (wcdVar.getTag() != null && z) {
            Runnable runnable = this.z0;
            if (runnable != null) {
                bm.r(runnable);
            }
            o62 o62Var = new o62(this, (byte) 1);
            this.z0 = o62Var;
            bm.g3(o62Var, 2000L);
        } else if (wcdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.y0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            wcdVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.y0 = animatorSet2;
            animatorSet2.setDuration(180L);
            AnimatorSet animatorSet3 = this.y0;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(wcdVar, View.ALPHA, f));
            this.y0.addListener(new a72(this, (byte) 1));
            this.y0.start();
            if (z) {
                o62 o62Var2 = new o62(this, (byte) 2);
                this.z0 = o62Var2;
                bm.g3(o62Var2, 2000L);
            }
        }
    }

    @Override
    public final void N(int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.N(int, int):void");
    }

    public final void N0() {
        List list;
        g72 g72Var = this.N;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = g72Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.H0) {
            if (this.i1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean J0 = J0();
                xx4 xx4Var = this.i1;
                if (J0) {
                    list = xx4Var.h;
                } else {
                    list = xx4Var.i;
                }
            }
            ArrayList arrayList = new ArrayList(list);
            this.h1 = arrayList;
            Collections.sort(arrayList, new s01(list, (byte) 2));
        } else {
            this.h1 = new ArrayList();
        }
        boolean isEmpty = this.h1.isEmpty();
        TextView textView = this.O;
        if (isEmpty) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.P, (Drawable) null);
            int size = this.h1.size();
            for (int i = 0; i < size; i++) {
                uw4 uw4Var = (uw4) this.h1.get(i);
                wc wcVar = new wc(getContext(), O1.S(uw4Var.d), uw4Var.c, uw4Var.e.length, this.c);
                g72Var.getPopupLayout().addView(wcVar);
                wcVar.setOnClickListener(new w0(this, i + 10, (byte) 4));
            }
        }
        this.d.F(true);
    }

    @Override
    public final void O() {
        f32 f32Var = this.d;
        if (f32Var.isShowing() && !f32Var.N && !PhotoViewer.r0().V0()) {
            j0(false);
        }
    }

    public final void O0() {
        b72 b72Var = this.Q;
        if (b72Var != null) {
            for (int i = 0; i < b72Var.getChildCount(); i++) {
                View childAt = b72Var.getChildAt(i);
                if (childAt instanceof xf8) {
                    ((xf8) childAt).a.invalidate();
                }
            }
        }
    }

    @Override
    public final void P(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.P(int):void");
    }

    public final void P0() {
        ArrayList arrayList;
        if (this.d.k1 instanceof kw1) {
            b72 b72Var = this.Q;
            int childCount = b72Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = M1;
                if (i >= childCount) {
                    break;
                }
                View childAt = b72Var.getChildAt(i);
                if (childAt instanceof xf8) {
                    xf8 xf8Var = (xf8) childAt;
                    hu6 t0 = t0(((Integer) xf8Var.getTag()).intValue());
                    if (t0 != null) {
                        xf8Var.setNum(arrayList.indexOf(Integer.valueOf(t0.C)));
                    }
                }
                i++;
            }
            b72 b72Var2 = this.K;
            int childCount2 = b72Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = b72Var2.getChildAt(i2);
                if (childAt2 instanceof xf8) {
                    xf8 xf8Var2 = (xf8) childAt2;
                    hu6 t02 = t0(((Integer) xf8Var2.getTag()).intValue());
                    if (t02 != null) {
                        xf8Var2.setNum(arrayList.indexOf(Integer.valueOf(t02.C)));
                    }
                }
            }
        }
    }

    @Override
    public final boolean Q(int i) {
        if (this.n0) {
            if (i == 24 || i == 25 || i == 79 || i == 85) {
                ((z62) this.w0.getDelegate()).a();
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Q0() {
        ArrayList arrayList;
        q72 q72Var;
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
        f32 f32Var = this.d;
        org.telegram.ui.ActionBar.e eVar = f32Var.k1;
        org.telegram.ui.ActionBar.e eVar2 = f32Var.k1;
        if (eVar instanceof kw1) {
            b72 b72Var = this.Q;
            int childCount = b72Var.getChildCount();
            int i2 = 0;
            while (true) {
                arrayList = M1;
                q72Var = this.S;
                hashMap = L1;
                int i3 = -1;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = b72Var.getChildAt(i2);
                if (childAt instanceof xf8) {
                    xf8 xf8Var = (xf8) childAt;
                    int S = RecyclerView.S(childAt);
                    if (q72Var.f && S > this.Y0) {
                        S--;
                    }
                    if (q72Var.d && this.f1 == this.g1) {
                        S--;
                    }
                    hu6 t0 = t0(S);
                    if (t0 != null && t0.M) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    xf8Var.setHasSpoiler(z5);
                    if (t0 != null && t0.c()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    xf8Var.setHighQuality(z6);
                    if ((eVar2 instanceof kw1) && f32Var.X2) {
                        if (t0 != null) {
                            i3 = arrayList.indexOf(Integer.valueOf(t0.C));
                        }
                        if (t0 != null && hashMap.containsKey(Integer.valueOf(t0.C))) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        xf8Var.c(i3, z8, true);
                    } else {
                        if (t0 != null && hashMap.containsKey(Integer.valueOf(t0.C))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        xf8Var.c(-1, z7, true);
                    }
                }
                i2++;
            }
            b72 b72Var2 = this.K;
            int childCount2 = b72Var2.getChildCount();
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = b72Var2.getChildAt(i4);
                if (childAt2 instanceof xf8) {
                    xf8 xf8Var2 = (xf8) childAt2;
                    int S2 = RecyclerView.S(childAt2);
                    if (q72Var.f && S2 > this.Y0) {
                        S2--;
                    }
                    if (q72Var.d && this.f1 == this.g1) {
                        S2--;
                    }
                    hu6 t02 = t0(S2);
                    if (t02 != null && t02.M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xf8Var2.setHasSpoiler(z);
                    if (t02 != null && t02.c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    xf8Var2.setHighQuality(z2);
                    if ((eVar2 instanceof kw1) && f32Var.X2) {
                        if (t02 != null) {
                            i = arrayList.indexOf(Integer.valueOf(t02.C));
                        } else {
                            i = -1;
                        }
                        if (t02 != null && hashMap.containsKey(Integer.valueOf(t02.C))) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        xf8Var2.c(i, z4, true);
                    } else {
                        if (t02 != null && hashMap.containsKey(Integer.valueOf(t02.C))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        xf8Var2.c(-1, z3, true);
                    }
                }
            }
        }
    }

    public final void R0(boolean z) {
        TextView textView = this.B0;
        if (textView != null) {
            f32 f32Var = this.d;
            byte b = f32Var.Z1;
            ny0 ny0Var = f32Var.v2;
            if (b == 0 && !f32Var.c2 && !f32Var.I0) {
                HashMap hashMap = L1;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                for (Map.Entry entry : hashMap.entrySet()) {
                    if (((hu6) entry.getValue()).b) {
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
                        textView.setText(kh6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                        if (max != this.b0 || z) {
                            ny0Var.setText(kh6.G(max, "MediaSelected", new Object[0]));
                        }
                    } else {
                        textView.setText(kh6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                        if (max != this.b0 || z) {
                            ny0Var.setText(kh6.G(max, "VideosSelected", new Object[0]));
                        }
                    }
                } else {
                    textView.setText(kh6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                    if (max != this.b0 || z) {
                        ny0Var.setText(kh6.G(max, "PhotosSelected", new Object[0]));
                    }
                }
                if (max > 1) {
                    z2 = true;
                }
                f32Var.N0 = z2;
                f32Var.F(true);
                this.b0 = max;
            }
        }
    }

    @Override
    public final void T(t22 t22Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.H1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.N.setVisibility(0);
        boolean z = t22Var instanceof y72;
        TextView textView = this.O;
        if (!z) {
            o0();
            textView.setAlpha(1.0f);
        } else {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(t63.j);
            this.H1 = interpolator;
            interpolator.start();
        }
        f32 f32Var = this.d;
        f32Var.g2.setTitle("");
        f32Var.F(true);
        if (!z) {
            this.R.g1(0, 0);
        }
        k0();
        F0();
    }

    @Override
    public final void U() {
        this.c0 = false;
        l72 l72Var = this.e0;
        if (l72Var != null) {
            l72Var.setVisibility(0);
        }
        if (this.G0) {
            this.G0 = false;
            j0(true);
        }
    }

    @Override
    public final void V() {
        this.Q.C0(0);
    }

    @Override
    public final void b0(hr hrVar) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (!this.p0 && !this.n0 && this.S.e && !this.a1 && !this.b1) {
            z = false;
        } else {
            z = true;
        }
        hrVar.d(z);
        l72 l72Var = this.e0;
        if (l72Var != null && l72Var.isInited() && !this.c0) {
            z2 = true;
        } else {
            z2 = false;
        }
        hrVar.d(z2);
        if (this.e0 == null) {
            z3 = false;
        }
        hrVar.d(z3);
    }

    @Override
    public final void c(Editable editable) {
        hu6 hu6Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = M1;
            if (i < arrayList.size()) {
                if (i == 0) {
                    Object obj = arrayList.get(i);
                    HashMap hashMap = L1;
                    Object obj2 = hashMap.get(obj);
                    if (obj2 instanceof hu6) {
                        hu6 clone = ((hu6) obj2).clone();
                        CharSequence[] charSequenceArr = {editable};
                        clone.n = dy6.d0(njc.t0).Y(charSequenceArr, false, true);
                        clone.a = charSequenceArr[0];
                        hu6Var = clone;
                    } else {
                        boolean z = obj2 instanceof lu6;
                        hu6Var = obj2;
                        if (z) {
                            lu6 clone2 = ((lu6) obj2).clone();
                            CharSequence[] charSequenceArr2 = {editable};
                            clone2.n = dy6.d0(njc.t0).Y(charSequenceArr2, false, true);
                            clone2.I = charSequenceArr2[0];
                            hu6Var = clone2;
                        }
                    }
                    hashMap.put(obj, hu6Var);
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean d() {
        return !this.n0;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.q4) {
            j0(false);
        }
    }

    @Override
    public final boolean e() {
        for (Map.Entry entry : L1.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof hu6) {
                if (((hu6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof lu6) && ((lu6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final int e0(hu6 hu6Var, int i) {
        boolean z;
        Integer valueOf = Integer.valueOf(hu6Var.C);
        HashMap hashMap = L1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = M1;
        if (containsKey) {
            hu6Var.N = 0L;
            hu6Var.M = false;
            hu6Var.O = null;
            hu6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            R0(false);
            P0();
            if (i >= 0) {
                hu6Var.e();
                this.w1.X(i);
            }
            return indexOf;
        }
        hu6Var.N = getStarsPrice();
        if (getStarsPrice() > 0) {
            z = true;
        } else {
            z = false;
        }
        hu6Var.M = z;
        hu6Var.R = false;
        if (u0()) {
            hu6Var.O = Boolean.valueOf(!h0());
        }
        hu6Var.z = Boolean.valueOf(hu6Var.c());
        boolean l0 = l0(true);
        hashMap.put(valueOf, hu6Var);
        arrayList.add(valueOf);
        if (l0) {
            Q0();
            return -1;
        }
        R0(true);
        return -1;
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        h(canvas, rectF, this.Q, true);
        h(canvas, rectF, this.T, false);
    }

    public final void f0() {
        l72 l72Var = this.e0;
        if (l72Var != null) {
            if (!this.n0) {
                l72Var.setTranslationX(this.j0[0]);
            }
            int i = this.W0;
            int M = bm.M(2.0f) + (i << 1);
            if (!this.n0) {
                this.e0.setClipTop((int) this.l0);
                this.e0.setClipBottom((int) this.m0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
                if (layoutParams.height != M || layoutParams.width != i) {
                    layoutParams.width = i;
                    layoutParams.height = M;
                    this.e0.setLayoutParams(layoutParams);
                    bm.f3(new kz1(this, layoutParams, (byte) 21));
                }
            }
        }
    }

    public final void g0() {
        boolean z;
        View view;
        xw4 xw4Var;
        int i;
        uw4 uw4Var;
        boolean z2;
        boolean z3;
        int i2;
        uw4 uw4Var2;
        uw4 uw4Var3;
        uw4 uw4Var4;
        if (this.j1 == null) {
            return;
        }
        if (PhotoViewer.r0().V0() && !MediaController.Z1) {
            bm.g3(this.k1, 500L);
            return;
        }
        xx4 xx4Var = this.j1;
        po poVar = null;
        this.j1 = null;
        uw4 uw4Var5 = this.f1;
        if (uw4Var5 == this.g1) {
            z = true;
        } else {
            z = false;
        }
        q72 q72Var = this.S;
        Object[] O = q72Var.O();
        is0 is0Var = this.R;
        int K0 = is0Var.K0();
        if (K0 != -1) {
            view = is0Var.m(K0);
        } else {
            view = null;
        }
        b72 b72Var = this.Q;
        if (view != null) {
            i = tf9.y(view) - b72Var.getPaddingTop();
            if (K0 < O.length) {
                Object obj = O[K0];
                if ((obj instanceof xw4) && (uw4Var4 = this.f1) != null) {
                    xw4[] xw4VarArr = uw4Var4.e;
                    if (xw4VarArr.length > 0 && obj != xw4VarArr[0]) {
                        xw4Var = (xw4) obj;
                    }
                }
            }
            xw4Var = null;
        } else {
            xw4Var = null;
            i = 0;
            K0 = -1;
        }
        this.i1 = xx4Var;
        O1.d0(xx4Var, new t32((byte) 8));
        if (xx4Var == null) {
            uw4Var = null;
        } else if (J0()) {
            uw4Var = xx4Var.e;
        } else {
            uw4Var = xx4Var.f;
        }
        this.g1 = uw4Var;
        uw4 uw4Var6 = this.f1;
        f32 f32Var = this.d;
        if (uw4Var6 != null && !z && (f32Var == null || !f32Var.H0)) {
            uw4 d = xx4Var.d(uw4Var6);
            if (d != null) {
                uw4Var3 = d;
            } else {
                uw4Var3 = this.g1;
            }
            this.f1 = uw4Var3;
            if (d == null) {
                this.O.setText(kh6.M0(2131752196, null));
            }
        } else {
            this.f1 = uw4Var;
        }
        this.m1 = false;
        this.T.c();
        if (uw4Var5 != null && (uw4Var2 = this.f1) != null && uw4Var5.a == uw4Var2.a && uw4Var5.b == uw4Var2.b) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (b72Var.H && f32Var.isShowing() && f32Var.H1 == this) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && z3) {
            xw4[] xw4VarArr2 = uw4Var5.e;
            xw4[] xw4VarArr3 = this.f1.e;
            ?? obj2 = new Object();
            obj2.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= xw4VarArr2.length && i4 >= xw4VarArr3.length) {
                    break;
                } else if (i3 < xw4VarArr2.length && i4 < xw4VarArr3.length) {
                    xw4 xw4Var2 = xw4VarArr2[i3];
                    xw4 xw4Var3 = xw4VarArr3[i4];
                    if (xw4Var2 != xw4Var3) {
                        int a = xw4.a(xw4Var2, xw4Var3);
                        if (a == 0) {
                            if (!xw4Var2.c(xw4Var3)) {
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
                } else if (i3 < xw4VarArr2.length) {
                    obj2.a(0, i4, xw4VarArr2.length - i3);
                    i3 = xw4VarArr2.length;
                } else {
                    obj2.a(1, i4, xw4VarArr3.length - i4);
                    i4 = xw4VarArr3.length;
                }
            }
            poVar = new po(obj2.a, obj2.b, obj2.c, (int[]) obj2.e);
        }
        Object[] O2 = q72Var.O();
        if (poVar != null && poVar.d + poVar.e <= 300) {
            i2 = 0;
            x58.a(new d72(O, O2), false).c(q72Var);
            q72Var.m(0, q72Var.b());
        } else {
            i2 = 0;
            q72Var.f();
        }
        if (K0 != -1 && z2 && z3) {
            if (xw4Var != null) {
                while (true) {
                    if (i2 >= O2.length) {
                        break;
                    }
                    Object obj3 = O2[i2];
                    if (obj3 instanceof xw4) {
                        xw4 xw4Var4 = (xw4) obj3;
                        if (xw4Var4.a == xw4Var.a && xw4Var4.c == xw4Var.c) {
                            K0 = i2;
                            break;
                        }
                    }
                    i2++;
                }
            }
            if (K0 < O2.length) {
                is0Var.g1(K0, i);
            }
        }
        this.M.f();
        N0();
    }

    public List<Object> getAllPhotosArray() {
        uw4 uw4Var = this.f1;
        ArrayList arrayList = K1;
        if (uw4Var != null) {
            return new nx4(arrayList, this.f1.e, O1);
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        return new ArrayList(0);
    }

    @Override
    public int getButtonsHideOffset() {
        return this.d.N0() + super.getButtonsHideOffset();
    }

    public float getCameraOpenProgress() {
        return this.q0;
    }

    @Override
    public int getCurrentItemTop() {
        b72 b72Var = this.Q;
        int childCount = b72Var.getChildCount();
        n54 n54Var = this.T;
        if (childCount <= 0) {
            b72Var.setTopGlowOffset(b72Var.getPaddingTop());
            n54Var.setTranslationY(0.0f);
            return Integer.MAX_VALUE;
        }
        View childAt = b72Var.getChildAt(0);
        re9 re9Var = (re9) b72Var.H(childAt);
        int top = childAt.getTop() - this.I1;
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || re9Var == null || re9Var.b() != 0) {
            top = M;
        }
        n54Var.setTranslationY(b72Var.getTranslationY() + ((((getMeasuredHeight() - top) - bm.M(50.0f)) - n54Var.getMeasuredHeight()) / 2.0f) + top);
        b72Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override
    public a32 getHeaderSpec() {
        CharSequence charSequence;
        a32 headerSpec = super.getHeaderSpec();
        o62 o62Var = null;
        TextView textView = this.O;
        if (textView != null) {
            charSequence = textView.getText();
        } else {
            charSequence = null;
        }
        headerSpec.a = charSequence;
        ArrayList arrayList = this.h1;
        if (arrayList != null && !arrayList.isEmpty()) {
            o62Var = this.z1;
        }
        headerSpec.b = o62Var;
        this.d.c0(headerSpec, false);
        return headerSpec;
    }

    @Override
    public int getListTopPadding() {
        return this.Q.getPaddingTop();
    }

    @Override
    public int getSelectedItemsCount() {
        return M1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return L1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : L1.values()) {
            if (obj instanceof hu6) {
                hu6 hu6Var = (hu6) obj;
                if (!hu6Var.b && hu6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : L1.values()) {
            if (obj instanceof hu6) {
                hu6 hu6Var = (hu6) obj;
                if (hu6Var.c() && !hu6Var.b && hu6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public ArrayList<Object> getSelectedPhotosOrder() {
        return M1;
    }

    public long getStarsPrice() {
        Iterator it = L1.entrySet().iterator();
        if (it.hasNext()) {
            return ((hu6) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    @Override
    public final void i() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z = this.t1;
        if (z) {
            i = nwb.Wg;
        } else {
            i = nwb.j5;
        }
        int i5 = nwb.c7;
        iwb iwbVar = this.c;
        this.T.setTextColor(nwb.w0(i5, iwbVar));
        int i6 = nwb.A5;
        b72 b72Var = this.Q;
        lxb.H(b72Var, i6, iwbVar);
        b72Var.L(0);
        lxb.X(this.O, i, iwbVar);
        if (z) {
            i2 = nwb.Wg;
        } else {
            i2 = nwb.E8;
        }
        int w0 = nwb.w0(i2, iwbVar);
        g72 g72Var = this.N;
        g72Var.O(w0, false);
        if (z) {
            i3 = nwb.Wg;
        } else {
            i3 = nwb.E8;
        }
        g72Var.O(nwb.w0(i3, iwbVar), true);
        if (z) {
            i4 = nwb.Yg;
        } else {
            i4 = nwb.G8;
        }
        g72Var.I(nwb.w0(i4, iwbVar));
        nwb.C1(nwb.w0(i, iwbVar), this.P);
    }

    @Override
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.T);
    }

    public final void j0(boolean z) {
        org.telegram.ui.ActionBar.e eVar;
        boolean z2;
        q72 q72Var;
        f32 f32Var = this.d;
        boolean z3 = f32Var.W0;
        org.telegram.ui.ActionBar.e eVar2 = f32Var.k1;
        if (!z3 && this.J) {
            boolean z4 = this.Z0;
            boolean z5 = this.a1;
            if (eVar2 == null) {
                eVar = LaunchActivity.Q();
            } else {
                eVar = eVar2;
            }
            if (eVar != null && eVar.getParentActivity() != null) {
                boolean z6 = false;
                if (!bna.u0) {
                    this.Z0 = false;
                } else {
                    if (eVar.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.a1 = z2;
                    if (z2) {
                        if (z) {
                            try {
                                eVar2.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE"}, 17);
                            } catch (Exception unused) {
                            }
                        }
                        this.Z0 = false;
                    } else {
                        if (z || bna.K0) {
                            CameraController.getInstance().initCamera(null);
                        }
                        z6 = CameraController.getInstance().isCameraInitied();
                        this.Z0 = z6;
                    }
                }
                if ((z4 != z6 || z5 != this.a1) && (q72Var = this.S) != null) {
                    q72Var.f();
                }
                if (!f32Var.W0 && f32Var.isShowing() && this.Z0 && f32Var.f.b != 0 && !this.n0) {
                    L0();
                }
            }
        }
    }

    public final void k0() {
        ig9 L;
        float[] fArr;
        float f;
        float f2;
        float f3;
        if (!PhotoViewer.C0() || PhotoViewer.r0().o5 == null || !PhotoViewer.r0().o5.W) {
            l72 l72Var = this.e0;
            if (l72Var != null) {
                l72Var.invalidateOutline();
            }
            b72 b72Var = this.Q;
            ig9 L2 = b72Var.L(this.Y0 - 1);
            if (L2 != null) {
                L2.a.invalidateOutline();
            }
            if ((!this.S.d || !this.Z0 || this.f1 != this.g1) && (L = b72Var.L(0)) != null) {
                L.a.invalidateOutline();
            }
            l72 l72Var2 = this.e0;
            if (l72Var2 != null) {
                l72Var2.invalidate();
            }
            f32 f32Var = this.d;
            j72 j72Var = this.g0;
            if (j72Var != null) {
                ((ViewGroup.MarginLayoutParams) j72Var.getLayoutParams()).topMargin = bm.M(2.0f) + f32Var.T.c;
            }
            if (!this.Z0) {
                return;
            }
            int childCount = b72Var.getChildCount();
            int i = 0;
            while (true) {
                fArr = this.j0;
                if (i >= childCount) {
                    break;
                }
                View childAt = b72Var.getChildAt(i);
                if (childAt instanceof rf8) {
                    if (childAt.isAttachedToWindow()) {
                        float y = getY() + b72Var.getY() + childAt.getY();
                        float y2 = f32Var.d.getY() + y;
                        float x = (f32Var.d.getX() + (getX() + (b72Var.getX() + childAt.getX()))) - f32Var.T.b;
                        f32Var.T();
                        jz jzVar = f32Var.f3;
                        if (jzVar.F > 0.0f) {
                            f = jzVar.E;
                        } else {
                            f = jzVar.u;
                        }
                        wc1 wc1Var = f32Var.G4;
                        if (wc1Var != null && wc1Var.g()) {
                            f = Math.max(f, f32Var.G4.e() + f32Var.G4.getY());
                        }
                        if (y < f) {
                            f2 = f - y;
                        } else {
                            f2 = 0.0f;
                        }
                        if (f2 != this.l0) {
                            this.l0 = f2;
                            l72 l72Var3 = this.e0;
                            if (l72Var3 != null) {
                                l72Var3.invalidateOutline();
                                this.e0.invalidate();
                            }
                        }
                        if (jzVar.H > 0.0f) {
                            f3 = jzVar.G;
                        } else {
                            f3 = jzVar.e;
                        }
                        wc1 wc1Var2 = f32Var.G4;
                        if (wc1Var2 != null) {
                            f3 -= wc1Var2.d() - bm.M(6.0f);
                        }
                        if (childAt.getMeasuredHeight() + y > f3) {
                            this.m0 = Math.min(-bm.M(5.0f), y - f3) + childAt.getMeasuredHeight();
                        } else {
                            this.m0 = 0.0f;
                        }
                        fArr[0] = x;
                        fArr[1] = y2;
                        f0();
                        return;
                    }
                } else {
                    i++;
                }
            }
            if (this.l0 != 0.0f) {
                this.l0 = 0.0f;
                l72 l72Var4 = this.e0;
                if (l72Var4 != null) {
                    l72Var4.invalidateOutline();
                    this.e0.invalidate();
                }
            }
            fArr[0] = bm.M(-400.0f);
            fArr[1] = 0.0f;
            f0();
        }
    }

    public final boolean l0(boolean z) {
        if (getStarsPrice() <= 0) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            HashMap hashMap = L1;
            if (hashMap.size() <= 10 - (z ? 1 : 0)) {
                break;
            }
            ArrayList arrayList = M1;
            if (!arrayList.isEmpty()) {
                Object obj = hashMap.get(arrayList.get(0));
                if (!(obj instanceof hu6)) {
                    break;
                }
                e0((hu6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean m0(hu6 hu6Var) {
        boolean z = this.I0;
        iwb iwbVar = this.c;
        f32 f32Var = this.d;
        if (!z && hu6Var.b) {
            if (!f32Var.L()) {
                kwb.x(null, 2131749293, new m41(f32Var.y2, iwbVar), null);
                return true;
            }
        } else if (!this.J0 && !hu6Var.b) {
            if (!f32Var.L()) {
                kwb.x(null, 2131749297, new m41(f32Var.y2, iwbVar), null);
                return true;
            }
        } else {
            return false;
        }
        return true;
    }

    public final void n0() {
        if (this.b1) {
            boolean w0 = w0();
            this.b1 = w0;
            if (!w0) {
                x0();
            }
            this.S.f();
            this.M.f();
        }
    }

    public final void o0() {
        String M0 = kh6.M0(2131751112, null);
        c8 c8Var = this.n1;
        c8Var.setText(M0);
        c8Var.setAnimatedIcon(2131624135);
        this.d.q2.S(1);
        HashMap hashMap = L1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                ((hu6) entry.getValue()).e();
            }
            hashMap.clear();
            M1.clear();
        }
        ArrayList arrayList = K1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                hu6 hu6Var = (hu6) arrayList.get(i);
                new File(hu6Var.I).delete();
                if (hu6Var.h != null) {
                    new File(hu6Var.h).delete();
                }
                if (hu6Var.c != null) {
                    new File(hu6Var.c).delete();
                }
            }
            arrayList.clear();
        }
        this.S.f();
        this.M.f();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.e1 != i5) {
            this.e1 = i5;
            q72 q72Var = this.S;
            if (q72Var != null) {
                q72Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        k0();
    }

    public final void p0(boolean z) {
        boolean z2;
        l72 l72Var;
        if (!this.E0 && this.e0 != null) {
            int i = this.W0;
            int[] iArr = this.r0;
            iArr[1] = i;
            iArr[2] = bm.M(2.0f) + (i << 1);
            Runnable runnable = this.z0;
            if (runnable != null) {
                bm.r(runnable);
                this.z0 = null;
            }
            if (bm.B(nwb.w0(nwb.a7, this.c)) > 0.721d) {
                z2 = true;
            } else {
                z2 = false;
            }
            bm.l3(this.d, z2);
            TextView textView = this.B0;
            b72 b72Var = this.K;
            kd kdVar = this.v0;
            b72 b72Var2 = this.Q;
            ImageView[] imageViewArr = this.h0;
            wcd wcdVar = this.x0;
            if (z) {
                this.C1 = this.e0.getTranslationY();
                this.p0 = true;
                if (b72Var2 != null) {
                    b72Var2.invalidate();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(kdVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(wcdVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(b72Var, property, 0.0f));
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
                this.u1.d();
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayList);
                animatorSet.setDuration(220L);
                animatorSet.setInterpolator(t63.f);
                animatorSet.addListener(new a72(this, (byte) 3));
                animatorSet.start();
            } else {
                this.B1 = false;
                setAlertKeepScreenOn(false);
                setCameraOpenProgress(0.0f);
                iArr[0] = 0;
                setCameraOpenProgress(0.0f);
                kdVar.setAlpha(0.0f);
                kdVar.setVisibility(8);
                wcdVar.setAlpha(0.0f);
                wcdVar.setTag(null);
                wcdVar.setVisibility(8);
                b72Var.setAlpha(0.0f);
                textView.setAlpha(0.0f);
                b72Var.setVisibility(8);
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
                this.n0 = false;
                l72 l72Var2 = this.e0;
                if (l72Var2 != null) {
                    l72Var2.setFpsLimit(30);
                    this.e0.setSystemUiVisibility(1024);
                }
                if (b72Var2 != null) {
                    b72Var2.invalidate();
                }
            }
            l72 l72Var3 = this.e0;
            if (l72Var3 != null) {
                l72Var3.setImportantForAccessibility(0);
            }
            b72Var2.setImportantForAccessibility(0);
            if (!be6.e(360928) && (l72Var = this.e0) != null) {
                l72Var.showTexture(false, z);
            }
        }
    }

    @Override
    public final int q() {
        return 1;
    }

    public final float q0(View view) {
        float f;
        f32 f32Var = this.d;
        jz jzVar = f32Var.f3;
        if (jzVar.H > 0.0f) {
            f = jzVar.G;
        } else {
            f = jzVar.e;
        }
        return bm.U1(f32Var.d.getY() + f, f32Var.b.getHeight(), this.q0) - view.getY();
    }

    public final float r0(View view) {
        float f;
        f32 f32Var = this.d;
        jz jzVar = f32Var.f3;
        if (jzVar.F > 0.0f) {
            f = jzVar.E;
        } else {
            f = jzVar.u;
        }
        return bm.U1(f32Var.d.getY() + f, 0.0f, this.q0) - view.getY();
    }

    @Override
    public final void requestLayout() {
        if (this.d1) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s() {
        k0();
        invalidate();
    }

    public final xf8 s0(int i) {
        b72 b72Var = this.Q;
        int childCount = b72Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = b72Var.getChildAt(i2);
            if (childAt.getTop() < b72Var.getMeasuredHeight() - this.d.i0() && (childAt instanceof xf8)) {
                xf8 xf8Var = (xf8) childAt;
                if (xf8Var.getImageView().getTag() != null && ((Integer) xf8Var.getImageView().getTag()).intValue() == i) {
                    return xf8Var;
                }
            }
        }
        return null;
    }

    public void setCameraOpenProgress(float f) {
        int i;
        int i2;
        if (this.e0 == null) {
            return;
        }
        this.q0 = f;
        int[] iArr = this.r0;
        float f2 = iArr[1];
        float f3 = iArr[2];
        f32 f32Var = this.d;
        f32Var.getClass();
        fz fzVar = f32Var.b;
        float width = fzVar.getWidth();
        float height = fzVar.getHeight();
        float[] fArr = this.j0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.C1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
        float textureHeight = this.e0.getTextureHeight(f2, f3) / this.e0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.B1;
        l72 l72Var = this.e0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            l72Var.getTextureView().setScaleX(f10);
            this.e0.getTextureView().setScaleY(f10);
            float f11 = f4 * f9;
            this.e0.setTranslationX(((0.0f * f) + f11) - (((1.0f - ((f8 * f9) + f)) * width) / 2.0f));
            float f12 = f5 * f9;
            this.e0.setTranslationY(((f6 * f) + f12) - (((1.0f - ((f7 * f9) + f)) * height) / 2.0f));
            this.D1 = f12 - this.e0.getTranslationY();
            this.E1 = (height * f) + (((f5 + f3) * f9) - this.e0.getTranslationY());
            this.G1 = f11 - this.e0.getTranslationX();
            this.F1 = (width * f) + (((f4 + f2) * f9) - this.e0.getTranslationX());
        } else {
            i = (int) f2;
            i2 = (int) f3;
            l72Var.getTextureView().setScaleX(1.0f);
            this.e0.getTextureView().setScaleY(1.0f);
            this.D1 = 0.0f;
            this.E1 = height;
            this.G1 = 0.0f;
            this.F1 = width;
            this.e0.setTranslationX(f4);
            this.e0.setTranslationY(f5);
        }
        if (layoutParams.width != i || layoutParams.height != i2) {
            layoutParams.width = i;
            layoutParams.height = i2;
            this.e0.requestLayout();
        }
        this.e0.invalidateOutline();
        this.e0.invalidate();
    }

    public void setCheckCameraWhenShown(boolean z) {
        this.G0 = z;
    }

    public void setIncludeVideosInGallery(boolean z) {
        this.K0 = z;
    }

    public void setStarsPrice(long j) {
        boolean z;
        HashMap hashMap = L1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                hu6 hu6Var = (hu6) entry.getValue();
                hu6Var.N = j;
                if (j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                hu6Var.M = z;
                hu6Var.R = false;
            }
        }
        P(getSelectedItemsCount());
        if (l0(false)) {
            Q0();
        }
    }

    @Override
    public void setTranslationY(float f) {
        f32 f32Var = this.d;
        if (f32Var.E == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            b72 b72Var = this.Q;
            int childCount = b72Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = b72Var.getChildAt(i);
                if (childAt instanceof xf8) {
                    xf8 xf8Var = (xf8) childAt;
                    float f3 = 1.0f + f2;
                    xf8Var.getCheckBox().setScaleX(f3);
                    xf8Var.getCheckBox().setScaleY(f3);
                }
            }
        }
        super.setTranslationY(f);
        f32Var.d.invalidate();
        invalidate();
    }

    public final hu6 t0(int i) {
        if (i >= 0) {
            ArrayList arrayList = K1;
            int size = arrayList.size();
            if (i < size) {
                return (hu6) arrayList.get(i);
            }
            int i2 = i - size;
            uw4 uw4Var = this.f1;
            if (uw4Var != null) {
                xw4[] xw4VarArr = uw4Var.e;
                if (i2 < xw4VarArr.length) {
                    return O1.S(xw4VarArr[i2]);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void u() {
        k0();
        l72 l72Var = this.e0;
        if (l72Var != null) {
            l72Var.invalidateOutline();
            this.e0.invalidate();
        }
        invalidate();
    }

    @Override
    public final boolean v(MotionEvent motionEvent) {
        int[] iArr;
        l72 l72Var;
        if (!this.p0) {
            if (this.n0 && motionEvent != null) {
                boolean z = this.S0;
                wcd wcdVar = this.x0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.Q0;
                    wcdVar.getHitRect(rect);
                    if (wcdVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        if (!this.E0 && !this.U0) {
                            if (motionEvent.getPointerCount() == 2) {
                                this.M0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                this.O0 = true;
                            } else {
                                this.T0 = true;
                                this.R0 = motionEvent.getY();
                                this.O0 = false;
                            }
                            this.P0 = false;
                            this.S0 = true;
                            return true;
                        }
                    }
                } else if (this.S0) {
                    int actionMasked = motionEvent.getActionMasked();
                    b72 b72Var = this.K;
                    TextView textView = this.B0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.h0;
                    kd kdVar = this.v0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.O0 && motionEvent.getPointerCount() == 2 && !this.U0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (!this.P0) {
                                if (Math.abs(hypot - this.M0) >= bm.c1(false, 0.4f)) {
                                    this.M0 = hypot;
                                    this.P0 = true;
                                    return true;
                                }
                            } else if (this.e0 != null) {
                                this.M0 = hypot;
                                float M = this.N0 + ((hypot - this.M0) / bm.M(100.0f));
                                this.N0 = M;
                                if (M < 0.0f) {
                                    this.N0 = 0.0f;
                                    f = 0.0f;
                                } else if (M > 1.0f) {
                                    this.N0 = 1.0f;
                                } else {
                                    f = M;
                                }
                                wcdVar.b(false, f);
                                this.d.d.invalidate();
                                this.e0.setZoom(this.N0);
                                M0(true);
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f2 = y - this.R0;
                            if (this.T0) {
                                if (Math.abs(f2) > bm.c1(false, 0.4f)) {
                                    this.T0 = false;
                                    this.U0 = true;
                                    return true;
                                }
                            } else if (this.U0 && (l72Var = this.e0) != null) {
                                l72Var.setTranslationY(l72Var.getTranslationY() + f2);
                                this.R0 = y;
                                wcdVar.setTag(null);
                                Runnable runnable = this.z0;
                                if (runnable != null) {
                                    bm.r(runnable);
                                    this.z0 = null;
                                }
                                if (kdVar.getTag() == null) {
                                    kdVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(kdVar, property, 0.0f), ObjectAnimator.ofFloat(wcdVar, property, 0.0f), ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 0.0f), ObjectAnimator.ofFloat(b72Var, property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(t63.f);
                                    animatorSet.start();
                                    return true;
                                }
                            }
                        }
                    } else if (motionEvent.getActionMasked() == 3 || motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 6) {
                        this.S0 = false;
                        this.O0 = false;
                        if (this.U0) {
                            this.U0 = false;
                            l72 l72Var2 = this.e0;
                            if (l72Var2 != null) {
                                if (Math.abs(l72Var2.getTranslationY()) > this.e0.getMeasuredHeight() / 6.0f) {
                                    p0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.e0, View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(kdVar, property, 1.0f), ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(b72Var, property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.u0);
                                animatorSet2.start();
                                kdVar.setTag(null);
                                return true;
                            }
                        } else {
                            l72 l72Var3 = this.e0;
                            if (l72Var3 != null && !this.P0) {
                                l72Var3.getLocationOnScreen(this.k0);
                                this.e0.focusToPoint((int) (motionEvent.getRawX() - iArr[0]), (int) (motionEvent.getRawY() - iArr[1]));
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void v0(boolean z) {
        if (this.Z0 && this.e0 != null) {
            G0();
            m72 m72Var = this.f0;
            m72Var.j();
            m72Var.e = -1;
            l72 l72Var = this.e0;
            l72Var.setDelegate(null);
            l72Var.destroy(z, null);
            AnimatorSet animatorSet = this.d0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.d0 = null;
            }
            this.e0 = null;
            bm.g3(new kz1(this, l72Var, (byte) 20), 300L);
            this.o0 = false;
        }
    }

    @Override
    public final void w() {
        dv7.e().n(this, dv7.q4);
        by4.a().c(this.l1);
        bm.r(this.k1);
        this.j1 = null;
    }

    public final boolean w0() {
        Activity X = bm.X(getContext());
        if (X == null) {
            X = this.d.k1.getParentActivity();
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
    public final boolean x() {
        if (this.p0) {
            return true;
        }
        if (this.n0) {
            p0(true);
            return true;
        }
        v0(true);
        return false;
    }

    @Override
    public final void y(int i) {
        boolean z;
        if (i != 0 && i != 2) {
            z = true;
        } else {
            z = false;
        }
        v0(z);
    }

    public final int y0() {
        f32 f32Var = this.d;
        org.telegram.ui.ActionBar.e eVar = f32Var.k1;
        if ((eVar instanceof kw1) && ((kw1) eVar).g4 == 5) {
            return eVar.getMessagesController().n4.s0.f() - ((kw1) f32Var.k1).M6.size();
        }
        return Integer.MAX_VALUE;
    }

    public final void z0(int r13, android.content.Intent r14, java.lang.String r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.z0(int, android.content.Intent, java.lang.String):void");
    }
}
