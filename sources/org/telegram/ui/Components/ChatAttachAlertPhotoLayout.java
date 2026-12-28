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
public class ChatAttachAlertPhotoLayout extends j22 implements uv7 {
    public static boolean T1;
    public static final ArrayList U1 = new ArrayList();
    public static final HashMap V1 = new HashMap();
    public static final ArrayList W1 = new ArrayList();
    public static int X1 = -1;
    public static final mk4 Y1 = new mk4((byte) 3);
    public final k1g A0;
    public final a8 A1;
    public AnimatorSet B0;
    public final vb7 B1;
    public Runnable C0;
    public final boolean C1;
    public Boolean D0;
    public final cp D1;
    public final TextView E0;
    public boolean E1;
    public final TextView F0;
    public final t62 F1;
    public final ImageView G0;
    public final ii G1;
    public boolean H0;
    public uu6 H1;
    public boolean I0;
    public final d62 I1;
    public boolean J0;
    public ObjectAnimator J1;
    public boolean K0;
    public boolean K1;
    public boolean L0;
    public float L1;
    public final boolean M;
    public boolean M0;
    public float M1;
    public final q62 N;
    public boolean N0;
    public float N1;
    public final lt O;
    public boolean O0;
    public float O1;
    public final g72 P;
    public float P0;
    public float P1;
    public final v62 Q;
    public float Q0;
    public int Q1;
    public final TextView R;
    public boolean R0;
    public ViewPropertyAnimator R1;
    public final Drawable S;
    public boolean S0;
    public int S1;
    public final q62 T;
    public final Rect T0;
    public final r32 U;
    public float U0;
    public final g72 V;
    public boolean V0;
    public final g64 W;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public int Z0;
    public final og9 a0;
    public int a1;
    public int b0;
    public final r22 b1;
    public boolean c0;
    public int c1;
    public byte d0;
    public final td5 d1;
    public int e0;
    public final xd5 e1;
    public boolean f0;
    public final r22 f1;
    public AnimatorSet g0;
    public int g1;
    public b72 h0;
    public int h1;
    public final c72 i0;
    public boolean i1;
    public final z62 j0;
    public boolean j1;
    public final ImageView[] k0;
    public boolean k1;
    public boolean l0;
    public boolean l1;
    public final float[] m0;
    public boolean m1;
    public final int[] n0;
    public int n1;
    public float o0;
    public ly4 o1;
    public float p0;
    public ly4 p1;
    public boolean q0;
    public ArrayList q1;
    public boolean r0;
    public nz4 r1;
    public boolean s0;
    public nz4 s1;
    public float t0;
    public final d62 t1;
    public final int[] u0;
    public final d72 u1;
    public int v0;
    public boolean v1;
    public n62 w0;
    public final a8 w1;
    public final DecelerateInterpolator x0;
    public final a8 x1;
    public final ie y0;
    public final a8 y1;
    public final ShutterButton z0;
    public final a8 z1;

    public ChatAttachAlertPhotoLayout(v22 v22Var, Context context, boolean z, boolean z2, wie wieVar) {
        super(v22Var, wieVar, context);
        boolean z3;
        this.k0 = new ImageView[2];
        this.m0 = new float[2];
        this.n0 = new int[2];
        this.u0 = new int[5];
        this.x0 = new DecelerateInterpolator(1.5f);
        this.D0 = null;
        this.T0 = new Rect();
        this.Z0 = nm.M(80.0f);
        this.a1 = 3;
        this.b1 = new r22();
        this.f1 = new r22();
        this.t1 = new d62(this, (byte) 4);
        d72 d72Var = new d72(this);
        this.u1 = d72Var;
        this.v1 = true;
        this.D1 = new cp((int[]) null);
        this.F1 = new t62(this);
        this.I1 = new d62(this, (byte) 5);
        this.Q1 = 0;
        this.C1 = z;
        this.M = z2;
        ArrayList arrayList = rz4.a().c;
        if (!arrayList.contains(d72Var)) {
            arrayList.add(d72Var);
        }
        yv7.e().b(this, yv7.u4);
        uz uzVar = v22Var.b;
        v22 v22Var2 = this.d;
        if (v22Var2.c2 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.E1 = z3;
        v62 v62Var = new v62(this, context, v22Var2.j2.y(), wieVar, (byte) 0);
        this.Q = v62Var;
        v62Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.R = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = aje.d5;
        cke.X(textView, i, wieVar);
        textView.setText(ki6.M0(2131752162, null));
        textView.setTypeface(nm.o());
        Drawable e = h50.e(context, 2131231262);
        this.S = e;
        cke.x(this, e, i, wieVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, nm.M(10.0f), 0);
        v62Var.addView(textView, nqh.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.D(true);
        l0(false);
        vb7 vb7Var = new vb7(context, 2131624159, ki6.M0(2131752503, null), 2131624158, ki6.M0(2131752502, null), wieVar);
        this.B1 = vb7Var;
        vb7Var.a(!this.d.k1, false);
        this.A1 = this.d.t2.e(7, 2131232435, ki6.M0(2131753910, null));
        this.d.t2.a(5);
        this.d.t2.e(4, 2131232280, ki6.M0(2131747361, null));
        this.x1 = this.d.t2.e(1, 2131232147, ki6.M0(2131745141, null));
        this.d.t2.e(0, 2131232426, ki6.M0(2131745140, null));
        this.d.t2.a(6);
        this.w1 = this.d.t2.e(3, 2131232391, ki6.M0(2131751077, null));
        this.y1 = this.d.t2.e(2, 2131231878, ki6.M0(2131745177, null));
        r7 r7Var = this.d.t2;
        r7Var.q();
        vb7Var.setMinimumWidth(nm.M(196.0f));
        vb7Var.setTag(8);
        r7Var.b.addView(vb7Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) vb7Var.getLayoutParams();
        if (ki6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = nm.M(48.0f);
        vb7Var.setLayoutParams(layoutParams);
        vb7Var.setOnClickListener(new t6(r7Var, (byte) 3));
        this.z1 = this.d.t2.e(9, 2131231822, ki6.M0(2131747295, null));
        this.d.t2.setFitSubItems(true);
        q62 q62Var = new q62(this, context, wieVar, (byte) 1);
        this.T = q62Var;
        q62Var.setFastScrollEnabled(1);
        q62Var.setFastScrollVisible(true);
        q62Var.getFastScroll().setAlpha(0.0f);
        q62Var.getFastScroll().a = false;
        q62Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        q62Var.getFastScroll().setClipToOutline(true);
        q62Var.getFastScroll().l0 = this.d.N0();
        g72 g72Var = new g72(this, context, z2);
        this.V = g72Var;
        q62Var.setAdapter(g72Var);
        q62Var.j(new w62(this, (byte) 0));
        bg9 b = q62Var.getRecycledViewPool().b(0);
        b.b = (byte) 120;
        ArrayList arrayList2 = b.a;
        while (arrayList2.size() > 120) {
            rh4.v(1, arrayList2);
        }
        this.T.i(new e72(this));
        this.T.i(new ws(this.b1, (byte) 7));
        q62 q62Var2 = this.T;
        c72 c72Var = new c72(this, q62Var2);
        this.i0 = c72Var;
        q62Var2.i(c72Var);
        g72 g72Var2 = this.V;
        for (int i2 = 0; i2 < 8; i2++) {
            g72Var2.h.add(g72Var2.M());
        }
        g72Var2.getClass();
        this.T.setClipToPadding(false);
        this.T.setItemAnimator(null);
        this.T.setLayoutAnimation(null);
        this.T.setVerticalScrollBarEnabled(false);
        cke.H(this.T, aje.u5, wieVar);
        addView(this.T, nqh.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.T.setOnScrollListener(new x62(this, (byte) 0));
        r32 r32Var = new r32(this, this.a1, (byte) 1);
        this.U = r32Var;
        r32Var.O = new ts0(this, (byte) 3);
        this.T.setLayoutManager(r32Var);
        q62 q62Var3 = this.T;
        ii iiVar = new ii(this, z2, wieVar, (byte) 5);
        this.G1 = iiVar;
        q62Var3.setOnItemClickListener(iiVar);
        this.T.setOnItemLongClickListener(new e62(this, (byte) 2));
        og9 og9Var = new og9(new pp6(this, (byte) 20));
        this.a0 = og9Var;
        this.T.k(og9Var);
        q62 q62Var4 = this.T;
        yu9 yu9Var = new yu9(this, (byte) 21);
        int[] iArr = new int[5];
        for (int i3 = 0; i3 < 5; i3++) {
            iArr[i3] = 2 + i3;
        }
        td5 td5Var = new td5(q62Var4, yu9Var, new vd5(iArr));
        this.d1 = td5Var;
        q62 q62Var5 = this.T;
        this.e1 = new xd5(q62Var5, td5Var, new u6g(this));
        q62Var5.k(td5Var.d);
        setBlur3Capture(this.T);
        this.n = true;
        g64 g64Var = new g64(context, wieVar);
        this.W = g64Var;
        g64Var.setText(ki6.M0(2131747749, null));
        g64Var.setOnTouchListener(null);
        g64Var.setTextSize(16);
        addView(g64Var, nqh.c(-2.0f, -1));
        if (this.v1) {
            g64Var.b();
        } else {
            g64Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        z62 z62Var = new z62(context, paint);
        this.j0 = z62Var;
        nm.Y3(z62Var, false, 1.0f, true, false);
        z62Var.setBackgroundResource(2131232810);
        z62Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        z62Var.setTextSize(1, 15.0f);
        z62Var.setTypeface(nm.o());
        z62Var.setAlpha(0.0f);
        z62Var.setTextColor(-1);
        z62Var.setPadding(nm.M(24.0f), nm.M(5.0f), nm.M(10.0f), nm.M(5.0f));
        uzVar.addView(z62Var, nqh.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        ie ieVar = new ie((byte) 12, context, this);
        this.y0 = ieVar;
        ieVar.setVisibility(8);
        ieVar.setAlpha(0.0f);
        uzVar.addView(ieVar, nqh.e(-1, 126, 83));
        TextView textView2 = new TextView(context);
        this.E0 = textView2;
        textView2.setBackgroundResource(2131232567);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(nm.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 2131232565, 0);
        textView2.setCompoundDrawablePadding(nm.M(4.0f));
        textView2.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        uzVar.addView(textView2, nqh.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                b72 b72Var;
                b72 b72Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (b72Var = chatAttachAlertPhotoLayout.h0) != null && b72Var.isInited() && chatAttachAlertPhotoLayout.q0) {
                            String currentFlashMode = chatAttachAlertPhotoLayout.h0.getCameraSession().getCurrentFlashMode();
                            String nextFlashMode = chatAttachAlertPhotoLayout.h0.getCameraSession().getNextFlashMode();
                            if (!currentFlashMode.equals(nextFlashMode)) {
                                chatAttachAlertPhotoLayout.h0.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                chatAttachAlertPhotoLayout.l0 = true;
                                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.k0;
                                ImageView imageView = imageViewArr[0];
                                if (imageView == view) {
                                    imageView = imageViewArr[1];
                                }
                                imageView.setVisibility(0);
                                ChatAttachAlertPhotoLayout.N0(imageView, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, 0.0f, nm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, property, -nm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(h63.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView));
                                animatorSet.start();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = ChatAttachAlertPhotoLayout.T1;
                        if (chatAttachAlertPhotoLayout.h0 != null) {
                            chatAttachAlertPhotoLayout.I0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.h0.getCameraSessionObject());
                            return;
                        }
                        return;
                    default:
                        boolean z6 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.H0 && (b72Var2 = chatAttachAlertPhotoLayout.h0) != null && b72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new p62(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        k1g k1gVar = new k1g(context);
        this.A0 = k1gVar;
        k1gVar.setVisibility(8);
        k1gVar.setAlpha(0.0f);
        uzVar.addView(k1gVar, nqh.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        k1gVar.setDelegate(new e62(this, (byte) 3));
        ?? view = new View(context);
        view.b = new DecelerateInterpolator();
        view.x = new uaa((Object) view, (byte) 4);
        view.a = view.getResources().getDrawable(2131230932);
        Paint paint2 = new Paint(1);
        view.c = paint2;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        paint2.setColor(-1);
        Paint paint3 = new Paint(1);
        view.d = paint3;
        paint3.setStyle(style);
        paint3.setColor(-3324089);
        view.f = gsa.a;
        this.z0 = view;
        ieVar.addView((View) view, nqh.e(84, 84, 17));
        view.setDelegate(new o62(this, wieVar, uzVar));
        view.setFocusable(true);
        view.setContentDescription(ki6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.G0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ieVar.addView(imageView, nqh.e(48, 48, 21));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                b72 b72Var;
                b72 b72Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (b72Var = chatAttachAlertPhotoLayout.h0) != null && b72Var.isInited() && chatAttachAlertPhotoLayout.q0) {
                            String currentFlashMode = chatAttachAlertPhotoLayout.h0.getCameraSession().getCurrentFlashMode();
                            String nextFlashMode = chatAttachAlertPhotoLayout.h0.getCameraSession().getNextFlashMode();
                            if (!currentFlashMode.equals(nextFlashMode)) {
                                chatAttachAlertPhotoLayout.h0.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                chatAttachAlertPhotoLayout.l0 = true;
                                ImageView[] imageViewArr = chatAttachAlertPhotoLayout.k0;
                                ImageView imageView2 = imageViewArr[0];
                                if (imageView2 == view2) {
                                    imageView2 = imageViewArr[1];
                                }
                                imageView2.setVisibility(0);
                                ChatAttachAlertPhotoLayout.N0(imageView2, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, nm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -nm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(h63.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view2, imageView2));
                                animatorSet.start();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = ChatAttachAlertPhotoLayout.T1;
                        if (chatAttachAlertPhotoLayout.h0 != null) {
                            chatAttachAlertPhotoLayout.I0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.h0.getCameraSessionObject());
                            return;
                        }
                        return;
                    default:
                        boolean z6 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.H0 && (b72Var2 = chatAttachAlertPhotoLayout.h0) != null && b72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new p62(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setContentDescription(ki6.M0(2131754747, null));
        int i4 = 0;
        for (int i5 = 2; i4 < i5; i5 = 2) {
            this.k0[i4] = new ImageView(context);
            this.k0[i4].setScaleType(ImageView.ScaleType.CENTER);
            this.k0[i4].setVisibility(4);
            this.y0.addView(this.k0[i4], nqh.e(48, 48, 51));
            this.k0[i4].setOnClickListener(new View.OnClickListener(this) {
                public final ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    b72 b72Var;
                    b72 b72Var2;
                    byte b2 = r2;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    switch (b2) {
                        case 0:
                            boolean z4 = ChatAttachAlertPhotoLayout.T1;
                            if (!chatAttachAlertPhotoLayout.l0 && (b72Var = chatAttachAlertPhotoLayout.h0) != null && b72Var.isInited() && chatAttachAlertPhotoLayout.q0) {
                                String currentFlashMode = chatAttachAlertPhotoLayout.h0.getCameraSession().getCurrentFlashMode();
                                String nextFlashMode = chatAttachAlertPhotoLayout.h0.getCameraSession().getNextFlashMode();
                                if (!currentFlashMode.equals(nextFlashMode)) {
                                    chatAttachAlertPhotoLayout.h0.getCameraSession().setCurrentFlashMode(nextFlashMode);
                                    chatAttachAlertPhotoLayout.l0 = true;
                                    ImageView[] imageViewArr = chatAttachAlertPhotoLayout.k0;
                                    ImageView imageView2 = imageViewArr[0];
                                    if (imageView2 == view2) {
                                        imageView2 = imageViewArr[1];
                                    }
                                    imageView2.setVisibility(0);
                                    ChatAttachAlertPhotoLayout.N0(imageView2, nextFlashMode);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    Property property = View.TRANSLATION_Y;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, nm.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -nm.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(h63.f);
                                    animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view2, imageView2));
                                    animatorSet.start();
                                    return;
                                }
                                return;
                            }
                            return;
                        case 1:
                            boolean z5 = ChatAttachAlertPhotoLayout.T1;
                            if (chatAttachAlertPhotoLayout.h0 != null) {
                                chatAttachAlertPhotoLayout.I0(null, false, false);
                                CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.h0.getCameraSessionObject());
                                return;
                            }
                            return;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.T1;
                            if (!chatAttachAlertPhotoLayout.H0 && (b72Var2 = chatAttachAlertPhotoLayout.h0) != null && b72Var2.isInited()) {
                                chatAttachAlertPhotoLayout.r0 = false;
                                chatAttachAlertPhotoLayout.h0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new p62(chatAttachAlertPhotoLayout, (byte) 0));
                                duration.start();
                                return;
                            }
                            return;
                    }
                }
            });
            this.k0[i4].setContentDescription("flash mode " + i4);
            i4++;
        }
        TextView textView3 = new TextView(context);
        this.F0 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setText(ki6.M0(2131743719, null));
        textView3.setShadowLayer(nm.M(3.33333f), 0.0f, nm.M(0.666f), 1275068416);
        textView3.setPadding(nm.M(6.0f), 0, nm.M(6.0f), 0);
        this.y0.addView(textView3, nqh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        q62 q62Var6 = new q62(this, context, wieVar, (byte) 0);
        this.N = q62Var6;
        q62Var6.setVerticalScrollBarEnabled(true);
        g72 g72Var3 = new g72(this, context, false);
        this.P = g72Var3;
        q62Var6.setAdapter(g72Var3);
        for (int i6 = 0; i6 < 8; i6++) {
            g72Var3.h.add(g72Var3.M());
        }
        q62Var6.setClipToPadding(false);
        q62Var6.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        q62Var6.setItemAnimator(null);
        q62Var6.setLayoutAnimation(null);
        q62Var6.setOverScrollMode(2);
        q62Var6.setVisibility(4);
        q62Var6.setAlpha(0.0f);
        uzVar.addView(q62Var6, nqh.c(80.0f, -1));
        lt ltVar = new lt((byte) 3, 0, false);
        this.O = ltVar;
        q62Var6.setLayoutManager(ltVar);
        q62Var6.setOnItemClickListener(new l5((byte) 2));
    }

    public static void D0() {
        if (rz4.a().d == null) {
            MediaController.M();
        }
    }

    public static void N0(ImageView imageView, String str) {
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
                imageView.setImageResource(2131231203);
                imageView.setContentDescription(ki6.M0(2131754909, null));
                return;
            case 1:
                imageView.setImageResource(2131231202);
                imageView.setContentDescription(ki6.M0(2131754910, null));
                return;
            case 2:
                imageView.setImageResource(2131231201);
                imageView.setContentDescription(ki6.M0(2131754911, null));
                return;
            default:
                return;
        }
    }

    public int getTopScrollOffset() {
        return this.d.l0() + this.S1;
    }

    public static boolean j0() {
        HashMap hashMap = V1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                if (entry.getValue() instanceof uu6) {
                    uu6 uu6Var = (uu6) entry.getValue();
                    if (uu6Var.d() && uu6Var.i()) {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean k0() {
        CharSequence charSequence;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = W1;
            if (i >= arrayList.size()) {
                break;
            }
            Object obj = V1.get(arrayList.get(i));
            if (obj instanceof uu6) {
                charSequence = ((uu6) obj).a;
            } else if (obj instanceof yu6) {
                charSequence = ((yu6) obj).I;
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

    public static boolean z0() {
        HashMap hashMap = V1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                if ((entry.getValue() instanceof uu6) && ((uu6) entry.getValue()).d()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void A0(boolean z) {
        if (this.i1 && this.h0 != null) {
            M0();
            c72 c72Var = this.i0;
            c72Var.m();
            c72Var.e = -1;
            b72 b72Var = this.h0;
            b72Var.setDelegate(null);
            b72Var.destroy(z, null);
            AnimatorSet animatorSet = this.g0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.g0 = null;
            }
            this.h0 = null;
            nm.i3(new az1(this, b72Var, (byte) 20), 300L);
            this.r0 = false;
        }
    }

    @Override
    public final void B() {
        b72 b72Var = this.h0;
        if (b72Var != null) {
            b72Var.setVisibility(8);
        }
        for (Map.Entry entry : V1.entrySet()) {
            if (entry.getValue() instanceof uu6) {
                ((uu6) entry.getValue()).getClass();
            }
        }
        this.V.f();
    }

    public final boolean B0() {
        Activity X = nm.X(getContext());
        if (X == null) {
            X = this.d.n1.getParentActivity();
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
    public final void C() {
        boolean z;
        td5 td5Var = this.d1;
        if (td5Var != null) {
            td5Var.c();
        }
        this.f0 = true;
        if (!(this.d.L1 instanceof o72) && !this.q0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            q62 q62Var = this.T;
            int childCount = q62Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                } else if (q62Var.getChildAt(i) instanceof fg8) {
                    M0();
                    break;
                } else {
                    this.i0.m();
                    i++;
                }
            }
        }
        ViewPropertyAnimator viewPropertyAnimator = this.R1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator withEndAction = this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(h63.j).withEndAction(new d62(this, (byte) 0));
        this.R1 = withEndAction;
        withEndAction.start();
        if (z) {
            b72 b72Var = this.h0;
            A0(true);
            if (b72Var != null) {
                b72Var.setVisibility(4);
                return;
            }
            return;
        }
        J0();
    }

    public final boolean C0() {
        td5 td5Var = this.d1;
        if (td5Var != null && td5Var.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final void D(float f) {
        b72 b72Var = this.h0;
        if (b72Var != null) {
            b72Var.setAlpha(f);
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i != 0 && this.h0.getVisibility() != 0) {
                this.h0.setVisibility(0);
            } else if (i == 0 && this.h0.getVisibility() != 4) {
                this.h0.setVisibility(4);
            }
        }
    }

    public final int E0() {
        v22 v22Var = this.d;
        org.telegram.ui.ActionBar.e eVar = v22Var.n1;
        if ((eVar instanceof yv1) && ((yv1) eVar).k4 == 5) {
            return eVar.getMessagesController().r4.y0.f() - ((yv1) v22Var.n1).R6.size();
        }
        return Integer.MAX_VALUE;
    }

    public final void F0(int r13, android.content.Intent r14, java.lang.String r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.F0(int, android.content.Intent, java.lang.String):void");
    }

    public final void G0(boolean z) {
        b72 b72Var;
        b72 b72Var2 = this.h0;
        if (b72Var2 != null && this.g0 == null) {
            v22 v22Var = this.d;
            if (!v22Var.Q) {
                b72Var2.initTexture();
                boolean P0 = P0();
                int i = 0;
                TextView textView = this.F0;
                if (P0) {
                    textView.setVisibility(0);
                } else {
                    textView.setVisibility(8);
                }
                boolean isEmpty = U1.isEmpty();
                TextView textView2 = this.E0;
                q62 q62Var = this.N;
                if (isEmpty) {
                    textView2.setVisibility(4);
                    q62Var.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    q62Var.setVisibility(0);
                }
                if (v22Var.j0().w && isFocusable()) {
                    v22Var.j0().l();
                }
                k1g k1gVar = this.A0;
                k1gVar.setVisibility(0);
                k1gVar.setAlpha(0.0f);
                ie ieVar = this.y0;
                ieVar.setVisibility(0);
                ieVar.setTag(null);
                int[] iArr = this.u0;
                iArr[0] = 0;
                int i2 = this.Z0;
                iArr[1] = i2;
                iArr[2] = (i2 << 1) + this.b1.b;
                this.L1 = 0.0f;
                this.K1 = true;
                b72 b72Var3 = this.h0;
                if (b72Var3 != null) {
                    b72Var3.setFpsLimit(-1);
                }
                v22Var.j(this);
                nm.n3(v22Var, false);
                setAlertKeepScreenOn(true);
                q62 q62Var2 = this.T;
                ImageView[] imageViewArr = this.k0;
                if (z) {
                    setCameraOpenProgress(0.0f);
                    this.s0 = true;
                    if (q62Var2 != null) {
                        q62Var2.invalidate();
                    }
                    this.D1.d();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(ieVar, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(q62Var, property, 1.0f));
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
                    animatorSet.setInterpolator(h63.f);
                    animatorSet.addListener(new p62(this, (byte) 2));
                    animatorSet.start();
                } else {
                    setCameraOpenProgress(1.0f);
                    ieVar.setAlpha(1.0f);
                    textView2.setAlpha(1.0f);
                    q62Var.setAlpha(1.0f);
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
                    v22Var.g3.B0();
                    b72 b72Var4 = this.h0;
                    if (b72Var4 != null) {
                        b72Var4.setSystemUiVisibility(1028);
                    }
                }
                this.q0 = true;
                c72 c72Var = this.i0;
                if (c72Var != null) {
                    c72Var.e = -1;
                }
                b72 b72Var5 = this.h0;
                if (b72Var5 != null) {
                    b72Var5.setImportantForAccessibility(2);
                }
                q62Var2.setImportantForAccessibility(4);
                q62Var2.invalidate();
                if (!crh.e(360928) && (b72Var = this.h0) != null && b72Var.isInited()) {
                    this.h0.showTexture(true, z);
                }
            }
        }
    }

    public final void H0() {
        if (fna.t0) {
            G0(true);
            return;
        }
        v22 v22Var = this.d;
        p22 p22Var = v22Var.g3;
        if (p22Var != null) {
            p22Var.r1(0, false, true, 0, 0, 0L, v22Var.w0(), false, 0L);
        }
    }

    @Override
    public final void I(boolean z) {
        m0();
        b72 b72Var = this.h0;
        if (b72Var != null) {
            b72Var.invalidateOutline();
            this.h0.invalidate();
        }
    }

    public final void I0(uu6 uu6Var, boolean z, boolean z2) {
        int i;
        yv1 yv1Var;
        yv1 yv1Var2;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2 = U1;
        v22 v22Var = this.d;
        if (uu6Var != null) {
            int i3 = uu6Var.C;
            arrayList2.add(uu6Var);
            V1.put(Integer.valueOf(i3), uu6Var);
            W1.add(Integer.valueOf(i3));
            v22Var.m1(0);
            this.V.f();
            this.P.f();
            if (!z2 && arrayList2.size() > 1) {
                a1(false);
                if (this.h0 != null) {
                    this.A0.b(false, 0.0f);
                    this.Q0 = 0.0f;
                    this.h0.setZoom(0.0f);
                    CameraController.getInstance().startPreview(this.h0.getCameraSessionObject());
                    return;
                }
                return;
            }
        }
        if (!arrayList2.isEmpty()) {
            this.I0 = true;
            org.telegram.ui.ActionBar.e eVar = v22Var.n1;
            org.telegram.ui.ActionBar.e eVar2 = v22Var.n1;
            if (eVar == null) {
                eVar = LaunchActivity.R();
            }
            if (eVar != null) {
                PhotoViewer.s0().U1(eVar.getParentActivity(), null, this.c);
                PhotoViewer.s0().V1(v22Var);
                PhotoViewer s0 = PhotoViewer.s0();
                int i4 = v22Var.Z2;
                boolean z3 = v22Var.a3;
                s0.h = i4;
                s0.n = z3;
                if (v22Var.J0 && v22Var.K0) {
                    yv1Var = (yv1) eVar2;
                    i = 11;
                } else {
                    if (v22Var.c2 != 0) {
                        i = 1;
                    } else if (eVar2 instanceof yv1) {
                        yv1Var = (yv1) eVar2;
                        i = 2;
                    } else {
                        i = 5;
                    }
                    yv1Var = null;
                }
                boolean z4 = v22Var.L0;
                if (z4) {
                    i = 13;
                    yv1Var2 = null;
                } else {
                    yv1Var2 = yv1Var;
                }
                int i5 = i;
                if (v22Var.c2 == 0 && !z4) {
                    List<Object> allPhotosArray = getAllPhotosArray();
                    i2 = arrayList2.size() - 1;
                    arrayList = allPhotosArray;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(uu6Var);
                    i2 = 0;
                    arrayList = arrayList3;
                }
                List<Object> list = arrayList;
                mu5 mu5Var = v22Var.U0;
                if (mu5Var != null && uu6Var != null) {
                    mu5Var.e = uu6Var.b;
                }
                PhotoViewer.s0().p1(list, i2, i5, false, new r62(this, z), yv1Var2);
                PhotoViewer.s0().H1(v22Var.U0);
                if (v22Var.K0) {
                    PhotoViewer.s0().U(null, null, false, v22Var.N0);
                    PhotoViewer.s0().v1();
                }
            }
        }
    }

    @Override
    public final void J(int i) {
        tub h0;
        boolean z;
        boolean z2;
        boolean z3 = true;
        v22 v22Var = this.d;
        if (i == 8) {
            v22Var.T0(!v22Var.k1, true);
            this.B1.a(!v22Var.k1, true);
            mta mtaVar = v22Var.k2;
            if (mtaVar != null) {
                mtaVar.x(true);
            }
            r7 r7Var = v22Var.t2;
            if (r7Var != null) {
                r7Var.p();
            }
        } else if ((i == 0 || i == 1) && v22Var.Z2 > 0 && W1.size() > 1 && (h0 = v22Var.h0()) != null && !pe2.N(h0) && h0.slowmode_enabled) {
            qk.L(getContext(), ki6.M0(2131744837, null), ki6.M0(2131744829, null), null, null, this.c).o();
        } else {
            wie wieVar = this.c;
            HashMap hashMap = V1;
            if (i == 0) {
                xa7 xa7Var = v22Var.O2;
                org.telegram.ui.ActionBar.e eVar = v22Var.n1;
                if (xa7Var == null && (eVar instanceof yv1) && ((yv1) eVar).f8()) {
                    qk.I(getContext(), ((yv1) eVar).a(), new e62(this, (byte) 0), wieVar);
                } else {
                    qk.X(v22Var.Q2, v22Var.k0(), v22Var.f0() + hashMap.size(), new d8f(this) {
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
                                    boolean z4 = ChatAttachAlertPhotoLayout.T1;
                                    v22 v22Var2 = chatAttachAlertPhotoLayout.d;
                                    v22Var2.B();
                                    v22Var2.g3.r1(7, false, true, 0, 0, 0L, v22Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.T1;
                                    v22 v22Var3 = chatAttachAlertPhotoLayout.d;
                                    v22Var3.B();
                                    v22Var3.g3.r1(4, true, true, 0, 0, 0L, v22Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else if (i == 1) {
                xa7 xa7Var2 = v22Var.O2;
                org.telegram.ui.ActionBar.e eVar2 = v22Var.n1;
                if (xa7Var2 == null && (eVar2 instanceof yv1) && ((yv1) eVar2).f8()) {
                    qk.I(getContext(), ((yv1) eVar2).a(), new e62(this, (byte) 1), wieVar);
                } else {
                    qk.X(v22Var.Q2, v22Var.k0(), v22Var.f0() + hashMap.size(), new d8f(this) {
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
                                    boolean z4 = ChatAttachAlertPhotoLayout.T1;
                                    v22 v22Var2 = chatAttachAlertPhotoLayout.d;
                                    v22Var2.B();
                                    v22Var2.g3.r1(7, false, true, 0, 0, 0L, v22Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.T1;
                                    v22 v22Var3 = chatAttachAlertPhotoLayout.d;
                                    v22Var3.B();
                                    v22Var3.g3.r1(4, true, true, 0, 0, 0L, v22Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else {
                g72 g72Var = this.V;
                q62 q62Var = this.T;
                if (i == 3) {
                    o72 o72Var = v22Var.z1;
                    if (o72Var != null) {
                        o72Var.h0();
                    }
                    Iterator it = hashMap.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((uu6) ((Map.Entry) it.next()).getValue()).M) {
                                z2 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                    final boolean z4 = !z2;
                    nm.i3(new Runnable(this) {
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
                                    boolean z6 = ChatAttachAlertPhotoLayout.T1;
                                    v22 v22Var2 = chatAttachAlertPhotoLayout.d;
                                    a8 a8Var = chatAttachAlertPhotoLayout.w1;
                                    if (z5) {
                                        i2 = 2131751353;
                                    } else {
                                        i2 = 2131751077;
                                    }
                                    a8Var.setText(ki6.M0(i2, null));
                                    if (z5) {
                                        a8Var.setIcon(2131232392);
                                        v22Var2.t2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            v22Var2.t2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    a8Var.setAnimatedIcon(2131624152);
                                    v22Var2.t2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        v22Var2.t2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.T1;
                                    a8 a8Var2 = chatAttachAlertPhotoLayout.y1;
                                    if (z5) {
                                        i3 = 2131745176;
                                    } else {
                                        i3 = 2131745177;
                                    }
                                    a8Var2.setText(ki6.M0(i3, null));
                                    if (z5) {
                                        a8Var2.setIcon(2131231881);
                                        return;
                                    } else {
                                        a8Var2.setIcon(2131231878);
                                        return;
                                    }
                            }
                        }
                    }, 200L);
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : hashMap.entrySet()) {
                        if (entry.getValue() instanceof uu6) {
                            uu6 uu6Var = (uu6) entry.getValue();
                            uu6Var.M = z4;
                            uu6Var.R = false;
                            arrayList.add(Integer.valueOf(uu6Var.C));
                        }
                    }
                    q62Var.P(new h62(arrayList, z4, (byte) 0));
                    if (v22Var.K1 != this) {
                        g72Var.f();
                    }
                    o72 o72Var2 = v22Var.z1;
                    if (o72Var2 != null) {
                        o72Var2.P.invalidate();
                    }
                } else if (i == 2) {
                    o72 o72Var3 = v22Var.z1;
                    if (o72Var3 != null) {
                        o72Var3.h0();
                    }
                    Iterator it2 = hashMap.entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((uu6) ((Map.Entry) it2.next()).getValue()).c()) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    final boolean z5 = !z;
                    nm.i3(new Runnable(this) {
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
                                    boolean z6 = ChatAttachAlertPhotoLayout.T1;
                                    v22 v22Var2 = chatAttachAlertPhotoLayout.d;
                                    a8 a8Var = chatAttachAlertPhotoLayout.w1;
                                    if (z52) {
                                        i2 = 2131751353;
                                    } else {
                                        i2 = 2131751077;
                                    }
                                    a8Var.setText(ki6.M0(i2, null));
                                    if (z52) {
                                        a8Var.setIcon(2131232392);
                                        v22Var2.t2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            v22Var2.t2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    a8Var.setAnimatedIcon(2131624152);
                                    v22Var2.t2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        v22Var2.t2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.T1;
                                    a8 a8Var2 = chatAttachAlertPhotoLayout.y1;
                                    if (z52) {
                                        i3 = 2131745176;
                                    } else {
                                        i3 = 2131745177;
                                    }
                                    a8Var2.setText(ki6.M0(i3, null));
                                    if (z52) {
                                        a8Var2.setIcon(2131231881);
                                        return;
                                    } else {
                                        a8Var2.setIcon(2131231878);
                                        return;
                                    }
                            }
                        }
                    }, 200L);
                    ArrayList arrayList2 = new ArrayList();
                    for (Map.Entry entry2 : hashMap.entrySet()) {
                        if (entry2.getValue() instanceof uu6) {
                            uu6 uu6Var2 = (uu6) entry2.getValue();
                            uu6Var2.z = Boolean.valueOf(z5);
                            uu6Var2.R = false;
                            arrayList2.add(Integer.valueOf(uu6Var2.C));
                        }
                    }
                    q62Var.P(new h62(arrayList2, z5, (byte) 1));
                    if (v22Var.K1 != this) {
                        g72Var.f();
                    }
                    o72 o72Var4 = v22Var.z1;
                    if (o72Var4 != null) {
                        o72Var4.P.invalidate();
                    }
                } else if (i == 4) {
                    try {
                        if (P0()) {
                            Intent intent = new Intent();
                            intent.setType("video/*");
                            intent.setAction("android.intent.action.GET_CONTENT");
                            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
                            Intent intent2 = new Intent("android.intent.action.PICK");
                            intent2.setType("image/*");
                            Intent createChooser = Intent.createChooser(intent2, null);
                            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
                            byte b = v22Var.c2;
                            org.telegram.ui.ActionBar.e eVar3 = v22Var.n1;
                            if (b != 0) {
                                eVar3.startActivityForResult(createChooser, 14);
                            } else {
                                eVar3.startActivityForResult(createChooser, 1);
                            }
                        } else {
                            Intent intent3 = new Intent("android.intent.action.PICK");
                            intent3.setType("image/*");
                            byte b2 = v22Var.c2;
                            org.telegram.ui.ActionBar.e eVar4 = v22Var.n1;
                            if (b2 != 0) {
                                eVar4.startActivityForResult(intent3, 14);
                            } else {
                                eVar4.startActivityForResult(intent3, 1);
                            }
                        }
                        v22Var.V(true);
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                } else if (i == 7) {
                    if (v22Var.K1 == v22Var.z1) {
                        z3 = false;
                    }
                    v22Var.s1(z3);
                } else if (i == 9) {
                    s7b.s1(getContext(), getStarsPrice(), true, new defpackage.d(this, (byte) 28), this.c);
                } else if (i >= 10) {
                    td5 td5Var = this.d1;
                    if (td5Var != null) {
                        td5Var.c();
                    }
                    ly4 ly4Var = (ly4) this.q1.get(i - 10);
                    this.o1 = ly4Var;
                    ly4 ly4Var2 = this.p1;
                    TextView textView = this.R;
                    if (ly4Var == ly4Var2) {
                        textView.setText(ki6.M0(2131752162, null));
                    } else {
                        textView.setText(ly4Var.c);
                    }
                    v22Var.D(true);
                    g72Var.f();
                    this.P.f();
                    this.U.g1(0, -(q62Var.getPaddingTop() - getTopScrollOffset()));
                }
            }
        }
    }

    public final void J0() {
        try {
            if (this.h0 != null) {
                CameraController.getInstance().stopPreview(this.h0.getCameraSessionObject());
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void K() {
        boolean z;
        v22 v22Var = this.d;
        if (v22Var != null && (v22Var.n1 instanceof yv1)) {
            z = true;
        } else {
            z = false;
        }
        l0(z);
    }

    public final void K0() {
        if (this.d.Z0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.k0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(h63.f).start();
        }
        ViewPropertyAnimator duration = this.G0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        h63 h63Var = h63.f;
        duration.setInterpolator(h63Var).start();
        this.F0.animate().alpha(1.0f).setDuration(150L).setInterpolator(h63Var).start();
        nm.W3(this.j0, false);
        nm.r(this.w0);
        this.w0 = null;
        nm.P3(nm.X(getContext()));
    }

    @Override
    public final void L() {
        td5 td5Var = this.d1;
        if (td5Var != null) {
            td5Var.c();
        }
        ShutterButton shutterButton = this.z0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.l1;
        b72 b72Var = this.h0;
        gsa gsaVar = gsa.a;
        gsa gsaVar2 = gsa.b;
        if (!z) {
            if (b72Var != null && shutterButton.getState() == gsaVar2) {
                K0();
                CameraController.getInstance().stopVideoRecording(this.h0.getCameraSession(), false);
                shutterButton.a(gsaVar);
            }
            if (this.q0) {
                r0(false);
            }
            A0(true);
            return;
        }
        if (b72Var != null && shutterButton.getState() == gsaVar2) {
            shutterButton.a(gsaVar);
        }
        this.l1 = false;
    }

    public final void L0() {
        try {
            l0(false);
            if (this.h0 != null) {
                CameraController.getInstance().startPreview(this.h0.getCameraSessionObject());
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void M(int r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.M(int, int):void");
    }

    public final void M0() {
        if (this.r0) {
            try {
                Bitmap bitmap = this.h0.getTextureView().getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), this.h0.getMatrix(), true);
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
    public final void N() {
        v22 v22Var = this.d;
        if (v22Var.isShowing() && !v22Var.Q && !PhotoViewer.s0().W0()) {
            l0(false);
        }
    }

    @Override
    public final void O(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.O(int):void");
    }

    public final void O0(int i, final boolean z) {
        PhotoViewer s0 = PhotoViewer.s0();
        if (i == -1) {
            i = s0.R4;
        }
        AbstractList abstractList = s0.j7;
        if (abstractList != null && !abstractList.isEmpty() && i < abstractList.size() && (abstractList.get(i) instanceof uu6) && ((uu6) abstractList.get(i)).M) {
            final uu6 uu6Var = (uu6) abstractList.get(i);
            this.T.P(new ov2() {
                @Override
                public final void accept(Object obj) {
                    View view = (View) obj;
                    boolean z2 = ChatAttachAlertPhotoLayout.T1;
                    if (view instanceof lg8) {
                        lg8 lg8Var = (lg8) view;
                        if (lg8Var.getPhotoEntry() == uu6Var) {
                            lg8Var.g(z, Float.valueOf(250.0f));
                            long starsPrice = ChatAttachAlertPhotoLayout.this.getStarsPrice();
                            boolean z3 = true;
                            if (ChatAttachAlertPhotoLayout.V1.size() <= 1) {
                                z3 = false;
                            }
                            lg8Var.j(starsPrice, z3);
                        }
                    }
                }
            });
        }
    }

    @Override
    public final boolean P(int i) {
        if (this.q0) {
            if (i == 24 || i == 25 || i == 79 || i == 85) {
                ((o62) this.z0.getDelegate()).a();
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean P0() {
        if (!this.N0) {
            v22 v22Var = this.d;
            if (!v22Var.J0) {
                if (!(v22Var.n1 instanceof yv1) && !v22Var.f2 && v22Var.c2 != 2) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void Q0(rd0 rd0Var, TLRPC.VideoSize videoSize, long j) {
        boolean z;
        v22 v22Var = this.d;
        qd0 qd0Var = new qd0(v22Var.Y0, v22Var.U0);
        mu5 mu5Var = v22Var.U0;
        if (mu5Var != null && mu5Var.c == 2) {
            z = false;
        } else {
            z = true;
        }
        qd0Var.T = z;
        v22Var.n1.presentFragment(qd0Var);
        if (rd0Var != null) {
            qd0Var.z0(rd0Var);
        }
        if (videoSize != null) {
            qd0Var.A0(videoSize);
        }
        if (j != 0) {
            qd0Var.y0(j);
        }
        qd0Var.L = new y11(this, qd0Var, (byte) 25);
    }

    public final void R0() {
        boolean z;
        boolean z2;
        float f;
        v22 v22Var = this.d;
        if (!v22Var.j3 && this.K0 && CameraView.isCameraAllowed()) {
            if (this.h0 == null) {
                boolean z3 = !crh.e(360928);
                Context context = getContext();
                Boolean bool = this.D0;
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    z = v22Var.b3;
                }
                b72 b72Var = new b72(this, context, z, z3);
                this.h0 = b72Var;
                org.telegram.ui.ActionBar.e eVar = v22Var.n1;
                if ((eVar instanceof yv1) && ((yv1) eVar).C()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                b72Var.setRecordFile(nm.t0(z2));
                this.h0.setFocusable(true);
                this.h0.setFpsLimit(30);
                this.h0.setOutlineProvider(new cn0(this, (byte) 4));
                this.h0.setClipToOutline(true);
                this.h0.setContentDescription(ki6.M0(2131754847, null));
                uz uzVar = v22Var.b;
                int i = this.Z0;
                uzVar.addView(this.h0, uzVar.indexOfChild(v22Var.d) + 1, new FrameLayout.LayoutParams(i, i));
                this.h0.setDelegate(new u62(this));
                b72 b72Var2 = this.h0;
                if (this.K0) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                b72Var2.setAlpha(f);
                this.h0.setEnabled(this.K0);
                if (this.f0) {
                    this.h0.setVisibility(8);
                }
                if (!this.q0) {
                    m0();
                }
                q62 q62Var = this.T;
                if (q62Var != null) {
                    q62Var.invalidate();
                }
                invalidate();
            }
            k1g k1gVar = this.A0;
            if (k1gVar != null) {
                k1gVar.b(false, 0.0f);
                this.Q0 = 0.0f;
            }
            if (!this.q0) {
                this.h0.setTranslationX(this.m0[0]);
            }
        }
    }

    public final void S0(boolean z) {
        Integer num;
        float f;
        k1g k1gVar = this.A0;
        if (k1gVar.getTag() != null && z) {
            Runnable runnable = this.C0;
            if (runnable != null) {
                nm.r(runnable);
            }
            d62 d62Var = new d62(this, (byte) 1);
            this.C0 = d62Var;
            nm.i3(d62Var, 2000L);
        } else if (k1gVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.B0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            k1gVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.B0 = animatorSet2;
            animatorSet2.setDuration(180L);
            AnimatorSet animatorSet3 = this.B0;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(k1gVar, View.ALPHA, f));
            this.B0.addListener(new p62(this, (byte) 1));
            this.B0.start();
            if (z) {
                d62 d62Var2 = new d62(this, (byte) 2);
                this.C0 = d62Var2;
                nm.i3(d62Var2, 2000L);
            }
        }
    }

    @Override
    public final void T(j22 j22Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.R1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.Q.setVisibility(0);
        boolean z = j22Var instanceof o72;
        TextView textView = this.R;
        if (!z) {
            q0();
            textView.setAlpha(1.0f);
        } else {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(h63.j);
            this.R1 = interpolator;
            interpolator.start();
        }
        v22 v22Var = this.d;
        v22Var.j2.setTitle("");
        v22Var.D(true);
        if (!z) {
            this.U.g1(0, 0);
        }
        m0();
        L0();
    }

    public final void T0() {
        ue9 ue9Var;
        q62 q62Var = this.T;
        if (q62Var.getScrollState() == 0 && !q62Var.isLayoutRequested()) {
            v22 v22Var = this.d;
            int q0 = v22Var.q0();
            int i = v22Var.s;
            if (((v22Var.i3.b[0] - i) - q0) + i < v22Var.N0() && (ue9Var = (ue9) q62Var.N(0)) != null) {
                View view = ue9Var.a;
                if (view.getTop() > getTopScrollOffset()) {
                    q62Var.C0(0, view.getTop() - getTopScrollOffset(), null);
                }
            }
        }
    }

    @Override
    public final void U() {
        this.f0 = false;
        b72 b72Var = this.h0;
        if (b72Var != null) {
            b72Var.setVisibility(0);
        }
        if (this.J0) {
            this.J0 = false;
            l0(true);
        }
    }

    public final void U0() {
        List list;
        v62 v62Var = this.Q;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = v62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.K0) {
            if (this.r1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean P0 = P0();
                nz4 nz4Var = this.r1;
                if (P0) {
                    list = nz4Var.h;
                } else {
                    list = nz4Var.i;
                }
            }
            ArrayList arrayList = new ArrayList(list);
            this.q1 = arrayList;
            Collections.sort(arrayList, new a11(list, (byte) 2));
        } else {
            this.q1 = new ArrayList();
        }
        boolean isEmpty = this.q1.isEmpty();
        TextView textView = this.R;
        if (isEmpty) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.S, (Drawable) null);
            int size = this.q1.size();
            for (int i = 0; i < size; i++) {
                ly4 ly4Var = (ly4) this.q1.get(i);
                td tdVar = new td(getContext(), Y1.H1(ly4Var.d), ly4Var.c, ly4Var.e.length, this.c);
                v62Var.getPopupLayout().addView(tdVar);
                tdVar.setOnClickListener(new v0(this, i + 10, (byte) 4));
            }
        }
        this.d.D(true);
    }

    @Override
    public final void V() {
        this.T.E0(0);
    }

    public final void V0(View view, float f) {
        if (view instanceof qd5) {
            if (!C0()) {
                ((qd5) view).a(1.0f, f);
            } else if (view.getWidth() > 0) {
                ((qd5) view).a(this.d1.c.B / view.getWidth(), f);
            }
        }
    }

    public final void W0() {
        float s0 = s0();
        q62 q62Var = this.T;
        int childCount = q62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            V0(q62Var.getChildAt(i), s0);
        }
    }

    public final void X0() {
        q62 q62Var = this.T;
        if (q62Var != null) {
            for (int i = 0; i < q62Var.getChildCount(); i++) {
                View childAt = q62Var.getChildAt(i);
                if (childAt instanceof lg8) {
                    ((lg8) childAt).a.invalidate();
                }
            }
        }
    }

    public final void Y0() {
        ArrayList arrayList;
        if (this.d.n1 instanceof yv1) {
            q62 q62Var = this.T;
            int childCount = q62Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = W1;
                if (i >= childCount) {
                    break;
                }
                View childAt = q62Var.getChildAt(i);
                if (childAt instanceof lg8) {
                    lg8 lg8Var = (lg8) childAt;
                    uu6 x0 = x0(((Integer) lg8Var.getTag()).intValue());
                    if (x0 != null) {
                        lg8Var.setNum(arrayList.indexOf(Integer.valueOf(x0.C)));
                    }
                }
                i++;
            }
            q62 q62Var2 = this.N;
            int childCount2 = q62Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = q62Var2.getChildAt(i2);
                if (childAt2 instanceof lg8) {
                    lg8 lg8Var2 = (lg8) childAt2;
                    uu6 x02 = x0(((Integer) lg8Var2.getTag()).intValue());
                    if (x02 != null) {
                        lg8Var2.setNum(arrayList.indexOf(Integer.valueOf(x02.C)));
                    }
                }
            }
        }
    }

    public final void Z0() {
        ArrayList arrayList;
        g72 g72Var;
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
        v22 v22Var = this.d;
        org.telegram.ui.ActionBar.e eVar = v22Var.n1;
        org.telegram.ui.ActionBar.e eVar2 = v22Var.n1;
        if (eVar instanceof yv1) {
            q62 q62Var = this.T;
            int childCount = q62Var.getChildCount();
            int i2 = 0;
            while (true) {
                arrayList = W1;
                g72Var = this.V;
                hashMap = V1;
                int i3 = -1;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = q62Var.getChildAt(i2);
                if (childAt instanceof lg8) {
                    lg8 lg8Var = (lg8) childAt;
                    int U = RecyclerView.U(childAt);
                    if (g72Var.f && U > this.a1) {
                        U--;
                    }
                    if (g72Var.d && this.o1 == this.p1) {
                        U--;
                    }
                    uu6 x0 = x0(U);
                    if (x0 != null && x0.M) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    lg8Var.setHasSpoiler(z5);
                    if (x0 != null && x0.c()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    lg8Var.setHighQuality(z6);
                    if ((eVar2 instanceof yv1) && v22Var.a3) {
                        if (x0 != null) {
                            i3 = arrayList.indexOf(Integer.valueOf(x0.C));
                        }
                        if (x0 != null && hashMap.containsKey(Integer.valueOf(x0.C))) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        lg8Var.e(i3, z8, true);
                    } else {
                        if (x0 != null && hashMap.containsKey(Integer.valueOf(x0.C))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        lg8Var.e(-1, z7, true);
                    }
                }
                i2++;
            }
            q62 q62Var2 = this.N;
            int childCount2 = q62Var2.getChildCount();
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = q62Var2.getChildAt(i4);
                if (childAt2 instanceof lg8) {
                    lg8 lg8Var2 = (lg8) childAt2;
                    int U2 = RecyclerView.U(childAt2);
                    if (g72Var.f && U2 > this.a1) {
                        U2--;
                    }
                    if (g72Var.d && this.o1 == this.p1) {
                        U2--;
                    }
                    uu6 x02 = x0(U2);
                    if (x02 != null && x02.M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    lg8Var2.setHasSpoiler(z);
                    if (x02 != null && x02.c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    lg8Var2.setHighQuality(z2);
                    if ((eVar2 instanceof yv1) && v22Var.a3) {
                        if (x02 != null) {
                            i = arrayList.indexOf(Integer.valueOf(x02.C));
                        } else {
                            i = -1;
                        }
                        if (x02 != null && hashMap.containsKey(Integer.valueOf(x02.C))) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        lg8Var2.e(i, z4, true);
                    } else {
                        if (x02 != null && hashMap.containsKey(Integer.valueOf(x02.C))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        lg8Var2.e(-1, z3, true);
                    }
                }
            }
        }
    }

    public final void a1(boolean z) {
        TextView textView = this.E0;
        if (textView != null) {
            v22 v22Var = this.d;
            byte b = v22Var.c2;
            vy0 vy0Var = v22Var.y2;
            if (b == 0 && !v22Var.f2 && !v22Var.L0) {
                HashMap hashMap = V1;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                for (Map.Entry entry : hashMap.entrySet()) {
                    if (((uu6) entry.getValue()).b) {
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
                        textView.setText(ki6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                        if (max != this.e0 || z) {
                            vy0Var.setText(ki6.G(max, "MediaSelected", new Object[0]));
                        }
                    } else {
                        textView.setText(ki6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                        if (max != this.e0 || z) {
                            vy0Var.setText(ki6.G(max, "VideosSelected", new Object[0]));
                        }
                    }
                } else {
                    textView.setText(ki6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                    if (max != this.e0 || z) {
                        vy0Var.setText(ki6.G(max, "PhotosSelected", new Object[0]));
                    }
                }
                if (max > 1) {
                    z2 = true;
                }
                v22Var.Q0 = z2;
                v22Var.D(true);
                this.e0 = max;
            }
        }
    }

    public final int b1(View view) {
        kg9 W;
        g72 g72Var;
        int Q;
        if ((view.getLayoutParams() instanceof wf9) && (W = this.T.W(view)) != null) {
            int i = W.f;
            if (i != 0) {
                if (i == 1) {
                    return -1;
                }
                if (i != 4) {
                    if (i == 8) {
                        return -2;
                    }
                    return Integer.MIN_VALUE;
                }
                return -3;
            }
            int b = W.b();
            if (b != -1 && (Q = (g72Var = this.V).Q(b)) >= 0 && Q < g72Var.s - g72Var.r) {
                return Q;
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final void c(Editable editable) {
        uu6 uu6Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = W1;
            if (i < arrayList.size()) {
                if (i == 0) {
                    Object obj = arrayList.get(i);
                    HashMap hashMap = V1;
                    Object obj2 = hashMap.get(obj);
                    if (obj2 instanceof uu6) {
                        uu6 clone = ((uu6) obj2).clone();
                        CharSequence[] charSequenceArr = {editable};
                        clone.n = sy6.e0(b6f.w0).Z(charSequenceArr, false, true);
                        clone.a = charSequenceArr[0];
                        uu6Var = clone;
                    } else {
                        boolean z = obj2 instanceof yu6;
                        uu6Var = obj2;
                        if (z) {
                            yu6 clone2 = ((yu6) obj2).clone();
                            CharSequence[] charSequenceArr2 = {editable};
                            clone2.n = sy6.e0(b6f.w0).Z(charSequenceArr2, false, true);
                            clone2.I = charSequenceArr2[0];
                            uu6Var = clone2;
                        }
                    }
                    hashMap.put(obj, uu6Var);
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void c0(ur urVar) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (!this.s0 && !this.q0 && this.V.e && !this.j1 && !this.k1) {
            z = false;
        } else {
            z = true;
        }
        urVar.d(z);
        b72 b72Var = this.h0;
        if (b72Var != null && b72Var.isInited() && !this.f0) {
            z2 = true;
        } else {
            z2 = false;
        }
        urVar.d(z2);
        if (this.h0 == null) {
            z3 = false;
        }
        urVar.d(z3);
    }

    @Override
    public final boolean d() {
        return !this.q0;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.u4) {
            l0(false);
        }
    }

    @Override
    public final boolean e() {
        for (Map.Entry entry : V1.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof uu6) {
                if (((uu6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof yu6) && ((yu6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        h(canvas, rectF, this.T, true);
        h(canvas, rectF, this.W, false);
    }

    public final int f0(uu6 uu6Var, int i) {
        boolean z;
        Integer valueOf = Integer.valueOf(uu6Var.C);
        HashMap hashMap = V1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = W1;
        if (containsKey) {
            uu6Var.N = 0L;
            uu6Var.M = false;
            uu6Var.O = null;
            uu6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            a1(false);
            Y0();
            if (i >= 0) {
                uu6Var.e();
                this.F1.X(i);
            }
            return indexOf;
        }
        uu6Var.N = getStarsPrice();
        if (getStarsPrice() > 0) {
            z = true;
        } else {
            z = false;
        }
        uu6Var.M = z;
        uu6Var.R = false;
        if (z0()) {
            uu6Var.O = Boolean.valueOf(!j0());
        }
        uu6Var.z = Boolean.valueOf(uu6Var.c());
        boolean n0 = n0(true);
        hashMap.put(valueOf, uu6Var);
        arrayList.add(valueOf);
        if (n0) {
            Z0();
            return -1;
        }
        a1(true);
        return -1;
    }

    public final void g0(float f) {
        ObjectAnimator objectAnimator = this.J1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        q62 q62Var = this.T;
        re9 fastScroll = q62Var.getFastScroll();
        if (f > 0.0f) {
            fastScroll.setIsVisible(this.V.E(q62Var));
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, View.ALPHA, fastScroll.getAlpha(), f);
        this.J1 = ofFloat;
        ofFloat.setDuration(100L);
        this.J1.start();
    }

    public List<Object> getAllPhotosArray() {
        ly4 ly4Var = this.o1;
        ArrayList arrayList = U1;
        if (ly4Var != null) {
            return new dz4(arrayList, this.o1.e, Y1);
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
        return this.t0;
    }

    @Override
    public int getCurrentItemTop() {
        if (C0()) {
            return this.Q1;
        }
        q62 q62Var = this.T;
        int childCount = q62Var.getChildCount();
        g64 g64Var = this.W;
        if (childCount <= 0) {
            int paddingTop = q62Var.getPaddingTop();
            this.Q1 = paddingTop;
            q62Var.setTopGlowOffset(paddingTop);
            g64Var.setTranslationY(0.0f);
            return Integer.MAX_VALUE;
        }
        View childAt = q62Var.getChildAt(0);
        ue9 ue9Var = (ue9) q62Var.J(childAt);
        int top = childAt.getTop() - this.S1;
        int M = nm.M(7.0f);
        if (top < nm.M(7.0f) || ue9Var == null || ue9Var.b() != 0) {
            top = M;
        }
        g64Var.setTranslationY(q62Var.getTranslationY() + ((((getMeasuredHeight() - top) - nm.M(50.0f)) - g64Var.getMeasuredHeight()) / 2.0f) + top);
        q62Var.setTopGlowOffset(top);
        this.Q1 = top;
        return top;
    }

    @Override
    public int getFirstOffset() {
        return nm.M(56.0f) + getListTopPadding();
    }

    @Override
    public q22 getHeaderSpec() {
        CharSequence charSequence;
        q22 headerSpec = super.getHeaderSpec();
        d62 d62Var = null;
        TextView textView = this.R;
        if (textView != null) {
            charSequence = textView.getText();
        } else {
            charSequence = null;
        }
        headerSpec.a = charSequence;
        ArrayList arrayList = this.q1;
        if (arrayList != null && !arrayList.isEmpty()) {
            d62Var = this.I1;
        }
        headerSpec.b = d62Var;
        this.d.c0(headerSpec, false);
        return headerSpec;
    }

    @Override
    public int getListTopPadding() {
        return this.T.getPaddingTop();
    }

    @Override
    public int getSelectedItemsCount() {
        return W1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return V1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : V1.values()) {
            if (obj instanceof uu6) {
                uu6 uu6Var = (uu6) obj;
                if (!uu6Var.b && uu6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : V1.values()) {
            if (obj instanceof uu6) {
                uu6 uu6Var = (uu6) obj;
                if (uu6Var.c() && !uu6Var.b && uu6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public ArrayList<Object> getSelectedPhotosOrder() {
        return W1;
    }

    public long getStarsPrice() {
        Iterator it = V1.entrySet().iterator();
        if (it.hasNext()) {
            return ((uu6) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    public final void h0() {
        int i;
        b72 b72Var = this.h0;
        if (b72Var != null) {
            if (!this.q0) {
                b72Var.setTranslationX(this.m0[0]);
            }
            int i2 = this.Z0;
            int i3 = (i2 << 1) + this.b1.b;
            if (C0() && (i = this.d1.c.d[2]) > i2) {
                i3 = t0(2) + (i << 1);
                i2 = i;
            }
            if (!this.q0) {
                this.h0.setClipTop((int) this.o0);
                this.h0.setClipBottom((int) this.p0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h0.getLayoutParams();
                if (layoutParams.height != i3 || layoutParams.width != i2) {
                    layoutParams.width = i2;
                    layoutParams.height = i3;
                    this.h0.setLayoutParams(layoutParams);
                    nm.h3(new az1(this, layoutParams, (byte) 21));
                }
            }
        }
    }

    @Override
    public final void i() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z = this.C1;
        if (z) {
            i = aje.Qg;
        } else {
            i = aje.d5;
        }
        int i5 = aje.W6;
        wie wieVar = this.c;
        this.W.setTextColor(aje.u0(i5, wieVar));
        int i6 = aje.u5;
        q62 q62Var = this.T;
        cke.H(q62Var, i6, wieVar);
        q62Var.N(0);
        cke.X(this.R, i, wieVar);
        if (z) {
            i2 = aje.Qg;
        } else {
            i2 = aje.y8;
        }
        int u0 = aje.u0(i2, wieVar);
        v62 v62Var = this.Q;
        v62Var.O(u0, false);
        if (z) {
            i3 = aje.Qg;
        } else {
            i3 = aje.y8;
        }
        v62Var.O(aje.u0(i3, wieVar), true);
        if (z) {
            i4 = aje.Sg;
        } else {
            i4 = aje.A8;
        }
        v62Var.I(aje.u0(i4, wieVar));
        aje.B1(aje.u0(i, wieVar), this.S);
        int i7 = this.d.i4;
        int childCount = q62Var.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = q62Var.getChildAt(i8);
            if (childAt instanceof lg8) {
                ((lg8) childAt).setUnderColor(i7);
            }
        }
    }

    public final void i0() {
        boolean z;
        View view;
        oy4 oy4Var;
        int i;
        ly4 ly4Var;
        boolean z2;
        boolean z3;
        int i2;
        ly4 ly4Var2;
        ly4 ly4Var3;
        ly4 ly4Var4;
        if (this.s1 == null) {
            return;
        }
        if (PhotoViewer.s0().W0() && !MediaController.Q1) {
            nm.i3(this.t1, 500L);
            return;
        }
        nz4 nz4Var = this.s1;
        cp cpVar = null;
        this.s1 = null;
        ly4 ly4Var5 = this.o1;
        if (ly4Var5 == this.p1) {
            z = true;
        } else {
            z = false;
        }
        g72 g72Var = this.V;
        Object[] P = g72Var.P();
        r32 r32Var = this.U;
        int K0 = r32Var.K0();
        if (K0 != -1) {
            view = r32Var.m(K0);
        } else {
            view = null;
        }
        q62 q62Var = this.T;
        if (view != null) {
            i = vf9.y(view) - q62Var.getPaddingTop();
            if (K0 < P.length) {
                Object obj = P[K0];
                if ((obj instanceof oy4) && (ly4Var4 = this.o1) != null) {
                    oy4[] oy4VarArr = ly4Var4.e;
                    if (oy4VarArr.length > 0 && obj != oy4VarArr[0]) {
                        oy4Var = (oy4) obj;
                    }
                }
            }
            oy4Var = null;
        } else {
            oy4Var = null;
            i = 0;
            K0 = -1;
        }
        this.r1 = nz4Var;
        Y1.q2(nz4Var, new zx1((byte) 11));
        if (nz4Var == null) {
            ly4Var = null;
        } else if (P0()) {
            ly4Var = nz4Var.e;
        } else {
            ly4Var = nz4Var.f;
        }
        this.p1 = ly4Var;
        ly4 ly4Var6 = this.o1;
        v22 v22Var = this.d;
        if (ly4Var6 != null && !z && (v22Var == null || !v22Var.K0)) {
            ly4 d = nz4Var.d(ly4Var6);
            if (d != null) {
                ly4Var3 = d;
            } else {
                ly4Var3 = this.p1;
            }
            this.o1 = ly4Var3;
            if (d == null) {
                this.R.setText(ki6.M0(2131752162, null));
            }
        } else {
            this.o1 = ly4Var;
        }
        this.v1 = false;
        this.W.c();
        if (ly4Var5 != null && (ly4Var2 = this.o1) != null && ly4Var5.a == ly4Var2.a && ly4Var5.b == ly4Var2.b) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (q62Var.K && v22Var.isShowing() && v22Var.K1 == this) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && z3) {
            oy4[] oy4VarArr2 = ly4Var5.e;
            oy4[] oy4VarArr3 = this.o1.e;
            ?? obj2 = new Object();
            obj2.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= oy4VarArr2.length && i4 >= oy4VarArr3.length) {
                    break;
                } else if (i3 < oy4VarArr2.length && i4 < oy4VarArr3.length) {
                    oy4 oy4Var2 = oy4VarArr2[i3];
                    oy4 oy4Var3 = oy4VarArr3[i4];
                    if (oy4Var2 != oy4Var3) {
                        int a = oy4.a(oy4Var2, oy4Var3);
                        if (a == 0) {
                            if (!oy4Var2.c(oy4Var3)) {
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
                } else if (i3 < oy4VarArr2.length) {
                    obj2.a(0, i4, oy4VarArr2.length - i3);
                    i3 = oy4VarArr2.length;
                } else {
                    obj2.a(1, i4, oy4VarArr3.length - i4);
                    i4 = oy4VarArr3.length;
                }
            }
            cpVar = new cp(obj2.a, obj2.b, obj2.c, (int[]) obj2.e);
        }
        Object[] P2 = g72Var.P();
        if (cpVar != null && cpVar.d + cpVar.e <= 300) {
            i2 = 0;
            s2f.b(new s62(P, P2), false).c(g72Var);
            g72Var.m(0, g72Var.b());
        } else {
            i2 = 0;
            g72Var.f();
        }
        if (K0 != -1 && z2 && z3 && !C0()) {
            if (oy4Var != null) {
                while (true) {
                    if (i2 >= P2.length) {
                        break;
                    }
                    Object obj3 = P2[i2];
                    if ((obj3 instanceof oy4) && ((oy4) obj3).d(oy4Var)) {
                        K0 = i2;
                        break;
                    }
                    i2++;
                }
            }
            if (K0 < P2.length) {
                r32Var.g1(K0, i);
            }
        }
        this.P.f();
        U0();
    }

    @Override
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.W);
    }

    public final void l0(boolean z) {
        org.telegram.ui.ActionBar.e eVar;
        boolean z2;
        g72 g72Var;
        v22 v22Var = this.d;
        boolean z3 = v22Var.Z0;
        org.telegram.ui.ActionBar.e eVar2 = v22Var.n1;
        if (!z3 && this.M) {
            boolean z4 = this.i1;
            boolean z5 = this.j1;
            if (eVar2 == null) {
                eVar = LaunchActivity.R();
            } else {
                eVar = eVar2;
            }
            if (eVar != null && eVar.getParentActivity() != null) {
                boolean z6 = false;
                if (!fna.t0) {
                    this.i1 = false;
                } else {
                    if (eVar.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.j1 = z2;
                    if (z2) {
                        if (z) {
                            try {
                                eVar2.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE"}, 17);
                            } catch (Exception unused) {
                            }
                        }
                        this.i1 = false;
                    } else {
                        if (z || fna.L0) {
                            CameraController.getInstance().initCamera(null);
                        }
                        z6 = CameraController.getInstance().isCameraInitied();
                        this.i1 = z6;
                    }
                }
                if ((z4 != z6 || z5 != this.j1) && (g72Var = this.V) != null) {
                    g72Var.f();
                }
                if (!v22Var.Z0 && v22Var.isShowing() && this.i1 && v22Var.f.b != 0 && !this.q0) {
                    R0();
                }
            }
        }
    }

    public final void m0() {
        kg9 N;
        float[] fArr;
        float f;
        float f2;
        float f3;
        if (!PhotoViewer.D0() || PhotoViewer.s0().r5 == null || !PhotoViewer.s0().r5.c0) {
            b72 b72Var = this.h0;
            if (b72Var != null) {
                b72Var.invalidateOutline();
            }
            q62 q62Var = this.T;
            kg9 N2 = q62Var.N(this.a1 - 1);
            if (N2 != null) {
                N2.a.invalidateOutline();
            }
            if ((!this.V.d || !this.i1 || this.o1 != this.p1) && (N = q62Var.N(0)) != null) {
                N.a.invalidateOutline();
            }
            b72 b72Var2 = this.h0;
            if (b72Var2 != null) {
                b72Var2.invalidate();
            }
            v22 v22Var = this.d;
            z62 z62Var = this.j0;
            if (z62Var != null) {
                ((ViewGroup.MarginLayoutParams) z62Var.getLayoutParams()).topMargin = nm.M(2.0f) + v22Var.W.c;
            }
            if (!this.i1) {
                return;
            }
            int childCount = q62Var.getChildCount();
            int i = 0;
            while (true) {
                fArr = this.m0;
                if (i >= childCount) {
                    break;
                }
                View childAt = q62Var.getChildAt(i);
                if (childAt instanceof fg8) {
                    if (childAt.isAttachedToWindow()) {
                        float y = getY() + q62Var.getY() + childAt.getY();
                        float y2 = v22Var.d.getY() + y;
                        float x = (v22Var.d.getX() + (getX() + (q62Var.getX() + childAt.getX()))) - v22Var.W.b;
                        v22Var.S();
                        yz yzVar = v22Var.i3;
                        if (yzVar.F > 0.0f) {
                            f = yzVar.E;
                        } else {
                            f = yzVar.u;
                        }
                        ad1 ad1Var = v22Var.J4;
                        if (ad1Var != null && ad1Var.g()) {
                            f = Math.max(f, v22Var.J4.e() + v22Var.J4.getY());
                        }
                        if (y < f) {
                            f2 = f - y;
                        } else {
                            f2 = 0.0f;
                        }
                        if (f2 != this.o0) {
                            this.o0 = f2;
                            b72 b72Var3 = this.h0;
                            if (b72Var3 != null) {
                                b72Var3.invalidateOutline();
                                this.h0.invalidate();
                            }
                        }
                        if (yzVar.H > 0.0f) {
                            f3 = yzVar.G;
                        } else {
                            f3 = yzVar.e;
                        }
                        ad1 ad1Var2 = v22Var.J4;
                        if (ad1Var2 != null) {
                            f3 -= ad1Var2.d() - nm.M(6.0f);
                        }
                        float measuredHeight = childAt.getMeasuredHeight() + this.b1.b;
                        if (y + measuredHeight > f3) {
                            this.p0 = Math.min(-nm.M(5.0f), y - f3) + measuredHeight;
                        } else {
                            this.p0 = 0.0f;
                        }
                        fArr[0] = x;
                        fArr[1] = y2;
                        h0();
                        return;
                    }
                } else {
                    i++;
                }
            }
            if (this.o0 != 0.0f) {
                this.o0 = 0.0f;
                b72 b72Var4 = this.h0;
                if (b72Var4 != null) {
                    b72Var4.invalidateOutline();
                    this.h0.invalidate();
                }
            }
            fArr[0] = nm.M(-400.0f);
            fArr[1] = 0.0f;
            h0();
        }
    }

    public final boolean n0(boolean z) {
        if (getStarsPrice() <= 0) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            HashMap hashMap = V1;
            if (hashMap.size() <= 10 - (z ? 1 : 0)) {
                break;
            }
            ArrayList arrayList = W1;
            if (!arrayList.isEmpty()) {
                Object obj = hashMap.get(arrayList.get(0));
                if (!(obj instanceof uu6)) {
                    break;
                }
                f0((uu6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean o0(uu6 uu6Var) {
        boolean z = this.L0;
        wie wieVar = this.c;
        v22 v22Var = this.d;
        if (!z && uu6Var.b) {
            if (!v22Var.K()) {
                emb.w(null, 2131749197, new u41(v22Var.B2, wieVar), null);
                return true;
            }
        } else if (!this.M0 && !uu6Var.b) {
            if (!v22Var.K()) {
                emb.w(null, 2131749201, new u41(v22Var.B2, wieVar), null);
                return true;
            }
        } else {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.n1 != i5) {
            this.n1 = i5;
            g72 g72Var = this.V;
            if (g72Var != null) {
                g72Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        m0();
    }

    public final void p0() {
        if (this.k1) {
            boolean B0 = B0();
            this.k1 = B0;
            if (!B0) {
                D0();
            }
            this.V.f();
            this.P.f();
        }
    }

    public final void q0() {
        String M0 = ki6.M0(2131751077, null);
        a8 a8Var = this.w1;
        a8Var.setText(M0);
        a8Var.setAnimatedIcon(2131624152);
        this.d.t2.S(1);
        HashMap hashMap = V1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                ((uu6) entry.getValue()).e();
            }
            hashMap.clear();
            W1.clear();
        }
        ArrayList arrayList = U1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                uu6 uu6Var = (uu6) arrayList.get(i);
                new File(uu6Var.I).delete();
                if (uu6Var.h != null) {
                    new File(uu6Var.h).delete();
                }
                if (uu6Var.c != null) {
                    new File(uu6Var.c).delete();
                }
            }
            arrayList.clear();
        }
        this.V.f();
        this.P.f();
    }

    @Override
    public final int r() {
        return 1;
    }

    public final void r0(boolean z) {
        boolean z2;
        b72 b72Var;
        if (!this.H0 && this.h0 != null) {
            int i = this.Z0;
            int[] iArr = this.u0;
            iArr[1] = i;
            iArr[2] = (i << 1) + this.b1.b;
            Runnable runnable = this.C0;
            if (runnable != null) {
                nm.r(runnable);
                this.C0 = null;
            }
            if (nm.B(aje.u0(aje.U6, this.c)) > 0.721d) {
                z2 = true;
            } else {
                z2 = false;
            }
            nm.n3(this.d, z2);
            TextView textView = this.E0;
            q62 q62Var = this.N;
            ie ieVar = this.y0;
            q62 q62Var2 = this.T;
            ImageView[] imageViewArr = this.k0;
            k1g k1gVar = this.A0;
            if (z) {
                this.L1 = this.h0.getTranslationY();
                this.s0 = true;
                if (q62Var2 != null) {
                    q62Var2.invalidate();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(ieVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(k1gVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(q62Var, property, 0.0f));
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
                this.D1.d();
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayList);
                animatorSet.setDuration(220L);
                animatorSet.setInterpolator(h63.f);
                animatorSet.addListener(new p62(this, (byte) 3));
                animatorSet.start();
            } else {
                this.K1 = false;
                setAlertKeepScreenOn(false);
                setCameraOpenProgress(0.0f);
                iArr[0] = 0;
                setCameraOpenProgress(0.0f);
                ieVar.setAlpha(0.0f);
                ieVar.setVisibility(8);
                k1gVar.setAlpha(0.0f);
                k1gVar.setTag(null);
                k1gVar.setVisibility(8);
                q62Var.setAlpha(0.0f);
                textView.setAlpha(0.0f);
                q62Var.setVisibility(8);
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
                this.q0 = false;
                b72 b72Var2 = this.h0;
                if (b72Var2 != null) {
                    b72Var2.setFpsLimit(30);
                    this.h0.setSystemUiVisibility(1024);
                }
                if (q62Var2 != null) {
                    q62Var2.invalidate();
                }
            }
            b72 b72Var3 = this.h0;
            if (b72Var3 != null) {
                b72Var3.setImportantForAccessibility(0);
            }
            q62Var2.setImportantForAccessibility(0);
            if (!crh.e(360928) && (b72Var = this.h0) != null) {
                b72Var.showTexture(false, z);
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.m1) {
            return;
        }
        super.requestLayout();
    }

    public final float s0() {
        float f;
        float f2 = 1.0f;
        if (!C0()) {
            if (this.a1 < 5) {
                return 1.0f;
            }
            return 0.85f;
        }
        vd5 vd5Var = this.d1.c;
        if (vd5Var.v >= 5) {
            f = 0.85f;
        } else {
            f = 1.0f;
        }
        if (vd5Var.w >= 5) {
            f2 = 0.85f;
        }
        return nm.V1(f, f2, vd5Var.G);
    }

    public void setCameraOpenProgress(float f) {
        int i;
        int i2;
        if (this.h0 == null) {
            return;
        }
        this.t0 = f;
        int[] iArr = this.u0;
        float f2 = iArr[1];
        float f3 = iArr[2];
        v22 v22Var = this.d;
        v22Var.getClass();
        uz uzVar = v22Var.b;
        float width = uzVar.getWidth();
        float height = uzVar.getHeight();
        float[] fArr = this.m0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.L1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h0.getLayoutParams();
        float textureHeight = this.h0.getTextureHeight(f2, f3) / this.h0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.K1;
        b72 b72Var = this.h0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            b72Var.getTextureView().setScaleX(f10);
            this.h0.getTextureView().setScaleY(f10);
            float f11 = f4 * f9;
            this.h0.setTranslationX(((0.0f * f) + f11) - (((1.0f - ((f8 * f9) + f)) * width) / 2.0f));
            float f12 = f5 * f9;
            this.h0.setTranslationY(((f6 * f) + f12) - (((1.0f - ((f7 * f9) + f)) * height) / 2.0f));
            this.M1 = f12 - this.h0.getTranslationY();
            this.N1 = (height * f) + (((f5 + f3) * f9) - this.h0.getTranslationY());
            this.P1 = f11 - this.h0.getTranslationX();
            this.O1 = (width * f) + (((f4 + f2) * f9) - this.h0.getTranslationX());
        } else {
            i = (int) f2;
            i2 = (int) f3;
            b72Var.getTextureView().setScaleX(1.0f);
            this.h0.getTextureView().setScaleY(1.0f);
            this.M1 = 0.0f;
            this.N1 = height;
            this.P1 = 0.0f;
            this.O1 = width;
            this.h0.setTranslationX(f4);
            this.h0.setTranslationY(f5);
        }
        if (layoutParams.width != i || layoutParams.height != i2) {
            layoutParams.width = i;
            layoutParams.height = i2;
            this.h0.requestLayout();
        }
        this.h0.invalidateOutline();
        this.h0.invalidate();
    }

    public void setCheckCameraWhenShown(boolean z) {
        this.J0 = z;
    }

    public void setIncludeVideosInGallery(boolean z) {
        this.N0 = z;
    }

    public void setStarsPrice(long j) {
        boolean z;
        HashMap hashMap = V1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                uu6 uu6Var = (uu6) entry.getValue();
                uu6Var.N = j;
                if (j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                uu6Var.M = z;
                uu6Var.R = false;
            }
        }
        O(getSelectedItemsCount());
        if (n0(false)) {
            Z0();
        }
    }

    @Override
    public void setTranslationY(float f) {
        v22 v22Var = this.d;
        if (v22Var.H == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            q62 q62Var = this.T;
            int childCount = q62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = q62Var.getChildAt(i);
                if (childAt instanceof lg8) {
                    ((lg8) childAt).setMarkPulse(1.0f + f2);
                }
            }
        }
        super.setTranslationY(f);
        v22Var.d.invalidate();
        invalidate();
    }

    @Override
    public final void t() {
        m0();
        invalidate();
    }

    public final int t0(int i) {
        int i2 = this.g1;
        int M = nm.M(2.0f);
        int M2 = nm.M(2.0f);
        int max = Math.max(1, i);
        return Math.max(Math.min(1, M2), Math.min(M2, Math.round(Math.max(0, (Math.max(0, i2 - (Math.max(M, M2) << 1)) - ((max - 1) * M2)) / max) * 0.017857144f)));
    }

    @Override
    public final void u() {
        m0();
        b72 b72Var = this.h0;
        if (b72Var != null) {
            b72Var.invalidateOutline();
            this.h0.invalidate();
        }
        invalidate();
    }

    public final float u0(View view) {
        float f;
        v22 v22Var = this.d;
        yz yzVar = v22Var.i3;
        if (yzVar.H > 0.0f) {
            f = yzVar.G;
        } else {
            f = yzVar.e;
        }
        return nm.V1(v22Var.d.getY() + f, v22Var.b.getHeight(), this.t0) - view.getY();
    }

    @Override
    public final boolean v(MotionEvent motionEvent) {
        int[] iArr;
        b72 b72Var;
        if (!this.s0) {
            if (this.q0 && motionEvent != null) {
                boolean z = this.V0;
                k1g k1gVar = this.A0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.T0;
                    k1gVar.getHitRect(rect);
                    if (k1gVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        if (!this.H0 && !this.X0) {
                            if (motionEvent.getPointerCount() == 2) {
                                this.P0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                                this.R0 = true;
                            } else {
                                this.W0 = true;
                                this.U0 = motionEvent.getY();
                                this.R0 = false;
                            }
                            this.S0 = false;
                            this.V0 = true;
                            return true;
                        }
                    }
                } else if (this.V0) {
                    int actionMasked = motionEvent.getActionMasked();
                    q62 q62Var = this.N;
                    TextView textView = this.E0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.k0;
                    ie ieVar = this.y0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.R0 && motionEvent.getPointerCount() == 2 && !this.X0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (!this.S0) {
                                if (Math.abs(hypot - this.P0) >= nm.d1(false, 0.4f)) {
                                    this.P0 = hypot;
                                    this.S0 = true;
                                    return true;
                                }
                            } else if (this.h0 != null) {
                                this.P0 = hypot;
                                float M = this.Q0 + ((hypot - this.P0) / nm.M(100.0f));
                                this.Q0 = M;
                                if (M < 0.0f) {
                                    this.Q0 = 0.0f;
                                    f = 0.0f;
                                } else if (M > 1.0f) {
                                    this.Q0 = 1.0f;
                                } else {
                                    f = M;
                                }
                                k1gVar.b(false, f);
                                this.d.d.invalidate();
                                this.h0.setZoom(this.Q0);
                                S0(true);
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f2 = y - this.U0;
                            if (this.W0) {
                                if (Math.abs(f2) > nm.d1(false, 0.4f)) {
                                    this.W0 = false;
                                    this.X0 = true;
                                    return true;
                                }
                            } else if (this.X0 && (b72Var = this.h0) != null) {
                                b72Var.setTranslationY(b72Var.getTranslationY() + f2);
                                this.U0 = y;
                                k1gVar.setTag(null);
                                Runnable runnable = this.C0;
                                if (runnable != null) {
                                    nm.r(runnable);
                                    this.C0 = null;
                                }
                                if (ieVar.getTag() == null) {
                                    ieVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(ieVar, property, 0.0f), ObjectAnimator.ofFloat(k1gVar, property, 0.0f), ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 0.0f), ObjectAnimator.ofFloat(q62Var, property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(h63.f);
                                    animatorSet.start();
                                    return true;
                                }
                            }
                        }
                    } else if (motionEvent.getActionMasked() == 3 || motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 6) {
                        this.V0 = false;
                        this.R0 = false;
                        if (this.X0) {
                            this.X0 = false;
                            b72 b72Var2 = this.h0;
                            if (b72Var2 != null) {
                                if (Math.abs(b72Var2.getTranslationY()) > this.h0.getMeasuredHeight() / 6.0f) {
                                    r0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.h0, View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(ieVar, property, 1.0f), ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(q62Var, property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.x0);
                                animatorSet2.start();
                                ieVar.setTag(null);
                                return true;
                            }
                        } else {
                            b72 b72Var3 = this.h0;
                            if (b72Var3 != null && !this.S0) {
                                b72Var3.getLocationOnScreen(this.n0);
                                this.h0.focusToPoint((int) (motionEvent.getRawX() - iArr[0]), (int) (motionEvent.getRawY() - iArr[1]));
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final float v0(View view) {
        float f;
        v22 v22Var = this.d;
        yz yzVar = v22Var.i3;
        if (yzVar.F > 0.0f) {
            f = yzVar.E;
        } else {
            f = yzVar.u;
        }
        return nm.V1(v22Var.d.getY() + f, 0.0f, this.t0) - view.getY();
    }

    @Override
    public final void w() {
        yv7.e().n(this, yv7.u4);
        rz4.a().c(this.u1);
        nm.r(this.t1);
        this.s1 = null;
    }

    public final lg8 w0(int i) {
        q62 q62Var = this.T;
        int childCount = q62Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = q62Var.getChildAt(i2);
            if (childAt.getTop() < q62Var.getMeasuredHeight() - this.d.i0() && (childAt instanceof lg8)) {
                lg8 lg8Var = (lg8) childAt;
                if (lg8Var.getImageView().getTag() != null && ((Integer) lg8Var.getImageView().getTag()).intValue() == i) {
                    return lg8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean x() {
        if (this.s0) {
            return true;
        }
        if (this.q0) {
            r0(true);
            return true;
        }
        td5 td5Var = this.d1;
        if (td5Var != null) {
            td5Var.c();
        }
        A0(true);
        return false;
    }

    public final uu6 x0(int i) {
        if (i >= 0) {
            ArrayList arrayList = U1;
            int size = arrayList.size();
            if (i < size) {
                return (uu6) arrayList.get(i);
            }
            int i2 = i - size;
            ly4 ly4Var = this.o1;
            if (ly4Var != null) {
                oy4[] oy4VarArr = ly4Var.e;
                if (i2 < oy4VarArr.length) {
                    return Y1.H1(oy4VarArr[i2]);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void y(int i) {
        boolean z;
        if (i != 0 && i != 2) {
            z = true;
        } else {
            z = false;
        }
        A0(z);
    }

    public final int y0(int i, int i2, int i3) {
        int t0;
        int i4;
        if (this.k1) {
            t0 = nm.M(400.0f);
        } else {
            g72 g72Var = this.V;
            int i5 = 1;
            int b = g72Var.b() - 1;
            if (this.K0 && !this.k1 && g72Var.e && !this.j1) {
                int i6 = g72Var.s;
                if (i6 <= i) {
                    i5 = 0;
                }
                b = i6 + i5;
            }
            t0 = (t0(i) + i2) * ((int) Math.ceil(b / i));
        }
        boolean z = this.r;
        v22 v22Var = this.d;
        if (z) {
            i4 = 0;
        } else {
            i4 = v22Var.W.c;
        }
        return Math.max(0, (((i3 - i4) - this.f) - (nm.M(6.0f) + v22Var.N0())) - t0);
    }
}
