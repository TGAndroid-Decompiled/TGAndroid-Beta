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
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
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
public class ChatAttachAlertPhotoLayout extends k12 implements ap7 {
    public static boolean t1;
    public static final ArrayList u1 = new ArrayList();
    public static final HashMap v1 = new HashMap();
    public static final ArrayList w1 = new ArrayList();
    public static int x1 = -1;
    public boolean A0;
    public float B0;
    public float C0;
    public boolean D0;
    public final Drawable E;
    public boolean E0;
    public final o52 F;
    public final Rect F0;
    public final ar0 G;
    public float G0;
    public final a62 H;
    public boolean H0;
    public final k34 I;
    public boolean I0;
    public final ra9 J;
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
    public hp6 U0;
    public final float[] V;
    public hp6 V0;
    public final int[] W;
    public ArrayList W0;
    public float X0;
    public boolean Y0;
    public final a8 Z0;
    public float a0;
    public final a8 a1;
    public float b0;
    public final a8 b1;
    public boolean c0;
    public final a8 c1;
    public boolean d0;
    public final a8 d1;
    public boolean e0;
    public final y67 e1;
    public float f0;
    public final boolean f1;
    public final int[] g0;
    public final on g1;
    public int h0;
    public boolean h1;
    public l52 i0;
    public final r52 i1;
    public final DecelerateInterpolator j0;
    public final ah j1;
    public final yc k0;
    public rp6 k1;
    public final ShutterButton l0;
    public boolean l1;
    public final o6d m0;
    public float m1;
    public final boolean n;
    public AnimatorSet n0;
    public float n1;
    public Runnable o0;
    public float o1;
    public Boolean p0;
    public float p1;
    public final TextView q0;
    public float q1;
    public final o52 r;
    public final TextView r0;
    public ViewPropertyAnimator r1;
    public final zr s;
    public final ImageView s0;
    public int s1;
    public boolean t0;
    public boolean u0;
    public boolean v0;
    public final a62 w;
    public boolean w0;
    public final s52 x;
    public boolean x0;
    public final TextView y;
    public boolean y0;
    public boolean z0;

    public ChatAttachAlertPhotoLayout(s12 s12Var, Context context, boolean z, boolean z2, kqb kqbVar) {
        super(s12Var, kqbVar, context);
        boolean z3;
        this.T = new ImageView[2];
        this.V = new float[2];
        this.W = new int[2];
        this.g0 = new int[5];
        this.j0 = new DecelerateInterpolator(1.5f);
        this.p0 = null;
        this.F0 = new Rect();
        int M = gl.M(80.0f);
        this.L0 = M;
        this.M0 = M;
        this.N0 = (byte) 3;
        this.Y0 = true;
        this.g1 = new on(null);
        this.i1 = new r52(this);
        this.f1 = z;
        this.n = z2;
        ep7.e().b(this, ep7.r2);
        ep7.e().b(this, ep7.o4);
        ex0 ex0Var = s12Var.c;
        s12 s12Var2 = this.b;
        if (s12Var2.N2 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.h1 = z3;
        s52 s52Var = new s52(this, context, s12Var2.U2.u(), kqbVar, (byte) 0);
        this.x = s52Var;
        s52Var.setSubMenuOpenSide(1);
        FrameLayout.LayoutParams d = que.d(-2, -1.0f, 51, 60.0f, 0.0f, 40.0f, 0.0f);
        d.topMargin = gl.m;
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
                        boolean z4 = ChatAttachAlertPhotoLayout.t1;
                        if (!chatAttachAlertPhotoLayout.t0 && (x52Var = chatAttachAlertPhotoLayout.Q) != null && x52Var.isInited()) {
                            chatAttachAlertPhotoLayout.d0 = false;
                            chatAttachAlertPhotoLayout.Q.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new n52(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = ChatAttachAlertPhotoLayout.t1;
                        if (!chatAttachAlertPhotoLayout.U && (x52Var2 = chatAttachAlertPhotoLayout.Q) != null && x52Var2.isInited() && chatAttachAlertPhotoLayout.c0) {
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
                                ChatAttachAlertPhotoLayout.q0(imageView, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, 0.0f, gl.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, property, -gl.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(t43.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView));
                                animatorSet.start();
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = ChatAttachAlertPhotoLayout.t1;
                        chatAttachAlertPhotoLayout.x.U(null, null);
                        return;
                    default:
                        boolean z7 = ChatAttachAlertPhotoLayout.t1;
                        if (chatAttachAlertPhotoLayout.Q != null) {
                            chatAttachAlertPhotoLayout.l0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.Q.getCameraSessionObject());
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
        int i = pqb.j5;
        nrb.X(textView, i, kqbVar);
        textView.setText(sc6.M0(2131752195, null));
        textView.setTypeface(gl.o());
        Drawable e = b00.e(context, 2131231259);
        this.E = e;
        nrb.x(this, e, i, kqbVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, gl.M(10.0f), 0);
        s52Var.addView(textView, que.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        U(false);
        y67 y67Var = new y67(context, 2131624141, sc6.M0(2131752533, null), 2131624140, sc6.M0(2131752532, null), kqbVar);
        this.e1 = y67Var;
        y67Var.a(!this.b.W1, false);
        this.d1 = this.b.X2.e(7, 2131232428, sc6.M0(2131753942, null));
        this.b.X2.a(5);
        this.b.X2.e(4, 2131232273, sc6.M0(2131747515, null));
        this.a1 = this.b.X2.e(1, 2131232140, sc6.M0(2131745305, null));
        this.b.X2.e(0, 2131232419, sc6.M0(2131745304, null));
        this.b.X2.a(6);
        this.Z0 = this.b.X2.e(3, 2131232384, sc6.M0(2131751111, null));
        this.b1 = this.b.X2.e(2, 2131231872, sc6.M0(2131745341, null));
        r7 r7Var = this.b.X2;
        r7Var.q();
        y67Var.setMinimumWidth(gl.M(196.0f));
        y67Var.setTag(8);
        r7Var.b.addView(y67Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) y67Var.getLayoutParams();
        if (sc6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = gl.M(48.0f);
        y67Var.setLayoutParams(layoutParams);
        y67Var.setOnClickListener(new s6(r7Var, (byte) 3));
        this.c1 = this.b.X2.e(9, 2131231816, sc6.M0(2131747449, null));
        this.b.X2.setFitSubItems(true);
        o52 o52Var = new o52(this, context, kqbVar, (byte) 1);
        this.F = o52Var;
        o52Var.setFastScrollEnabled(1);
        o52Var.setFastScrollVisible(true);
        o52Var.getFastScroll().setAlpha(0.0f);
        o52Var.getFastScroll().a = false;
        o52Var.getFastScroll().i0 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
        a62 a62Var = new a62(this, context, z2);
        this.H = a62Var;
        o52Var.setAdapter(a62Var);
        ea9 b = o52Var.getRecycledViewPool().b(0);
        b.b = (byte) 64;
        ArrayList arrayList = b.a;
        while (arrayList.size() > 64) {
            me4.v(1, arrayList);
        }
        o52 o52Var2 = this.F;
        y52 y52Var = new y52(this, o52Var2);
        this.R = y52Var;
        o52Var2.i(y52Var);
        a62 a62Var2 = this.H;
        for (int i2 = 0; i2 < 8; i2++) {
            a62Var2.h.add(a62Var2.L());
        }
        a62Var2.getClass();
        this.F.setClipToPadding(false);
        this.F.setItemAnimator(null);
        this.F.setLayoutAnimation(null);
        this.F.setVerticalScrollBarEnabled(false);
        nrb.H(this.F, pqb.A5, kqbVar);
        addView(this.F, que.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.F.setOnScrollListener(new t52(this, (byte) 0));
        ar0 ar0Var = new ar0(this, this.L0, (byte) 2);
        this.G = ar0Var;
        ar0Var.O = new cr1(this, (byte) 2);
        this.F.setLayoutManager(ar0Var);
        o52 o52Var3 = this.F;
        ah ahVar = new ah(this, z2, kqbVar, (byte) 5);
        this.j1 = ahVar;
        o52Var3.setOnItemClickListener(ahVar);
        this.F.setOnItemLongClickListener(new a52(this, (byte) 2));
        ra9 ra9Var = new ra9(new kp9(this, (byte) 19));
        this.J = ra9Var;
        this.F.F.add(ra9Var);
        setBlur3Capture(this.F);
        this.d = this.F;
        this.f = true;
        k34 k34Var = new k34(context, kqbVar);
        this.I = k34Var;
        k34Var.setText(sc6.M0(2131747903, null));
        k34Var.setOnTouchListener(null);
        k34Var.setTextSize(16);
        addView(k34Var, que.c(-2.0f, -1));
        if (this.Y0) {
            k34Var.b();
        } else {
            k34Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        v52 v52Var = new v52(context, paint);
        this.S = v52Var;
        gl.U3(v52Var, false, 1.0f, true, false);
        v52Var.setBackgroundResource(2131232797);
        v52Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        v52Var.setTextSize(1, 15.0f);
        v52Var.setTypeface(gl.o());
        v52Var.setAlpha(0.0f);
        v52Var.setTextColor(-1);
        v52Var.setPadding(gl.M(24.0f), gl.M(5.0f), gl.M(10.0f), gl.M(5.0f));
        ex0Var.addView(v52Var, que.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        yc ycVar = new yc((byte) 11, context, this);
        this.k0 = ycVar;
        ycVar.setVisibility(8);
        ycVar.setAlpha(0.0f);
        ex0Var.addView(ycVar, que.e(-1, 126, 83));
        TextView textView2 = new TextView(context);
        this.q0 = textView2;
        textView2.setBackgroundResource(2131232555);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(gl.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 2131232553, 0);
        textView2.setCompoundDrawablePadding(gl.M(4.0f));
        textView2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        ex0Var.addView(textView2, que.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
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
                        boolean z4 = ChatAttachAlertPhotoLayout.t1;
                        if (!chatAttachAlertPhotoLayout.t0 && (x52Var = chatAttachAlertPhotoLayout.Q) != null && x52Var.isInited()) {
                            chatAttachAlertPhotoLayout.d0 = false;
                            chatAttachAlertPhotoLayout.Q.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new n52(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = ChatAttachAlertPhotoLayout.t1;
                        if (!chatAttachAlertPhotoLayout.U && (x52Var2 = chatAttachAlertPhotoLayout.Q) != null && x52Var2.isInited() && chatAttachAlertPhotoLayout.c0) {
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
                                ChatAttachAlertPhotoLayout.q0(imageView, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, 0.0f, gl.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, property, -gl.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(t43.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView));
                                animatorSet.start();
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = ChatAttachAlertPhotoLayout.t1;
                        chatAttachAlertPhotoLayout.x.U(null, null);
                        return;
                    default:
                        boolean z7 = ChatAttachAlertPhotoLayout.t1;
                        if (chatAttachAlertPhotoLayout.Q != null) {
                            chatAttachAlertPhotoLayout.l0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.Q.getCameraSessionObject());
                            return;
                        }
                        return;
                }
            }
        });
        o6d o6dVar = new o6d(context);
        this.m0 = o6dVar;
        o6dVar.setVisibility(8);
        o6dVar.setAlpha(0.0f);
        ex0Var.addView(o6dVar, que.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        o6dVar.setDelegate(new a52(this, (byte) 3));
        ?? view = new View(context);
        view.b = new DecelerateInterpolator();
        view.x = new uj7(view, (byte) 29);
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
        view.f = dna.a;
        this.l0 = view;
        ycVar.addView((View) view, que.e(84, 84, 17));
        view.setDelegate(new m52(this, kqbVar, ex0Var));
        view.setFocusable(true);
        view.setContentDescription(sc6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.s0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ycVar.addView(imageView, que.e(48, 48, 21));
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
                        boolean z4 = ChatAttachAlertPhotoLayout.t1;
                        if (!chatAttachAlertPhotoLayout.t0 && (x52Var = chatAttachAlertPhotoLayout.Q) != null && x52Var.isInited()) {
                            chatAttachAlertPhotoLayout.d0 = false;
                            chatAttachAlertPhotoLayout.Q.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new n52(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = ChatAttachAlertPhotoLayout.t1;
                        if (!chatAttachAlertPhotoLayout.U && (x52Var2 = chatAttachAlertPhotoLayout.Q) != null && x52Var2.isInited() && chatAttachAlertPhotoLayout.c0) {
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
                                ChatAttachAlertPhotoLayout.q0(imageView2, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, gl.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -gl.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(t43.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view2, imageView2));
                                animatorSet.start();
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        boolean z6 = ChatAttachAlertPhotoLayout.t1;
                        chatAttachAlertPhotoLayout.x.U(null, null);
                        return;
                    default:
                        boolean z7 = ChatAttachAlertPhotoLayout.t1;
                        if (chatAttachAlertPhotoLayout.Q != null) {
                            chatAttachAlertPhotoLayout.l0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.Q.getCameraSessionObject());
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setContentDescription(sc6.M0(2131754747, null));
        for (int i3 = 0; i3 < 2; i3++) {
            this.T[i3] = new ImageView(context);
            this.T[i3].setScaleType(ImageView.ScaleType.CENTER);
            this.T[i3].setVisibility(4);
            this.k0.addView(this.T[i3], que.e(48, 48, 51));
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
                            boolean z4 = ChatAttachAlertPhotoLayout.t1;
                            if (!chatAttachAlertPhotoLayout.t0 && (x52Var = chatAttachAlertPhotoLayout.Q) != null && x52Var.isInited()) {
                                chatAttachAlertPhotoLayout.d0 = false;
                                chatAttachAlertPhotoLayout.Q.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new n52(chatAttachAlertPhotoLayout, (byte) 0));
                                duration.start();
                                return;
                            }
                            return;
                        case 1:
                            boolean z5 = ChatAttachAlertPhotoLayout.t1;
                            if (!chatAttachAlertPhotoLayout.U && (x52Var2 = chatAttachAlertPhotoLayout.Q) != null && x52Var2.isInited() && chatAttachAlertPhotoLayout.c0) {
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
                                    ChatAttachAlertPhotoLayout.q0(imageView2, nextFlashMode);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    Property property = View.TRANSLATION_Y;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, gl.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -gl.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(t43.f);
                                    animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view2, imageView2));
                                    animatorSet.start();
                                    return;
                                }
                                return;
                            }
                            return;
                        case 2:
                            boolean z6 = ChatAttachAlertPhotoLayout.t1;
                            chatAttachAlertPhotoLayout.x.U(null, null);
                            return;
                        default:
                            boolean z7 = ChatAttachAlertPhotoLayout.t1;
                            if (chatAttachAlertPhotoLayout.Q != null) {
                                chatAttachAlertPhotoLayout.l0(null, false, false);
                                CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.Q.getCameraSessionObject());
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
        textView3.setText(sc6.M0(2131743915, null));
        textView3.setShadowLayer(gl.M(3.33333f), 0.0f, gl.M(0.666f), 1275068416);
        textView3.setPadding(gl.M(6.0f), 0, gl.M(6.0f), 0);
        this.k0.addView(textView3, que.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        o52 o52Var4 = new o52(this, context, kqbVar, (byte) 0);
        this.r = o52Var4;
        o52Var4.setVerticalScrollBarEnabled(true);
        a62 a62Var3 = new a62(this, context, false);
        this.w = a62Var3;
        o52Var4.setAdapter(a62Var3);
        for (int i4 = 0; i4 < 8; i4++) {
            a62Var3.h.add(a62Var3.L());
        }
        o52Var4.setClipToPadding(false);
        o52Var4.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        o52Var4.setItemAnimator(null);
        o52Var4.setLayoutAnimation(null);
        o52Var4.setOverScrollMode(2);
        o52Var4.setVisibility(4);
        o52Var4.setAlpha(0.0f);
        ex0Var.addView(o52Var4, que.c(80.0f, -1));
        zr zrVar = new zr((byte) 3, 0, false);
        this.s = zrVar;
        o52Var4.setLayoutManager(zrVar);
        o52Var4.setOnItemClickListener(new m5((byte) 2));
    }

    public static boolean S() {
        HashMap hashMap = v1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                if (entry.getValue() instanceof rp6) {
                    rp6 rp6Var = (rp6) entry.getValue();
                    if (rp6Var.d() && rp6Var.j()) {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean T() {
        CharSequence charSequence;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = w1;
            if (i >= arrayList.size()) {
                break;
            }
            Object obj = v1.get(arrayList.get(i));
            if (obj instanceof rp6) {
                charSequence = ((rp6) obj).a;
            } else if (obj instanceof vp6) {
                charSequence = ((vp6) obj).I;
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

    public static boolean d0() {
        HashMap hashMap = v1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                if ((entry.getValue() instanceof rp6) && ((rp6) entry.getValue()).d()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int getTopScrollOffset() {
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + gl.M(7.0f) + this.s1;
    }

    public static void q0(ImageView imageView, String str) {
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
                imageView.setContentDescription(sc6.M0(2131754909, null));
                return;
            case 1:
                imageView.setImageResource(2131231199);
                imageView.setContentDescription(sc6.M0(2131754910, null));
                return;
            case 2:
                imageView.setImageResource(2131231198);
                imageView.setContentDescription(sc6.M0(2131754911, null));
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
    public final void A(int i, boolean z) {
        V();
        x52 x52Var = this.Q;
        if (x52Var != null) {
            x52Var.invalidateOutline();
            this.Q.invalidate();
        }
    }

    public final void A0() {
        ArrayList arrayList;
        a62 a62Var;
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
            o52 o52Var = this.F;
            int childCount = o52Var.getChildCount();
            int i2 = 0;
            while (true) {
                arrayList = w1;
                a62Var = this.H;
                hashMap = v1;
                int i3 = -1;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = o52Var.getChildAt(i2);
                if (childAt instanceof ba8) {
                    ba8 ba8Var = (ba8) childAt;
                    int S = RecyclerView.S(childAt);
                    if (a62Var.f && S > this.N0) {
                        S--;
                    }
                    if (a62Var.d && this.U0 == this.V0) {
                        S--;
                    }
                    rp6 c0 = c0(S);
                    if (c0 != null && c0.M) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    ba8Var.setHasSpoiler(z5);
                    if (c0 != null && c0.c()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    ba8Var.setHighQuality(z6);
                    if ((eVar2 instanceof cv1) && s12Var.Q3) {
                        if (c0 != null) {
                            i3 = arrayList.indexOf(Integer.valueOf(c0.C));
                        }
                        if (c0 != null && hashMap.containsKey(Integer.valueOf(c0.C))) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        ba8Var.b(i3, z8, true);
                    } else {
                        if (c0 != null && hashMap.containsKey(Integer.valueOf(c0.C))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        ba8Var.b(-1, z7, true);
                    }
                }
                i2++;
            }
            o52 o52Var2 = this.r;
            int childCount2 = o52Var2.getChildCount();
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = o52Var2.getChildAt(i4);
                if (childAt2 instanceof ba8) {
                    ba8 ba8Var2 = (ba8) childAt2;
                    int S2 = RecyclerView.S(childAt2);
                    if (a62Var.f && S2 > this.N0) {
                        S2--;
                    }
                    if (a62Var.d && this.U0 == this.V0) {
                        S2--;
                    }
                    rp6 c02 = c0(S2);
                    if (c02 != null && c02.M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ba8Var2.setHasSpoiler(z);
                    if (c02 != null && c02.c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ba8Var2.setHighQuality(z2);
                    if ((eVar2 instanceof cv1) && s12Var.Q3) {
                        if (c02 != null) {
                            i = arrayList.indexOf(Integer.valueOf(c02.C));
                        } else {
                            i = -1;
                        }
                        if (c02 != null && hashMap.containsKey(Integer.valueOf(c02.C))) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ba8Var2.b(i, z4, true);
                    } else {
                        if (c02 != null && hashMap.containsKey(Integer.valueOf(c02.C))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ba8Var2.b(-1, z3, true);
                    }
                }
            }
        }
    }

    @Override
    public final void B() {
        ShutterButton shutterButton = this.l0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.R0;
        x52 x52Var = this.Q;
        dna dnaVar = dna.a;
        dna dnaVar2 = dna.b;
        if (!z) {
            if (x52Var != null && shutterButton.getState() == dnaVar2) {
                n0();
                CameraController.getInstance().stopVideoRecording(this.Q.getCameraSession(), false);
                shutterButton.a(dnaVar);
            }
            if (this.c0) {
                a0(false);
            }
            e0(true);
            return;
        }
        if (x52Var != null && shutterButton.getState() == dnaVar2) {
            shutterButton.a(dnaVar);
        }
        this.R0 = false;
    }

    public final void B0(boolean z) {
        boolean z2;
        TextView textView = this.q0;
        if (textView != null) {
            s12 s12Var = this.b;
            byte b = s12Var.N2;
            TextView textView2 = s12Var.g3;
            if (b == 0 && !s12Var.Q2 && !s12Var.B1) {
                HashMap hashMap = v1;
                Iterator it = hashMap.entrySet().iterator();
                int i = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (true) {
                    z2 = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((rp6) ((Map.Entry) it.next()).getValue()).b) {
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
                        textView.setText(sc6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                        if (max != this.N || z) {
                            textView2.setText(sc6.G(max, "MediaSelected", new Object[0]));
                        }
                    } else {
                        textView.setText(sc6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                        if (max != this.N || z) {
                            textView2.setText(sc6.G(max, "VideosSelected", new Object[0]));
                        }
                    }
                } else {
                    textView.setText(sc6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                    if (max != this.N || z) {
                        textView2.setText(sc6.G(max, "PhotosSelected", new Object[0]));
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
    public final void C(int r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.C(int, int):void");
    }

    @Override
    public final void D() {
        s12 s12Var = this.b;
        if (s12Var.isShowing() && !s12Var.J && !PhotoViewer.q0().V0()) {
            U(false);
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
                ((m52) this.l0.getDelegate()).a();
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void H(k12 k12Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.r1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.x.setVisibility(0);
        boolean z = k12Var instanceof i62;
        TextView textView = this.y;
        if (!z) {
            Z();
            textView.setAlpha(1.0f);
        } else {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43.j);
            this.r1 = interpolator;
            interpolator.start();
        }
        this.b.U2.setTitle("");
        this.G.g1(0, 0);
        if (z) {
            this.F.post(new gy1(this, k12Var, (byte) 19));
        }
        V();
        o0();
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
            U(true);
        }
    }

    @Override
    public final void J() {
        this.F.B0(0);
    }

    public final int Q(rp6 rp6Var, int i) {
        boolean z;
        Integer valueOf = Integer.valueOf(rp6Var.C);
        HashMap hashMap = v1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = w1;
        if (containsKey) {
            rp6Var.N = 0L;
            rp6Var.M = false;
            rp6Var.O = null;
            rp6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            B0(false);
            z0();
            if (i >= 0) {
                rp6Var.e();
                this.i1.X(i);
            }
            return indexOf;
        }
        rp6Var.N = getStarsPrice();
        if (getStarsPrice() > 0) {
            z = true;
        } else {
            z = false;
        }
        rp6Var.M = z;
        rp6Var.R = false;
        if (d0()) {
            rp6Var.O = Boolean.valueOf(!S());
        }
        rp6Var.z = Boolean.valueOf(rp6Var.c());
        boolean W = W(true);
        hashMap.put(valueOf, rp6Var);
        arrayList.add(valueOf);
        if (W) {
            A0();
            return -1;
        }
        B0(true);
        return -1;
    }

    public final void R() {
        x52 x52Var = this.Q;
        if (x52Var != null) {
            if (!this.c0) {
                x52Var.setTranslationX(this.V[0]);
            }
            int i = this.L0;
            int M = gl.M(2.0f) + (i << 1);
            if (!this.c0) {
                this.Q.setClipTop((int) this.a0);
                this.Q.setClipBottom((int) this.b0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
                if (layoutParams.height != M || layoutParams.width != i) {
                    layoutParams.width = i;
                    layoutParams.height = M;
                    this.Q.setLayoutParams(layoutParams);
                    gl.d3(new gy1(this, layoutParams, (byte) 20));
                }
            }
        }
    }

    public final void U(boolean z) {
        org.telegram.ui.ActionBar.e eVar;
        boolean z2;
        a62 a62Var;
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
                if (!kha.v0) {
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
                        if (z || kha.L0) {
                            CameraController.getInstance().initCamera(null);
                        }
                        z6 = CameraController.getInstance().isCameraInitied();
                        this.O0 = z6;
                    }
                }
                if ((z4 != z6 || z5 != this.P0) && (a62Var = this.H) != null) {
                    a62Var.f();
                }
                if (!s12Var.P1 && s12Var.isShowing() && this.O0 && ((Paint) s12Var.Z.b).getAlpha() != 0 && !this.c0) {
                    u0();
                }
            }
        }
    }

    public final void V() {
        na9 L;
        float[] fArr;
        int i;
        float f;
        int systemWindowInsetTop;
        if (!PhotoViewer.C0() || PhotoViewer.q0().o5 == null || !PhotoViewer.q0().o5.W) {
            x52 x52Var = this.Q;
            if (x52Var != null) {
                x52Var.invalidateOutline();
            }
            o52 o52Var = this.F;
            na9 L2 = o52Var.L(this.N0 - 1);
            if (L2 != null) {
                L2.a.invalidateOutline();
            }
            if ((!this.H.d || !this.O0 || this.U0 != this.V0) && (L = o52Var.L(0)) != null) {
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
                    systemWindowInsetTop = gl.M(16.0f);
                } else {
                    systemWindowInsetTop = getRootWindowInsets().getSystemWindowInsetTop() + gl.M(2.0f);
                }
                marginLayoutParams.topMargin = systemWindowInsetTop;
            }
            if (!this.O0) {
                return;
            }
            int childCount = o52Var.getChildCount();
            int i2 = 0;
            while (true) {
                fArr = this.V;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = o52Var.getChildAt(i2);
                if (childAt instanceof v98) {
                    if (childAt.isAttachedToWindow()) {
                        float y = getY() + o52Var.getY() + childAt.getY();
                        s12 s12Var = this.b;
                        ViewGroup viewGroup = s12Var.b;
                        r02 r02Var = s12Var.v3;
                        q02 q02Var = s12Var.L2;
                        float y2 = viewGroup.getY() + y;
                        float x = (s12Var.b.getX() + (getX() + (o52Var.getX() + childAt.getX()))) - getRootWindowInsets().getSystemWindowInsetLeft();
                        if (!s12Var.a2) {
                            i = gl.m;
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
                            translationY -= ob1Var2.d() - gl.M(6.0f);
                        }
                        if (childAt.getMeasuredHeight() + y > translationY) {
                            this.b0 = Math.min(-gl.M(5.0f), y - translationY) + childAt.getMeasuredHeight();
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
            fArr[0] = gl.M(-400.0f);
            fArr[1] = 0.0f;
            R();
        }
    }

    public final boolean W(boolean z) {
        if (getStarsPrice() <= 0) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            HashMap hashMap = v1;
            if (hashMap.size() <= 10 - (z ? 1 : 0)) {
                break;
            }
            ArrayList arrayList = w1;
            if (!arrayList.isEmpty()) {
                Object obj = hashMap.get(arrayList.get(0));
                if (!(obj instanceof rp6)) {
                    break;
                }
                Q((rp6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean X(rp6 rp6Var) {
        boolean z = this.x0;
        kqb kqbVar = this.a;
        s12 s12Var = this.b;
        if (!z && rp6Var.b) {
            if (!s12Var.G0()) {
                mqb.x(null, 2131749301, new e31(s12Var.o3, kqbVar), null);
                return true;
            }
        } else if (!this.y0 && !rp6Var.b) {
            if (!s12Var.G0()) {
                mqb.x(null, 2131749305, new e31(s12Var.o3, kqbVar), null);
                return true;
            }
        } else {
            return false;
        }
        return true;
    }

    public final void Y() {
        if (this.Q0) {
            boolean f0 = f0();
            this.Q0 = f0;
            if (!f0) {
                g0();
            }
            this.H.f();
            this.w.f();
        }
    }

    public final void Z() {
        String M0 = sc6.M0(2131751111, null);
        a8 a8Var = this.Z0;
        a8Var.setText(M0);
        a8Var.setAnimatedIcon(2131624134);
        this.b.X2.S(1);
        HashMap hashMap = v1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                ((rp6) entry.getValue()).e();
            }
            hashMap.clear();
            w1.clear();
        }
        ArrayList arrayList = u1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                rp6 rp6Var = (rp6) arrayList.get(i);
                new File(rp6Var.I).delete();
                if (rp6Var.h != null) {
                    new File(rp6Var.h).delete();
                }
                if (rp6Var.c != null) {
                    new File(rp6Var.c).delete();
                }
            }
            arrayList.clear();
        }
        this.H.f();
        this.w.f();
    }

    @Override
    public final void a(Editable editable) {
        rp6 rp6Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = w1;
            if (i < arrayList.size()) {
                if (i == 0) {
                    Object obj = arrayList.get(i);
                    HashMap hashMap = v1;
                    Object obj2 = hashMap.get(obj);
                    if (obj2 instanceof rp6) {
                        rp6 clone = ((rp6) obj2).clone();
                        CharSequence[] charSequenceArr = {editable};
                        clone.n = ot6.d0(pdc.t0).Y(charSequenceArr, false, true);
                        clone.a = charSequenceArr[0];
                        rp6Var = clone;
                    } else {
                        boolean z = obj2 instanceof vp6;
                        rp6Var = obj2;
                        if (z) {
                            vp6 clone2 = ((vp6) obj2).clone();
                            CharSequence[] charSequenceArr2 = {editable};
                            clone2.n = ot6.d0(pdc.t0).Y(charSequenceArr2, false, true);
                            clone2.I = charSequenceArr2[0];
                            rp6Var = clone2;
                        }
                    }
                    hashMap.put(obj, rp6Var);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void a0(boolean z) {
        boolean z2;
        x52 x52Var;
        if (!this.t0 && this.Q != null) {
            int i = this.L0;
            int[] iArr = this.g0;
            iArr[1] = i;
            iArr[2] = gl.M(2.0f) + (i << 1);
            Runnable runnable = this.o0;
            if (runnable != null) {
                gl.r(runnable);
                this.o0 = null;
            }
            if (gl.B(pqb.v0(pqb.a7, this.a)) > 0.721d) {
                z2 = true;
            } else {
                z2 = false;
            }
            gl.j3(this.b, z2);
            TextView textView = this.q0;
            o52 o52Var = this.r;
            yc ycVar = this.k0;
            o52 o52Var2 = this.F;
            ImageView[] imageViewArr = this.T;
            o6d o6dVar = this.m0;
            if (z) {
                this.m1 = this.Q.getTranslationY();
                this.e0 = true;
                if (o52Var2 != null) {
                    o52Var2.invalidate();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(ycVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(o6dVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(o52Var, property, 0.0f));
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
                this.g1.d();
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayList);
                animatorSet.setDuration(220L);
                animatorSet.setInterpolator(t43.f);
                animatorSet.addListener(new n52(this, (byte) 3));
                animatorSet.start();
            } else {
                this.l1 = false;
                setAlertKeepScreenOn(false);
                setCameraOpenProgress(0.0f);
                iArr[0] = 0;
                setCameraOpenProgress(0.0f);
                ycVar.setAlpha(0.0f);
                ycVar.setVisibility(8);
                o6dVar.setAlpha(0.0f);
                o6dVar.setTag(null);
                o6dVar.setVisibility(8);
                o52Var.setAlpha(0.0f);
                textView.setAlpha(0.0f);
                o52Var.setVisibility(8);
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
                if (o52Var2 != null) {
                    o52Var2.invalidate();
                }
            }
            x52 x52Var3 = this.Q;
            if (x52Var3 != null) {
                x52Var3.setImportantForAccessibility(0);
            }
            o52Var2.setImportantForAccessibility(0);
            if (!l96.e(360928) && (x52Var = this.Q) != null) {
                x52Var.showTexture(false, z);
            }
        }
    }

    @Override
    public final boolean b() {
        return !this.c0;
    }

    public final ba8 b0(int i) {
        o52 o52Var = this.F;
        int childCount = o52Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = o52Var.getChildAt(i2);
            if (childAt.getTop() < o52Var.getMeasuredHeight() - this.b.U0() && (childAt instanceof ba8)) {
                ba8 ba8Var = (ba8) childAt;
                if (ba8Var.getImageView().getTag() != null && ((Integer) ba8Var.getImageView().getTag()).intValue() == i) {
                    return ba8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean c() {
        for (Map.Entry entry : v1.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof rp6) {
                if (((rp6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof vp6) && ((vp6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final rp6 c0(int i) {
        if (i >= 0) {
            ArrayList arrayList = u1;
            int size = arrayList.size();
            if (i < size) {
                return (rp6) arrayList.get(i);
            }
            int i2 = i - size;
            hp6 hp6Var = this.U0;
            if (hp6Var != null && i2 < hp6Var.e.size()) {
                return (rp6) this.U0.e.get(i2);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void d() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z = this.f1;
        if (z) {
            i = pqb.Yg;
        } else {
            i = pqb.j5;
        }
        int i5 = pqb.c7;
        kqb kqbVar = this.a;
        this.I.setTextColor(pqb.v0(i5, kqbVar));
        int i6 = pqb.A5;
        o52 o52Var = this.F;
        nrb.H(o52Var, i6, kqbVar);
        o52Var.L(0);
        nrb.X(this.y, i, kqbVar);
        if (z) {
            i2 = pqb.Yg;
        } else {
            i2 = pqb.E8;
        }
        int v0 = pqb.v0(i2, kqbVar);
        s52 s52Var = this.x;
        s52Var.O(v0, false);
        if (z) {
            i3 = pqb.Yg;
        } else {
            i3 = pqb.E8;
        }
        s52Var.O(pqb.v0(i3, kqbVar), true);
        if (z) {
            i4 = pqb.ah;
        } else {
            i4 = pqb.G8;
        }
        s52Var.I(pqb.v0(i4, kqbVar));
        pqb.A1(pqb.v0(i, kqbVar), this.E);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hp6 hp6Var;
        s12 s12Var;
        if (i == ep7.r2) {
            a62 a62Var = this.H;
            if (a62Var != null) {
                if (s0()) {
                    hp6Var = MediaController.a2;
                    this.V0 = hp6Var;
                } else {
                    hp6Var = MediaController.b2;
                    this.V0 = hp6Var;
                }
                if (this.U0 != null && ((s12Var = this.b) == null || !s12Var.A1)) {
                    if (s0()) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= MediaController.c2.size()) {
                                break;
                            }
                            hp6 hp6Var2 = (hp6) MediaController.c2.get(i3);
                            int i4 = hp6Var2.a;
                            hp6 hp6Var3 = this.U0;
                            if (i4 == hp6Var3.a && hp6Var2.b == hp6Var3.b) {
                                this.U0 = hp6Var2;
                                break;
                            }
                            i3++;
                        }
                    }
                } else {
                    this.U0 = hp6Var;
                }
                this.Y0 = false;
                this.I.c();
                a62Var.f();
                this.w.f();
                ArrayList arrayList = w1;
                if (!arrayList.isEmpty() && this.V0 != null) {
                    int size = arrayList.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        Integer num = (Integer) arrayList.get(i5);
                        HashMap hashMap = v1;
                        Object obj = hashMap.get(num);
                        rp6 rp6Var = (rp6) this.V0.f.get(num.intValue());
                        if (rp6Var != null) {
                            if (obj instanceof rp6) {
                                rp6Var.g((rp6) obj);
                            }
                            hashMap.put(num, rp6Var);
                        }
                    }
                }
                x0();
            }
        } else if (i == ep7.o4) {
            U(false);
        }
    }

    public final void e0(boolean z) {
        if (this.O0 && this.Q != null) {
            p0();
            this.R.i();
            this.Q.destroy(z, null);
            AnimatorSet animatorSet = this.P;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.P = null;
            }
            gl.e3(new e52(this, (byte) 0), 300L);
            this.d0 = false;
        }
    }

    public final boolean f0() {
        Activity X = gl.X(getContext());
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

    public final void g0() {
        hp6 hp6Var;
        if (s0()) {
            hp6Var = MediaController.a2;
        } else {
            hp6Var = MediaController.b2;
        }
        if (hp6Var == null) {
            MediaController.R(0);
        }
    }

    public ArrayList<Object> getAllPhotosArray() {
        hp6 hp6Var = this.U0;
        ArrayList<Object> arrayList = u1;
        if (hp6Var != null) {
            if (!arrayList.isEmpty()) {
                ArrayList<Object> arrayList2 = new ArrayList<>(arrayList.size() + this.U0.e.size());
                arrayList2.addAll(arrayList);
                arrayList2.addAll(this.U0.e);
                return arrayList2;
            }
            return this.U0.e;
        } else if (!arrayList.isEmpty()) {
            return arrayList;
        } else {
            return new ArrayList<>(0);
        }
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
        o52 o52Var = this.F;
        int childCount = o52Var.getChildCount();
        k34 k34Var = this.I;
        if (childCount <= 0) {
            o52Var.setTopGlowOffset(o52Var.getPaddingTop());
            k34Var.setTranslationY(0.0f);
            return Integer.MAX_VALUE;
        }
        View childAt = o52Var.getChildAt(0);
        v89 v89Var = (v89) o52Var.H(childAt);
        int top = childAt.getTop() - this.s1;
        int M = gl.M(7.0f);
        if (top < gl.M(7.0f) || v89Var == null || v89Var.b() != 0) {
            top = M;
        }
        k34Var.setTranslationY(((((getMeasuredHeight() - top) - gl.M(50.0f)) - k34Var.getMeasuredHeight()) / 2.0f) + top);
        o52Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return gl.M(56.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.F.getPaddingTop();
    }

    @Override
    public int getSelectedItemsCount() {
        return w1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return v1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : v1.values()) {
            if (obj instanceof rp6) {
                rp6 rp6Var = (rp6) obj;
                if (!rp6Var.b && rp6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : v1.values()) {
            if (obj instanceof rp6) {
                rp6 rp6Var = (rp6) obj;
                if (rp6Var.c() && !rp6Var.b && rp6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public ArrayList<Object> getSelectedPhotosOrder() {
        return w1;
    }

    public long getStarsPrice() {
        Iterator it = v1.entrySet().iterator();
        if (it.hasNext()) {
            return ((rp6) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    public final int h0() {
        s12 s12Var = this.b;
        org.telegram.ui.ActionBar.e eVar = s12Var.Z1;
        if ((eVar instanceof cv1) && ((cv1) eVar).g4 == 5) {
            return eVar.getMessagesController().l4.q0.f() - ((cv1) s12Var.Z1).M6.size();
        }
        return Integer.MAX_VALUE;
    }

    public final void i0(int r13, android.content.Intent r14, java.lang.String r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.i0(int, android.content.Intent, java.lang.String):void");
    }

    @Override
    public final int j() {
        return 1;
    }

    public final void j0(boolean z) {
        x52 x52Var;
        x52 x52Var2 = this.Q;
        if (x52Var2 != null && this.P == null) {
            s12 s12Var = this.b;
            if (!s12Var.J) {
                x52Var2.initTexture();
                boolean s0 = s0();
                int i = 0;
                TextView textView = this.r0;
                if (s0) {
                    textView.setVisibility(0);
                } else {
                    textView.setVisibility(8);
                }
                boolean isEmpty = u1.isEmpty();
                TextView textView2 = this.q0;
                o52 o52Var = this.r;
                if (isEmpty) {
                    textView2.setVisibility(4);
                    o52Var.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    o52Var.setVisibility(0);
                }
                if (s12Var.V0().w && isFocusable()) {
                    s12Var.V0().d();
                }
                o6d o6dVar = this.m0;
                o6dVar.setVisibility(0);
                o6dVar.setAlpha(0.0f);
                yc ycVar = this.k0;
                ycVar.setVisibility(0);
                ycVar.setTag(null);
                int[] iArr = this.g0;
                iArr[0] = 0;
                int i2 = this.L0;
                iArr[1] = i2;
                iArr[2] = gl.M(2.0f) + (i2 << 1);
                this.m1 = 0.0f;
                this.l1 = true;
                x52 x52Var3 = this.Q;
                if (x52Var3 != null) {
                    x52Var3.setFpsLimit(-1);
                }
                gl.u1(this);
                gl.j3(s12Var, false);
                setAlertKeepScreenOn(true);
                o52 o52Var2 = this.F;
                ImageView[] imageViewArr = this.T;
                if (z) {
                    setCameraOpenProgress(0.0f);
                    this.e0 = true;
                    if (o52Var2 != null) {
                        o52Var2.invalidate();
                    }
                    this.g1.d();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(ycVar, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(o52Var, property, 1.0f));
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
                    animatorSet.setInterpolator(t43.f);
                    animatorSet.addListener(new n52(this, (byte) 2));
                    animatorSet.start();
                } else {
                    setCameraOpenProgress(1.0f);
                    ycVar.setAlpha(1.0f);
                    textView2.setAlpha(1.0f);
                    o52Var.setAlpha(1.0f);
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
                    s12Var.W3.V();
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
                o52Var2.setImportantForAccessibility(4);
                o52Var2.invalidate();
                if (!l96.e(360928) && (x52Var = this.Q) != null && x52Var.isInited()) {
                    this.Q.showTexture(true, z);
                }
            }
        }
    }

    public final void k0() {
        if (kha.v0) {
            j0(true);
            return;
        }
        s12 s12Var = this.b;
        q12 q12Var = s12Var.W3;
        if (q12Var != null) {
            q12Var.z0(0, false, true, 0, 0, 0L, s12Var.b1(), false, 0L);
        }
    }

    @Override
    public final void l() {
        V();
        invalidate();
    }

    public final void l0(rp6 rp6Var, boolean z, boolean z2) {
        int i;
        cv1 cv1Var;
        cv1 cv1Var2;
        ArrayList<Object> arrayList;
        int i2;
        ArrayList arrayList2 = u1;
        s12 s12Var = this.b;
        if (rp6Var != null) {
            int i3 = rp6Var.C;
            arrayList2.add(rp6Var);
            v1.put(Integer.valueOf(i3), rp6Var);
            w1.add(Integer.valueOf(i3));
            s12Var.G1(0);
            this.H.f();
            this.w.f();
            if (!z2 && arrayList2.size() > 1) {
                B0(false);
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
                PhotoViewer.q0().T1(eVar.getParentActivity(), null, this.a);
                PhotoViewer.q0().U1(s12Var);
                PhotoViewer q0 = PhotoViewer.q0();
                int i4 = s12Var.P3;
                boolean z3 = s12Var.Q3;
                q0.h = i4;
                q0.n = z3;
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
                    arrayList = getAllPhotosArray();
                    i2 = arrayList2.size() - 1;
                } else {
                    arrayList = new ArrayList<>();
                    arrayList.add(rp6Var);
                    i2 = 0;
                }
                ArrayList<Object> arrayList3 = arrayList;
                wo5 wo5Var = s12Var.K1;
                if (wo5Var != null && rp6Var != null) {
                    wo5Var.e = rp6Var.b;
                }
                PhotoViewer.q0().o1(arrayList3, i2, i5, false, new p52(this, z), cv1Var2);
                PhotoViewer.q0().G1(s12Var.K1);
                if (s12Var.A1) {
                    PhotoViewer.q0().U(null, null, false, s12Var.D1);
                    PhotoViewer.q0().u1();
                }
            }
        }
    }

    @Override
    public final void m(float f) {
        this.X0 = f;
        V();
        x52 x52Var = this.Q;
        if (x52Var != null) {
            x52Var.invalidateOutline();
            this.Q.invalidate();
        }
        invalidate();
    }

    public final void m0() {
        try {
            if (this.Q != null) {
                CameraController.getInstance().stopPreview(this.Q.getCameraSessionObject());
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void n0() {
        if (this.b.P1) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.T[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(t43.f).start();
        }
        ViewPropertyAnimator duration = this.s0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        t43 t43Var = t43.f;
        duration.setInterpolator(t43Var).start();
        this.r0.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43Var).start();
        gl.S3(this.S, false);
        gl.r(this.i0);
        this.i0 = null;
        gl.L3(gl.X(getContext()));
    }

    @Override
    public final boolean o(MotionEvent motionEvent) {
        int[] iArr;
        x52 x52Var;
        if (!this.e0) {
            if (this.c0 && motionEvent != null) {
                boolean z = this.H0;
                o6d o6dVar = this.m0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.F0;
                    o6dVar.getHitRect(rect);
                    if (o6dVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    o52 o52Var = this.r;
                    TextView textView = this.q0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.T;
                    yc ycVar = this.k0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.D0 && motionEvent.getPointerCount() == 2 && !this.J0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (!this.E0) {
                                if (Math.abs(hypot - this.B0) >= gl.a1(false, 0.4f)) {
                                    this.B0 = hypot;
                                    this.E0 = true;
                                    return true;
                                }
                            } else if (this.Q != null) {
                                this.B0 = hypot;
                                float M = this.C0 + ((hypot - this.B0) / gl.M(100.0f));
                                this.C0 = M;
                                if (M < 0.0f) {
                                    this.C0 = 0.0f;
                                    f = 0.0f;
                                } else if (M > 1.0f) {
                                    this.C0 = 1.0f;
                                } else {
                                    f = M;
                                }
                                o6dVar.b(false, f);
                                this.b.b.invalidate();
                                this.Q.setZoom(this.C0);
                                w0(true);
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f2 = y - this.G0;
                            if (this.I0) {
                                if (Math.abs(f2) > gl.a1(false, 0.4f)) {
                                    this.I0 = false;
                                    this.J0 = true;
                                    return true;
                                }
                            } else if (this.J0 && (x52Var = this.Q) != null) {
                                x52Var.setTranslationY(x52Var.getTranslationY() + f2);
                                this.G0 = y;
                                o6dVar.setTag(null);
                                Runnable runnable = this.o0;
                                if (runnable != null) {
                                    gl.r(runnable);
                                    this.o0 = null;
                                }
                                if (ycVar.getTag() == null) {
                                    ycVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(ycVar, property, 0.0f), ObjectAnimator.ofFloat(o6dVar, property, 0.0f), ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 0.0f), ObjectAnimator.ofFloat(o52Var, property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(t43.f);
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
                                    a0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.Q, View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(ycVar, property, 1.0f), ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(o52Var, property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.j0);
                                animatorSet2.start();
                                ycVar.setTag(null);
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
            U(false);
            if (this.Q != null) {
                CameraController.getInstance().startPreview(this.Q.getCameraSessionObject());
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.T0 != i5) {
            this.T0 = i5;
            a62 a62Var = this.H;
            if (a62Var != null) {
                a62Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        V();
    }

    @Override
    public final void p() {
        ep7.e().n(this, ep7.o4);
        ep7.e().n(this, ep7.r2);
    }

    public final void p0() {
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
    public final boolean q() {
        if (this.e0) {
            return true;
        }
        if (this.c0) {
            a0(true);
            return true;
        }
        e0(true);
        return false;
    }

    @Override
    public final void r(int i) {
        boolean z;
        if (i != 0 && i != 2) {
            z = true;
        } else {
            z = false;
        }
        e0(z);
    }

    public final void r0(int i, final boolean z) {
        PhotoViewer q0 = PhotoViewer.q0();
        if (i == -1) {
            i = q0.O4;
        }
        ArrayList arrayList = q0.f7;
        if (arrayList != null && !arrayList.isEmpty() && i < arrayList.size() && (arrayList.get(i) instanceof rp6) && ((rp6) arrayList.get(i)).M) {
            final rp6 rp6Var = (rp6) arrayList.get(i);
            this.F.N(new yt2() {
                @Override
                public final void accept(Object obj) {
                    View view = (View) obj;
                    boolean z2 = ChatAttachAlertPhotoLayout.t1;
                    if (view instanceof ba8) {
                        ba8 ba8Var = (ba8) view;
                        if (ba8Var.getPhotoEntry() == rp6Var) {
                            ba8Var.c(z, Float.valueOf(250.0f));
                            long starsPrice = ChatAttachAlertPhotoLayout.this.getStarsPrice();
                            boolean z3 = true;
                            if (ChatAttachAlertPhotoLayout.v1.size() <= 1) {
                                z3 = false;
                            }
                            ba8Var.f(starsPrice, z3);
                        }
                    }
                }
            });
        }
    }

    @Override
    public final void requestLayout() {
        if (this.S0) {
            return;
        }
        super.requestLayout();
    }

    public final boolean s0() {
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
        int i3 = gl.q.x;
        s12 s12Var = this.b;
        float width = s12Var.c.getWidth();
        float height = s12Var.c.getHeight();
        float[] fArr = this.V;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.m1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
        float textureHeight = this.Q.getTextureHeight(f2, f3) / this.Q.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.l1;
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
            this.n1 = f12 - this.Q.getTranslationY();
            this.o1 = (height * f) + (((f5 + f3) * f9) - this.Q.getTranslationY());
            this.q1 = f11 - this.Q.getTranslationX();
            this.p1 = (width * f) + (((f4 + f2) * f9) - this.Q.getTranslationX());
        } else {
            i = (int) f2;
            i2 = (int) f3;
            x52Var.getTextureView().setScaleX(1.0f);
            this.Q.getTextureView().setScaleY(1.0f);
            this.n1 = 0.0f;
            this.o1 = height;
            this.q1 = 0.0f;
            this.p1 = width;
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
        HashMap hashMap = v1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                rp6 rp6Var = (rp6) entry.getValue();
                rp6Var.N = j;
                if (j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                rp6Var.M = z;
                rp6Var.R = false;
            }
        }
        E(getSelectedItemsCount());
        if (W(false)) {
            A0();
        }
    }

    @Override
    public void setTranslationY(float f) {
        s12 s12Var = this.b;
        if (s12Var.B0 == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            o52 o52Var = this.F;
            int childCount = o52Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = o52Var.getChildAt(i);
                if (childAt instanceof ba8) {
                    ba8 ba8Var = (ba8) childAt;
                    float f3 = 1.0f + f2;
                    ba8Var.getCheckBox().setScaleX(f3);
                    ba8Var.getCheckBox().setScaleY(f3);
                }
            }
        }
        super.setTranslationY(f);
        s12Var.b.invalidate();
        invalidate();
    }

    public final void t0(qb0 qb0Var, TLRPC.VideoSize videoSize, long j) {
        boolean z;
        s12 s12Var = this.b;
        ob0 ob0Var = new ob0(s12Var.O1, s12Var.K1);
        wo5 wo5Var = s12Var.K1;
        if (wo5Var != null && wo5Var.c == 2) {
            z = false;
        } else {
            z = true;
        }
        ob0Var.R = z;
        s12Var.Z1.presentFragment(ob0Var);
        if (qb0Var != null) {
            ob0Var.o0(qb0Var);
        }
        if (videoSize != null) {
            ob0Var.p0(videoSize);
        }
        if (j != 0) {
            ob0Var.n0(j);
        }
        ob0Var.J = new i01(this, ob0Var, (byte) 25);
    }

    @Override
    public final void u() {
        x52 x52Var = this.Q;
        if (x52Var != null) {
            x52Var.setVisibility(8);
        }
        for (Map.Entry entry : v1.entrySet()) {
            if (entry.getValue() instanceof rp6) {
                ((rp6) entry.getValue()).getClass();
            }
        }
        this.H.f();
    }

    public final void u0() {
        boolean z;
        boolean z2;
        float f;
        s12 s12Var = this.b;
        if (!s12Var.c4 && this.w0 && CameraView.isCameraAllowed()) {
            if (this.Q == null) {
                boolean z3 = !l96.e(360928);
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
                if ((eVar instanceof cv1) && ((cv1) eVar).y()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                x52Var.setRecordFile(gl.t0(z2));
                this.Q.setFocusable(true);
                this.Q.setFpsLimit(30);
                this.Q.setOutlineProvider(new dl0(this, (byte) 4));
                this.Q.setClipToOutline(true);
                this.Q.setContentDescription(sc6.M0(2131754847, null));
                ex0 ex0Var = s12Var.c;
                x52 x52Var2 = this.Q;
                int i = this.L0;
                ex0Var.addView(x52Var2, 1, new FrameLayout.LayoutParams(i, i));
                this.Q.setDelegate(new q52(this));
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
                    V();
                }
                o52 o52Var = this.F;
                if (o52Var != null) {
                    o52Var.invalidate();
                }
                invalidate();
            }
            o6d o6dVar = this.m0;
            if (o6dVar != null) {
                o6dVar.b(false, 0.0f);
                this.C0 = 0.0f;
            }
            if (!this.c0) {
                this.Q.setTranslationX(this.V[0]);
            }
        }
    }

    @Override
    public final void v() {
        this.O = true;
        o52 o52Var = this.F;
        int childCount = o52Var.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            } else if (o52Var.getChildAt(i) instanceof v98) {
                p0();
                break;
            } else {
                this.R.i();
                i++;
            }
        }
        ViewPropertyAnimator viewPropertyAnimator = this.r1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator withEndAction = this.y.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43.j).withEndAction(new e52(this, (byte) 1));
        this.r1 = withEndAction;
        withEndAction.start();
        m0();
    }

    @Override
    public final void w(float f) {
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

    public final void w0(boolean z) {
        Integer num;
        float f;
        o6d o6dVar = this.m0;
        if (o6dVar.getTag() != null && z) {
            Runnable runnable = this.o0;
            if (runnable != null) {
                gl.r(runnable);
            }
            e52 e52Var = new e52(this, (byte) 2);
            this.o0 = e52Var;
            gl.e3(e52Var, 2000L);
        } else if (o6dVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.n0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            o6dVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.n0 = animatorSet2;
            animatorSet2.setDuration(180L);
            AnimatorSet animatorSet3 = this.n0;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(o6dVar, View.ALPHA, f));
            this.n0.addListener(new n52(this, (byte) 1));
            this.n0.start();
            if (z) {
                e52 e52Var2 = new e52(this, (byte) 3);
                this.o0 = e52Var2;
                gl.e3(e52Var2, 2000L);
            }
        }
    }

    @Override
    public final void x(int i) {
        TLRPC.Chat T0;
        boolean z;
        boolean z2;
        boolean z3 = true;
        s12 s12Var = this.b;
        if (i == 8) {
            s12Var.r1(!s12Var.W1, true);
            this.e1.a(!s12Var.W1, true);
        } else if ((i == 0 || i == 1) && s12Var.P3 > 0 && w1.size() > 1 && (T0 = s12Var.T0()) != null && !fd2.N(T0) && T0.slowmode_enabled) {
            ij.L(getContext(), sc6.M0(2131745030, null), sc6.M0(2131745022, null), null, null, this.a).o();
        } else {
            kqb kqbVar = this.a;
            HashMap hashMap = v1;
            if (i == 0) {
                y57 y57Var = s12Var.E3;
                org.telegram.ui.ActionBar.e eVar = s12Var.Z1;
                if (y57Var == null && (eVar instanceof cv1) && ((cv1) eVar).W7()) {
                    ij.J(getContext(), ((cv1) eVar).a(), new a52(this, (byte) 0), kqbVar);
                } else {
                    ij.X(s12Var.G3, s12Var.W0(), s12Var.S0() + hashMap.size(), new gfc(this) {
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
                                    boolean z4 = ChatAttachAlertPhotoLayout.t1;
                                    s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                                    s12Var2.F0();
                                    s12Var2.W3.z0(7, false, true, 0, 0, 0L, s12Var2.b1(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.t1;
                                    s12 s12Var3 = chatAttachAlertPhotoLayout.b;
                                    s12Var3.F0();
                                    s12Var3.W3.z0(4, true, true, 0, 0, 0L, s12Var3.b1(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else if (i == 1) {
                y57 y57Var2 = s12Var.E3;
                org.telegram.ui.ActionBar.e eVar2 = s12Var.Z1;
                if (y57Var2 == null && (eVar2 instanceof cv1) && ((cv1) eVar2).W7()) {
                    ij.J(getContext(), ((cv1) eVar2).a(), new a52(this, (byte) 1), kqbVar);
                } else {
                    ij.X(s12Var.G3, s12Var.W0(), s12Var.S0() + hashMap.size(), new gfc(this) {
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
                                    boolean z4 = ChatAttachAlertPhotoLayout.t1;
                                    s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                                    s12Var2.F0();
                                    s12Var2.W3.z0(7, false, true, 0, 0, 0L, s12Var2.b1(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.t1;
                                    s12 s12Var3 = chatAttachAlertPhotoLayout.b;
                                    s12Var3.F0();
                                    s12Var3.W3.z0(4, true, true, 0, 0, 0L, s12Var3.b1(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else {
                a62 a62Var = this.H;
                o52 o52Var = this.F;
                if (i == 3) {
                    i62 i62Var = s12Var.k2;
                    if (i62Var != null) {
                        i62Var.O();
                    }
                    Iterator it = hashMap.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((rp6) ((Map.Entry) it.next()).getValue()).M) {
                                z2 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                    final boolean z4 = !z2;
                    gl.e3(new Runnable(this) {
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
                                    boolean z6 = ChatAttachAlertPhotoLayout.t1;
                                    s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                                    a8 a8Var = chatAttachAlertPhotoLayout.Z0;
                                    if (z5) {
                                        i2 = 2131751387;
                                    } else {
                                        i2 = 2131751111;
                                    }
                                    a8Var.setText(sc6.M0(i2, null));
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
                                    boolean z7 = ChatAttachAlertPhotoLayout.t1;
                                    a8 a8Var2 = chatAttachAlertPhotoLayout.b1;
                                    if (z5) {
                                        i3 = 2131745340;
                                    } else {
                                        i3 = 2131745341;
                                    }
                                    a8Var2.setText(sc6.M0(i3, null));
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
                        if (entry.getValue() instanceof rp6) {
                            rp6 rp6Var = (rp6) entry.getValue();
                            rp6Var.M = z4;
                            rp6Var.R = false;
                            arrayList.add(Integer.valueOf(rp6Var.C));
                        }
                    }
                    o52Var.N(new d52((byte) 0, arrayList, z4));
                    if (s12Var.v2 != this) {
                        a62Var.f();
                    }
                    i62 i62Var2 = s12Var.k2;
                    if (i62Var2 != null) {
                        i62Var2.w.invalidate();
                    }
                } else if (i == 2) {
                    i62 i62Var3 = s12Var.k2;
                    if (i62Var3 != null) {
                        i62Var3.O();
                    }
                    Iterator it2 = hashMap.entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((rp6) ((Map.Entry) it2.next()).getValue()).c()) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    final boolean z5 = !z;
                    gl.e3(new Runnable(this) {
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
                                    boolean z6 = ChatAttachAlertPhotoLayout.t1;
                                    s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                                    a8 a8Var = chatAttachAlertPhotoLayout.Z0;
                                    if (z52) {
                                        i2 = 2131751387;
                                    } else {
                                        i2 = 2131751111;
                                    }
                                    a8Var.setText(sc6.M0(i2, null));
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
                                    boolean z7 = ChatAttachAlertPhotoLayout.t1;
                                    a8 a8Var2 = chatAttachAlertPhotoLayout.b1;
                                    if (z52) {
                                        i3 = 2131745340;
                                    } else {
                                        i3 = 2131745341;
                                    }
                                    a8Var2.setText(sc6.M0(i3, null));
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
                        if (entry2.getValue() instanceof rp6) {
                            rp6 rp6Var2 = (rp6) entry2.getValue();
                            rp6Var2.z = Boolean.valueOf(z5);
                            rp6Var2.R = false;
                            arrayList2.add(Integer.valueOf(rp6Var2.C));
                        }
                    }
                    o52Var.N(new d52((byte) 1, arrayList2, z5));
                    if (s12Var.v2 != this) {
                        a62Var.f();
                    }
                    i62 i62Var4 = s12Var.k2;
                    if (i62Var4 != null) {
                        i62Var4.w.invalidate();
                    }
                } else if (i == 4) {
                    try {
                        if (s0()) {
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
                        yc4.g(e, true);
                    }
                } else if (i == 7) {
                    if (s12Var.v2 == s12Var.k2) {
                        z3 = false;
                    }
                    s12Var.K1(z3);
                } else if (i == 9) {
                    b2b.j1(getContext(), getStarsPrice(), true, new defpackage.c(this, (byte) 28), this.a);
                } else if (i >= 10) {
                    hp6 hp6Var = (hp6) this.W0.get(i - 10);
                    this.U0 = hp6Var;
                    hp6 hp6Var2 = this.V0;
                    TextView textView = this.y;
                    if (hp6Var == hp6Var2) {
                        textView.setText(sc6.M0(2131752195, null));
                    } else {
                        textView.setText(hp6Var.c);
                    }
                    a62Var.f();
                    this.w.f();
                    this.G.g1(0, -(o52Var.getPaddingTop() - getTopScrollOffset()));
                }
            }
        }
    }

    public final void x0() {
        ArrayList arrayList;
        s52 s52Var = this.x;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = s52Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.w0) {
            if (s0()) {
                arrayList = MediaController.c2;
            } else {
                arrayList = MediaController.d2;
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            this.W0 = arrayList2;
            Collections.sort(arrayList2, new i52(arrayList, (byte) 0));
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
            hp6 hp6Var = (hp6) this.W0.get(i);
            kc kcVar = new kc(getContext(), hp6Var.d, hp6Var.c, hp6Var.e.size(), this.a);
            s52Var.getPopupLayout().addView(kcVar);
            kcVar.setOnClickListener(new w0(this, i + 10, (byte) 4));
        }
    }

    @Override
    public final void y() {
        boolean z;
        s12 s12Var = this.b;
        if (s12Var != null && (s12Var.Z1 instanceof cv1)) {
            z = true;
        } else {
            z = false;
        }
        U(z);
    }

    public final void y0() {
        o52 o52Var = this.F;
        if (o52Var != null) {
            for (int i = 0; i < o52Var.getChildCount(); i++) {
                View childAt = o52Var.getChildAt(i);
                if (childAt instanceof ba8) {
                    ((ba8) childAt).a.invalidate();
                }
            }
        }
    }

    public final void z0() {
        ArrayList arrayList;
        if (this.b.Z1 instanceof cv1) {
            o52 o52Var = this.F;
            int childCount = o52Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = w1;
                if (i >= childCount) {
                    break;
                }
                View childAt = o52Var.getChildAt(i);
                if (childAt instanceof ba8) {
                    ba8 ba8Var = (ba8) childAt;
                    rp6 c0 = c0(((Integer) ba8Var.getTag()).intValue());
                    if (c0 != null) {
                        ba8Var.setNum(arrayList.indexOf(Integer.valueOf(c0.C)));
                    }
                }
                i++;
            }
            o52 o52Var2 = this.r;
            int childCount2 = o52Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = o52Var2.getChildAt(i2);
                if (childAt2 instanceof ba8) {
                    ba8 ba8Var2 = (ba8) childAt2;
                    rp6 c02 = c0(((Integer) ba8Var2.getTag()).intValue());
                    if (c02 != null) {
                        ba8Var2.setNum(arrayList.indexOf(Integer.valueOf(c02.C)));
                    }
                }
            }
        }
    }
}
