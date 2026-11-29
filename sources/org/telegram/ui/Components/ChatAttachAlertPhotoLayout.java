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
public class ChatAttachAlertPhotoLayout extends g22 implements kp7 {
    public static boolean x1;
    public boolean A0;
    public float B0;
    public float C0;
    public boolean D0;
    public final Drawable E;
    public boolean E0;
    public final j62 F;
    public final Rect F0;
    public final as0 G;
    public float G0;
    public final x62 H;
    public boolean H0;
    public final g44 I;
    public boolean I0;
    public final bb9 J;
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
    public t62 Q;
    public boolean Q0;
    public final u62 R;
    public boolean R0;
    public final r62 S;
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
    public final a62 Z0;
    public float a0;
    public final v62 a1;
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
    public g62 i0;
    public final s77 i1;
    public final DecelerateInterpolator j0;
    public final boolean j1;
    public final zd k0;
    public final qo k1;
    public final ShutterButton l0;
    public boolean l1;
    public final a7d m0;
    public final m62 m1;
    public final boolean n;
    public AnimatorSet n0;
    public final bi n1;
    public Runnable o0;
    public lq6 o1;
    public Boolean p0;
    public boolean p1;
    public final TextView q0;
    public float q1;
    public final j62 r;
    public final TextView r0;
    public float r1;
    public final zs s;
    public final ImageView s0;
    public float s1;
    public boolean t0;
    public float t1;
    public boolean u0;
    public float u1;
    public boolean v0;
    public ViewPropertyAnimator v1;
    public final x62 w;
    public boolean w0;
    public int w1;
    public final o62 x;
    public boolean x0;
    public final TextView y;
    public boolean y0;
    public boolean z0;
    public static final ArrayList y1 = new ArrayList();
    public static final HashMap z1 = new HashMap();
    public static final ArrayList A1 = new ArrayList();
    public static int B1 = -1;
    public static final ci4 C1 = new ci4((byte) 4);

    public ChatAttachAlertPhotoLayout(o22 o22Var, Context context, boolean z, boolean z2, wqb wqbVar) {
        super(o22Var, wqbVar, context);
        boolean z3;
        this.T = new ImageView[2];
        this.V = new float[2];
        this.W = new int[2];
        this.g0 = new int[5];
        this.j0 = new DecelerateInterpolator(1.5f);
        this.p0 = null;
        this.F0 = new Rect();
        int L = hm.L(80.0f);
        this.L0 = L;
        this.M0 = L;
        this.N0 = (byte) 3;
        this.Z0 = new a62(this, (byte) 5);
        v62 v62Var = new v62(this);
        this.a1 = v62Var;
        this.c1 = true;
        this.k1 = new qo((int[]) null);
        this.m1 = new m62(this);
        this.j1 = z;
        this.n = z2;
        ArrayList arrayList = rv4.a().c;
        if (!arrayList.contains(v62Var)) {
            arrayList.add(v62Var);
        }
        op7.e().b(this, op7.o4);
        dy0 dy0Var = o22Var.c;
        o22 o22Var2 = this.b;
        if (o22Var2.N2 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.l1 = z3;
        o62 o62Var = new o62(this, context, o22Var2.U2.u(), wqbVar, (byte) 0);
        this.x = o62Var;
        o62Var.setSubMenuOpenSide(1);
        FrameLayout.LayoutParams d = dve.d(-2, -1.0f, 51, 60.0f, 0.0f, 40.0f, 0.0f);
        d.topMargin = hm.m;
        this.b.U2.addView(o62Var, 0, d);
        o62Var.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t62 t62Var;
                t62 t62Var2;
                byte b = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.x1;
                        if (!chatAttachAlertPhotoLayout.U && (t62Var = chatAttachAlertPhotoLayout.Q) != null && t62Var.isInited() && chatAttachAlertPhotoLayout.c0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, 0.0f, hm.L(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, property, -hm.L(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(r53.f);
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
                        if (!chatAttachAlertPhotoLayout.t0 && (t62Var2 = chatAttachAlertPhotoLayout.Q) != null && t62Var2.isInited()) {
                            chatAttachAlertPhotoLayout.d0 = false;
                            chatAttachAlertPhotoLayout.Q.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new i62(chatAttachAlertPhotoLayout, (byte) 0));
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
        int i = brb.j5;
        asb.X(textView, i, wqbVar);
        textView.setText(nd6.M0(2131752171, null));
        textView.setTypeface(hm.o());
        Drawable e = b10.e(context, 2131231257);
        this.E = e;
        asb.x(this, e, i, wqbVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, hm.L(10.0f), 0);
        o62Var.addView(textView, dve.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        V(false);
        s77 s77Var = new s77(context, 2131624139, nd6.M0(2131752509, null), 2131624138, nd6.M0(2131752508, null), wqbVar);
        this.i1 = s77Var;
        s77Var.a(!this.b.W1, false);
        this.h1 = this.b.X2.e(7, 2131232426, nd6.M0(2131753918, null));
        this.b.X2.a(5);
        this.b.X2.e(4, 2131232271, nd6.M0(2131747491, null));
        this.e1 = this.b.X2.e(1, 2131232138, nd6.M0(2131745281, null));
        this.b.X2.e(0, 2131232417, nd6.M0(2131745280, null));
        this.b.X2.a(6);
        this.d1 = this.b.X2.e(3, 2131232382, nd6.M0(2131751087, null));
        this.f1 = this.b.X2.e(2, 2131231870, nd6.M0(2131745317, null));
        r7 r7Var = this.b.X2;
        r7Var.q();
        s77Var.setMinimumWidth(hm.L(196.0f));
        s77Var.setTag(8);
        r7Var.b.addView(s77Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) s77Var.getLayoutParams();
        if (nd6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = hm.L(48.0f);
        s77Var.setLayoutParams(layoutParams);
        s77Var.setOnClickListener(new s6(r7Var, (byte) 3));
        this.g1 = this.b.X2.e(9, 2131231814, nd6.M0(2131747425, null));
        this.b.X2.setFitSubItems(true);
        j62 j62Var = new j62(this, context, wqbVar, (byte) 1);
        this.F = j62Var;
        j62Var.setFastScrollEnabled(1);
        j62Var.setFastScrollVisible(true);
        j62Var.getFastScroll().setAlpha(0.0f);
        j62Var.getFastScroll().a = false;
        j62Var.getFastScroll().i0 = org.telegram.ui.ActionBar.a.getCurrentActionBarHeight();
        x62 x62Var = new x62(this, context, z2);
        this.H = x62Var;
        j62Var.setAdapter(x62Var);
        oa9 b = j62Var.getRecycledViewPool().b(0);
        b.b = (byte) 64;
        ArrayList arrayList2 = b.a;
        while (arrayList2.size() > 64) {
            te4.v(1, arrayList2);
        }
        j62 j62Var2 = this.F;
        u62 u62Var = new u62(this, j62Var2);
        this.R = u62Var;
        j62Var2.i(u62Var);
        x62 x62Var2 = this.H;
        for (int i2 = 0; i2 < 8; i2++) {
            x62Var2.h.add(x62Var2.L());
        }
        x62Var2.getClass();
        this.F.setClipToPadding(false);
        this.F.setItemAnimator(null);
        this.F.setLayoutAnimation(null);
        this.F.setVerticalScrollBarEnabled(false);
        asb.H(this.F, brb.A5, wqbVar);
        addView(this.F, dve.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.F.setOnScrollListener(new p62(this, (byte) 0));
        as0 as0Var = new as0(this, this.L0, (byte) 2);
        this.G = as0Var;
        as0Var.O = new as1(this, (byte) 2);
        this.F.setLayoutManager(as0Var);
        j62 j62Var3 = this.F;
        bi biVar = new bi(this, z2, wqbVar, (byte) 5);
        this.n1 = biVar;
        j62Var3.setOnItemClickListener(biVar);
        this.F.setOnItemLongClickListener(new w52(this, (byte) 2));
        bb9 bb9Var = new bb9(new tp9(this, (byte) 20));
        this.J = bb9Var;
        this.F.F.add(bb9Var);
        setBlur3Capture(this.F);
        this.d = this.F;
        this.f = true;
        g44 g44Var = new g44(context, wqbVar);
        this.I = g44Var;
        g44Var.setText(nd6.M0(2131747879, null));
        g44Var.setOnTouchListener(null);
        g44Var.setTextSize(16);
        addView(g44Var, dve.c(-2.0f, -1));
        if (this.c1) {
            g44Var.b();
        } else {
            g44Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        r62 r62Var = new r62(context, paint);
        this.S = r62Var;
        hm.T3(r62Var, false, 1.0f, true, false);
        r62Var.setBackgroundResource(2131232795);
        r62Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        r62Var.setTextSize(1, 15.0f);
        r62Var.setTypeface(hm.o());
        r62Var.setAlpha(0.0f);
        r62Var.setTextColor(-1);
        r62Var.setPadding(hm.L(24.0f), hm.L(5.0f), hm.L(10.0f), hm.L(5.0f));
        dy0Var.addView(r62Var, dve.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        zd zdVar = new zd((byte) 11, context, this);
        this.k0 = zdVar;
        zdVar.setVisibility(8);
        zdVar.setAlpha(0.0f);
        dy0Var.addView(zdVar, dve.e(-1, 126, 83));
        TextView textView2 = new TextView(context);
        this.q0 = textView2;
        textView2.setBackgroundResource(2131232553);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(hm.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 2131232551, 0);
        textView2.setCompoundDrawablePadding(hm.L(4.0f));
        textView2.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        dy0Var.addView(textView2, dve.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                t62 t62Var;
                t62 t62Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.x1;
                        if (!chatAttachAlertPhotoLayout.U && (t62Var = chatAttachAlertPhotoLayout.Q) != null && t62Var.isInited() && chatAttachAlertPhotoLayout.c0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, 0.0f, hm.L(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, property, -hm.L(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(r53.f);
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
                        if (!chatAttachAlertPhotoLayout.t0 && (t62Var2 = chatAttachAlertPhotoLayout.Q) != null && t62Var2.isInited()) {
                            chatAttachAlertPhotoLayout.d0 = false;
                            chatAttachAlertPhotoLayout.Q.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new i62(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        a7d a7dVar = new a7d(context);
        this.m0 = a7dVar;
        a7dVar.setVisibility(8);
        a7dVar.setAlpha(0.0f);
        dy0Var.addView(a7dVar, dve.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        a7dVar.setDelegate(new w52(this, (byte) 3));
        ?? view = new View(context);
        view.b = new DecelerateInterpolator();
        view.x = new pk7(view, (byte) 29);
        view.a = view.getResources().getDrawable(2131230929);
        Paint paint2 = new Paint(1);
        view.c = paint2;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        paint2.setColor(-1);
        Paint paint3 = new Paint(1);
        view.d = paint3;
        paint3.setStyle(style);
        paint3.setColor(-3324089);
        view.f = mna.a;
        this.l0 = view;
        zdVar.addView((View) view, dve.e(84, 84, 17));
        view.setDelegate(new h62(this, wqbVar, dy0Var));
        view.setFocusable(true);
        view.setContentDescription(nd6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.s0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        zdVar.addView(imageView, dve.e(48, 48, 21));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                t62 t62Var;
                t62 t62Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.x1;
                        if (!chatAttachAlertPhotoLayout.U && (t62Var = chatAttachAlertPhotoLayout.Q) != null && t62Var.isInited() && chatAttachAlertPhotoLayout.c0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, hm.L(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -hm.L(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(r53.f);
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
                        if (!chatAttachAlertPhotoLayout.t0 && (t62Var2 = chatAttachAlertPhotoLayout.Q) != null && t62Var2.isInited()) {
                            chatAttachAlertPhotoLayout.d0 = false;
                            chatAttachAlertPhotoLayout.Q.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new i62(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setContentDescription(nd6.M0(2131754747, null));
        for (int i3 = 0; i3 < 2; i3++) {
            this.T[i3] = new ImageView(context);
            this.T[i3].setScaleType(ImageView.ScaleType.CENTER);
            this.T[i3].setVisibility(4);
            this.k0.addView(this.T[i3], dve.e(48, 48, 51));
            this.T[i3].setOnClickListener(new View.OnClickListener(this) {
                public final ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    t62 t62Var;
                    t62 t62Var2;
                    byte b2 = r2;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    switch (b2) {
                        case 0:
                            boolean z4 = ChatAttachAlertPhotoLayout.x1;
                            if (!chatAttachAlertPhotoLayout.U && (t62Var = chatAttachAlertPhotoLayout.Q) != null && t62Var.isInited() && chatAttachAlertPhotoLayout.c0) {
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
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, hm.L(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -hm.L(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(r53.f);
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
                            if (!chatAttachAlertPhotoLayout.t0 && (t62Var2 = chatAttachAlertPhotoLayout.Q) != null && t62Var2.isInited()) {
                                chatAttachAlertPhotoLayout.d0 = false;
                                chatAttachAlertPhotoLayout.Q.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.s0, View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new i62(chatAttachAlertPhotoLayout, (byte) 0));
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
        textView3.setText(nd6.M0(2131743891, null));
        textView3.setShadowLayer(hm.L(3.33333f), 0.0f, hm.L(0.666f), 1275068416);
        textView3.setPadding(hm.L(6.0f), 0, hm.L(6.0f), 0);
        this.k0.addView(textView3, dve.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        j62 j62Var4 = new j62(this, context, wqbVar, (byte) 0);
        this.r = j62Var4;
        j62Var4.setVerticalScrollBarEnabled(true);
        x62 x62Var3 = new x62(this, context, false);
        this.w = x62Var3;
        j62Var4.setAdapter(x62Var3);
        for (int i4 = 0; i4 < 8; i4++) {
            x62Var3.h.add(x62Var3.L());
        }
        j62Var4.setClipToPadding(false);
        j62Var4.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        j62Var4.setItemAnimator(null);
        j62Var4.setLayoutAnimation(null);
        j62Var4.setOverScrollMode(2);
        j62Var4.setVisibility(4);
        j62Var4.setAlpha(0.0f);
        dy0Var.addView(j62Var4, dve.c(80.0f, -1));
        zs zsVar = new zs((byte) 3, 0, false);
        this.s = zsVar;
        j62Var4.setLayoutManager(zsVar);
        j62Var4.setOnItemClickListener(new m5((byte) 2));
    }

    public static boolean T() {
        HashMap hashMap = z1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                if (entry.getValue() instanceof lq6) {
                    lq6 lq6Var = (lq6) entry.getValue();
                    if (lq6Var.d() && lq6Var.i()) {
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
            if (obj instanceof lq6) {
                charSequence = ((lq6) obj).a;
            } else if (obj instanceof pq6) {
                charSequence = ((pq6) obj).I;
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
                if ((entry.getValue() instanceof lq6) && ((lq6) entry.getValue()).d()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int getTopScrollOffset() {
        return org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + hm.L(7.0f) + this.w1;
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
                imageView.setImageResource(2131231198);
                imageView.setContentDescription(nd6.M0(2131754909, null));
                return;
            case 1:
                imageView.setImageResource(2131231197);
                imageView.setContentDescription(nd6.M0(2131754910, null));
                return;
            case 2:
                imageView.setImageResource(2131231196);
                imageView.setContentDescription(nd6.M0(2131754911, null));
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
        t62 t62Var = this.Q;
        mna mnaVar = mna.a;
        mna mnaVar2 = mna.b;
        if (!z) {
            if (t62Var != null && shutterButton.getState() == mnaVar2) {
                p0();
                CameraController.getInstance().stopVideoRecording(this.Q.getCameraSession(), false);
                shutterButton.a(mnaVar);
            }
            if (this.c0) {
                c0(false);
            }
            g0(true);
            return;
        }
        if (t62Var != null && shutterButton.getState() == mnaVar2) {
            shutterButton.a(mnaVar);
        }
        this.R0 = false;
    }

    public final void A0() {
        ArrayList arrayList;
        if (this.b.Z1 instanceof zv1) {
            j62 j62Var = this.F;
            int childCount = j62Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = A1;
                if (i >= childCount) {
                    break;
                }
                View childAt = j62Var.getChildAt(i);
                if (childAt instanceof ma8) {
                    ma8 ma8Var = (ma8) childAt;
                    lq6 e0 = e0(((Integer) ma8Var.getTag()).intValue());
                    if (e0 != null) {
                        ma8Var.setNum(arrayList.indexOf(Integer.valueOf(e0.C)));
                    }
                }
                i++;
            }
            j62 j62Var2 = this.r;
            int childCount2 = j62Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = j62Var2.getChildAt(i2);
                if (childAt2 instanceof ma8) {
                    ma8 ma8Var2 = (ma8) childAt2;
                    lq6 e02 = e0(((Integer) ma8Var2.getTag()).intValue());
                    if (e02 != null) {
                        ma8Var2.setNum(arrayList.indexOf(Integer.valueOf(e02.C)));
                    }
                }
            }
        }
    }

    public final void B0() {
        ArrayList arrayList;
        x62 x62Var;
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
        o22 o22Var = this.b;
        org.telegram.ui.ActionBar.e eVar = o22Var.Z1;
        org.telegram.ui.ActionBar.e eVar2 = o22Var.Z1;
        if (eVar instanceof zv1) {
            j62 j62Var = this.F;
            int childCount = j62Var.getChildCount();
            int i2 = 0;
            while (true) {
                arrayList = A1;
                x62Var = this.H;
                hashMap = z1;
                int i3 = -1;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = j62Var.getChildAt(i2);
                if (childAt instanceof ma8) {
                    ma8 ma8Var = (ma8) childAt;
                    int S = RecyclerView.S(childAt);
                    if (x62Var.f && S > this.N0) {
                        S--;
                    }
                    if (x62Var.d && this.U0 == this.V0) {
                        S--;
                    }
                    lq6 e0 = e0(S);
                    if (e0 != null && e0.M) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    ma8Var.setHasSpoiler(z5);
                    if (e0 != null && e0.c()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    ma8Var.setHighQuality(z6);
                    if ((eVar2 instanceof zv1) && o22Var.Q3) {
                        if (e0 != null) {
                            i3 = arrayList.indexOf(Integer.valueOf(e0.C));
                        }
                        if (e0 != null && hashMap.containsKey(Integer.valueOf(e0.C))) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        ma8Var.b(i3, z8, true);
                    } else {
                        if (e0 != null && hashMap.containsKey(Integer.valueOf(e0.C))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        ma8Var.b(-1, z7, true);
                    }
                }
                i2++;
            }
            j62 j62Var2 = this.r;
            int childCount2 = j62Var2.getChildCount();
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = j62Var2.getChildAt(i4);
                if (childAt2 instanceof ma8) {
                    ma8 ma8Var2 = (ma8) childAt2;
                    int S2 = RecyclerView.S(childAt2);
                    if (x62Var.f && S2 > this.N0) {
                        S2--;
                    }
                    if (x62Var.d && this.U0 == this.V0) {
                        S2--;
                    }
                    lq6 e02 = e0(S2);
                    if (e02 != null && e02.M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ma8Var2.setHasSpoiler(z);
                    if (e02 != null && e02.c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ma8Var2.setHighQuality(z2);
                    if ((eVar2 instanceof zv1) && o22Var.Q3) {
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
                        ma8Var2.b(i, z4, true);
                    } else {
                        if (e02 != null && hashMap.containsKey(Integer.valueOf(e02.C))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ma8Var2.b(-1, z3, true);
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
            o22 o22Var = this.b;
            byte b = o22Var.N2;
            TextView textView2 = o22Var.g3;
            if (b == 0 && !o22Var.Q2 && !o22Var.B1) {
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
                    if (((lq6) ((Map.Entry) it.next()).getValue()).b) {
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
                        textView.setText(nd6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                        if (max != this.N || z) {
                            textView2.setText(nd6.G(max, "MediaSelected", new Object[0]));
                        }
                    } else {
                        textView.setText(nd6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                        if (max != this.N || z) {
                            textView2.setText(nd6.G(max, "VideosSelected", new Object[0]));
                        }
                    }
                } else {
                    textView.setText(nd6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                    if (max != this.N || z) {
                        textView2.setText(nd6.G(max, "PhotosSelected", new Object[0]));
                    }
                }
                if (max <= 1) {
                    z2 = false;
                }
                o22Var.G1 = z2;
                o22Var.j3.setVisibility((!z2 || o22Var.N2 == 2) ? 8 : 8);
                this.N = max;
            }
        }
    }

    @Override
    public final void D() {
        o22 o22Var = this.b;
        if (o22Var.isShowing() && !o22Var.J && !PhotoViewer.r0().V0()) {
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
                ((h62) this.l0.getDelegate()).a();
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void H(g22 g22Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.v1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.x.setVisibility(0);
        boolean z = g22Var instanceof f72;
        TextView textView = this.y;
        if (!z) {
            b0();
            textView.setAlpha(1.0f);
        } else {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(r53.j);
            this.v1 = interpolator;
            interpolator.start();
        }
        this.b.U2.setTitle("");
        this.G.g1(0, 0);
        if (z) {
            this.F.post(new zy1(this, g22Var, (byte) 20));
        }
        W();
        q0();
    }

    @Override
    public final void I() {
        this.O = false;
        t62 t62Var = this.Q;
        if (t62Var != null) {
            t62Var.setVisibility(0);
        }
        if (this.v0) {
            this.v0 = false;
            V(true);
        }
    }

    @Override
    public final void J() {
        this.F.A0(0);
    }

    public final int Q(lq6 lq6Var, int i) {
        boolean z;
        Integer valueOf = Integer.valueOf(lq6Var.C);
        HashMap hashMap = z1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = A1;
        if (containsKey) {
            lq6Var.N = 0L;
            lq6Var.M = false;
            lq6Var.O = null;
            lq6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            C0(false);
            A0();
            if (i >= 0) {
                lq6Var.e();
                this.m1.X(i);
            }
            return indexOf;
        }
        lq6Var.N = getStarsPrice();
        if (getStarsPrice() > 0) {
            z = true;
        } else {
            z = false;
        }
        lq6Var.M = z;
        lq6Var.R = false;
        if (f0()) {
            lq6Var.O = Boolean.valueOf(!T());
        }
        lq6Var.z = Boolean.valueOf(lq6Var.c());
        boolean Y = Y(true);
        hashMap.put(valueOf, lq6Var);
        arrayList.add(valueOf);
        if (Y) {
            B0();
            return -1;
        }
        C0(true);
        return -1;
    }

    public final void R() {
        t62 t62Var = this.Q;
        if (t62Var != null) {
            if (!this.c0) {
                t62Var.setTranslationX(this.V[0]);
            }
            int i = this.L0;
            int L = hm.L(2.0f) + (i << 1);
            if (!this.c0) {
                this.Q.setClipTop((int) this.a0);
                this.Q.setClipBottom((int) this.b0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
                if (layoutParams.height != L || layoutParams.width != i) {
                    layoutParams.width = i;
                    layoutParams.height = L;
                    this.Q.setLayoutParams(layoutParams);
                    hm.c3(new zy1(this, layoutParams, (byte) 21));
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
            hm.d3(this.Z0, 500L);
            return;
        }
        nv4 nv4Var = this.Y0;
        qo qoVar = null;
        this.Y0 = null;
        lu4 lu4Var5 = this.U0;
        if (lu4Var5 == this.V0) {
            z = true;
        } else {
            z = false;
        }
        x62 x62Var = this.H;
        Object[] N = x62Var.N();
        as0 as0Var = this.G;
        int K0 = as0Var.K0();
        if (K0 != -1) {
            view = as0Var.m(K0);
        } else {
            view = null;
        }
        j62 j62Var = this.F;
        if (view != null) {
            i = ia9.y(view) - j62Var.getPaddingTop();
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
        C1.Z(nv4Var, new d32((byte) 8));
        if (nv4Var == null) {
            lu4Var = null;
        } else if (u0()) {
            lu4Var = nv4Var.e;
        } else {
            lu4Var = nv4Var.f;
        }
        this.V0 = lu4Var;
        lu4 lu4Var6 = this.U0;
        o22 o22Var = this.b;
        if (lu4Var6 != null && !z && (o22Var == null || !o22Var.A1)) {
            lu4 c = nv4Var.c(lu4Var6);
            if (c != null) {
                lu4Var3 = c;
            } else {
                lu4Var3 = this.V0;
            }
            this.U0 = lu4Var3;
            if (c == null) {
                this.y.setText(nd6.M0(2131752171, null));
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
        if (j62Var.H && o22Var.isShowing() && o22Var.v2 == this) {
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
            qoVar = new qo(obj2.a, obj2.b, obj2.c, (int[]) obj2.e);
        }
        Object[] N2 = x62Var.N();
        if (qoVar != null && qoVar.d + qoVar.e <= 300) {
            i2 = 0;
            l08.a(new l62(N, N2), false).c(x62Var);
            x62Var.l(0, x62Var.b());
        } else {
            i2 = 0;
            x62Var.f();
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
                as0Var.g1(K0, i);
            }
        }
        this.w.f();
        y0();
    }

    public final void V(boolean z) {
        org.telegram.ui.ActionBar.e eVar;
        boolean z2;
        x62 x62Var;
        o22 o22Var = this.b;
        boolean z3 = o22Var.P1;
        org.telegram.ui.ActionBar.e eVar2 = o22Var.Z1;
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
                if (!rha.v0) {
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
                        if (z || rha.L0) {
                            CameraController.getInstance().initCamera(null);
                        }
                        z6 = CameraController.getInstance().isCameraInitied();
                        this.O0 = z6;
                    }
                }
                if ((z4 != z6 || z5 != this.P0) && (x62Var = this.H) != null) {
                    x62Var.f();
                }
                if (!o22Var.P1 && o22Var.isShowing() && this.O0 && ((Paint) o22Var.Z.b).getAlpha() != 0 && !this.c0) {
                    w0();
                }
            }
        }
    }

    public final void W() {
        xa9 L;
        float[] fArr;
        int i;
        float f;
        int systemWindowInsetTop;
        if (!PhotoViewer.C0() || PhotoViewer.r0().o5 == null || !PhotoViewer.r0().o5.W) {
            t62 t62Var = this.Q;
            if (t62Var != null) {
                t62Var.invalidateOutline();
            }
            j62 j62Var = this.F;
            xa9 L2 = j62Var.L(this.N0 - 1);
            if (L2 != null) {
                L2.a.invalidateOutline();
            }
            if ((!this.H.d || !this.O0 || this.U0 != this.V0) && (L = j62Var.L(0)) != null) {
                L.a.invalidateOutline();
            }
            t62 t62Var2 = this.Q;
            if (t62Var2 != null) {
                t62Var2.invalidate();
            }
            r62 r62Var = this.S;
            if (r62Var != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) r62Var.getLayoutParams();
                if (getRootWindowInsets() == null) {
                    systemWindowInsetTop = hm.L(16.0f);
                } else {
                    systemWindowInsetTop = getRootWindowInsets().getSystemWindowInsetTop() + hm.L(2.0f);
                }
                marginLayoutParams.topMargin = systemWindowInsetTop;
            }
            if (!this.O0) {
                return;
            }
            int childCount = j62Var.getChildCount();
            int i2 = 0;
            while (true) {
                fArr = this.V;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = j62Var.getChildAt(i2);
                if (childAt instanceof ga8) {
                    if (childAt.isAttachedToWindow()) {
                        float y = getY() + j62Var.getY() + childAt.getY();
                        o22 o22Var = this.b;
                        ViewGroup viewGroup = o22Var.b;
                        n12 n12Var = o22Var.v3;
                        m12 m12Var = o22Var.L2;
                        float y2 = viewGroup.getY() + y;
                        float x = (o22Var.b.getX() + (getX() + (j62Var.getX() + childAt.getX()))) - getRootWindowInsets().getSystemWindowInsetLeft();
                        if (!o22Var.a2) {
                            i = hm.m;
                        } else {
                            i = 0;
                        }
                        float alpha = (m12Var.getAlpha() * m12Var.getMeasuredHeight()) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i;
                        nc1 nc1Var = o22Var.B4;
                        if (nc1Var != null && nc1Var.g()) {
                            alpha = Math.max(alpha, (o22Var.B4.e() + o22Var.B4.getY()) - o22Var.i4);
                        }
                        if (y < alpha) {
                            f = alpha - y;
                        } else {
                            f = 0.0f;
                        }
                        if (f != this.a0) {
                            this.a0 = f;
                            t62 t62Var3 = this.Q;
                            if (t62Var3 != null) {
                                t62Var3.invalidateOutline();
                                this.Q.invalidate();
                            }
                        }
                        float translationY = (int) (n12Var.getTranslationY() + (o22Var.b.getMeasuredHeight() - n12Var.getMeasuredHeight()));
                        nc1 nc1Var2 = o22Var.B4;
                        if (nc1Var2 != null) {
                            translationY -= nc1Var2.d() - hm.L(6.0f);
                        }
                        if (childAt.getMeasuredHeight() + y > translationY) {
                            this.b0 = Math.min(-hm.L(5.0f), y - translationY) + childAt.getMeasuredHeight();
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
                t62 t62Var4 = this.Q;
                if (t62Var4 != null) {
                    t62Var4.invalidateOutline();
                    this.Q.invalidate();
                }
            }
            fArr[0] = hm.L(-400.0f);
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
                if (!(obj instanceof lq6)) {
                    break;
                }
                Q((lq6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean Z(lq6 lq6Var) {
        boolean z = this.x0;
        wqb wqbVar = this.a;
        o22 o22Var = this.b;
        if (!z && lq6Var.b) {
            if (!o22Var.G0()) {
                yqb.x(null, 2131749277, new d41(o22Var.o3, wqbVar), null);
                return true;
            }
        } else if (!this.y0 && !lq6Var.b) {
            if (!o22Var.G0()) {
                yqb.x(null, 2131749281, new d41(o22Var.o3, wqbVar), null);
                return true;
            }
        } else {
            return false;
        }
        return true;
    }

    @Override
    public final void a(Editable editable) {
        lq6 lq6Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = A1;
            if (i < arrayList.size()) {
                if (i == 0) {
                    Object obj = arrayList.get(i);
                    HashMap hashMap = z1;
                    Object obj2 = hashMap.get(obj);
                    if (obj2 instanceof lq6) {
                        lq6 clone = ((lq6) obj2).clone();
                        CharSequence[] charSequenceArr = {editable};
                        clone.n = iu6.d0(aec.t0).Y(charSequenceArr, false, true);
                        clone.a = charSequenceArr[0];
                        lq6Var = clone;
                    } else {
                        boolean z = obj2 instanceof pq6;
                        lq6Var = obj2;
                        if (z) {
                            pq6 clone2 = ((pq6) obj2).clone();
                            CharSequence[] charSequenceArr2 = {editable};
                            clone2.n = iu6.d0(aec.t0).Y(charSequenceArr2, false, true);
                            clone2.I = charSequenceArr2[0];
                            lq6Var = clone2;
                        }
                    }
                    hashMap.put(obj, lq6Var);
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
        String M0 = nd6.M0(2131751087, null);
        a8 a8Var = this.d1;
        a8Var.setText(M0);
        a8Var.setAnimatedIcon(2131624132);
        this.b.X2.S(1);
        HashMap hashMap = z1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                ((lq6) entry.getValue()).e();
            }
            hashMap.clear();
            A1.clear();
        }
        ArrayList arrayList = y1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                lq6 lq6Var = (lq6) arrayList.get(i);
                new File(lq6Var.I).delete();
                if (lq6Var.h != null) {
                    new File(lq6Var.h).delete();
                }
                if (lq6Var.c != null) {
                    new File(lq6Var.c).delete();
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
            if (value instanceof lq6) {
                if (((lq6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof pq6) && ((pq6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final void c0(boolean z) {
        boolean z2;
        t62 t62Var;
        if (!this.t0 && this.Q != null) {
            int i = this.L0;
            int[] iArr = this.g0;
            iArr[1] = i;
            iArr[2] = hm.L(2.0f) + (i << 1);
            Runnable runnable = this.o0;
            if (runnable != null) {
                hm.r(runnable);
                this.o0 = null;
            }
            if (hm.B(brb.v0(brb.a7, this.a)) > 0.721d) {
                z2 = true;
            } else {
                z2 = false;
            }
            hm.i3(this.b, z2);
            TextView textView = this.q0;
            j62 j62Var = this.r;
            zd zdVar = this.k0;
            j62 j62Var2 = this.F;
            ImageView[] imageViewArr = this.T;
            a7d a7dVar = this.m0;
            if (z) {
                this.q1 = this.Q.getTranslationY();
                this.e0 = true;
                if (j62Var2 != null) {
                    j62Var2.invalidate();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(zdVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(a7dVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(j62Var, property, 0.0f));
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
                animatorSet.setInterpolator(r53.f);
                animatorSet.addListener(new i62(this, (byte) 3));
                animatorSet.start();
            } else {
                this.p1 = false;
                setAlertKeepScreenOn(false);
                setCameraOpenProgress(0.0f);
                iArr[0] = 0;
                setCameraOpenProgress(0.0f);
                zdVar.setAlpha(0.0f);
                zdVar.setVisibility(8);
                a7dVar.setAlpha(0.0f);
                a7dVar.setTag(null);
                a7dVar.setVisibility(8);
                j62Var.setAlpha(0.0f);
                textView.setAlpha(0.0f);
                j62Var.setVisibility(8);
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
                t62 t62Var2 = this.Q;
                if (t62Var2 != null) {
                    t62Var2.setFpsLimit(30);
                    this.Q.setSystemUiVisibility(1024);
                }
                if (j62Var2 != null) {
                    j62Var2.invalidate();
                }
            }
            t62 t62Var3 = this.Q;
            if (t62Var3 != null) {
                t62Var3.setImportantForAccessibility(0);
            }
            j62Var2.setImportantForAccessibility(0);
            if (!ga6.e(360928) && (t62Var = this.Q) != null) {
                t62Var.showTexture(false, z);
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
            i = brb.Yg;
        } else {
            i = brb.j5;
        }
        int i5 = brb.c7;
        wqb wqbVar = this.a;
        this.I.setTextColor(brb.v0(i5, wqbVar));
        int i6 = brb.A5;
        j62 j62Var = this.F;
        asb.H(j62Var, i6, wqbVar);
        j62Var.L(0);
        asb.X(this.y, i, wqbVar);
        if (z) {
            i2 = brb.Yg;
        } else {
            i2 = brb.E8;
        }
        int v0 = brb.v0(i2, wqbVar);
        o62 o62Var = this.x;
        o62Var.O(v0, false);
        if (z) {
            i3 = brb.Yg;
        } else {
            i3 = brb.E8;
        }
        o62Var.O(brb.v0(i3, wqbVar), true);
        if (z) {
            i4 = brb.ah;
        } else {
            i4 = brb.G8;
        }
        o62Var.I(brb.v0(i4, wqbVar));
        brb.A1(brb.v0(i, wqbVar), this.E);
    }

    public final ma8 d0(int i) {
        j62 j62Var = this.F;
        int childCount = j62Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = j62Var.getChildAt(i2);
            if (childAt.getTop() < j62Var.getMeasuredHeight() - this.b.U0() && (childAt instanceof ma8)) {
                ma8 ma8Var = (ma8) childAt;
                if (ma8Var.getImageView().getTag() != null && ((Integer) ma8Var.getImageView().getTag()).intValue() == i) {
                    return ma8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.o4) {
            V(false);
        }
    }

    public final lq6 e0(int i) {
        if (i >= 0) {
            ArrayList arrayList = y1;
            int size = arrayList.size();
            if (i < size) {
                return (lq6) arrayList.get(i);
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
            hm.d3(new a62(this, (byte) 0), 300L);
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
        j62 j62Var = this.F;
        int childCount = j62Var.getChildCount();
        g44 g44Var = this.I;
        if (childCount <= 0) {
            j62Var.setTopGlowOffset(j62Var.getPaddingTop());
            g44Var.setTranslationY(0.0f);
            return Integer.MAX_VALUE;
        }
        View childAt = j62Var.getChildAt(0);
        e99 e99Var = (e99) j62Var.H(childAt);
        int top = childAt.getTop() - this.w1;
        int L = hm.L(7.0f);
        if (top < hm.L(7.0f) || e99Var == null || e99Var.b() != 0) {
            top = L;
        }
        g44Var.setTranslationY(((((getMeasuredHeight() - top) - hm.L(50.0f)) - g44Var.getMeasuredHeight()) / 2.0f) + top);
        j62Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return hm.L(56.0f) + getListTopPadding();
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
            if (obj instanceof lq6) {
                lq6 lq6Var = (lq6) obj;
                if (!lq6Var.b && lq6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : z1.values()) {
            if (obj instanceof lq6) {
                lq6 lq6Var = (lq6) obj;
                if (lq6Var.c() && !lq6Var.b && lq6Var.s == null) {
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
            return ((lq6) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    public final boolean h0() {
        Activity W = hm.W(getContext());
        if (W == null) {
            W = this.b.Z1.getParentActivity();
        }
        if (W != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (W.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && W.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) {
                    return false;
                }
                return true;
            } else if (W.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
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
        o22 o22Var = this.b;
        org.telegram.ui.ActionBar.e eVar = o22Var.Z1;
        if ((eVar instanceof zv1) && ((zv1) eVar).g4 == 5) {
            return eVar.getMessagesController().m4.q0.f() - ((zv1) o22Var.Z1).M6.size();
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
        t62 t62Var;
        t62 t62Var2 = this.Q;
        if (t62Var2 != null && this.P == null) {
            o22 o22Var = this.b;
            if (!o22Var.J) {
                t62Var2.initTexture();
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
                j62 j62Var = this.r;
                if (isEmpty) {
                    textView2.setVisibility(4);
                    j62Var.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    j62Var.setVisibility(0);
                }
                if (o22Var.V0().w && isFocusable()) {
                    o22Var.V0().d();
                }
                a7d a7dVar = this.m0;
                a7dVar.setVisibility(0);
                a7dVar.setAlpha(0.0f);
                zd zdVar = this.k0;
                zdVar.setVisibility(0);
                zdVar.setTag(null);
                int[] iArr = this.g0;
                iArr[0] = 0;
                int i2 = this.L0;
                iArr[1] = i2;
                iArr[2] = hm.L(2.0f) + (i2 << 1);
                this.q1 = 0.0f;
                this.p1 = true;
                t62 t62Var3 = this.Q;
                if (t62Var3 != null) {
                    t62Var3.setFpsLimit(-1);
                }
                hm.t1(this);
                hm.i3(o22Var, false);
                setAlertKeepScreenOn(true);
                j62 j62Var2 = this.F;
                ImageView[] imageViewArr = this.T;
                if (z) {
                    setCameraOpenProgress(0.0f);
                    this.e0 = true;
                    if (j62Var2 != null) {
                        j62Var2.invalidate();
                    }
                    this.k1.d();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(zdVar, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(j62Var, property, 1.0f));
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
                    animatorSet.setInterpolator(r53.f);
                    animatorSet.addListener(new i62(this, (byte) 2));
                    animatorSet.start();
                } else {
                    setCameraOpenProgress(1.0f);
                    zdVar.setAlpha(1.0f);
                    textView2.setAlpha(1.0f);
                    j62Var.setAlpha(1.0f);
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
                    o22Var.W3.m0();
                    t62 t62Var4 = this.Q;
                    if (t62Var4 != null) {
                        t62Var4.setSystemUiVisibility(1028);
                    }
                }
                this.c0 = true;
                t62 t62Var5 = this.Q;
                if (t62Var5 != null) {
                    t62Var5.setImportantForAccessibility(2);
                }
                j62Var2.setImportantForAccessibility(4);
                j62Var2.invalidate();
                if (!ga6.e(360928) && (t62Var = this.Q) != null && t62Var.isInited()) {
                    this.Q.showTexture(true, z);
                }
            }
        }
    }

    @Override
    public final void m(float f) {
        this.b1 = f;
        W();
        t62 t62Var = this.Q;
        if (t62Var != null) {
            t62Var.invalidateOutline();
            this.Q.invalidate();
        }
        invalidate();
    }

    public final void m0() {
        if (rha.v0) {
            l0(true);
            return;
        }
        o22 o22Var = this.b;
        m22 m22Var = o22Var.W3;
        if (m22Var != null) {
            m22Var.H0(0, false, true, 0, 0, 0L, o22Var.b1(), false, 0L);
        }
    }

    public final void n0(lq6 lq6Var, boolean z, boolean z2) {
        int i;
        zv1 zv1Var;
        zv1 zv1Var2;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2 = y1;
        o22 o22Var = this.b;
        if (lq6Var != null) {
            int i3 = lq6Var.C;
            arrayList2.add(lq6Var);
            z1.put(Integer.valueOf(i3), lq6Var);
            A1.add(Integer.valueOf(i3));
            o22Var.G1(0);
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
            org.telegram.ui.ActionBar.e eVar = o22Var.Z1;
            org.telegram.ui.ActionBar.e eVar2 = o22Var.Z1;
            if (eVar == null) {
                eVar = LaunchActivity.Q();
            }
            if (eVar != null) {
                PhotoViewer.r0().T1(eVar.getParentActivity(), null, this.a);
                PhotoViewer.r0().U1(o22Var);
                PhotoViewer r0 = PhotoViewer.r0();
                int i4 = o22Var.P3;
                boolean z3 = o22Var.Q3;
                r0.h = i4;
                r0.n = z3;
                if (o22Var.z1 && o22Var.A1) {
                    zv1Var = (zv1) eVar2;
                    i = 11;
                } else {
                    if (o22Var.N2 != 0) {
                        i = 1;
                    } else if (eVar2 instanceof zv1) {
                        zv1Var = (zv1) eVar2;
                        i = 2;
                    } else {
                        i = 5;
                    }
                    zv1Var = null;
                }
                boolean z4 = o22Var.B1;
                if (z4) {
                    i = 13;
                    zv1Var2 = null;
                } else {
                    zv1Var2 = zv1Var;
                }
                int i5 = i;
                if (o22Var.N2 == 0 && !z4) {
                    List<Object> allPhotosArray = getAllPhotosArray();
                    i2 = arrayList2.size() - 1;
                    arrayList = allPhotosArray;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(lq6Var);
                    i2 = 0;
                    arrayList = arrayList3;
                }
                List<Object> list = arrayList;
                sp5 sp5Var = o22Var.K1;
                if (sp5Var != null && lq6Var != null) {
                    sp5Var.e = lq6Var.b;
                }
                PhotoViewer.r0().o1(list, i2, i5, false, new k62(this, z), zv1Var2);
                PhotoViewer.r0().G1(o22Var.K1);
                if (o22Var.A1) {
                    PhotoViewer.r0().U(null, null, false, o22Var.D1);
                    PhotoViewer.r0().u1();
                }
            }
        }
    }

    @Override
    public final boolean o(MotionEvent motionEvent) {
        int[] iArr;
        t62 t62Var;
        if (!this.e0) {
            if (this.c0 && motionEvent != null) {
                boolean z = this.H0;
                a7d a7dVar = this.m0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.F0;
                    a7dVar.getHitRect(rect);
                    if (a7dVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    j62 j62Var = this.r;
                    TextView textView = this.q0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.T;
                    zd zdVar = this.k0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.D0 && motionEvent.getPointerCount() == 2 && !this.J0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (!this.E0) {
                                if (Math.abs(hypot - this.B0) >= hm.Z0(false, 0.4f)) {
                                    this.B0 = hypot;
                                    this.E0 = true;
                                    return true;
                                }
                            } else if (this.Q != null) {
                                this.B0 = hypot;
                                float L = this.C0 + ((hypot - this.B0) / hm.L(100.0f));
                                this.C0 = L;
                                if (L < 0.0f) {
                                    this.C0 = 0.0f;
                                    f = 0.0f;
                                } else if (L > 1.0f) {
                                    this.C0 = 1.0f;
                                } else {
                                    f = L;
                                }
                                a7dVar.b(false, f);
                                this.b.b.invalidate();
                                this.Q.setZoom(this.C0);
                                x0(true);
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f2 = y - this.G0;
                            if (this.I0) {
                                if (Math.abs(f2) > hm.Z0(false, 0.4f)) {
                                    this.I0 = false;
                                    this.J0 = true;
                                    return true;
                                }
                            } else if (this.J0 && (t62Var = this.Q) != null) {
                                t62Var.setTranslationY(t62Var.getTranslationY() + f2);
                                this.G0 = y;
                                a7dVar.setTag(null);
                                Runnable runnable = this.o0;
                                if (runnable != null) {
                                    hm.r(runnable);
                                    this.o0 = null;
                                }
                                if (zdVar.getTag() == null) {
                                    zdVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(zdVar, property, 0.0f), ObjectAnimator.ofFloat(a7dVar, property, 0.0f), ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 0.0f), ObjectAnimator.ofFloat(j62Var, property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(r53.f);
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
                            t62 t62Var2 = this.Q;
                            if (t62Var2 != null) {
                                if (Math.abs(t62Var2.getTranslationY()) > this.Q.getMeasuredHeight() / 6.0f) {
                                    c0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.Q, View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(zdVar, property, 1.0f), ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(j62Var, property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.j0);
                                animatorSet2.start();
                                zdVar.setTag(null);
                                return true;
                            }
                        } else {
                            t62 t62Var3 = this.Q;
                            if (t62Var3 != null && !this.E0) {
                                t62Var3.getLocationOnScreen(this.W);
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
            fd4.g(e, true);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.T0 != i5) {
            this.T0 = i5;
            x62 x62Var = this.H;
            if (x62Var != null) {
                x62Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        W();
    }

    @Override
    public final void p() {
        op7.e().n(this, op7.o4);
        rv4.a().c(this.a1);
        hm.r(this.Z0);
        this.Y0 = null;
    }

    public final void p0() {
        if (this.b.P1) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.T[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(r53.f).start();
        }
        ViewPropertyAnimator duration = this.s0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        r53 r53Var = r53.f;
        duration.setInterpolator(r53Var).start();
        this.r0.animate().alpha(1.0f).setDuration(150L).setInterpolator(r53Var).start();
        hm.R3(this.S, false);
        hm.r(this.i0);
        this.i0 = null;
        hm.K3(hm.W(getContext()));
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
            fd4.g(e, true);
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
        int i3 = hm.q.x;
        o22 o22Var = this.b;
        float width = o22Var.c.getWidth();
        float height = o22Var.c.getHeight();
        float[] fArr = this.V;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.q1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
        float textureHeight = this.Q.getTextureHeight(f2, f3) / this.Q.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.p1;
        t62 t62Var = this.Q;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            t62Var.getTextureView().setScaleX(f10);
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
            t62Var.getTextureView().setScaleX(1.0f);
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
                lq6 lq6Var = (lq6) entry.getValue();
                lq6Var.N = j;
                if (j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                lq6Var.M = z;
                lq6Var.R = false;
            }
        }
        E(getSelectedItemsCount());
        if (Y(false)) {
            B0();
        }
    }

    @Override
    public void setTranslationY(float f) {
        o22 o22Var = this.b;
        if (o22Var.B0 == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            j62 j62Var = this.F;
            int childCount = j62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = j62Var.getChildAt(i);
                if (childAt instanceof ma8) {
                    ma8 ma8Var = (ma8) childAt;
                    float f3 = 1.0f + f2;
                    ma8Var.getCheckBox().setScaleX(f3);
                    ma8Var.getCheckBox().setScaleY(f3);
                }
            }
        }
        super.setTranslationY(f);
        o22Var.b.invalidate();
        invalidate();
    }

    @Override
    public final void t() {
        t62 t62Var = this.Q;
        if (t62Var != null) {
            t62Var.setVisibility(8);
        }
        for (Map.Entry entry : z1.entrySet()) {
            if (entry.getValue() instanceof lq6) {
                ((lq6) entry.getValue()).getClass();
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
        if (abstractList != null && !abstractList.isEmpty() && i < abstractList.size() && (abstractList.get(i) instanceof lq6) && ((lq6) abstractList.get(i)).M) {
            final lq6 lq6Var = (lq6) abstractList.get(i);
            this.F.N(new uu2() {
                @Override
                public final void accept(Object obj) {
                    View view = (View) obj;
                    boolean z2 = ChatAttachAlertPhotoLayout.x1;
                    if (view instanceof ma8) {
                        ma8 ma8Var = (ma8) view;
                        if (ma8Var.getPhotoEntry() == lq6Var) {
                            ma8Var.c(z, Float.valueOf(250.0f));
                            long starsPrice = ChatAttachAlertPhotoLayout.this.getStarsPrice();
                            boolean z3 = true;
                            if (ChatAttachAlertPhotoLayout.z1.size() <= 1) {
                                z3 = false;
                            }
                            ma8Var.f(starsPrice, z3);
                        }
                    }
                }
            });
        }
    }

    @Override
    public final void u() {
        this.O = true;
        j62 j62Var = this.F;
        int childCount = j62Var.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            } else if (j62Var.getChildAt(i) instanceof ga8) {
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
        ViewPropertyAnimator withEndAction = this.y.animate().alpha(0.0f).setDuration(150L).setInterpolator(r53.j).withEndAction(new a62(this, (byte) 1));
        this.v1 = withEndAction;
        withEndAction.start();
        o0();
    }

    public final boolean u0() {
        if (!this.z0) {
            o22 o22Var = this.b;
            if (!o22Var.z1) {
                if (!(o22Var.Z1 instanceof zv1) && !o22Var.Q2 && o22Var.N2 != 2) {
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
        t62 t62Var = this.Q;
        if (t62Var != null) {
            t62Var.setAlpha(f);
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i != 0 && this.Q.getVisibility() != 0) {
                this.Q.setVisibility(0);
            } else if (i == 0 && this.Q.getVisibility() != 4) {
                this.Q.setVisibility(4);
            }
        }
    }

    public final void v0(qc0 qc0Var, TLRPC.VideoSize videoSize, long j) {
        boolean z;
        o22 o22Var = this.b;
        oc0 oc0Var = new oc0(o22Var.O1, o22Var.K1);
        sp5 sp5Var = o22Var.K1;
        if (sp5Var != null && sp5Var.c == 2) {
            z = false;
        } else {
            z = true;
        }
        oc0Var.R = z;
        o22Var.Z1.presentFragment(oc0Var);
        if (qc0Var != null) {
            oc0Var.q0(qc0Var);
        }
        if (videoSize != null) {
            oc0Var.r0(videoSize);
        }
        if (j != 0) {
            oc0Var.p0(j);
        }
        oc0Var.J = new h11(this, oc0Var, (byte) 25);
    }

    @Override
    public final void w(int i) {
        TLRPC.Chat T0;
        boolean z;
        boolean z2;
        boolean z3 = true;
        o22 o22Var = this.b;
        if (i == 8) {
            o22Var.r1(!o22Var.W1, true);
            this.i1.a(!o22Var.W1, true);
        } else if ((i == 0 || i == 1) && o22Var.P3 > 0 && A1.size() > 1 && (T0 = o22Var.T0()) != null && !de2.N(T0) && T0.slowmode_enabled) {
            jk.L(getContext(), nd6.M0(2131745006, null), nd6.M0(2131744998, null), null, null, this.a).o();
        } else {
            wqb wqbVar = this.a;
            HashMap hashMap = z1;
            if (i == 0) {
                s67 s67Var = o22Var.E3;
                org.telegram.ui.ActionBar.e eVar = o22Var.Z1;
                if (s67Var == null && (eVar instanceof zv1) && ((zv1) eVar).X7()) {
                    jk.J(getContext(), ((zv1) eVar).a(), new w52(this, (byte) 0), wqbVar);
                } else {
                    jk.X(o22Var.G3, o22Var.W0(), o22Var.S0() + hashMap.size(), new rfc(this) {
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
                                    o22 o22Var2 = chatAttachAlertPhotoLayout.b;
                                    o22Var2.F0();
                                    o22Var2.W3.H0(7, false, true, 0, 0, 0L, o22Var2.b1(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.x1;
                                    o22 o22Var3 = chatAttachAlertPhotoLayout.b;
                                    o22Var3.F0();
                                    o22Var3.W3.H0(4, true, true, 0, 0, 0L, o22Var3.b1(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else if (i == 1) {
                s67 s67Var2 = o22Var.E3;
                org.telegram.ui.ActionBar.e eVar2 = o22Var.Z1;
                if (s67Var2 == null && (eVar2 instanceof zv1) && ((zv1) eVar2).X7()) {
                    jk.J(getContext(), ((zv1) eVar2).a(), new w52(this, (byte) 1), wqbVar);
                } else {
                    jk.X(o22Var.G3, o22Var.W0(), o22Var.S0() + hashMap.size(), new rfc(this) {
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
                                    o22 o22Var2 = chatAttachAlertPhotoLayout.b;
                                    o22Var2.F0();
                                    o22Var2.W3.H0(7, false, true, 0, 0, 0L, o22Var2.b1(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.x1;
                                    o22 o22Var3 = chatAttachAlertPhotoLayout.b;
                                    o22Var3.F0();
                                    o22Var3.W3.H0(4, true, true, 0, 0, 0L, o22Var3.b1(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else {
                x62 x62Var = this.H;
                j62 j62Var = this.F;
                if (i == 3) {
                    f72 f72Var = o22Var.k2;
                    if (f72Var != null) {
                        f72Var.O();
                    }
                    Iterator it = hashMap.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((lq6) ((Map.Entry) it.next()).getValue()).M) {
                                z2 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                    final boolean z4 = !z2;
                    hm.d3(new Runnable(this) {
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
                                    o22 o22Var2 = chatAttachAlertPhotoLayout.b;
                                    a8 a8Var = chatAttachAlertPhotoLayout.d1;
                                    if (z5) {
                                        i2 = 2131751363;
                                    } else {
                                        i2 = 2131751087;
                                    }
                                    a8Var.setText(nd6.M0(i2, null));
                                    if (z5) {
                                        a8Var.setIcon(2131232383);
                                        o22Var2.X2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            o22Var2.X2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    a8Var.setAnimatedIcon(2131624132);
                                    o22Var2.X2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        o22Var2.X2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.x1;
                                    a8 a8Var2 = chatAttachAlertPhotoLayout.f1;
                                    if (z5) {
                                        i3 = 2131745316;
                                    } else {
                                        i3 = 2131745317;
                                    }
                                    a8Var2.setText(nd6.M0(i3, null));
                                    if (z5) {
                                        a8Var2.setIcon(2131231873);
                                        return;
                                    } else {
                                        a8Var2.setIcon(2131231870);
                                        return;
                                    }
                            }
                        }
                    }, 200L);
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : hashMap.entrySet()) {
                        if (entry.getValue() instanceof lq6) {
                            lq6 lq6Var = (lq6) entry.getValue();
                            lq6Var.M = z4;
                            lq6Var.R = false;
                            arrayList.add(Integer.valueOf(lq6Var.C));
                        }
                    }
                    j62Var.N(new z52((byte) 0, arrayList, z4));
                    if (o22Var.v2 != this) {
                        x62Var.f();
                    }
                    f72 f72Var2 = o22Var.k2;
                    if (f72Var2 != null) {
                        f72Var2.w.invalidate();
                    }
                } else if (i == 2) {
                    f72 f72Var3 = o22Var.k2;
                    if (f72Var3 != null) {
                        f72Var3.O();
                    }
                    Iterator it2 = hashMap.entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((lq6) ((Map.Entry) it2.next()).getValue()).c()) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    final boolean z5 = !z;
                    hm.d3(new Runnable(this) {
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
                                    o22 o22Var2 = chatAttachAlertPhotoLayout.b;
                                    a8 a8Var = chatAttachAlertPhotoLayout.d1;
                                    if (z52) {
                                        i2 = 2131751363;
                                    } else {
                                        i2 = 2131751087;
                                    }
                                    a8Var.setText(nd6.M0(i2, null));
                                    if (z52) {
                                        a8Var.setIcon(2131232383);
                                        o22Var2.X2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            o22Var2.X2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    a8Var.setAnimatedIcon(2131624132);
                                    o22Var2.X2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        o22Var2.X2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.x1;
                                    a8 a8Var2 = chatAttachAlertPhotoLayout.f1;
                                    if (z52) {
                                        i3 = 2131745316;
                                    } else {
                                        i3 = 2131745317;
                                    }
                                    a8Var2.setText(nd6.M0(i3, null));
                                    if (z52) {
                                        a8Var2.setIcon(2131231873);
                                        return;
                                    } else {
                                        a8Var2.setIcon(2131231870);
                                        return;
                                    }
                            }
                        }
                    }, 200L);
                    ArrayList arrayList2 = new ArrayList();
                    for (Map.Entry entry2 : hashMap.entrySet()) {
                        if (entry2.getValue() instanceof lq6) {
                            lq6 lq6Var2 = (lq6) entry2.getValue();
                            lq6Var2.z = Boolean.valueOf(z5);
                            lq6Var2.R = false;
                            arrayList2.add(Integer.valueOf(lq6Var2.C));
                        }
                    }
                    j62Var.N(new z52((byte) 1, arrayList2, z5));
                    if (o22Var.v2 != this) {
                        x62Var.f();
                    }
                    f72 f72Var4 = o22Var.k2;
                    if (f72Var4 != null) {
                        f72Var4.w.invalidate();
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
                            byte b = o22Var.N2;
                            org.telegram.ui.ActionBar.e eVar3 = o22Var.Z1;
                            if (b != 0) {
                                eVar3.startActivityForResult(createChooser, 14);
                            } else {
                                eVar3.startActivityForResult(createChooser, 1);
                            }
                        } else {
                            Intent intent3 = new Intent("android.intent.action.PICK");
                            intent3.setType("image/*");
                            byte b2 = o22Var.N2;
                            org.telegram.ui.ActionBar.e eVar4 = o22Var.Z1;
                            if (b2 != 0) {
                                eVar4.startActivityForResult(intent3, 14);
                            } else {
                                eVar4.startActivityForResult(intent3, 1);
                            }
                        }
                        o22Var.a(true);
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                } else if (i == 7) {
                    if (o22Var.v2 == o22Var.k2) {
                        z3 = false;
                    }
                    o22Var.K1(z3);
                } else if (i == 9) {
                    h2b.k1(getContext(), getStarsPrice(), true, new defpackage.c(this, (byte) 28), this.a);
                } else if (i >= 10) {
                    lu4 lu4Var = (lu4) this.W0.get(i - 10);
                    this.U0 = lu4Var;
                    lu4 lu4Var2 = this.V0;
                    TextView textView = this.y;
                    if (lu4Var == lu4Var2) {
                        textView.setText(nd6.M0(2131752171, null));
                    } else {
                        textView.setText(lu4Var.c);
                    }
                    x62Var.f();
                    this.w.f();
                    this.G.g1(0, -(j62Var.getPaddingTop() - getTopScrollOffset()));
                }
            }
        }
    }

    public final void w0() {
        boolean z;
        boolean z2;
        float f;
        o22 o22Var = this.b;
        if (!o22Var.c4 && this.w0 && CameraView.isCameraAllowed()) {
            if (this.Q == null) {
                boolean z3 = !ga6.e(360928);
                Context context = getContext();
                Boolean bool = this.p0;
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    z = o22Var.R3;
                }
                t62 t62Var = new t62(this, context, z, z3);
                this.Q = t62Var;
                org.telegram.ui.ActionBar.e eVar = o22Var.Z1;
                if ((eVar instanceof zv1) && ((zv1) eVar).x()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                t62Var.setRecordFile(hm.s0(z2));
                this.Q.setFocusable(true);
                this.Q.setFpsLimit(30);
                this.Q.setOutlineProvider(new dm0(this, (byte) 4));
                this.Q.setClipToOutline(true);
                this.Q.setContentDescription(nd6.M0(2131754847, null));
                dy0 dy0Var = o22Var.c;
                t62 t62Var2 = this.Q;
                int i = this.L0;
                dy0Var.addView(t62Var2, 1, new FrameLayout.LayoutParams(i, i));
                this.Q.setDelegate(new n62(this));
                t62 t62Var3 = this.Q;
                if (this.w0) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                t62Var3.setAlpha(f);
                this.Q.setEnabled(this.w0);
                if (this.O) {
                    this.Q.setVisibility(8);
                }
                if (!this.c0) {
                    W();
                }
                j62 j62Var = this.F;
                if (j62Var != null) {
                    j62Var.invalidate();
                }
                invalidate();
            }
            a7d a7dVar = this.m0;
            if (a7dVar != null) {
                a7dVar.b(false, 0.0f);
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
        o22 o22Var = this.b;
        if (o22Var != null && (o22Var.Z1 instanceof zv1)) {
            z = true;
        } else {
            z = false;
        }
        V(z);
    }

    public final void x0(boolean z) {
        Integer num;
        float f;
        a7d a7dVar = this.m0;
        if (a7dVar.getTag() != null && z) {
            Runnable runnable = this.o0;
            if (runnable != null) {
                hm.r(runnable);
            }
            a62 a62Var = new a62(this, (byte) 2);
            this.o0 = a62Var;
            hm.d3(a62Var, 2000L);
        } else if (a7dVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.n0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            a7dVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.n0 = animatorSet2;
            animatorSet2.setDuration(180L);
            AnimatorSet animatorSet3 = this.n0;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(a7dVar, View.ALPHA, f));
            this.n0.addListener(new i62(this, (byte) 1));
            this.n0.start();
            if (z) {
                a62 a62Var2 = new a62(this, (byte) 3);
                this.o0 = a62Var2;
                hm.d3(a62Var2, 2000L);
            }
        }
    }

    public final void y0() {
        List list;
        o62 o62Var = this.x;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = o62Var.b;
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
            Collections.sort(arrayList, new j01(list, (byte) 2));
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
            ld ldVar = new ld(getContext(), C1.M(lu4Var.d), lu4Var.c, lu4Var.e.length, this.a);
            o62Var.getPopupLayout().addView(ldVar);
            ldVar.setOnClickListener(new w0(this, i + 10, (byte) 4));
        }
    }

    @Override
    public final void z(int i, boolean z) {
        W();
        t62 t62Var = this.Q;
        if (t62Var != null) {
            t62Var.invalidateOutline();
            this.Q.invalidate();
        }
    }

    public final void z0() {
        j62 j62Var = this.F;
        if (j62Var != null) {
            for (int i = 0; i < j62Var.getChildCount(); i++) {
                View childAt = j62Var.getChildAt(i);
                if (childAt instanceof ma8) {
                    ((ma8) childAt).a.invalidate();
                }
            }
        }
    }
}
