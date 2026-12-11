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
public class ChatAttachAlertPhotoLayout extends p22 implements nu7 {
    public static boolean J1;
    public static final ArrayList K1 = new ArrayList();
    public static final HashMap L1 = new HashMap();
    public static final ArrayList M1 = new ArrayList();
    public static int N1 = -1;
    public static final w64 O1 = new w64((byte) 6);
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
    public final y62 K;
    public boolean K0;
    public final xs L;
    public boolean L0;
    public final n72 M;
    public float M0;
    public final d72 N;
    public float N0;
    public final TextView O;
    public boolean O0;
    public final Drawable P;
    public boolean P0;
    public final y62 Q;
    public final Rect Q0;
    public final js0 R;
    public float R0;
    public final n72 S;
    public boolean S0;
    public final l54 T;
    public boolean T0;
    public final dg9 U;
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
    public i72 e0;
    public int e1;
    public final j72 f0;
    public sw4 f1;
    public final g72 g0;
    public sw4 g1;
    public final ImageView[] h0;
    public ArrayList h1;
    public boolean i0;
    public vx4 i1;
    public final float[] j0;
    public vx4 j1;
    public final int[] k0;
    public final l62 k1;
    public float l0;
    public final k72 l1;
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
    public final db7 s1;
    public v62 t0;
    public final boolean t1;
    public final DecelerateInterpolator u0;
    public final po u1;
    public final jd v0;
    public boolean v1;
    public final ShutterButton w0;
    public final b72 w1;
    public final ocd x0;
    public final uh x1;
    public AnimatorSet y0;
    public vt6 y1;
    public Runnable z0;
    public final l62 z1;

    public ChatAttachAlertPhotoLayout(b32 b32Var, Context context, boolean z, boolean z2, ewb ewbVar) {
        super(b32Var, ewbVar, context);
        boolean z3;
        this.h0 = new ImageView[2];
        this.j0 = new float[2];
        this.k0 = new int[2];
        this.r0 = new int[5];
        this.u0 = new DecelerateInterpolator(1.5f);
        this.A0 = null;
        this.Q0 = new Rect();
        int M = am.M(80.0f);
        this.W0 = M;
        this.X0 = M;
        this.Y0 = (byte) 3;
        this.k1 = new l62(this, (byte) 4);
        k72 k72Var = new k72(this);
        this.l1 = k72Var;
        this.m1 = true;
        this.u1 = new po((int[]) null);
        this.w1 = new b72(this);
        this.z1 = new l62(this, (byte) 5);
        this.t1 = z;
        this.J = z2;
        ArrayList arrayList = zx4.a().c;
        if (!arrayList.contains(k72Var)) {
            arrayList.add(k72Var);
        }
        ru7.e().b(this, ru7.q4);
        dz dzVar = b32Var.b;
        b32 b32Var2 = this.d;
        if (b32Var2.Z1 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.v1 = z3;
        d72 d72Var = new d72(this, context, b32Var2.g2.x(), ewbVar, (byte) 0);
        this.N = d72Var;
        d72Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = jwb.j5;
        hxb.X(textView, i, ewbVar);
        textView.setText(jh6.M0(2131752197, null));
        textView.setTypeface(am.o());
        Drawable e = j10.e(context, 2131231259);
        this.P = e;
        hxb.x(this, e, i, ewbVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, am.M(10.0f), 0);
        d72Var.addView(textView, b1f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.E(true);
        j0(false);
        db7 db7Var = new db7(context, 2131624142, jh6.M0(2131752535, null), 2131624141, jh6.M0(2131752534, null), ewbVar);
        this.s1 = db7Var;
        db7Var.a(!this.d.h1, false);
        this.r1 = this.d.q2.e(7, 2131232430, jh6.M0(2131753942, null));
        this.d.q2.a(5);
        this.d.q2.e(4, 2131232275, jh6.M0(2131747454, null));
        this.o1 = this.d.q2.e(1, 2131232142, jh6.M0(2131745235, null));
        this.d.q2.e(0, 2131232421, jh6.M0(2131745234, null));
        this.d.q2.a(6);
        this.n1 = this.d.q2.e(3, 2131232386, jh6.M0(2131751113, null));
        this.p1 = this.d.q2.e(2, 2131231873, jh6.M0(2131745271, null));
        t7 t7Var = this.d.q2;
        t7Var.q();
        db7Var.setMinimumWidth(am.M(196.0f));
        db7Var.setTag(8);
        t7Var.b.addView(db7Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) db7Var.getLayoutParams();
        if (jh6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = am.M(48.0f);
        db7Var.setLayoutParams(layoutParams);
        db7Var.setOnClickListener(new u6(t7Var, (byte) 3));
        this.q1 = this.d.q2.e(9, 2131231817, jh6.M0(2131747388, null));
        this.d.q2.setFitSubItems(true);
        y62 y62Var = new y62(this, context, ewbVar, (byte) 1);
        this.Q = y62Var;
        y62Var.setFastScrollEnabled(1);
        y62Var.setFastScrollVisible(true);
        y62Var.getFastScroll().setAlpha(0.0f);
        y62Var.getFastScroll().a = false;
        y62Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        y62Var.getFastScroll().setClipToOutline(true);
        y62Var.getFastScroll().i0 = this.d.N0();
        n72 n72Var = new n72(this, context, z2);
        this.S = n72Var;
        y62Var.setAdapter(n72Var);
        qf9 b = y62Var.getRecycledViewPool().b(0);
        b.b = (byte) 64;
        ArrayList arrayList2 = b.a;
        while (arrayList2.size() > 64) {
            ah4.v(1, arrayList2);
        }
        this.Q.i(new l72(this));
        y62 y62Var2 = this.Q;
        j72 j72Var = new j72(this, y62Var2);
        this.f0 = j72Var;
        y62Var2.i(j72Var);
        n72 n72Var2 = this.S;
        for (int i2 = 0; i2 < 8; i2++) {
            n72Var2.h.add(n72Var2.L());
        }
        n72Var2.getClass();
        this.Q.setClipToPadding(false);
        this.Q.setItemAnimator(null);
        this.Q.setLayoutAnimation(null);
        this.Q.setVerticalScrollBarEnabled(false);
        hxb.H(this.Q, jwb.A5, ewbVar);
        addView(this.Q, b1f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.Q.setOnScrollListener(new e72(this, (byte) 0));
        js0 js0Var = new js0(this, this.W0, (byte) 2);
        this.R = js0Var;
        js0Var.O = new js1(this, (byte) 2);
        this.Q.setLayoutManager(js0Var);
        y62 y62Var3 = this.Q;
        uh uhVar = new uh(this, z2, ewbVar, (byte) 5);
        this.x1 = uhVar;
        y62Var3.setOnItemClickListener(uhVar);
        this.Q.setOnItemLongClickListener(new m62(this, (byte) 2));
        dg9 dg9Var = new dg9(new no6(this));
        this.U = dg9Var;
        this.Q.F.add(dg9Var);
        setBlur3Capture(this.Q);
        this.n = true;
        l54 l54Var = new l54(context, ewbVar);
        this.T = l54Var;
        l54Var.setText(jh6.M0(2131747842, null));
        l54Var.setOnTouchListener(null);
        l54Var.setTextSize(16);
        addView(l54Var, b1f.c(-2.0f, -1));
        if (this.m1) {
            l54Var.b();
        } else {
            l54Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        g72 g72Var = new g72(context, paint);
        this.g0 = g72Var;
        am.W3(g72Var, false, 1.0f, true, false);
        g72Var.setBackgroundResource(2131232805);
        g72Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        g72Var.setTextSize(1, 15.0f);
        g72Var.setTypeface(am.o());
        g72Var.setAlpha(0.0f);
        g72Var.setTextColor(-1);
        g72Var.setPadding(am.M(24.0f), am.M(5.0f), am.M(10.0f), am.M(5.0f));
        dzVar.addView(g72Var, b1f.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        jd jdVar = new jd((byte) 11, context, this);
        this.v0 = jdVar;
        jdVar.setVisibility(8);
        jdVar.setAlpha(0.0f);
        dzVar.addView(jdVar, b1f.e(-1, 126, 83));
        TextView textView2 = new TextView(context);
        this.B0 = textView2;
        textView2.setBackgroundResource(2131232562);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(am.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 2131232560, 0);
        textView2.setCompoundDrawablePadding(am.M(4.0f));
        textView2.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        dzVar.addView(textView2, b1f.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                i72 i72Var;
                i72 i72Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.i0 && (i72Var = chatAttachAlertPhotoLayout.e0) != null && i72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, 0.0f, am.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, property, -am.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(r63.f);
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
                        if (!chatAttachAlertPhotoLayout.E0 && (i72Var2 = chatAttachAlertPhotoLayout.e0) != null && i72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new x62(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        ocd ocdVar = new ocd(context);
        this.x0 = ocdVar;
        ocdVar.setVisibility(8);
        ocdVar.setAlpha(0.0f);
        dzVar.addView(ocdVar, b1f.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        ocdVar.setDelegate(new m62(this, (byte) 3));
        ?? view = new View(context);
        view.b = new DecelerateInterpolator();
        view.x = new osa((Object) view, (byte) 0);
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
        view.f = qsa.a;
        this.w0 = view;
        jdVar.addView((View) view, b1f.e(84, 84, 17));
        view.setDelegate(new w62(this, ewbVar, dzVar));
        view.setFocusable(true);
        view.setContentDescription(jh6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        jdVar.addView(imageView, b1f.e(48, 48, 21));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                i72 i72Var;
                i72 i72Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.i0 && (i72Var = chatAttachAlertPhotoLayout.e0) != null && i72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, am.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -am.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(r63.f);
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
                        if (!chatAttachAlertPhotoLayout.E0 && (i72Var2 = chatAttachAlertPhotoLayout.e0) != null && i72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new x62(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setContentDescription(jh6.M0(2131754747, null));
        int i3 = 0;
        for (int i4 = 2; i3 < i4; i4 = 2) {
            this.h0[i3] = new ImageView(context);
            this.h0[i3].setScaleType(ImageView.ScaleType.CENTER);
            this.h0[i3].setVisibility(4);
            this.v0.addView(this.h0[i3], b1f.e(48, 48, 51));
            this.h0[i3].setOnClickListener(new View.OnClickListener(this) {
                public final ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    i72 i72Var;
                    i72 i72Var2;
                    byte b2 = r2;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    switch (b2) {
                        case 0:
                            boolean z4 = ChatAttachAlertPhotoLayout.J1;
                            if (!chatAttachAlertPhotoLayout.i0 && (i72Var = chatAttachAlertPhotoLayout.e0) != null && i72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, am.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -am.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(r63.f);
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
                            if (!chatAttachAlertPhotoLayout.E0 && (i72Var2 = chatAttachAlertPhotoLayout.e0) != null && i72Var2.isInited()) {
                                chatAttachAlertPhotoLayout.o0 = false;
                                chatAttachAlertPhotoLayout.e0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new x62(chatAttachAlertPhotoLayout, (byte) 0));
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
        textView3.setText(jh6.M0(2131743842, null));
        textView3.setShadowLayer(am.M(3.33333f), 0.0f, am.M(0.666f), 1275068416);
        textView3.setPadding(am.M(6.0f), 0, am.M(6.0f), 0);
        this.v0.addView(textView3, b1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        y62 y62Var4 = new y62(this, context, ewbVar, (byte) 0);
        this.K = y62Var4;
        y62Var4.setVerticalScrollBarEnabled(true);
        n72 n72Var3 = new n72(this, context, false);
        this.M = n72Var3;
        y62Var4.setAdapter(n72Var3);
        for (int i5 = 0; i5 < 8; i5++) {
            n72Var3.h.add(n72Var3.L());
        }
        y62Var4.setClipToPadding(false);
        y62Var4.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        y62Var4.setItemAnimator(null);
        y62Var4.setLayoutAnimation(null);
        y62Var4.setOverScrollMode(2);
        y62Var4.setVisibility(4);
        y62Var4.setAlpha(0.0f);
        dzVar.addView(y62Var4, b1f.c(80.0f, -1));
        xs xsVar = new xs((byte) 3, 0, false);
        this.L = xsVar;
        y62Var4.setLayoutManager(xsVar);
        y62Var4.setOnItemClickListener(new m5((byte) 2));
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
                imageView.setContentDescription(jh6.M0(2131754909, null));
                return;
            case 1:
                imageView.setImageResource(2131231199);
                imageView.setContentDescription(jh6.M0(2131754910, null));
                return;
            case 2:
                imageView.setImageResource(2131231198);
                imageView.setContentDescription(jh6.M0(2131754911, null));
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
                if (entry.getValue() instanceof vt6) {
                    vt6 vt6Var = (vt6) entry.getValue();
                    if (vt6Var.d() && vt6Var.i()) {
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
            if (obj instanceof vt6) {
                charSequence = ((vt6) obj).a;
            } else if (obj instanceof zt6) {
                charSequence = ((zt6) obj).I;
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
                if ((entry.getValue() instanceof vt6) && ((vt6) entry.getValue()).d()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static void x0() {
        if (zx4.a().d == null) {
            MediaController.N();
        }
    }

    public final void A0(boolean z) {
        i72 i72Var;
        i72 i72Var2 = this.e0;
        if (i72Var2 != null && this.d0 == null) {
            b32 b32Var = this.d;
            if (!b32Var.N) {
                i72Var2.initTexture();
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
                y62 y62Var = this.K;
                if (isEmpty) {
                    textView2.setVisibility(4);
                    y62Var.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    y62Var.setVisibility(0);
                }
                if (b32Var.j0().w && isFocusable()) {
                    b32Var.j0().l();
                }
                ocd ocdVar = this.x0;
                ocdVar.setVisibility(0);
                ocdVar.setAlpha(0.0f);
                jd jdVar = this.v0;
                jdVar.setVisibility(0);
                jdVar.setTag(null);
                int[] iArr = this.r0;
                iArr[0] = 0;
                int i2 = this.W0;
                iArr[1] = i2;
                iArr[2] = am.M(2.0f) + (i2 << 1);
                this.C1 = 0.0f;
                this.B1 = true;
                i72 i72Var3 = this.e0;
                if (i72Var3 != null) {
                    i72Var3.setFpsLimit(-1);
                }
                b32Var.j(this);
                am.l3(b32Var, false);
                setAlertKeepScreenOn(true);
                y62 y62Var2 = this.Q;
                ImageView[] imageViewArr = this.h0;
                if (z) {
                    setCameraOpenProgress(0.0f);
                    this.p0 = true;
                    if (y62Var2 != null) {
                        y62Var2.invalidate();
                    }
                    this.u1.d();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(jdVar, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(y62Var, property, 1.0f));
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
                    animatorSet.setInterpolator(r63.f);
                    animatorSet.addListener(new x62(this, (byte) 2));
                    animatorSet.start();
                } else {
                    setCameraOpenProgress(1.0f);
                    jdVar.setAlpha(1.0f);
                    textView2.setAlpha(1.0f);
                    y62Var.setAlpha(1.0f);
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
                    b32Var.d3.h0();
                    i72 i72Var4 = this.e0;
                    if (i72Var4 != null) {
                        i72Var4.setSystemUiVisibility(1028);
                    }
                }
                this.n0 = true;
                j72 j72Var = this.f0;
                if (j72Var != null) {
                    j72Var.e = -1;
                }
                i72 i72Var5 = this.e0;
                if (i72Var5 != null) {
                    i72Var5.setImportantForAccessibility(2);
                }
                y62Var2.setImportantForAccessibility(4);
                y62Var2.invalidate();
                if (!ae6.e(360928) && (i72Var = this.e0) != null && i72Var.isInited()) {
                    this.e0.showTexture(true, z);
                }
            }
        }
    }

    @Override
    public final void B() {
        i72 i72Var = this.e0;
        if (i72Var != null) {
            i72Var.setVisibility(8);
        }
        for (Map.Entry entry : L1.entrySet()) {
            if (entry.getValue() instanceof vt6) {
                ((vt6) entry.getValue()).getClass();
            }
        }
        this.S.f();
    }

    public final void B0() {
        if (uma.u0) {
            A0(true);
            return;
        }
        b32 b32Var = this.d;
        v22 v22Var = b32Var.d3;
        if (v22Var != null) {
            v22Var.D0(0, false, true, 0, 0, 0L, b32Var.w0(), false, 0L);
        }
    }

    @Override
    public final void C() {
        boolean z;
        this.c0 = true;
        if (!(this.d.I1 instanceof v72) && !this.n0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            y62 y62Var = this.Q;
            int childCount = y62Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                } else if (y62Var.getChildAt(i) instanceof if8) {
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
        ViewPropertyAnimator withEndAction = this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(r63.j).withEndAction(new l62(this, (byte) 0));
        this.H1 = withEndAction;
        withEndAction.start();
        if (z) {
            i72 i72Var = this.e0;
            v0(true);
            if (i72Var != null) {
                i72Var.setVisibility(4);
                return;
            }
            return;
        }
        D0();
    }

    public final void C0(vt6 vt6Var, boolean z, boolean z2) {
        int i;
        hw1 hw1Var;
        hw1 hw1Var2;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2 = K1;
        b32 b32Var = this.d;
        if (vt6Var != null) {
            int i3 = vt6Var.C;
            arrayList2.add(vt6Var);
            L1.put(Integer.valueOf(i3), vt6Var);
            M1.add(Integer.valueOf(i3));
            b32Var.m1(0);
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
            org.telegram.ui.ActionBar.e eVar = b32Var.k1;
            org.telegram.ui.ActionBar.e eVar2 = b32Var.k1;
            if (eVar == null) {
                eVar = LaunchActivity.Q();
            }
            if (eVar != null) {
                PhotoViewer.r0().T1(eVar.getParentActivity(), null, this.c);
                PhotoViewer.r0().U1(b32Var);
                PhotoViewer r0 = PhotoViewer.r0();
                int i4 = b32Var.W2;
                boolean z3 = b32Var.X2;
                r0.h = i4;
                r0.n = z3;
                if (b32Var.G0 && b32Var.H0) {
                    hw1Var = (hw1) eVar2;
                    i = 11;
                } else {
                    if (b32Var.Z1 != 0) {
                        i = 1;
                    } else if (eVar2 instanceof hw1) {
                        hw1Var = (hw1) eVar2;
                        i = 2;
                    } else {
                        i = 5;
                    }
                    hw1Var = null;
                }
                boolean z4 = b32Var.I0;
                if (z4) {
                    i = 13;
                    hw1Var2 = null;
                } else {
                    hw1Var2 = hw1Var;
                }
                int i5 = i;
                if (b32Var.Z1 == 0 && !z4) {
                    List<Object> allPhotosArray = getAllPhotosArray();
                    i2 = arrayList2.size() - 1;
                    arrayList = allPhotosArray;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(vt6Var);
                    i2 = 0;
                    arrayList = arrayList3;
                }
                List<Object> list = arrayList;
                jt5 jt5Var = b32Var.R0;
                if (jt5Var != null && vt6Var != null) {
                    jt5Var.e = vt6Var.b;
                }
                PhotoViewer.r0().o1(list, i2, i5, false, new z62(this, z), hw1Var2);
                PhotoViewer.r0().G1(b32Var.R0);
                if (b32Var.H0) {
                    PhotoViewer.r0().V(null, null, false, b32Var.K0);
                    PhotoViewer.r0().u1();
                }
            }
        }
    }

    @Override
    public final void D(float f) {
        i72 i72Var = this.e0;
        if (i72Var != null) {
            i72Var.setAlpha(f);
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i != 0 && this.e0.getVisibility() != 0) {
                this.e0.setVisibility(0);
            } else if (i == 0 && this.e0.getVisibility() != 4) {
                this.e0.setVisibility(4);
            }
        }
    }

    public final void D0() {
        try {
            if (this.e0 != null) {
                CameraController.getInstance().stopPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void E0() {
        if (this.d.W0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.h0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(r63.f).start();
        }
        ViewPropertyAnimator duration = this.D0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        r63 r63Var = r63.f;
        duration.setInterpolator(r63Var).start();
        this.C0.animate().alpha(1.0f).setDuration(150L).setInterpolator(r63Var).start();
        am.U3(this.g0, false);
        am.r(this.t0);
        this.t0 = null;
        am.N3(am.X(getContext()));
    }

    public final void F0() {
        try {
            j0(false);
            if (this.e0 != null) {
                CameraController.getInstance().startPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            lf4.g(e, true);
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
    public final void H(boolean z) {
        k0();
        i72 i72Var = this.e0;
        if (i72Var != null) {
            i72Var.invalidateOutline();
            this.e0.invalidate();
        }
    }

    public final void I0(int i, final boolean z) {
        PhotoViewer r0 = PhotoViewer.r0();
        if (i == -1) {
            i = r0.O4;
        }
        AbstractList abstractList = r0.g7;
        if (abstractList != null && !abstractList.isEmpty() && i < abstractList.size() && (abstractList.get(i) instanceof vt6) && ((vt6) abstractList.get(i)).M) {
            final vt6 vt6Var = (vt6) abstractList.get(i);
            this.Q.N(new tv2() {
                @Override
                public final void accept(Object obj) {
                    View view = (View) obj;
                    boolean z2 = ChatAttachAlertPhotoLayout.J1;
                    if (view instanceof of8) {
                        of8 of8Var = (of8) view;
                        if (of8Var.getPhotoEntry() == vt6Var) {
                            of8Var.d(z, Float.valueOf(250.0f));
                            long starsPrice = ChatAttachAlertPhotoLayout.this.getStarsPrice();
                            boolean z3 = true;
                            if (ChatAttachAlertPhotoLayout.L1.size() <= 1) {
                                z3 = false;
                            }
                            of8Var.g(starsPrice, z3);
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
        b32 b32Var = this.d;
        if (i == 8) {
            b32Var.T0(!b32Var.h1, true);
            this.s1.a(!b32Var.h1, true);
            qta qtaVar = b32Var.h2;
            if (qtaVar != null) {
                qtaVar.w(true);
            }
            t7 t7Var = b32Var.q2;
            if (t7Var != null) {
                t7Var.p();
            }
        } else if ((i == 0 || i == 1) && b32Var.W2 > 0 && M1.size() > 1 && (h0 = b32Var.h0()) != null && !ve2.N(h0) && h0.slowmode_enabled) {
            ck.L(getContext(), jh6.M0(2131744960, null), jh6.M0(2131744952, null), null, null, this.c).o();
        } else {
            ewb ewbVar = this.c;
            HashMap hashMap = L1;
            if (i == 0) {
                ca7 ca7Var = b32Var.L2;
                org.telegram.ui.ActionBar.e eVar = b32Var.k1;
                if (ca7Var == null && (eVar instanceof hw1) && ((hw1) eVar).X7()) {
                    ck.I(getContext(), ((hw1) eVar).a(), new m62(this, (byte) 0), ewbVar);
                } else {
                    ck.X(b32Var.N2, b32Var.k0(), b32Var.f0() + hashMap.size(), new xkc(this) {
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
                                    b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                                    b32Var2.C();
                                    b32Var2.d3.D0(7, false, true, 0, 0, 0L, b32Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.J1;
                                    b32 b32Var3 = chatAttachAlertPhotoLayout.d;
                                    b32Var3.C();
                                    b32Var3.d3.D0(4, true, true, 0, 0, 0L, b32Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else if (i == 1) {
                ca7 ca7Var2 = b32Var.L2;
                org.telegram.ui.ActionBar.e eVar2 = b32Var.k1;
                if (ca7Var2 == null && (eVar2 instanceof hw1) && ((hw1) eVar2).X7()) {
                    ck.I(getContext(), ((hw1) eVar2).a(), new m62(this, (byte) 1), ewbVar);
                } else {
                    ck.X(b32Var.N2, b32Var.k0(), b32Var.f0() + hashMap.size(), new xkc(this) {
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
                                    b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                                    b32Var2.C();
                                    b32Var2.d3.D0(7, false, true, 0, 0, 0L, b32Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.J1;
                                    b32 b32Var3 = chatAttachAlertPhotoLayout.d;
                                    b32Var3.C();
                                    b32Var3.d3.D0(4, true, true, 0, 0, 0L, b32Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else {
                n72 n72Var = this.S;
                y62 y62Var = this.Q;
                if (i == 3) {
                    v72 v72Var = b32Var.w1;
                    if (v72Var != null) {
                        v72Var.g0();
                    }
                    Iterator it = hashMap.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((vt6) ((Map.Entry) it.next()).getValue()).M) {
                                z2 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                    final boolean z4 = !z2;
                    am.g3(new Runnable(this) {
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
                                    b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                                    c8 c8Var = chatAttachAlertPhotoLayout.n1;
                                    if (z5) {
                                        i2 = 2131751389;
                                    } else {
                                        i2 = 2131751113;
                                    }
                                    c8Var.setText(jh6.M0(i2, null));
                                    if (z5) {
                                        c8Var.setIcon(2131232387);
                                        b32Var2.q2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            b32Var2.q2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    c8Var.setAnimatedIcon(2131624135);
                                    b32Var2.q2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        b32Var2.q2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.J1;
                                    c8 c8Var2 = chatAttachAlertPhotoLayout.p1;
                                    if (z5) {
                                        i3 = 2131745270;
                                    } else {
                                        i3 = 2131745271;
                                    }
                                    c8Var2.setText(jh6.M0(i3, null));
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
                        if (entry.getValue() instanceof vt6) {
                            vt6 vt6Var = (vt6) entry.getValue();
                            vt6Var.M = z4;
                            vt6Var.R = false;
                            arrayList.add(Integer.valueOf(vt6Var.C));
                        }
                    }
                    y62Var.N(new p62((byte) 0, arrayList, z4));
                    if (b32Var.H1 != this) {
                        n72Var.f();
                    }
                    v72 v72Var2 = b32Var.w1;
                    if (v72Var2 != null) {
                        v72Var2.M.invalidate();
                    }
                } else if (i == 2) {
                    v72 v72Var3 = b32Var.w1;
                    if (v72Var3 != null) {
                        v72Var3.g0();
                    }
                    Iterator it2 = hashMap.entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((vt6) ((Map.Entry) it2.next()).getValue()).c()) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    final boolean z5 = !z;
                    am.g3(new Runnable(this) {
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
                                    b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                                    c8 c8Var = chatAttachAlertPhotoLayout.n1;
                                    if (z52) {
                                        i2 = 2131751389;
                                    } else {
                                        i2 = 2131751113;
                                    }
                                    c8Var.setText(jh6.M0(i2, null));
                                    if (z52) {
                                        c8Var.setIcon(2131232387);
                                        b32Var2.q2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            b32Var2.q2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    c8Var.setAnimatedIcon(2131624135);
                                    b32Var2.q2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        b32Var2.q2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.J1;
                                    c8 c8Var2 = chatAttachAlertPhotoLayout.p1;
                                    if (z52) {
                                        i3 = 2131745270;
                                    } else {
                                        i3 = 2131745271;
                                    }
                                    c8Var2.setText(jh6.M0(i3, null));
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
                        if (entry2.getValue() instanceof vt6) {
                            vt6 vt6Var2 = (vt6) entry2.getValue();
                            vt6Var2.z = Boolean.valueOf(z5);
                            vt6Var2.R = false;
                            arrayList2.add(Integer.valueOf(vt6Var2.C));
                        }
                    }
                    y62Var.N(new p62((byte) 1, arrayList2, z5));
                    if (b32Var.H1 != this) {
                        n72Var.f();
                    }
                    v72 v72Var4 = b32Var.w1;
                    if (v72Var4 != null) {
                        v72Var4.M.invalidate();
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
                            byte b = b32Var.Z1;
                            org.telegram.ui.ActionBar.e eVar3 = b32Var.k1;
                            if (b != 0) {
                                eVar3.startActivityForResult(createChooser, 14);
                            } else {
                                eVar3.startActivityForResult(createChooser, 1);
                            }
                        } else {
                            Intent intent3 = new Intent("android.intent.action.PICK");
                            intent3.setType("image/*");
                            byte b2 = b32Var.Z1;
                            org.telegram.ui.ActionBar.e eVar4 = b32Var.k1;
                            if (b2 != 0) {
                                eVar4.startActivityForResult(intent3, 14);
                            } else {
                                eVar4.startActivityForResult(intent3, 1);
                            }
                        }
                        b32Var.W(true);
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                } else if (i == 7) {
                    if (b32Var.H1 == b32Var.w1) {
                        z3 = false;
                    }
                    b32Var.s1(z3);
                } else if (i == 9) {
                    t7b.l1(getContext(), getStarsPrice(), true, new defpackage.c(this, (byte) 28), this.c);
                } else if (i >= 10) {
                    sw4 sw4Var = (sw4) this.h1.get(i - 10);
                    this.f1 = sw4Var;
                    sw4 sw4Var2 = this.g1;
                    TextView textView = this.O;
                    if (sw4Var == sw4Var2) {
                        textView.setText(jh6.M0(2131752197, null));
                    } else {
                        textView.setText(sw4Var.c);
                    }
                    b32Var.E(true);
                    n72Var.f();
                    this.M.f();
                    this.R.g1(0, -(y62Var.getPaddingTop() - getTopScrollOffset()));
                }
            }
        }
    }

    public final boolean J0() {
        if (!this.K0) {
            b32 b32Var = this.d;
            if (!b32Var.G0) {
                if (!(b32Var.k1 instanceof hw1) && !b32Var.c2 && b32Var.Z1 != 2) {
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
        b32 b32Var = this.d;
        if (b32Var != null && (b32Var.k1 instanceof hw1)) {
            z = true;
        } else {
            z = false;
        }
        j0(z);
    }

    public final void K0(yc0 yc0Var, TLRPC.VideoSize videoSize, long j) {
        boolean z;
        b32 b32Var = this.d;
        wc0 wc0Var = new wc0(b32Var.V0, b32Var.R0);
        jt5 jt5Var = b32Var.R0;
        if (jt5Var != null && jt5Var.c == 2) {
            z = false;
        } else {
            z = true;
        }
        wc0Var.Q = z;
        b32Var.k1.presentFragment(wc0Var);
        if (yc0Var != null) {
            wc0Var.s0(yc0Var);
        }
        if (videoSize != null) {
            wc0Var.t0(videoSize);
        }
        if (j != 0) {
            wc0Var.r0(j);
        }
        wc0Var.I = new q11(this, wc0Var, (byte) 25);
    }

    @Override
    public final void L() {
        ShutterButton shutterButton = this.w0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.c1;
        i72 i72Var = this.e0;
        qsa qsaVar = qsa.a;
        qsa qsaVar2 = qsa.b;
        if (!z) {
            if (i72Var != null && shutterButton.getState() == qsaVar2) {
                E0();
                CameraController.getInstance().stopVideoRecording(this.e0.getCameraSession(), false);
                shutterButton.a(qsaVar);
            }
            if (this.n0) {
                p0(false);
            }
            v0(true);
            return;
        }
        if (i72Var != null && shutterButton.getState() == qsaVar2) {
            shutterButton.a(qsaVar);
        }
        this.c1 = false;
    }

    public final void L0() {
        boolean z;
        boolean z2;
        float f;
        b32 b32Var = this.d;
        if (!b32Var.g3 && this.H0 && CameraView.isCameraAllowed()) {
            if (this.e0 == null) {
                boolean z3 = !ae6.e(360928);
                Context context = getContext();
                Boolean bool = this.A0;
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    z = b32Var.Y2;
                }
                i72 i72Var = new i72(this, context, z, z3);
                this.e0 = i72Var;
                org.telegram.ui.ActionBar.e eVar = b32Var.k1;
                if ((eVar instanceof hw1) && ((hw1) eVar).z()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i72Var.setRecordFile(am.t0(z2));
                this.e0.setFocusable(true);
                this.e0.setFpsLimit(30);
                this.e0.setOutlineProvider(new lm0(this, (byte) 4));
                this.e0.setClipToOutline(true);
                this.e0.setContentDescription(jh6.M0(2131754847, null));
                dz dzVar = b32Var.b;
                int i = this.W0;
                dzVar.addView(this.e0, dzVar.indexOfChild(b32Var.d) + 1, new FrameLayout.LayoutParams(i, i));
                this.e0.setDelegate(new c72(this));
                i72 i72Var2 = this.e0;
                if (this.H0) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                i72Var2.setAlpha(f);
                this.e0.setEnabled(this.H0);
                if (this.c0) {
                    this.e0.setVisibility(8);
                }
                if (!this.n0) {
                    k0();
                }
                y62 y62Var = this.Q;
                if (y62Var != null) {
                    y62Var.invalidate();
                }
                invalidate();
            }
            ocd ocdVar = this.x0;
            if (ocdVar != null) {
                ocdVar.b(false, 0.0f);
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
        ocd ocdVar = this.x0;
        if (ocdVar.getTag() != null && z) {
            Runnable runnable = this.z0;
            if (runnable != null) {
                am.r(runnable);
            }
            l62 l62Var = new l62(this, (byte) 1);
            this.z0 = l62Var;
            am.g3(l62Var, 2000L);
        } else if (ocdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.y0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            ocdVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.y0 = animatorSet2;
            animatorSet2.setDuration(180L);
            AnimatorSet animatorSet3 = this.y0;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(ocdVar, View.ALPHA, f));
            this.y0.addListener(new x62(this, (byte) 1));
            this.y0.start();
            if (z) {
                l62 l62Var2 = new l62(this, (byte) 2);
                this.z0 = l62Var2;
                am.g3(l62Var2, 2000L);
            }
        }
    }

    @Override
    public final void N(int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.N(int, int):void");
    }

    public final void N0() {
        List list;
        d72 d72Var = this.N;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = d72Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.H0) {
            if (this.i1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean J0 = J0();
                vx4 vx4Var = this.i1;
                if (J0) {
                    list = vx4Var.h;
                } else {
                    list = vx4Var.i;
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
                sw4 sw4Var = (sw4) this.h1.get(i);
                vc vcVar = new vc(getContext(), O1.M(sw4Var.d), sw4Var.c, sw4Var.e.length, this.c);
                d72Var.getPopupLayout().addView(vcVar);
                vcVar.setOnClickListener(new w0(this, i + 10, (byte) 4));
            }
        }
        this.d.E(true);
    }

    @Override
    public final void O() {
        b32 b32Var = this.d;
        if (b32Var.isShowing() && !b32Var.N && !PhotoViewer.r0().V0()) {
            j0(false);
        }
    }

    public final void O0() {
        y62 y62Var = this.Q;
        if (y62Var != null) {
            for (int i = 0; i < y62Var.getChildCount(); i++) {
                View childAt = y62Var.getChildAt(i);
                if (childAt instanceof of8) {
                    ((of8) childAt).a.invalidate();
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
        if (this.d.k1 instanceof hw1) {
            y62 y62Var = this.Q;
            int childCount = y62Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = M1;
                if (i >= childCount) {
                    break;
                }
                View childAt = y62Var.getChildAt(i);
                if (childAt instanceof of8) {
                    of8 of8Var = (of8) childAt;
                    vt6 t0 = t0(((Integer) of8Var.getTag()).intValue());
                    if (t0 != null) {
                        of8Var.setNum(arrayList.indexOf(Integer.valueOf(t0.C)));
                    }
                }
                i++;
            }
            y62 y62Var2 = this.K;
            int childCount2 = y62Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = y62Var2.getChildAt(i2);
                if (childAt2 instanceof of8) {
                    of8 of8Var2 = (of8) childAt2;
                    vt6 t02 = t0(((Integer) of8Var2.getTag()).intValue());
                    if (t02 != null) {
                        of8Var2.setNum(arrayList.indexOf(Integer.valueOf(t02.C)));
                    }
                }
            }
        }
    }

    @Override
    public final boolean Q(int i) {
        if (this.n0) {
            if (i == 24 || i == 25 || i == 79 || i == 85) {
                ((w62) this.w0.getDelegate()).a();
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Q0() {
        ArrayList arrayList;
        n72 n72Var;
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
        b32 b32Var = this.d;
        org.telegram.ui.ActionBar.e eVar = b32Var.k1;
        org.telegram.ui.ActionBar.e eVar2 = b32Var.k1;
        if (eVar instanceof hw1) {
            y62 y62Var = this.Q;
            int childCount = y62Var.getChildCount();
            int i2 = 0;
            while (true) {
                arrayList = M1;
                n72Var = this.S;
                hashMap = L1;
                int i3 = -1;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = y62Var.getChildAt(i2);
                if (childAt instanceof of8) {
                    of8 of8Var = (of8) childAt;
                    int S = RecyclerView.S(childAt);
                    if (n72Var.f && S > this.Y0) {
                        S--;
                    }
                    if (n72Var.d && this.f1 == this.g1) {
                        S--;
                    }
                    vt6 t0 = t0(S);
                    if (t0 != null && t0.M) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    of8Var.setHasSpoiler(z5);
                    if (t0 != null && t0.c()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    of8Var.setHighQuality(z6);
                    if ((eVar2 instanceof hw1) && b32Var.X2) {
                        if (t0 != null) {
                            i3 = arrayList.indexOf(Integer.valueOf(t0.C));
                        }
                        if (t0 != null && hashMap.containsKey(Integer.valueOf(t0.C))) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        of8Var.c(i3, z8, true);
                    } else {
                        if (t0 != null && hashMap.containsKey(Integer.valueOf(t0.C))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        of8Var.c(-1, z7, true);
                    }
                }
                i2++;
            }
            y62 y62Var2 = this.K;
            int childCount2 = y62Var2.getChildCount();
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = y62Var2.getChildAt(i4);
                if (childAt2 instanceof of8) {
                    of8 of8Var2 = (of8) childAt2;
                    int S2 = RecyclerView.S(childAt2);
                    if (n72Var.f && S2 > this.Y0) {
                        S2--;
                    }
                    if (n72Var.d && this.f1 == this.g1) {
                        S2--;
                    }
                    vt6 t02 = t0(S2);
                    if (t02 != null && t02.M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    of8Var2.setHasSpoiler(z);
                    if (t02 != null && t02.c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    of8Var2.setHighQuality(z2);
                    if ((eVar2 instanceof hw1) && b32Var.X2) {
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
                        of8Var2.c(i, z4, true);
                    } else {
                        if (t02 != null && hashMap.containsKey(Integer.valueOf(t02.C))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        of8Var2.c(-1, z3, true);
                    }
                }
            }
        }
    }

    public final void R0(boolean z) {
        TextView textView = this.B0;
        if (textView != null) {
            b32 b32Var = this.d;
            byte b = b32Var.Z1;
            ny0 ny0Var = b32Var.v2;
            if (b == 0 && !b32Var.c2 && !b32Var.I0) {
                HashMap hashMap = L1;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                for (Map.Entry entry : hashMap.entrySet()) {
                    if (((vt6) entry.getValue()).b) {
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
                        textView.setText(jh6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                        if (max != this.b0 || z) {
                            ny0Var.setText(jh6.G(max, "MediaSelected", new Object[0]));
                        }
                    } else {
                        textView.setText(jh6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                        if (max != this.b0 || z) {
                            ny0Var.setText(jh6.G(max, "VideosSelected", new Object[0]));
                        }
                    }
                } else {
                    textView.setText(jh6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                    if (max != this.b0 || z) {
                        ny0Var.setText(jh6.G(max, "PhotosSelected", new Object[0]));
                    }
                }
                if (max > 1) {
                    z2 = true;
                }
                b32Var.N0 = z2;
                b32Var.E(true);
                this.b0 = max;
            }
        }
    }

    @Override
    public final void T(p22 p22Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.H1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.N.setVisibility(0);
        boolean z = p22Var instanceof v72;
        TextView textView = this.O;
        if (!z) {
            o0();
            textView.setAlpha(1.0f);
        } else {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(r63.j);
            this.H1 = interpolator;
            interpolator.start();
        }
        b32 b32Var = this.d;
        b32Var.g2.setTitle("");
        b32Var.E(true);
        if (!z) {
            this.R.g1(0, 0);
        }
        k0();
        F0();
    }

    @Override
    public final void U() {
        this.c0 = false;
        i72 i72Var = this.e0;
        if (i72Var != null) {
            i72Var.setVisibility(0);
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
        i72 i72Var = this.e0;
        if (i72Var != null && i72Var.isInited() && !this.c0) {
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
        vt6 vt6Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = M1;
            if (i < arrayList.size()) {
                if (i == 0) {
                    Object obj = arrayList.get(i);
                    HashMap hashMap = L1;
                    Object obj2 = hashMap.get(obj);
                    if (obj2 instanceof vt6) {
                        vt6 clone = ((vt6) obj2).clone();
                        CharSequence[] charSequenceArr = {editable};
                        clone.n = rx6.d0(djc.t0).Y(charSequenceArr, false, true);
                        clone.a = charSequenceArr[0];
                        vt6Var = clone;
                    } else {
                        boolean z = obj2 instanceof zt6;
                        vt6Var = obj2;
                        if (z) {
                            zt6 clone2 = ((zt6) obj2).clone();
                            CharSequence[] charSequenceArr2 = {editable};
                            clone2.n = rx6.d0(djc.t0).Y(charSequenceArr2, false, true);
                            clone2.I = charSequenceArr2[0];
                            vt6Var = clone2;
                        }
                    }
                    hashMap.put(obj, vt6Var);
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
        if (i == ru7.q4) {
            j0(false);
        }
    }

    @Override
    public final boolean e() {
        for (Map.Entry entry : L1.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof vt6) {
                if (((vt6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof zt6) && ((zt6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final int e0(vt6 vt6Var, int i) {
        boolean z;
        Integer valueOf = Integer.valueOf(vt6Var.C);
        HashMap hashMap = L1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = M1;
        if (containsKey) {
            vt6Var.N = 0L;
            vt6Var.M = false;
            vt6Var.O = null;
            vt6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            R0(false);
            P0();
            if (i >= 0) {
                vt6Var.e();
                this.w1.X(i);
            }
            return indexOf;
        }
        vt6Var.N = getStarsPrice();
        if (getStarsPrice() > 0) {
            z = true;
        } else {
            z = false;
        }
        vt6Var.M = z;
        vt6Var.R = false;
        if (u0()) {
            vt6Var.O = Boolean.valueOf(!h0());
        }
        vt6Var.z = Boolean.valueOf(vt6Var.c());
        boolean l0 = l0(true);
        hashMap.put(valueOf, vt6Var);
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
        i72 i72Var = this.e0;
        if (i72Var != null) {
            if (!this.n0) {
                i72Var.setTranslationX(this.j0[0]);
            }
            int i = this.W0;
            int M = am.M(2.0f) + (i << 1);
            if (!this.n0) {
                this.e0.setClipTop((int) this.l0);
                this.e0.setClipBottom((int) this.m0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
                if (layoutParams.height != M || layoutParams.width != i) {
                    layoutParams.width = i;
                    layoutParams.height = M;
                    this.e0.setLayoutParams(layoutParams);
                    am.f3(new gz1(this, layoutParams, (byte) 21));
                }
            }
        }
    }

    public final void g0() {
        boolean z;
        View view;
        vw4 vw4Var;
        int i;
        sw4 sw4Var;
        boolean z2;
        boolean z3;
        int i2;
        sw4 sw4Var2;
        sw4 sw4Var3;
        sw4 sw4Var4;
        if (this.j1 == null) {
            return;
        }
        if (PhotoViewer.r0().V0() && !MediaController.M1) {
            am.g3(this.k1, 500L);
            return;
        }
        vx4 vx4Var = this.j1;
        po poVar = null;
        this.j1 = null;
        sw4 sw4Var5 = this.f1;
        if (sw4Var5 == this.g1) {
            z = true;
        } else {
            z = false;
        }
        n72 n72Var = this.S;
        Object[] O = n72Var.O();
        js0 js0Var = this.R;
        int K0 = js0Var.K0();
        if (K0 != -1) {
            view = js0Var.m(K0);
        } else {
            view = null;
        }
        y62 y62Var = this.Q;
        if (view != null) {
            i = kf9.y(view) - y62Var.getPaddingTop();
            if (K0 < O.length) {
                Object obj = O[K0];
                if ((obj instanceof vw4) && (sw4Var4 = this.f1) != null) {
                    vw4[] vw4VarArr = sw4Var4.e;
                    if (vw4VarArr.length > 0 && obj != vw4VarArr[0]) {
                        vw4Var = (vw4) obj;
                    }
                }
            }
            vw4Var = null;
        } else {
            vw4Var = null;
            i = 0;
            K0 = -1;
        }
        this.i1 = vx4Var;
        O1.W(vx4Var, new p32((byte) 8));
        if (vx4Var == null) {
            sw4Var = null;
        } else if (J0()) {
            sw4Var = vx4Var.e;
        } else {
            sw4Var = vx4Var.f;
        }
        this.g1 = sw4Var;
        sw4 sw4Var6 = this.f1;
        b32 b32Var = this.d;
        if (sw4Var6 != null && !z && (b32Var == null || !b32Var.H0)) {
            sw4 d = vx4Var.d(sw4Var6);
            if (d != null) {
                sw4Var3 = d;
            } else {
                sw4Var3 = this.g1;
            }
            this.f1 = sw4Var3;
            if (d == null) {
                this.O.setText(jh6.M0(2131752197, null));
            }
        } else {
            this.f1 = sw4Var;
        }
        this.m1 = false;
        this.T.c();
        if (sw4Var5 != null && (sw4Var2 = this.f1) != null && sw4Var5.a == sw4Var2.a && sw4Var5.b == sw4Var2.b) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (y62Var.H && b32Var.isShowing() && b32Var.H1 == this) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && z3) {
            vw4[] vw4VarArr2 = sw4Var5.e;
            vw4[] vw4VarArr3 = this.f1.e;
            ?? obj2 = new Object();
            obj2.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= vw4VarArr2.length && i4 >= vw4VarArr3.length) {
                    break;
                } else if (i3 < vw4VarArr2.length && i4 < vw4VarArr3.length) {
                    vw4 vw4Var2 = vw4VarArr2[i3];
                    vw4 vw4Var3 = vw4VarArr3[i4];
                    if (vw4Var2 != vw4Var3) {
                        int a = vw4.a(vw4Var2, vw4Var3);
                        if (a == 0) {
                            if (!vw4Var2.c(vw4Var3)) {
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
                } else if (i3 < vw4VarArr2.length) {
                    obj2.a(0, i4, vw4VarArr2.length - i3);
                    i3 = vw4VarArr2.length;
                } else {
                    obj2.a(1, i4, vw4VarArr3.length - i4);
                    i4 = vw4VarArr3.length;
                }
            }
            poVar = new po(obj2.a, obj2.b, obj2.c, (int[]) obj2.e);
        }
        Object[] O2 = n72Var.O();
        if (poVar != null && poVar.d + poVar.e <= 300) {
            i2 = 0;
            m58.a(new a72(O, O2), false).c(n72Var);
            n72Var.m(0, n72Var.b());
        } else {
            i2 = 0;
            n72Var.f();
        }
        if (K0 != -1 && z2 && z3) {
            if (vw4Var != null) {
                while (true) {
                    if (i2 >= O2.length) {
                        break;
                    }
                    Object obj3 = O2[i2];
                    if (obj3 instanceof vw4) {
                        vw4 vw4Var4 = (vw4) obj3;
                        if (vw4Var4.a == vw4Var.a && vw4Var4.c == vw4Var.c) {
                            K0 = i2;
                            break;
                        }
                    }
                    i2++;
                }
            }
            if (K0 < O2.length) {
                js0Var.g1(K0, i);
            }
        }
        this.M.f();
        N0();
    }

    public List<Object> getAllPhotosArray() {
        sw4 sw4Var = this.f1;
        ArrayList arrayList = K1;
        if (sw4Var != null) {
            return new lx4(arrayList, this.f1.e, O1);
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
        y62 y62Var = this.Q;
        int childCount = y62Var.getChildCount();
        l54 l54Var = this.T;
        if (childCount <= 0) {
            y62Var.setTopGlowOffset(y62Var.getPaddingTop());
            l54Var.setTranslationY(0.0f);
            return Integer.MAX_VALUE;
        }
        View childAt = y62Var.getChildAt(0);
        ie9 ie9Var = (ie9) y62Var.H(childAt);
        int top = childAt.getTop() - this.I1;
        int M = am.M(7.0f);
        if (top < am.M(7.0f) || ie9Var == null || ie9Var.b() != 0) {
            top = M;
        }
        l54Var.setTranslationY(y62Var.getTranslationY() + ((((getMeasuredHeight() - top) - am.M(50.0f)) - l54Var.getMeasuredHeight()) / 2.0f) + top);
        y62Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return am.M(56.0f) + getListTopPadding();
    }

    @Override
    public w22 getHeaderSpec() {
        CharSequence charSequence;
        w22 headerSpec = super.getHeaderSpec();
        l62 l62Var = null;
        TextView textView = this.O;
        if (textView != null) {
            charSequence = textView.getText();
        } else {
            charSequence = null;
        }
        headerSpec.a = charSequence;
        ArrayList arrayList = this.h1;
        if (arrayList != null && !arrayList.isEmpty()) {
            l62Var = this.z1;
        }
        headerSpec.b = l62Var;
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
            if (obj instanceof vt6) {
                vt6 vt6Var = (vt6) obj;
                if (!vt6Var.b && vt6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : L1.values()) {
            if (obj instanceof vt6) {
                vt6 vt6Var = (vt6) obj;
                if (vt6Var.c() && !vt6Var.b && vt6Var.s == null) {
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
            return ((vt6) ((Map.Entry) it.next()).getValue()).N;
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
            i = jwb.Wg;
        } else {
            i = jwb.j5;
        }
        int i5 = jwb.c7;
        ewb ewbVar = this.c;
        this.T.setTextColor(jwb.w0(i5, ewbVar));
        int i6 = jwb.A5;
        y62 y62Var = this.Q;
        hxb.H(y62Var, i6, ewbVar);
        y62Var.L(0);
        hxb.X(this.O, i, ewbVar);
        if (z) {
            i2 = jwb.Wg;
        } else {
            i2 = jwb.E8;
        }
        int w0 = jwb.w0(i2, ewbVar);
        d72 d72Var = this.N;
        d72Var.O(w0, false);
        if (z) {
            i3 = jwb.Wg;
        } else {
            i3 = jwb.E8;
        }
        d72Var.O(jwb.w0(i3, ewbVar), true);
        if (z) {
            i4 = jwb.Yg;
        } else {
            i4 = jwb.G8;
        }
        d72Var.I(jwb.w0(i4, ewbVar));
        jwb.C1(jwb.w0(i, ewbVar), this.P);
    }

    @Override
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.T);
    }

    public final void j0(boolean z) {
        org.telegram.ui.ActionBar.e eVar;
        boolean z2;
        n72 n72Var;
        b32 b32Var = this.d;
        boolean z3 = b32Var.W0;
        org.telegram.ui.ActionBar.e eVar2 = b32Var.k1;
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
                if (!uma.u0) {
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
                        if (z || uma.K0) {
                            CameraController.getInstance().initCamera(null);
                        }
                        z6 = CameraController.getInstance().isCameraInitied();
                        this.Z0 = z6;
                    }
                }
                if ((z4 != z6 || z5 != this.a1) && (n72Var = this.S) != null) {
                    n72Var.f();
                }
                if (!b32Var.W0 && b32Var.isShowing() && this.Z0 && b32Var.f.b != 0 && !this.n0) {
                    L0();
                }
            }
        }
    }

    public final void k0() {
        zf9 L;
        float[] fArr;
        float f;
        float f2;
        float f3;
        if (!PhotoViewer.C0() || PhotoViewer.r0().o5 == null || !PhotoViewer.r0().o5.W) {
            i72 i72Var = this.e0;
            if (i72Var != null) {
                i72Var.invalidateOutline();
            }
            y62 y62Var = this.Q;
            zf9 L2 = y62Var.L(this.Y0 - 1);
            if (L2 != null) {
                L2.a.invalidateOutline();
            }
            if ((!this.S.d || !this.Z0 || this.f1 != this.g1) && (L = y62Var.L(0)) != null) {
                L.a.invalidateOutline();
            }
            i72 i72Var2 = this.e0;
            if (i72Var2 != null) {
                i72Var2.invalidate();
            }
            b32 b32Var = this.d;
            g72 g72Var = this.g0;
            if (g72Var != null) {
                ((ViewGroup.MarginLayoutParams) g72Var.getLayoutParams()).topMargin = am.M(2.0f) + b32Var.T.c;
            }
            if (!this.Z0) {
                return;
            }
            int childCount = y62Var.getChildCount();
            int i = 0;
            while (true) {
                fArr = this.j0;
                if (i >= childCount) {
                    break;
                }
                View childAt = y62Var.getChildAt(i);
                if (childAt instanceof if8) {
                    if (childAt.isAttachedToWindow()) {
                        float y = getY() + y62Var.getY() + childAt.getY();
                        float y2 = b32Var.d.getY() + y;
                        float x = (b32Var.d.getX() + (getX() + (y62Var.getX() + childAt.getX()))) - b32Var.T.b;
                        b32Var.T();
                        hz hzVar = b32Var.f3;
                        if (hzVar.F > 0.0f) {
                            f = hzVar.E;
                        } else {
                            f = hzVar.u;
                        }
                        wc1 wc1Var = b32Var.G4;
                        if (wc1Var != null && wc1Var.g()) {
                            f = Math.max(f, b32Var.G4.e() + b32Var.G4.getY());
                        }
                        if (y < f) {
                            f2 = f - y;
                        } else {
                            f2 = 0.0f;
                        }
                        if (f2 != this.l0) {
                            this.l0 = f2;
                            i72 i72Var3 = this.e0;
                            if (i72Var3 != null) {
                                i72Var3.invalidateOutline();
                                this.e0.invalidate();
                            }
                        }
                        if (hzVar.H > 0.0f) {
                            f3 = hzVar.G;
                        } else {
                            f3 = hzVar.e;
                        }
                        wc1 wc1Var2 = b32Var.G4;
                        if (wc1Var2 != null) {
                            f3 -= wc1Var2.d() - am.M(6.0f);
                        }
                        if (childAt.getMeasuredHeight() + y > f3) {
                            this.m0 = Math.min(-am.M(5.0f), y - f3) + childAt.getMeasuredHeight();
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
                i72 i72Var4 = this.e0;
                if (i72Var4 != null) {
                    i72Var4.invalidateOutline();
                    this.e0.invalidate();
                }
            }
            fArr[0] = am.M(-400.0f);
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
                if (!(obj instanceof vt6)) {
                    break;
                }
                e0((vt6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean m0(vt6 vt6Var) {
        boolean z = this.I0;
        ewb ewbVar = this.c;
        b32 b32Var = this.d;
        if (!z && vt6Var.b) {
            if (!b32Var.L()) {
                gwb.x(null, 2131749285, new m41(b32Var.y2, ewbVar), null);
                return true;
            }
        } else if (!this.J0 && !vt6Var.b) {
            if (!b32Var.L()) {
                gwb.x(null, 2131749289, new m41(b32Var.y2, ewbVar), null);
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
        String M0 = jh6.M0(2131751113, null);
        c8 c8Var = this.n1;
        c8Var.setText(M0);
        c8Var.setAnimatedIcon(2131624135);
        this.d.q2.S(1);
        HashMap hashMap = L1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                ((vt6) entry.getValue()).e();
            }
            hashMap.clear();
            M1.clear();
        }
        ArrayList arrayList = K1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                vt6 vt6Var = (vt6) arrayList.get(i);
                new File(vt6Var.I).delete();
                if (vt6Var.h != null) {
                    new File(vt6Var.h).delete();
                }
                if (vt6Var.c != null) {
                    new File(vt6Var.c).delete();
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
            n72 n72Var = this.S;
            if (n72Var != null) {
                n72Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        k0();
    }

    public final void p0(boolean z) {
        boolean z2;
        i72 i72Var;
        if (!this.E0 && this.e0 != null) {
            int i = this.W0;
            int[] iArr = this.r0;
            iArr[1] = i;
            iArr[2] = am.M(2.0f) + (i << 1);
            Runnable runnable = this.z0;
            if (runnable != null) {
                am.r(runnable);
                this.z0 = null;
            }
            if (am.B(jwb.w0(jwb.a7, this.c)) > 0.721d) {
                z2 = true;
            } else {
                z2 = false;
            }
            am.l3(this.d, z2);
            TextView textView = this.B0;
            y62 y62Var = this.K;
            jd jdVar = this.v0;
            y62 y62Var2 = this.Q;
            ImageView[] imageViewArr = this.h0;
            ocd ocdVar = this.x0;
            if (z) {
                this.C1 = this.e0.getTranslationY();
                this.p0 = true;
                if (y62Var2 != null) {
                    y62Var2.invalidate();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(jdVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(ocdVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(y62Var, property, 0.0f));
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
                animatorSet.setInterpolator(r63.f);
                animatorSet.addListener(new x62(this, (byte) 3));
                animatorSet.start();
            } else {
                this.B1 = false;
                setAlertKeepScreenOn(false);
                setCameraOpenProgress(0.0f);
                iArr[0] = 0;
                setCameraOpenProgress(0.0f);
                jdVar.setAlpha(0.0f);
                jdVar.setVisibility(8);
                ocdVar.setAlpha(0.0f);
                ocdVar.setTag(null);
                ocdVar.setVisibility(8);
                y62Var.setAlpha(0.0f);
                textView.setAlpha(0.0f);
                y62Var.setVisibility(8);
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
                i72 i72Var2 = this.e0;
                if (i72Var2 != null) {
                    i72Var2.setFpsLimit(30);
                    this.e0.setSystemUiVisibility(1024);
                }
                if (y62Var2 != null) {
                    y62Var2.invalidate();
                }
            }
            i72 i72Var3 = this.e0;
            if (i72Var3 != null) {
                i72Var3.setImportantForAccessibility(0);
            }
            y62Var2.setImportantForAccessibility(0);
            if (!ae6.e(360928) && (i72Var = this.e0) != null) {
                i72Var.showTexture(false, z);
            }
        }
    }

    public final float q0(View view) {
        float f;
        b32 b32Var = this.d;
        hz hzVar = b32Var.f3;
        if (hzVar.H > 0.0f) {
            f = hzVar.G;
        } else {
            f = hzVar.e;
        }
        return am.U1(b32Var.d.getY() + f, b32Var.b.getHeight(), this.q0) - view.getY();
    }

    @Override
    public final int r() {
        return 1;
    }

    public final float r0(View view) {
        float f;
        b32 b32Var = this.d;
        hz hzVar = b32Var.f3;
        if (hzVar.F > 0.0f) {
            f = hzVar.E;
        } else {
            f = hzVar.u;
        }
        return am.U1(b32Var.d.getY() + f, 0.0f, this.q0) - view.getY();
    }

    @Override
    public final void requestLayout() {
        if (this.d1) {
            return;
        }
        super.requestLayout();
    }

    public final of8 s0(int i) {
        y62 y62Var = this.Q;
        int childCount = y62Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = y62Var.getChildAt(i2);
            if (childAt.getTop() < y62Var.getMeasuredHeight() - this.d.i0() && (childAt instanceof of8)) {
                of8 of8Var = (of8) childAt;
                if (of8Var.getImageView().getTag() != null && ((Integer) of8Var.getImageView().getTag()).intValue() == i) {
                    return of8Var;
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
        b32 b32Var = this.d;
        b32Var.getClass();
        dz dzVar = b32Var.b;
        float width = dzVar.getWidth();
        float height = dzVar.getHeight();
        float[] fArr = this.j0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.C1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
        float textureHeight = this.e0.getTextureHeight(f2, f3) / this.e0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.B1;
        i72 i72Var = this.e0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            i72Var.getTextureView().setScaleX(f10);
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
            i72Var.getTextureView().setScaleX(1.0f);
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
                vt6 vt6Var = (vt6) entry.getValue();
                vt6Var.N = j;
                if (j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                vt6Var.M = z;
                vt6Var.R = false;
            }
        }
        P(getSelectedItemsCount());
        if (l0(false)) {
            Q0();
        }
    }

    @Override
    public void setTranslationY(float f) {
        b32 b32Var = this.d;
        if (b32Var.E == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            y62 y62Var = this.Q;
            int childCount = y62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = y62Var.getChildAt(i);
                if (childAt instanceof of8) {
                    of8 of8Var = (of8) childAt;
                    float f3 = 1.0f + f2;
                    of8Var.getCheckBox().setScaleX(f3);
                    of8Var.getCheckBox().setScaleY(f3);
                }
            }
        }
        super.setTranslationY(f);
        b32Var.d.invalidate();
        invalidate();
    }

    @Override
    public final void t() {
        k0();
        invalidate();
    }

    public final vt6 t0(int i) {
        if (i >= 0) {
            ArrayList arrayList = K1;
            int size = arrayList.size();
            if (i < size) {
                return (vt6) arrayList.get(i);
            }
            int i2 = i - size;
            sw4 sw4Var = this.f1;
            if (sw4Var != null) {
                vw4[] vw4VarArr = sw4Var.e;
                if (i2 < vw4VarArr.length) {
                    return O1.M(vw4VarArr[i2]);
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
        i72 i72Var = this.e0;
        if (i72Var != null) {
            i72Var.invalidateOutline();
            this.e0.invalidate();
        }
        invalidate();
    }

    @Override
    public final boolean v(MotionEvent motionEvent) {
        int[] iArr;
        i72 i72Var;
        if (!this.p0) {
            if (this.n0 && motionEvent != null) {
                boolean z = this.S0;
                ocd ocdVar = this.x0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.Q0;
                    ocdVar.getHitRect(rect);
                    if (ocdVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    y62 y62Var = this.K;
                    TextView textView = this.B0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.h0;
                    jd jdVar = this.v0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.O0 && motionEvent.getPointerCount() == 2 && !this.U0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (!this.P0) {
                                if (Math.abs(hypot - this.M0) >= am.c1(false, 0.4f)) {
                                    this.M0 = hypot;
                                    this.P0 = true;
                                    return true;
                                }
                            } else if (this.e0 != null) {
                                this.M0 = hypot;
                                float M = this.N0 + ((hypot - this.M0) / am.M(100.0f));
                                this.N0 = M;
                                if (M < 0.0f) {
                                    this.N0 = 0.0f;
                                    f = 0.0f;
                                } else if (M > 1.0f) {
                                    this.N0 = 1.0f;
                                } else {
                                    f = M;
                                }
                                ocdVar.b(false, f);
                                this.d.d.invalidate();
                                this.e0.setZoom(this.N0);
                                M0(true);
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f2 = y - this.R0;
                            if (this.T0) {
                                if (Math.abs(f2) > am.c1(false, 0.4f)) {
                                    this.T0 = false;
                                    this.U0 = true;
                                    return true;
                                }
                            } else if (this.U0 && (i72Var = this.e0) != null) {
                                i72Var.setTranslationY(i72Var.getTranslationY() + f2);
                                this.R0 = y;
                                ocdVar.setTag(null);
                                Runnable runnable = this.z0;
                                if (runnable != null) {
                                    am.r(runnable);
                                    this.z0 = null;
                                }
                                if (jdVar.getTag() == null) {
                                    jdVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(jdVar, property, 0.0f), ObjectAnimator.ofFloat(ocdVar, property, 0.0f), ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 0.0f), ObjectAnimator.ofFloat(y62Var, property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(r63.f);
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
                            i72 i72Var2 = this.e0;
                            if (i72Var2 != null) {
                                if (Math.abs(i72Var2.getTranslationY()) > this.e0.getMeasuredHeight() / 6.0f) {
                                    p0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.e0, View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(jdVar, property, 1.0f), ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(y62Var, property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.u0);
                                animatorSet2.start();
                                jdVar.setTag(null);
                                return true;
                            }
                        } else {
                            i72 i72Var3 = this.e0;
                            if (i72Var3 != null && !this.P0) {
                                i72Var3.getLocationOnScreen(this.k0);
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
            j72 j72Var = this.f0;
            j72Var.j();
            j72Var.e = -1;
            i72 i72Var = this.e0;
            i72Var.setDelegate(null);
            i72Var.destroy(z, null);
            AnimatorSet animatorSet = this.d0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.d0 = null;
            }
            this.e0 = null;
            am.g3(new gz1(this, i72Var, (byte) 20), 300L);
            this.o0 = false;
        }
    }

    @Override
    public final void w() {
        ru7.e().n(this, ru7.q4);
        zx4.a().c(this.l1);
        am.r(this.k1);
        this.j1 = null;
    }

    public final boolean w0() {
        Activity X = am.X(getContext());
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
        b32 b32Var = this.d;
        org.telegram.ui.ActionBar.e eVar = b32Var.k1;
        if ((eVar instanceof hw1) && ((hw1) eVar).g4 == 5) {
            return eVar.getMessagesController().n4.s0.f() - ((hw1) b32Var.k1).M6.size();
        }
        return Integer.MAX_VALUE;
    }

    public final void z0(int r13, android.content.Intent r14, java.lang.String r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.z0(int, android.content.Intent, java.lang.String):void");
    }
}
