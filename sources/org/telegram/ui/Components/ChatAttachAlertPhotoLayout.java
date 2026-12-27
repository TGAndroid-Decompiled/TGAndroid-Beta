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
public class ChatAttachAlertPhotoLayout extends h42 implements a38 {
    public static boolean T1;
    public static final ArrayList U1 = new ArrayList();
    public static final HashMap V1 = new HashMap();
    public static final ArrayList W1 = new ArrayList();
    public static int X1 = -1;
    public static final h35 Y1 = new h35((byte) 0);
    public final abf A0;
    public final c8 A1;
    public AnimatorSet B0;
    public final wi7 B1;
    public Runnable C0;
    public final boolean C1;
    public Boolean D0;
    public final pp D1;
    public final TextView E0;
    public boolean E1;
    public final TextView F0;
    public final t82 F1;
    public final ImageView G0;
    public final vi G1;
    public boolean H0;
    public t17 H1;
    public boolean I0;
    public final d82 I1;
    public boolean J0;
    public ObjectAnimator J1;
    public boolean K0;
    public boolean K1;
    public boolean L0;
    public float L1;
    public final boolean M;
    public boolean M0;
    public float M1;
    public final q82 N;
    public boolean N0;
    public float N1;
    public final yt O;
    public boolean O0;
    public float O1;
    public final g92 P;
    public float P0;
    public float P1;
    public final v82 Q;
    public float Q0;
    public int Q1;
    public final TextView R;
    public boolean R0;
    public ViewPropertyAnimator R1;
    public final Drawable S;
    public boolean S0;
    public int S1;
    public final q82 T;
    public final Rect T0;
    public final p52 U;
    public float U0;
    public final g92 V;
    public boolean V0;
    public final w94 W;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public int Z0;
    public final tp9 a0;
    public int a1;
    public int b0;
    public final p42 b1;
    public boolean c0;
    public int c1;
    public byte d0;
    public final xh5 d1;
    public int e0;
    public final bi5 e1;
    public boolean f0;
    public final p42 f1;
    public AnimatorSet g0;
    public int g1;
    public b92 h0;
    public int h1;
    public final c92 i0;
    public boolean i1;
    public final z82 j0;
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
    public l25 o1;
    public float p0;
    public l25 p1;
    public boolean q0;
    public ArrayList q1;
    public boolean r0;
    public o35 r1;
    public boolean s0;
    public o35 s1;
    public float t0;
    public final d82 t1;
    public final int[] u0;
    public final d92 u1;
    public int v0;
    public boolean v1;
    public n82 w0;
    public final c8 w1;
    public final DecelerateInterpolator x0;
    public final c8 x1;
    public final me y0;
    public final c8 y1;
    public final ShutterButton z0;
    public final c8 z1;

    public ChatAttachAlertPhotoLayout(t42 t42Var, Context context, boolean z, boolean z2, krd krdVar) {
        super(t42Var, krdVar, context);
        boolean z3;
        this.k0 = new ImageView[2];
        this.m0 = new float[2];
        this.n0 = new int[2];
        this.u0 = new int[5];
        this.x0 = new DecelerateInterpolator(1.5f);
        this.D0 = null;
        this.T0 = new Rect();
        this.Z0 = an.M(80.0f);
        this.a1 = 3;
        this.b1 = new p42();
        this.f1 = new p42();
        this.t1 = new d82(this, (byte) 4);
        d92 d92Var = new d92(this);
        this.u1 = d92Var;
        this.v1 = true;
        this.D1 = new pp((int[]) null);
        this.F1 = new t82(this);
        this.I1 = new d82(this, (byte) 5);
        this.Q1 = 0;
        this.C1 = z;
        this.M = z2;
        ArrayList arrayList = s35.a().c;
        if (!arrayList.contains(d92Var)) {
            arrayList.add(d92Var);
        }
        e38.e().b(this, e38.u4);
        j00 j00Var = t42Var.b;
        t42 t42Var2 = this.d;
        if (t42Var2.c2 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.E1 = z3;
        v82 v82Var = new v82(this, context, t42Var2.j2.y(), krdVar, (byte) 0);
        this.Q = v82Var;
        v82Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.R = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = ord.d5;
        qsd.X(textView, i, krdVar);
        textView.setText(qo6.M0(2131752162, null));
        textView.setTypeface(an.o());
        Drawable e = w50.e(context, 2131231262);
        this.S = e;
        qsd.x(this, e, i, krdVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, an.M(10.0f), 0);
        v82Var.addView(textView, tzg.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.D(true);
        l0(false);
        wi7 wi7Var = new wi7(context, 2131624159, qo6.M0(2131752503, null), 2131624158, qo6.M0(2131752502, null), krdVar);
        this.B1 = wi7Var;
        wi7Var.a(!this.d.k1, false);
        this.A1 = this.d.t2.e(7, 2131232435, qo6.M0(2131753910, null));
        this.d.t2.a(5);
        this.d.t2.e(4, 2131232280, qo6.M0(2131747361, null));
        this.x1 = this.d.t2.e(1, 2131232147, qo6.M0(2131745141, null));
        this.d.t2.e(0, 2131232426, qo6.M0(2131745140, null));
        this.d.t2.a(6);
        this.w1 = this.d.t2.e(3, 2131232391, qo6.M0(2131751077, null));
        this.y1 = this.d.t2.e(2, 2131231878, qo6.M0(2131745177, null));
        t7 t7Var = this.d.t2;
        t7Var.q();
        wi7Var.setMinimumWidth(an.M(196.0f));
        wi7Var.setTag(8);
        t7Var.b.addView(wi7Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) wi7Var.getLayoutParams();
        if (qo6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = an.M(48.0f);
        wi7Var.setLayoutParams(layoutParams);
        wi7Var.setOnClickListener(new u6(t7Var, (byte) 3));
        this.z1 = this.d.t2.e(9, 2131231822, qo6.M0(2131747295, null));
        this.d.t2.setFitSubItems(true);
        q82 q82Var = new q82(this, context, krdVar, (byte) 1);
        this.T = q82Var;
        q82Var.setFastScrollEnabled(1);
        q82Var.setFastScrollVisible(true);
        q82Var.getFastScroll().setAlpha(0.0f);
        q82Var.getFastScroll().a = false;
        q82Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        q82Var.getFastScroll().setClipToOutline(true);
        q82Var.getFastScroll().l0 = this.d.N0();
        g92 g92Var = new g92(this, context, z2);
        this.V = g92Var;
        q82Var.setAdapter(g92Var);
        q82Var.j(new w82(this, (byte) 0));
        gp9 b = q82Var.getRecycledViewPool().b(0);
        b.b = (byte) 120;
        ArrayList arrayList2 = b.a;
        while (arrayList2.size() > 120) {
            kl4.v(1, arrayList2);
        }
        this.T.i(new e92(this));
        this.T.i(new kt(this.b1, (byte) 8));
        q82 q82Var2 = this.T;
        c92 c92Var = new c92(this, q82Var2);
        this.i0 = c92Var;
        q82Var2.i(c92Var);
        g92 g92Var2 = this.V;
        int i2 = 0;
        for (int i3 = 8; i2 < i3; i3 = 8) {
            g92Var2.h.add(g92Var2.M());
            i2++;
        }
        g92Var2.getClass();
        this.T.setClipToPadding(false);
        this.T.setItemAnimator(null);
        this.T.setLayoutAnimation(null);
        this.T.setVerticalScrollBarEnabled(false);
        qsd.H(this.T, ord.u5, krdVar);
        addView(this.T, tzg.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.T.setOnScrollListener(new x82(this, (byte) 0));
        p52 p52Var = new p52(this, this.a1, (byte) 1);
        this.U = p52Var;
        p52Var.O = new rt0(this, (byte) 3);
        this.T.setLayoutManager(p52Var);
        q82 q82Var3 = this.T;
        vi viVar = new vi(this, z2, krdVar, (byte) 5);
        this.G1 = viVar;
        q82Var3.setOnItemClickListener(viVar);
        this.T.setOnItemLongClickListener(new e82(this, (byte) 2));
        tp9 tp9Var = new tp9(new xv6(this));
        this.a0 = tp9Var;
        this.T.k(tp9Var);
        q82 q82Var4 = this.T;
        g4a g4aVar = new g4a(this, (byte) 22);
        int[] iArr = new int[5];
        for (int i4 = 0; i4 < 5; i4++) {
            iArr[i4] = 2 + i4;
        }
        xh5 xh5Var = new xh5(q82Var4, g4aVar, new zh5(iArr));
        this.d1 = xh5Var;
        q82 q82Var5 = this.T;
        this.e1 = new bi5(q82Var5, xh5Var, new mgf(this, (byte) 19));
        q82Var5.k(xh5Var.d);
        setBlur3Capture(this.T);
        this.n = true;
        w94 w94Var = new w94(context, krdVar);
        this.W = w94Var;
        w94Var.setText(qo6.M0(2131747749, null));
        w94Var.setOnTouchListener(null);
        w94Var.setTextSize(16);
        addView(w94Var, tzg.c(-2.0f, -1));
        if (this.v1) {
            w94Var.b();
        } else {
            w94Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        z82 z82Var = new z82(context, paint);
        this.j0 = z82Var;
        an.Y3(z82Var, false, 1.0f, true, false);
        z82Var.setBackgroundResource(2131232810);
        z82Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        z82Var.setTextSize(1, 15.0f);
        z82Var.setTypeface(an.o());
        z82Var.setAlpha(0.0f);
        z82Var.setTextColor(-1);
        z82Var.setPadding(an.M(24.0f), an.M(5.0f), an.M(10.0f), an.M(5.0f));
        j00Var.addView(z82Var, tzg.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        me meVar = new me((byte) 11, context, this);
        this.y0 = meVar;
        meVar.setVisibility(8);
        meVar.setAlpha(0.0f);
        j00Var.addView(meVar, tzg.e(-1, 126, 83));
        TextView textView2 = new TextView(context);
        this.E0 = textView2;
        textView2.setBackgroundResource(2131232567);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(an.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 2131232565, 0);
        textView2.setCompoundDrawablePadding(an.M(4.0f));
        textView2.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        j00Var.addView(textView2, tzg.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                b92 b92Var;
                b92 b92Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (b92Var = chatAttachAlertPhotoLayout.h0) != null && b92Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, 0.0f, an.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, property, -an.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(d93.f);
                                animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView));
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
                        if (!chatAttachAlertPhotoLayout.H0 && (b92Var2 = chatAttachAlertPhotoLayout.h0) != null && b92Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new p82(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        abf abfVar = new abf(context);
        this.A0 = abfVar;
        abfVar.setVisibility(8);
        abfVar.setAlpha(0.0f);
        j00Var.addView(abfVar, tzg.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        abfVar.setDelegate(new e82(this, (byte) 3));
        ?? view = new View(context);
        view.b = new DecelerateInterpolator();
        view.x = new d3b((Object) view, (byte) 0);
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
        view.f = f3b.a;
        this.z0 = view;
        meVar.addView((View) view, tzg.e(84, 84, 17));
        view.setDelegate(new o82(this, krdVar, j00Var));
        view.setFocusable(true);
        view.setContentDescription(qo6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.G0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        meVar.addView(imageView, tzg.e(48, 48, 21));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                b92 b92Var;
                b92 b92Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (b92Var = chatAttachAlertPhotoLayout.h0) != null && b92Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, an.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -an.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(d93.f);
                                animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view2, imageView2));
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
                        if (!chatAttachAlertPhotoLayout.H0 && (b92Var2 = chatAttachAlertPhotoLayout.h0) != null && b92Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new p82(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setContentDescription(qo6.M0(2131754747, null));
        int i5 = 0;
        for (int i6 = 2; i5 < i6; i6 = 2) {
            this.k0[i5] = new ImageView(context);
            this.k0[i5].setScaleType(ImageView.ScaleType.CENTER);
            this.k0[i5].setVisibility(4);
            this.y0.addView(this.k0[i5], tzg.e(48, 48, 51));
            this.k0[i5].setOnClickListener(new View.OnClickListener(this) {
                public final ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    b92 b92Var;
                    b92 b92Var2;
                    byte b2 = r2;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    switch (b2) {
                        case 0:
                            boolean z4 = ChatAttachAlertPhotoLayout.T1;
                            if (!chatAttachAlertPhotoLayout.l0 && (b92Var = chatAttachAlertPhotoLayout.h0) != null && b92Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, an.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -an.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(d93.f);
                                    animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view2, imageView2));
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
                            if (!chatAttachAlertPhotoLayout.H0 && (b92Var2 = chatAttachAlertPhotoLayout.h0) != null && b92Var2.isInited()) {
                                chatAttachAlertPhotoLayout.r0 = false;
                                chatAttachAlertPhotoLayout.h0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new p82(chatAttachAlertPhotoLayout, (byte) 0));
                                duration.start();
                                return;
                            }
                            return;
                    }
                }
            });
            this.k0[i5].setContentDescription("flash mode " + i5);
            i5++;
        }
        TextView textView3 = new TextView(context);
        this.F0 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setText(qo6.M0(2131743719, null));
        textView3.setShadowLayer(an.M(3.33333f), 0.0f, an.M(0.666f), 1275068416);
        textView3.setPadding(an.M(6.0f), 0, an.M(6.0f), 0);
        this.y0.addView(textView3, tzg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        q82 q82Var6 = new q82(this, context, krdVar, (byte) 0);
        this.N = q82Var6;
        q82Var6.setVerticalScrollBarEnabled(true);
        g92 g92Var3 = new g92(this, context, false);
        this.P = g92Var3;
        q82Var6.setAdapter(g92Var3);
        for (int i7 = 0; i7 < 8; i7++) {
            g92Var3.h.add(g92Var3.M());
        }
        q82Var6.setClipToPadding(false);
        q82Var6.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        q82Var6.setItemAnimator(null);
        q82Var6.setLayoutAnimation(null);
        q82Var6.setOverScrollMode(2);
        q82Var6.setVisibility(4);
        q82Var6.setAlpha(0.0f);
        j00Var.addView(q82Var6, tzg.c(80.0f, -1));
        yt ytVar = new yt((byte) 3, 0, false);
        this.O = ytVar;
        q82Var6.setLayoutManager(ytVar);
        q82Var6.setOnItemClickListener(new m5((byte) 2));
    }

    public static void D0() {
        if (s35.a().d == null) {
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
                imageView.setContentDescription(qo6.M0(2131754909, null));
                return;
            case 1:
                imageView.setImageResource(2131231202);
                imageView.setContentDescription(qo6.M0(2131754910, null));
                return;
            case 2:
                imageView.setImageResource(2131231201);
                imageView.setContentDescription(qo6.M0(2131754911, null));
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
                if (entry.getValue() instanceof t17) {
                    t17 t17Var = (t17) entry.getValue();
                    if (t17Var.d() && t17Var.i()) {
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
            if (obj instanceof t17) {
                charSequence = ((t17) obj).a;
            } else if (obj instanceof x17) {
                charSequence = ((x17) obj).I;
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
                if ((entry.getValue() instanceof t17) && ((t17) entry.getValue()).d()) {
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
            c92 c92Var = this.i0;
            c92Var.m();
            c92Var.e = -1;
            b92 b92Var = this.h0;
            b92Var.setDelegate(null);
            b92Var.destroy(z, null);
            AnimatorSet animatorSet = this.g0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.g0 = null;
            }
            this.h0 = null;
            an.i3(new v02(this, b92Var, (byte) 20), 300L);
            this.r0 = false;
        }
    }

    @Override
    public final void B() {
        b92 b92Var = this.h0;
        if (b92Var != null) {
            b92Var.setVisibility(8);
        }
        for (Map.Entry entry : V1.entrySet()) {
            if (entry.getValue() instanceof t17) {
                ((t17) entry.getValue()).getClass();
            }
        }
        this.V.f();
    }

    public final boolean B0() {
        Activity X = an.X(getContext());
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
        xh5 xh5Var = this.d1;
        if (xh5Var != null) {
            xh5Var.c();
        }
        this.f0 = true;
        if (!(this.d.L1 instanceof o92) && !this.q0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            q82 q82Var = this.T;
            int childCount = q82Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                } else if (q82Var.getChildAt(i) instanceof oo8) {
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
        ViewPropertyAnimator withEndAction = this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(d93.j).withEndAction(new d82(this, (byte) 0));
        this.R1 = withEndAction;
        withEndAction.start();
        if (z) {
            b92 b92Var = this.h0;
            A0(true);
            if (b92Var != null) {
                b92Var.setVisibility(4);
                return;
            }
            return;
        }
        J0();
    }

    public final boolean C0() {
        xh5 xh5Var = this.d1;
        if (xh5Var != null && xh5Var.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final void D(float f) {
        b92 b92Var = this.h0;
        if (b92Var != null) {
            b92Var.setAlpha(f);
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i != 0 && this.h0.getVisibility() != 0) {
                this.h0.setVisibility(0);
            } else if (i == 0 && this.h0.getVisibility() != 4) {
                this.h0.setVisibility(4);
            }
        }
    }

    public final int E0() {
        t42 t42Var = this.d;
        org.telegram.ui.ActionBar.e eVar = t42Var.n1;
        if ((eVar instanceof rx1) && ((rx1) eVar).k4 == 5) {
            return eVar.getMessagesController().r4.z0.f() - ((rx1) t42Var.n1).R6.size();
        }
        return Integer.MAX_VALUE;
    }

    public final void F0(int r13, android.content.Intent r14, java.lang.String r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.F0(int, android.content.Intent, java.lang.String):void");
    }

    public final void G0(boolean z) {
        b92 b92Var;
        b92 b92Var2 = this.h0;
        if (b92Var2 != null && this.g0 == null) {
            t42 t42Var = this.d;
            if (!t42Var.Q) {
                b92Var2.initTexture();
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
                q82 q82Var = this.N;
                if (isEmpty) {
                    textView2.setVisibility(4);
                    q82Var.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    q82Var.setVisibility(0);
                }
                if (t42Var.j0().w && isFocusable()) {
                    t42Var.j0().l();
                }
                abf abfVar = this.A0;
                abfVar.setVisibility(0);
                abfVar.setAlpha(0.0f);
                me meVar = this.y0;
                meVar.setVisibility(0);
                meVar.setTag(null);
                int[] iArr = this.u0;
                iArr[0] = 0;
                int i2 = this.Z0;
                iArr[1] = i2;
                iArr[2] = (i2 << 1) + this.b1.b;
                this.L1 = 0.0f;
                this.K1 = true;
                b92 b92Var3 = this.h0;
                if (b92Var3 != null) {
                    b92Var3.setFpsLimit(-1);
                }
                t42Var.j(this);
                an.n3(t42Var, false);
                setAlertKeepScreenOn(true);
                q82 q82Var2 = this.T;
                ImageView[] imageViewArr = this.k0;
                if (z) {
                    setCameraOpenProgress(0.0f);
                    this.s0 = true;
                    if (q82Var2 != null) {
                        q82Var2.invalidate();
                    }
                    this.D1.d();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(meVar, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(q82Var, property, 1.0f));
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
                    animatorSet.setInterpolator(d93.f);
                    animatorSet.addListener(new p82(this, (byte) 2));
                    animatorSet.start();
                } else {
                    setCameraOpenProgress(1.0f);
                    meVar.setAlpha(1.0f);
                    textView2.setAlpha(1.0f);
                    q82Var.setAlpha(1.0f);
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
                    t42Var.g3.m0();
                    b92 b92Var4 = this.h0;
                    if (b92Var4 != null) {
                        b92Var4.setSystemUiVisibility(1028);
                    }
                }
                this.q0 = true;
                c92 c92Var = this.i0;
                if (c92Var != null) {
                    c92Var.e = -1;
                }
                b92 b92Var5 = this.h0;
                if (b92Var5 != null) {
                    b92Var5.setImportantForAccessibility(2);
                }
                q82Var2.setImportantForAccessibility(4);
                q82Var2.invalidate();
                if (!il6.e(360928) && (b92Var = this.h0) != null && b92Var.isInited()) {
                    this.h0.showTexture(true, z);
                }
            }
        }
    }

    @Override
    public final void H(boolean z) {
        m0();
        b92 b92Var = this.h0;
        if (b92Var != null) {
            b92Var.invalidateOutline();
            this.h0.invalidate();
        }
    }

    public final void H0() {
        if (pxa.t0) {
            G0(true);
            return;
        }
        t42 t42Var = this.d;
        n42 n42Var = t42Var.g3;
        if (n42Var != null) {
            n42Var.J0(0, false, true, 0, 0, 0L, t42Var.w0(), false, 0L);
        }
    }

    @Override
    public final void I(int i) {
        TLRPC.Chat h0;
        boolean z;
        boolean z2;
        boolean z3 = true;
        t42 t42Var = this.d;
        if (i == 8) {
            t42Var.T0(!t42Var.k1, true);
            this.B1.a(!t42Var.k1, true);
            n4b n4bVar = t42Var.k2;
            if (n4bVar != null) {
                n4bVar.x(true);
            }
            t7 t7Var = t42Var.t2;
            if (t7Var != null) {
                t7Var.p();
            }
        } else if ((i == 0 || i == 1) && t42Var.Z2 > 0 && W1.size() > 1 && (h0 = t42Var.h0()) != null && !yg2.N(h0) && h0.slowmode_enabled) {
            dl.L(getContext(), qo6.M0(2131744837, null), qo6.M0(2131744829, null), null, null, this.c).o();
        } else {
            krd krdVar = this.c;
            HashMap hashMap = V1;
            if (i == 0) {
                vh7 vh7Var = t42Var.O2;
                org.telegram.ui.ActionBar.e eVar = t42Var.n1;
                if (vh7Var == null && (eVar instanceof rx1) && ((rx1) eVar).f8()) {
                    dl.I(getContext(), ((rx1) eVar).a(), new e82(this, (byte) 0), krdVar);
                } else {
                    dl.X(t42Var.Q2, t42Var.k0(), t42Var.f0() + hashMap.size(), new qhe(this) {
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
                                    t42 t42Var2 = chatAttachAlertPhotoLayout.d;
                                    t42Var2.B();
                                    t42Var2.g3.J0(7, false, true, 0, 0, 0L, t42Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.T1;
                                    t42 t42Var3 = chatAttachAlertPhotoLayout.d;
                                    t42Var3.B();
                                    t42Var3.g3.J0(4, true, true, 0, 0, 0L, t42Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else if (i == 1) {
                vh7 vh7Var2 = t42Var.O2;
                org.telegram.ui.ActionBar.e eVar2 = t42Var.n1;
                if (vh7Var2 == null && (eVar2 instanceof rx1) && ((rx1) eVar2).f8()) {
                    dl.I(getContext(), ((rx1) eVar2).a(), new e82(this, (byte) 1), krdVar);
                } else {
                    dl.X(t42Var.Q2, t42Var.k0(), t42Var.f0() + hashMap.size(), new qhe(this) {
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
                                    t42 t42Var2 = chatAttachAlertPhotoLayout.d;
                                    t42Var2.B();
                                    t42Var2.g3.J0(7, false, true, 0, 0, 0L, t42Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.T1;
                                    t42 t42Var3 = chatAttachAlertPhotoLayout.d;
                                    t42Var3.B();
                                    t42Var3.g3.J0(4, true, true, 0, 0, 0L, t42Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else {
                g92 g92Var = this.V;
                q82 q82Var = this.T;
                if (i == 3) {
                    o92 o92Var = t42Var.z1;
                    if (o92Var != null) {
                        o92Var.h0();
                    }
                    Iterator it = hashMap.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((t17) ((Map.Entry) it.next()).getValue()).M) {
                                z2 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                    final boolean z4 = !z2;
                    an.i3(new Runnable(this) {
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
                                    t42 t42Var2 = chatAttachAlertPhotoLayout.d;
                                    c8 c8Var = chatAttachAlertPhotoLayout.w1;
                                    if (z5) {
                                        i2 = 2131751353;
                                    } else {
                                        i2 = 2131751077;
                                    }
                                    c8Var.setText(qo6.M0(i2, null));
                                    if (z5) {
                                        c8Var.setIcon(2131232392);
                                        t42Var2.t2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            t42Var2.t2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    c8Var.setAnimatedIcon(2131624152);
                                    t42Var2.t2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        t42Var2.t2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.T1;
                                    c8 c8Var2 = chatAttachAlertPhotoLayout.y1;
                                    if (z5) {
                                        i3 = 2131745176;
                                    } else {
                                        i3 = 2131745177;
                                    }
                                    c8Var2.setText(qo6.M0(i3, null));
                                    if (z5) {
                                        c8Var2.setIcon(2131231881);
                                        return;
                                    } else {
                                        c8Var2.setIcon(2131231878);
                                        return;
                                    }
                            }
                        }
                    }, 200L);
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : hashMap.entrySet()) {
                        if (entry.getValue() instanceof t17) {
                            t17 t17Var = (t17) entry.getValue();
                            t17Var.M = z4;
                            t17Var.R = false;
                            arrayList.add(Integer.valueOf(t17Var.C));
                        }
                    }
                    q82Var.P(new h82((byte) 0, arrayList, z4));
                    if (t42Var.K1 != this) {
                        g92Var.f();
                    }
                    o92 o92Var2 = t42Var.z1;
                    if (o92Var2 != null) {
                        o92Var2.P.invalidate();
                    }
                } else if (i == 2) {
                    o92 o92Var3 = t42Var.z1;
                    if (o92Var3 != null) {
                        o92Var3.h0();
                    }
                    Iterator it2 = hashMap.entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((t17) ((Map.Entry) it2.next()).getValue()).c()) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    final boolean z5 = !z;
                    an.i3(new Runnable(this) {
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
                                    t42 t42Var2 = chatAttachAlertPhotoLayout.d;
                                    c8 c8Var = chatAttachAlertPhotoLayout.w1;
                                    if (z52) {
                                        i2 = 2131751353;
                                    } else {
                                        i2 = 2131751077;
                                    }
                                    c8Var.setText(qo6.M0(i2, null));
                                    if (z52) {
                                        c8Var.setIcon(2131232392);
                                        t42Var2.t2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            t42Var2.t2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    c8Var.setAnimatedIcon(2131624152);
                                    t42Var2.t2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        t42Var2.t2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.T1;
                                    c8 c8Var2 = chatAttachAlertPhotoLayout.y1;
                                    if (z52) {
                                        i3 = 2131745176;
                                    } else {
                                        i3 = 2131745177;
                                    }
                                    c8Var2.setText(qo6.M0(i3, null));
                                    if (z52) {
                                        c8Var2.setIcon(2131231881);
                                        return;
                                    } else {
                                        c8Var2.setIcon(2131231878);
                                        return;
                                    }
                            }
                        }
                    }, 200L);
                    ArrayList arrayList2 = new ArrayList();
                    for (Map.Entry entry2 : hashMap.entrySet()) {
                        if (entry2.getValue() instanceof t17) {
                            t17 t17Var2 = (t17) entry2.getValue();
                            t17Var2.z = Boolean.valueOf(z5);
                            t17Var2.R = false;
                            arrayList2.add(Integer.valueOf(t17Var2.C));
                        }
                    }
                    q82Var.P(new h82((byte) 1, arrayList2, z5));
                    if (t42Var.K1 != this) {
                        g92Var.f();
                    }
                    o92 o92Var4 = t42Var.z1;
                    if (o92Var4 != null) {
                        o92Var4.P.invalidate();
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
                            byte b = t42Var.c2;
                            org.telegram.ui.ActionBar.e eVar3 = t42Var.n1;
                            if (b != 0) {
                                eVar3.startActivityForResult(createChooser, 14);
                            } else {
                                eVar3.startActivityForResult(createChooser, 1);
                            }
                        } else {
                            Intent intent3 = new Intent("android.intent.action.PICK");
                            intent3.setType("image/*");
                            byte b2 = t42Var.c2;
                            org.telegram.ui.ActionBar.e eVar4 = t42Var.n1;
                            if (b2 != 0) {
                                eVar4.startActivityForResult(intent3, 14);
                            } else {
                                eVar4.startActivityForResult(intent3, 1);
                            }
                        }
                        t42Var.V(true);
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                } else if (i == 7) {
                    if (t42Var.K1 == t42Var.z1) {
                        z3 = false;
                    }
                    t42Var.s1(z3);
                } else if (i == 9) {
                    wib.s1(getContext(), getStarsPrice(), true, new defpackage.d(this, (byte) 28), this.c);
                } else if (i >= 10) {
                    xh5 xh5Var = this.d1;
                    if (xh5Var != null) {
                        xh5Var.c();
                    }
                    l25 l25Var = (l25) this.q1.get(i - 10);
                    this.o1 = l25Var;
                    l25 l25Var2 = this.p1;
                    TextView textView = this.R;
                    if (l25Var == l25Var2) {
                        textView.setText(qo6.M0(2131752162, null));
                    } else {
                        textView.setText(l25Var.c);
                    }
                    t42Var.D(true);
                    g92Var.f();
                    this.P.f();
                    this.U.g1(0, -(q82Var.getPaddingTop() - getTopScrollOffset()));
                }
            }
        }
    }

    public final void I0(t17 t17Var, boolean z, boolean z2) {
        int i;
        rx1 rx1Var;
        rx1 rx1Var2;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2 = U1;
        t42 t42Var = this.d;
        if (t17Var != null) {
            int i3 = t17Var.C;
            arrayList2.add(t17Var);
            V1.put(Integer.valueOf(i3), t17Var);
            W1.add(Integer.valueOf(i3));
            t42Var.m1(0);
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
            org.telegram.ui.ActionBar.e eVar = t42Var.n1;
            org.telegram.ui.ActionBar.e eVar2 = t42Var.n1;
            if (eVar == null) {
                eVar = LaunchActivity.R();
            }
            if (eVar != null) {
                PhotoViewer.s0().U1(eVar.getParentActivity(), null, this.c);
                PhotoViewer.s0().V1(t42Var);
                PhotoViewer s0 = PhotoViewer.s0();
                int i4 = t42Var.Z2;
                boolean z3 = t42Var.a3;
                s0.h = i4;
                s0.n = z3;
                if (t42Var.J0 && t42Var.K0) {
                    rx1Var = (rx1) eVar2;
                    i = 11;
                } else {
                    if (t42Var.c2 != 0) {
                        i = 1;
                    } else if (eVar2 instanceof rx1) {
                        rx1Var = (rx1) eVar2;
                        i = 2;
                    } else {
                        i = 5;
                    }
                    rx1Var = null;
                }
                boolean z4 = t42Var.L0;
                if (z4) {
                    i = 13;
                    rx1Var2 = null;
                } else {
                    rx1Var2 = rx1Var;
                }
                int i5 = i;
                if (t42Var.c2 == 0 && !z4) {
                    List<Object> allPhotosArray = getAllPhotosArray();
                    i2 = arrayList2.size() - 1;
                    arrayList = allPhotosArray;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(t17Var);
                    i2 = 0;
                    arrayList = arrayList3;
                }
                List<Object> list = arrayList;
                c06 c06Var = t42Var.U0;
                if (c06Var != null && t17Var != null) {
                    c06Var.e = t17Var.b;
                }
                PhotoViewer.s0().p1(list, i2, i5, false, new r82(this, z), rx1Var2);
                PhotoViewer.s0().H1(t42Var.U0);
                if (t42Var.K0) {
                    PhotoViewer.s0().V(null, null, false, t42Var.N0);
                    PhotoViewer.s0().v1();
                }
            }
        }
    }

    @Override
    public final void J() {
        boolean z;
        t42 t42Var = this.d;
        if (t42Var != null && (t42Var.n1 instanceof rx1)) {
            z = true;
        } else {
            z = false;
        }
        l0(z);
    }

    public final void J0() {
        try {
            if (this.h0 != null) {
                CameraController.getInstance().stopPreview(this.h0.getCameraSessionObject());
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void K() {
        xh5 xh5Var = this.d1;
        if (xh5Var != null) {
            xh5Var.c();
        }
        ShutterButton shutterButton = this.z0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.l1;
        b92 b92Var = this.h0;
        f3b f3bVar = f3b.a;
        f3b f3bVar2 = f3b.b;
        if (!z) {
            if (b92Var != null && shutterButton.getState() == f3bVar2) {
                K0();
                CameraController.getInstance().stopVideoRecording(this.h0.getCameraSession(), false);
                shutterButton.a(f3bVar);
            }
            if (this.q0) {
                r0(false);
            }
            A0(true);
            return;
        }
        if (b92Var != null && shutterButton.getState() == f3bVar2) {
            shutterButton.a(f3bVar);
        }
        this.l1 = false;
    }

    public final void K0() {
        if (this.d.Z0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.k0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(d93.f).start();
        }
        ViewPropertyAnimator duration = this.G0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        d93 d93Var = d93.f;
        duration.setInterpolator(d93Var).start();
        this.F0.animate().alpha(1.0f).setDuration(150L).setInterpolator(d93Var).start();
        an.W3(this.j0, false);
        an.r(this.w0);
        this.w0 = null;
        an.P3(an.X(getContext()));
    }

    @Override
    public final void L(int r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.L(int, int):void");
    }

    public final void L0() {
        try {
            l0(false);
            if (this.h0 != null) {
                CameraController.getInstance().startPreview(this.h0.getCameraSessionObject());
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void M() {
        t42 t42Var = this.d;
        if (t42Var.isShowing() && !t42Var.Q && !PhotoViewer.s0().W0()) {
            l0(false);
        }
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
    public final void N(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.N(int):void");
    }

    @Override
    public final boolean O(int i) {
        if (this.q0) {
            if (i == 24 || i == 25 || i == 79 || i == 85) {
                ((o82) this.z0.getDelegate()).a();
                return true;
            }
            return false;
        }
        return false;
    }

    public final void O0(int i, final boolean z) {
        PhotoViewer s0 = PhotoViewer.s0();
        if (i == -1) {
            i = s0.R4;
        }
        AbstractList abstractList = s0.j7;
        if (abstractList != null && !abstractList.isEmpty() && i < abstractList.size() && (abstractList.get(i) instanceof t17) && ((t17) abstractList.get(i)).M) {
            final t17 t17Var = (t17) abstractList.get(i);
            this.T.P(new gy2() {
                @Override
                public final void accept(Object obj) {
                    View view = (View) obj;
                    boolean z2 = ChatAttachAlertPhotoLayout.T1;
                    if (view instanceof uo8) {
                        uo8 uo8Var = (uo8) view;
                        if (uo8Var.getPhotoEntry() == t17Var) {
                            uo8Var.g(z, Float.valueOf(250.0f));
                            long starsPrice = ChatAttachAlertPhotoLayout.this.getStarsPrice();
                            boolean z3 = true;
                            if (ChatAttachAlertPhotoLayout.V1.size() <= 1) {
                                z3 = false;
                            }
                            uo8Var.j(starsPrice, z3);
                        }
                    }
                }
            });
        }
    }

    public final boolean P0() {
        if (!this.N0) {
            t42 t42Var = this.d;
            if (!t42Var.J0) {
                if (!(t42Var.n1 instanceof rx1) && !t42Var.f2 && t42Var.c2 != 2) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void Q0(ie0 ie0Var, TLRPC.VideoSize videoSize, long j) {
        boolean z;
        t42 t42Var = this.d;
        ge0 ge0Var = new ge0(t42Var.Y0, t42Var.U0);
        c06 c06Var = t42Var.U0;
        if (c06Var != null && c06Var.c == 2) {
            z = false;
        } else {
            z = true;
        }
        ge0Var.T = z;
        t42Var.n1.presentFragment(ge0Var);
        if (ie0Var != null) {
            ge0Var.z0(ie0Var);
        }
        if (videoSize != null) {
            ge0Var.A0(videoSize);
        }
        if (j != 0) {
            ge0Var.y0(j);
        }
        ge0Var.L = new a31(this, ge0Var, (byte) 25);
    }

    public final void R0() {
        boolean z;
        boolean z2;
        float f;
        t42 t42Var = this.d;
        if (!t42Var.j3 && this.K0 && CameraView.isCameraAllowed()) {
            if (this.h0 == null) {
                boolean z3 = !il6.e(360928);
                Context context = getContext();
                Boolean bool = this.D0;
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    z = t42Var.b3;
                }
                b92 b92Var = new b92(this, context, z, z3);
                this.h0 = b92Var;
                org.telegram.ui.ActionBar.e eVar = t42Var.n1;
                if ((eVar instanceof rx1) && ((rx1) eVar).B()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                b92Var.setRecordFile(an.t0(z2));
                this.h0.setFocusable(true);
                this.h0.setFpsLimit(30);
                this.h0.setOutlineProvider(new yn0(this, (byte) 4));
                this.h0.setClipToOutline(true);
                this.h0.setContentDescription(qo6.M0(2131754847, null));
                j00 j00Var = t42Var.b;
                int i = this.Z0;
                j00Var.addView(this.h0, j00Var.indexOfChild(t42Var.d) + 1, new FrameLayout.LayoutParams(i, i));
                this.h0.setDelegate(new u82(this));
                b92 b92Var2 = this.h0;
                if (this.K0) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                b92Var2.setAlpha(f);
                this.h0.setEnabled(this.K0);
                if (this.f0) {
                    this.h0.setVisibility(8);
                }
                if (!this.q0) {
                    m0();
                }
                q82 q82Var = this.T;
                if (q82Var != null) {
                    q82Var.invalidate();
                }
                invalidate();
            }
            abf abfVar = this.A0;
            if (abfVar != null) {
                abfVar.b(false, 0.0f);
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
        abf abfVar = this.A0;
        if (abfVar.getTag() != null && z) {
            Runnable runnable = this.C0;
            if (runnable != null) {
                an.r(runnable);
            }
            d82 d82Var = new d82(this, (byte) 1);
            this.C0 = d82Var;
            an.i3(d82Var, 2000L);
        } else if (abfVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.B0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            abfVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.B0 = animatorSet2;
            animatorSet2.setDuration(180L);
            AnimatorSet animatorSet3 = this.B0;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(abfVar, View.ALPHA, f));
            this.B0.addListener(new p82(this, (byte) 1));
            this.B0.start();
            if (z) {
                d82 d82Var2 = new d82(this, (byte) 2);
                this.C0 = d82Var2;
                an.i3(d82Var2, 2000L);
            }
        }
    }

    @Override
    public final void T(h42 h42Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.R1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.Q.setVisibility(0);
        boolean z = h42Var instanceof o92;
        TextView textView = this.R;
        if (!z) {
            q0();
            textView.setAlpha(1.0f);
        } else {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(d93.j);
            this.R1 = interpolator;
            interpolator.start();
        }
        t42 t42Var = this.d;
        t42Var.j2.setTitle("");
        t42Var.D(true);
        if (!z) {
            this.U.g1(0, 0);
        }
        m0();
        L0();
    }

    public final void T0() {
        yn9 yn9Var;
        q82 q82Var = this.T;
        if (q82Var.getScrollState() == 0 && !q82Var.isLayoutRequested()) {
            t42 t42Var = this.d;
            int q0 = t42Var.q0();
            int i = t42Var.s;
            if (((t42Var.i3.b[0] - i) - q0) + i < t42Var.N0() && (yn9Var = (yn9) q82Var.N(0)) != null) {
                View view = yn9Var.a;
                if (view.getTop() > getTopScrollOffset()) {
                    q82Var.C0(0, view.getTop() - getTopScrollOffset(), null);
                }
            }
        }
    }

    @Override
    public final void U() {
        this.f0 = false;
        b92 b92Var = this.h0;
        if (b92Var != null) {
            b92Var.setVisibility(0);
        }
        if (this.J0) {
            this.J0 = false;
            l0(true);
        }
    }

    public final void U0() {
        List list;
        v82 v82Var = this.Q;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = v82Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.K0) {
            if (this.r1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean P0 = P0();
                o35 o35Var = this.r1;
                if (P0) {
                    list = o35Var.h;
                } else {
                    list = o35Var.i;
                }
            }
            ArrayList arrayList = new ArrayList(list);
            this.q1 = arrayList;
            Collections.sort(arrayList, new c21(list, (byte) 2));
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
                l25 l25Var = (l25) this.q1.get(i);
                xd xdVar = new xd(getContext(), Y1.a(l25Var.d), l25Var.c, l25Var.e.length, this.c);
                v82Var.getPopupLayout().addView(xdVar);
                xdVar.setOnClickListener(new v0(this, i + 10, (byte) 4));
            }
        }
        this.d.D(true);
    }

    @Override
    public final void V() {
        this.T.E0(0);
    }

    public final void V0(View view, float f) {
        if (view instanceof uh5) {
            if (!C0()) {
                ((uh5) view).a(1.0f, f);
            } else if (view.getWidth() > 0) {
                ((uh5) view).a(this.d1.c.B / view.getWidth(), f);
            }
        }
    }

    public final void W0() {
        float s0 = s0();
        q82 q82Var = this.T;
        int childCount = q82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            V0(q82Var.getChildAt(i), s0);
        }
    }

    public final void X0() {
        q82 q82Var = this.T;
        if (q82Var != null) {
            for (int i = 0; i < q82Var.getChildCount(); i++) {
                View childAt = q82Var.getChildAt(i);
                if (childAt instanceof uo8) {
                    ((uo8) childAt).a.invalidate();
                }
            }
        }
    }

    public final void Y0() {
        ArrayList arrayList;
        if (this.d.n1 instanceof rx1) {
            q82 q82Var = this.T;
            int childCount = q82Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = W1;
                if (i >= childCount) {
                    break;
                }
                View childAt = q82Var.getChildAt(i);
                if (childAt instanceof uo8) {
                    uo8 uo8Var = (uo8) childAt;
                    t17 x0 = x0(((Integer) uo8Var.getTag()).intValue());
                    if (x0 != null) {
                        uo8Var.setNum(arrayList.indexOf(Integer.valueOf(x0.C)));
                    }
                }
                i++;
            }
            q82 q82Var2 = this.N;
            int childCount2 = q82Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = q82Var2.getChildAt(i2);
                if (childAt2 instanceof uo8) {
                    uo8 uo8Var2 = (uo8) childAt2;
                    t17 x02 = x0(((Integer) uo8Var2.getTag()).intValue());
                    if (x02 != null) {
                        uo8Var2.setNum(arrayList.indexOf(Integer.valueOf(x02.C)));
                    }
                }
            }
        }
    }

    public final void Z0() {
        ArrayList arrayList;
        g92 g92Var;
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
        t42 t42Var = this.d;
        org.telegram.ui.ActionBar.e eVar = t42Var.n1;
        org.telegram.ui.ActionBar.e eVar2 = t42Var.n1;
        if (eVar instanceof rx1) {
            q82 q82Var = this.T;
            int childCount = q82Var.getChildCount();
            int i2 = 0;
            while (true) {
                arrayList = W1;
                g92Var = this.V;
                hashMap = V1;
                int i3 = -1;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = q82Var.getChildAt(i2);
                if (childAt instanceof uo8) {
                    uo8 uo8Var = (uo8) childAt;
                    int U = RecyclerView.U(childAt);
                    if (g92Var.f && U > this.a1) {
                        U--;
                    }
                    if (g92Var.d && this.o1 == this.p1) {
                        U--;
                    }
                    t17 x0 = x0(U);
                    if (x0 != null && x0.M) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    uo8Var.setHasSpoiler(z5);
                    if (x0 != null && x0.c()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    uo8Var.setHighQuality(z6);
                    if ((eVar2 instanceof rx1) && t42Var.a3) {
                        if (x0 != null) {
                            i3 = arrayList.indexOf(Integer.valueOf(x0.C));
                        }
                        if (x0 != null && hashMap.containsKey(Integer.valueOf(x0.C))) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        uo8Var.e(i3, z8, true);
                    } else {
                        if (x0 != null && hashMap.containsKey(Integer.valueOf(x0.C))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        uo8Var.e(-1, z7, true);
                    }
                }
                i2++;
            }
            q82 q82Var2 = this.N;
            int childCount2 = q82Var2.getChildCount();
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = q82Var2.getChildAt(i4);
                if (childAt2 instanceof uo8) {
                    uo8 uo8Var2 = (uo8) childAt2;
                    int U2 = RecyclerView.U(childAt2);
                    if (g92Var.f && U2 > this.a1) {
                        U2--;
                    }
                    if (g92Var.d && this.o1 == this.p1) {
                        U2--;
                    }
                    t17 x02 = x0(U2);
                    if (x02 != null && x02.M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    uo8Var2.setHasSpoiler(z);
                    if (x02 != null && x02.c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    uo8Var2.setHighQuality(z2);
                    if ((eVar2 instanceof rx1) && t42Var.a3) {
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
                        uo8Var2.e(i, z4, true);
                    } else {
                        if (x02 != null && hashMap.containsKey(Integer.valueOf(x02.C))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        uo8Var2.e(-1, z3, true);
                    }
                }
            }
        }
    }

    public final void a1(boolean z) {
        TextView textView = this.E0;
        if (textView != null) {
            t42 t42Var = this.d;
            byte b = t42Var.c2;
            vz0 vz0Var = t42Var.y2;
            if (b == 0 && !t42Var.f2 && !t42Var.L0) {
                HashMap hashMap = V1;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                for (Map.Entry entry : hashMap.entrySet()) {
                    if (((t17) entry.getValue()).b) {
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
                        textView.setText(qo6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                        if (max != this.e0 || z) {
                            vz0Var.setText(qo6.G(max, "MediaSelected", new Object[0]));
                        }
                    } else {
                        textView.setText(qo6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                        if (max != this.e0 || z) {
                            vz0Var.setText(qo6.G(max, "VideosSelected", new Object[0]));
                        }
                    }
                } else {
                    textView.setText(qo6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                    if (max != this.e0 || z) {
                        vz0Var.setText(qo6.G(max, "PhotosSelected", new Object[0]));
                    }
                }
                if (max > 1) {
                    z2 = true;
                }
                t42Var.Q0 = z2;
                t42Var.D(true);
                this.e0 = max;
            }
        }
    }

    @Override
    public final void b0(hs hsVar) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (!this.s0 && !this.q0 && this.V.e && !this.j1 && !this.k1) {
            z = false;
        } else {
            z = true;
        }
        hsVar.d(z);
        b92 b92Var = this.h0;
        if (b92Var != null && b92Var.isInited() && !this.f0) {
            z2 = true;
        } else {
            z2 = false;
        }
        hsVar.d(z2);
        if (this.h0 == null) {
            z3 = false;
        }
        hsVar.d(z3);
    }

    public final int b1(View view) {
        pp9 W;
        g92 g92Var;
        int Q;
        if ((view.getLayoutParams() instanceof bp9) && (W = this.T.W(view)) != null) {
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
            if (b != -1 && (Q = (g92Var = this.V).Q(b)) >= 0 && Q < g92Var.s - g92Var.r) {
                return Q;
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final void c(Editable editable) {
        t17 t17Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = W1;
            if (i < arrayList.size()) {
                if (i == 0) {
                    Object obj = arrayList.get(i);
                    HashMap hashMap = V1;
                    Object obj2 = hashMap.get(obj);
                    if (obj2 instanceof t17) {
                        t17 clone = ((t17) obj2).clone();
                        CharSequence[] charSequenceArr = {editable};
                        clone.n = q57.e0(mfe.w0).Z(charSequenceArr, false, true);
                        clone.a = charSequenceArr[0];
                        t17Var = clone;
                    } else {
                        boolean z = obj2 instanceof x17;
                        t17Var = obj2;
                        if (z) {
                            x17 clone2 = ((x17) obj2).clone();
                            CharSequence[] charSequenceArr2 = {editable};
                            clone2.n = q57.e0(mfe.w0).Z(charSequenceArr2, false, true);
                            clone2.I = charSequenceArr2[0];
                            t17Var = clone2;
                        }
                    }
                    hashMap.put(obj, t17Var);
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean d() {
        return !this.q0;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.u4) {
            l0(false);
        }
    }

    @Override
    public final boolean e() {
        for (Map.Entry entry : V1.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof t17) {
                if (((t17) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof x17) && ((x17) value).x != 0) {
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

    public final int f0(t17 t17Var, int i) {
        boolean z;
        Integer valueOf = Integer.valueOf(t17Var.C);
        HashMap hashMap = V1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = W1;
        if (containsKey) {
            t17Var.N = 0L;
            t17Var.M = false;
            t17Var.O = null;
            t17Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            a1(false);
            Y0();
            if (i >= 0) {
                t17Var.e();
                this.F1.X(i);
            }
            return indexOf;
        }
        t17Var.N = getStarsPrice();
        if (getStarsPrice() > 0) {
            z = true;
        } else {
            z = false;
        }
        t17Var.M = z;
        t17Var.R = false;
        if (z0()) {
            t17Var.O = Boolean.valueOf(!j0());
        }
        t17Var.z = Boolean.valueOf(t17Var.c());
        boolean n0 = n0(true);
        hashMap.put(valueOf, t17Var);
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
        q82 q82Var = this.T;
        vn9 fastScroll = q82Var.getFastScroll();
        if (f > 0.0f) {
            fastScroll.setIsVisible(this.V.E(q82Var));
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, View.ALPHA, fastScroll.getAlpha(), f);
        this.J1 = ofFloat;
        ofFloat.setDuration(100L);
        this.J1.start();
    }

    public List<Object> getAllPhotosArray() {
        l25 l25Var = this.o1;
        ArrayList arrayList = U1;
        if (l25Var != null) {
            return new d35(arrayList, this.o1.e, Y1);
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
        q82 q82Var = this.T;
        int childCount = q82Var.getChildCount();
        w94 w94Var = this.W;
        if (childCount <= 0) {
            int paddingTop = q82Var.getPaddingTop();
            this.Q1 = paddingTop;
            q82Var.setTopGlowOffset(paddingTop);
            w94Var.setTranslationY(0.0f);
            return Integer.MAX_VALUE;
        }
        View childAt = q82Var.getChildAt(0);
        yn9 yn9Var = (yn9) q82Var.J(childAt);
        int top = childAt.getTop() - this.S1;
        int M = an.M(7.0f);
        if (top < an.M(7.0f) || yn9Var == null || yn9Var.b() != 0) {
            top = M;
        }
        w94Var.setTranslationY(q82Var.getTranslationY() + ((((getMeasuredHeight() - top) - an.M(50.0f)) - w94Var.getMeasuredHeight()) / 2.0f) + top);
        q82Var.setTopGlowOffset(top);
        this.Q1 = top;
        return top;
    }

    @Override
    public int getFirstOffset() {
        return an.M(56.0f) + getListTopPadding();
    }

    @Override
    public o42 getHeaderSpec() {
        CharSequence charSequence;
        o42 headerSpec = super.getHeaderSpec();
        d82 d82Var = null;
        TextView textView = this.R;
        if (textView != null) {
            charSequence = textView.getText();
        } else {
            charSequence = null;
        }
        headerSpec.a = charSequence;
        ArrayList arrayList = this.q1;
        if (arrayList != null && !arrayList.isEmpty()) {
            d82Var = this.I1;
        }
        headerSpec.b = d82Var;
        this.d.b0(headerSpec, false);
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
            if (obj instanceof t17) {
                t17 t17Var = (t17) obj;
                if (!t17Var.b && t17Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : V1.values()) {
            if (obj instanceof t17) {
                t17 t17Var = (t17) obj;
                if (t17Var.c() && !t17Var.b && t17Var.s == null) {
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
            return ((t17) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    public final void h0() {
        int i;
        b92 b92Var = this.h0;
        if (b92Var != null) {
            if (!this.q0) {
                b92Var.setTranslationX(this.m0[0]);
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
                    an.h3(new v02(this, layoutParams, (byte) 21));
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
            i = ord.Qg;
        } else {
            i = ord.d5;
        }
        int i5 = ord.W6;
        krd krdVar = this.c;
        this.W.setTextColor(ord.u0(i5, krdVar));
        int i6 = ord.u5;
        q82 q82Var = this.T;
        qsd.H(q82Var, i6, krdVar);
        q82Var.N(0);
        qsd.X(this.R, i, krdVar);
        if (z) {
            i2 = ord.Qg;
        } else {
            i2 = ord.y8;
        }
        int u0 = ord.u0(i2, krdVar);
        v82 v82Var = this.Q;
        v82Var.O(u0, false);
        if (z) {
            i3 = ord.Qg;
        } else {
            i3 = ord.y8;
        }
        v82Var.O(ord.u0(i3, krdVar), true);
        if (z) {
            i4 = ord.Sg;
        } else {
            i4 = ord.A8;
        }
        v82Var.I(ord.u0(i4, krdVar));
        ord.B1(ord.u0(i, krdVar), this.S);
        int i7 = this.d.i4;
        int childCount = q82Var.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = q82Var.getChildAt(i8);
            if (childAt instanceof uo8) {
                ((uo8) childAt).setUnderColor(i7);
            }
        }
    }

    public final void i0() {
        boolean z;
        View view;
        o25 o25Var;
        int i;
        l25 l25Var;
        boolean z2;
        boolean z3;
        int i2;
        l25 l25Var2;
        l25 l25Var3;
        l25 l25Var4;
        if (this.s1 == null) {
            return;
        }
        if (PhotoViewer.s0().W0() && !MediaController.Q1) {
            an.i3(this.t1, 500L);
            return;
        }
        o35 o35Var = this.s1;
        pp ppVar = null;
        this.s1 = null;
        l25 l25Var5 = this.o1;
        if (l25Var5 == this.p1) {
            z = true;
        } else {
            z = false;
        }
        g92 g92Var = this.V;
        Object[] P = g92Var.P();
        p52 p52Var = this.U;
        int K0 = p52Var.K0();
        if (K0 != -1) {
            view = p52Var.m(K0);
        } else {
            view = null;
        }
        q82 q82Var = this.T;
        if (view != null) {
            i = ap9.y(view) - q82Var.getPaddingTop();
            if (K0 < P.length) {
                Object obj = P[K0];
                if ((obj instanceof o25) && (l25Var4 = this.o1) != null) {
                    o25[] o25VarArr = l25Var4.e;
                    if (o25VarArr.length > 0 && obj != o25VarArr[0]) {
                        o25Var = (o25) obj;
                    }
                }
            }
            o25Var = null;
        } else {
            o25Var = null;
            i = 0;
            K0 = -1;
        }
        this.r1 = o35Var;
        Y1.c(o35Var, new uz1((byte) 11));
        if (o35Var == null) {
            l25Var = null;
        } else if (P0()) {
            l25Var = o35Var.e;
        } else {
            l25Var = o35Var.f;
        }
        this.p1 = l25Var;
        l25 l25Var6 = this.o1;
        t42 t42Var = this.d;
        if (l25Var6 != null && !z && (t42Var == null || !t42Var.K0)) {
            l25 d = o35Var.d(l25Var6);
            if (d != null) {
                l25Var3 = d;
            } else {
                l25Var3 = this.p1;
            }
            this.o1 = l25Var3;
            if (d == null) {
                this.R.setText(qo6.M0(2131752162, null));
            }
        } else {
            this.o1 = l25Var;
        }
        this.v1 = false;
        this.W.c();
        if (l25Var5 != null && (l25Var2 = this.o1) != null && l25Var5.a == l25Var2.a && l25Var5.b == l25Var2.b) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (q82Var.K && t42Var.isShowing() && t42Var.K1 == this) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && z3) {
            o25[] o25VarArr2 = l25Var5.e;
            o25[] o25VarArr3 = this.o1.e;
            ?? obj2 = new Object();
            obj2.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= o25VarArr2.length && i4 >= o25VarArr3.length) {
                    break;
                } else if (i3 < o25VarArr2.length && i4 < o25VarArr3.length) {
                    o25 o25Var2 = o25VarArr2[i3];
                    o25 o25Var3 = o25VarArr3[i4];
                    if (o25Var2 != o25Var3) {
                        int a = o25.a(o25Var2, o25Var3);
                        if (a == 0) {
                            if (!o25Var2.c(o25Var3)) {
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
                } else if (i3 < o25VarArr2.length) {
                    obj2.a(0, i4, o25VarArr2.length - i3);
                    i3 = o25VarArr2.length;
                } else {
                    obj2.a(1, i4, o25VarArr3.length - i4);
                    i4 = o25VarArr3.length;
                }
            }
            ppVar = new pp(obj2.a, obj2.b, obj2.c, (int[]) obj2.e);
        }
        Object[] P2 = g92Var.P();
        if (ppVar != null && ppVar.d + ppVar.e <= 300) {
            i2 = 0;
            re8.a(new s82(P, P2), false).c(g92Var);
            g92Var.m(0, g92Var.b());
        } else {
            i2 = 0;
            g92Var.f();
        }
        if (K0 != -1 && z2 && z3 && !C0()) {
            if (o25Var != null) {
                while (true) {
                    if (i2 >= P2.length) {
                        break;
                    }
                    Object obj3 = P2[i2];
                    if ((obj3 instanceof o25) && ((o25) obj3).d(o25Var)) {
                        K0 = i2;
                        break;
                    }
                    i2++;
                }
            }
            if (K0 < P2.length) {
                p52Var.g1(K0, i);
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
        g92 g92Var;
        t42 t42Var = this.d;
        boolean z3 = t42Var.Z0;
        org.telegram.ui.ActionBar.e eVar2 = t42Var.n1;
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
                if (!pxa.t0) {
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
                        if (z || pxa.L0) {
                            CameraController.getInstance().initCamera(null);
                        }
                        z6 = CameraController.getInstance().isCameraInitied();
                        this.i1 = z6;
                    }
                }
                if ((z4 != z6 || z5 != this.j1) && (g92Var = this.V) != null) {
                    g92Var.f();
                }
                if (!t42Var.Z0 && t42Var.isShowing() && this.i1 && t42Var.f.b != 0 && !this.q0) {
                    R0();
                }
            }
        }
    }

    public final void m0() {
        pp9 N;
        float[] fArr;
        float f;
        float f2;
        float f3;
        if (!PhotoViewer.D0() || PhotoViewer.s0().r5 == null || !PhotoViewer.s0().r5.c0) {
            b92 b92Var = this.h0;
            if (b92Var != null) {
                b92Var.invalidateOutline();
            }
            q82 q82Var = this.T;
            pp9 N2 = q82Var.N(this.a1 - 1);
            if (N2 != null) {
                N2.a.invalidateOutline();
            }
            if ((!this.V.d || !this.i1 || this.o1 != this.p1) && (N = q82Var.N(0)) != null) {
                N.a.invalidateOutline();
            }
            b92 b92Var2 = this.h0;
            if (b92Var2 != null) {
                b92Var2.invalidate();
            }
            t42 t42Var = this.d;
            z82 z82Var = this.j0;
            if (z82Var != null) {
                ((ViewGroup.MarginLayoutParams) z82Var.getLayoutParams()).topMargin = an.M(2.0f) + t42Var.W.c;
            }
            if (!this.i1) {
                return;
            }
            int childCount = q82Var.getChildCount();
            int i = 0;
            while (true) {
                fArr = this.m0;
                if (i >= childCount) {
                    break;
                }
                View childAt = q82Var.getChildAt(i);
                if (childAt instanceof oo8) {
                    if (childAt.isAttachedToWindow()) {
                        float y = getY() + q82Var.getY() + childAt.getY();
                        float y2 = t42Var.d.getY() + y;
                        float x = (t42Var.d.getX() + (getX() + (q82Var.getX() + childAt.getX()))) - t42Var.W.b;
                        t42Var.S();
                        n00 n00Var = t42Var.i3;
                        if (n00Var.F > 0.0f) {
                            f = n00Var.E;
                        } else {
                            f = n00Var.u;
                        }
                        je1 je1Var = t42Var.J4;
                        if (je1Var != null && je1Var.g()) {
                            f = Math.max(f, t42Var.J4.e() + t42Var.J4.getY());
                        }
                        if (y < f) {
                            f2 = f - y;
                        } else {
                            f2 = 0.0f;
                        }
                        if (f2 != this.o0) {
                            this.o0 = f2;
                            b92 b92Var3 = this.h0;
                            if (b92Var3 != null) {
                                b92Var3.invalidateOutline();
                                this.h0.invalidate();
                            }
                        }
                        if (n00Var.H > 0.0f) {
                            f3 = n00Var.G;
                        } else {
                            f3 = n00Var.e;
                        }
                        je1 je1Var2 = t42Var.J4;
                        if (je1Var2 != null) {
                            f3 -= je1Var2.d() - an.M(6.0f);
                        }
                        float measuredHeight = childAt.getMeasuredHeight() + this.b1.b;
                        if (y + measuredHeight > f3) {
                            this.p0 = Math.min(-an.M(5.0f), y - f3) + measuredHeight;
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
                b92 b92Var4 = this.h0;
                if (b92Var4 != null) {
                    b92Var4.invalidateOutline();
                    this.h0.invalidate();
                }
            }
            fArr[0] = an.M(-400.0f);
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
                if (!(obj instanceof t17)) {
                    break;
                }
                f0((t17) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean o0(t17 t17Var) {
        boolean z = this.L0;
        krd krdVar = this.c;
        t42 t42Var = this.d;
        if (!z && t17Var.b) {
            if (!t42Var.J()) {
                ayb.v(null, 2131749197, new x51(t42Var.B2, krdVar), null);
                return true;
            }
        } else if (!this.M0 && !t17Var.b) {
            if (!t42Var.J()) {
                ayb.v(null, 2131749201, new x51(t42Var.B2, krdVar), null);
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
            g92 g92Var = this.V;
            if (g92Var != null) {
                g92Var.f();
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
        String M0 = qo6.M0(2131751077, null);
        c8 c8Var = this.w1;
        c8Var.setText(M0);
        c8Var.setAnimatedIcon(2131624152);
        this.d.t2.S(1);
        HashMap hashMap = V1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                ((t17) entry.getValue()).e();
            }
            hashMap.clear();
            W1.clear();
        }
        ArrayList arrayList = U1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                t17 t17Var = (t17) arrayList.get(i);
                new File(t17Var.I).delete();
                if (t17Var.h != null) {
                    new File(t17Var.h).delete();
                }
                if (t17Var.c != null) {
                    new File(t17Var.c).delete();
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
        b92 b92Var;
        if (!this.H0 && this.h0 != null) {
            int i = this.Z0;
            int[] iArr = this.u0;
            iArr[1] = i;
            iArr[2] = (i << 1) + this.b1.b;
            Runnable runnable = this.C0;
            if (runnable != null) {
                an.r(runnable);
                this.C0 = null;
            }
            if (an.B(ord.u0(ord.U6, this.c)) > 0.721d) {
                z2 = true;
            } else {
                z2 = false;
            }
            an.n3(this.d, z2);
            TextView textView = this.E0;
            q82 q82Var = this.N;
            me meVar = this.y0;
            q82 q82Var2 = this.T;
            ImageView[] imageViewArr = this.k0;
            abf abfVar = this.A0;
            if (z) {
                this.L1 = this.h0.getTranslationY();
                this.s0 = true;
                if (q82Var2 != null) {
                    q82Var2.invalidate();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(meVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(abfVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(q82Var, property, 0.0f));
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
                animatorSet.setInterpolator(d93.f);
                animatorSet.addListener(new p82(this, (byte) 3));
                animatorSet.start();
            } else {
                this.K1 = false;
                setAlertKeepScreenOn(false);
                setCameraOpenProgress(0.0f);
                iArr[0] = 0;
                setCameraOpenProgress(0.0f);
                meVar.setAlpha(0.0f);
                meVar.setVisibility(8);
                abfVar.setAlpha(0.0f);
                abfVar.setTag(null);
                abfVar.setVisibility(8);
                q82Var.setAlpha(0.0f);
                textView.setAlpha(0.0f);
                q82Var.setVisibility(8);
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
                b92 b92Var2 = this.h0;
                if (b92Var2 != null) {
                    b92Var2.setFpsLimit(30);
                    this.h0.setSystemUiVisibility(1024);
                }
                if (q82Var2 != null) {
                    q82Var2.invalidate();
                }
            }
            b92 b92Var3 = this.h0;
            if (b92Var3 != null) {
                b92Var3.setImportantForAccessibility(0);
            }
            q82Var2.setImportantForAccessibility(0);
            if (!il6.e(360928) && (b92Var = this.h0) != null) {
                b92Var.showTexture(false, z);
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
        zh5 zh5Var = this.d1.c;
        if (zh5Var.v >= 5) {
            f = 0.85f;
        } else {
            f = 1.0f;
        }
        if (zh5Var.w >= 5) {
            f2 = 0.85f;
        }
        return an.V1(f, f2, zh5Var.G);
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
        t42 t42Var = this.d;
        t42Var.getClass();
        j00 j00Var = t42Var.b;
        float width = j00Var.getWidth();
        float height = j00Var.getHeight();
        float[] fArr = this.m0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.L1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h0.getLayoutParams();
        float textureHeight = this.h0.getTextureHeight(f2, f3) / this.h0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.K1;
        b92 b92Var = this.h0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            b92Var.getTextureView().setScaleX(f10);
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
            b92Var.getTextureView().setScaleX(1.0f);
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
                t17 t17Var = (t17) entry.getValue();
                t17Var.N = j;
                if (j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                t17Var.M = z;
                t17Var.R = false;
            }
        }
        N(getSelectedItemsCount());
        if (n0(false)) {
            Z0();
        }
    }

    @Override
    public void setTranslationY(float f) {
        t42 t42Var = this.d;
        if (t42Var.H == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            q82 q82Var = this.T;
            int childCount = q82Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = q82Var.getChildAt(i);
                if (childAt instanceof uo8) {
                    ((uo8) childAt).setMarkPulse(1.0f + f2);
                }
            }
        }
        super.setTranslationY(f);
        t42Var.d.invalidate();
        invalidate();
    }

    @Override
    public final void t() {
        m0();
        invalidate();
    }

    public final int t0(int i) {
        int i2 = this.g1;
        int M = an.M(2.0f);
        int M2 = an.M(2.0f);
        int max = Math.max(1, i);
        return Math.max(Math.min(1, M2), Math.min(M2, Math.round(Math.max(0, (Math.max(0, i2 - (Math.max(M, M2) << 1)) - ((max - 1) * M2)) / max) * 0.017857144f)));
    }

    @Override
    public final void u() {
        m0();
        b92 b92Var = this.h0;
        if (b92Var != null) {
            b92Var.invalidateOutline();
            this.h0.invalidate();
        }
        invalidate();
    }

    public final float u0(View view) {
        float f;
        t42 t42Var = this.d;
        n00 n00Var = t42Var.i3;
        if (n00Var.H > 0.0f) {
            f = n00Var.G;
        } else {
            f = n00Var.e;
        }
        return an.V1(t42Var.d.getY() + f, t42Var.b.getHeight(), this.t0) - view.getY();
    }

    @Override
    public final boolean v(MotionEvent motionEvent) {
        int[] iArr;
        b92 b92Var;
        if (!this.s0) {
            if (this.q0 && motionEvent != null) {
                boolean z = this.V0;
                abf abfVar = this.A0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.T0;
                    abfVar.getHitRect(rect);
                    if (abfVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    q82 q82Var = this.N;
                    TextView textView = this.E0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.k0;
                    me meVar = this.y0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.R0 && motionEvent.getPointerCount() == 2 && !this.X0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (!this.S0) {
                                if (Math.abs(hypot - this.P0) >= an.d1(false, 0.4f)) {
                                    this.P0 = hypot;
                                    this.S0 = true;
                                    return true;
                                }
                            } else if (this.h0 != null) {
                                this.P0 = hypot;
                                float M = this.Q0 + ((hypot - this.P0) / an.M(100.0f));
                                this.Q0 = M;
                                if (M < 0.0f) {
                                    this.Q0 = 0.0f;
                                    f = 0.0f;
                                } else if (M > 1.0f) {
                                    this.Q0 = 1.0f;
                                } else {
                                    f = M;
                                }
                                abfVar.b(false, f);
                                this.d.d.invalidate();
                                this.h0.setZoom(this.Q0);
                                S0(true);
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f2 = y - this.U0;
                            if (this.W0) {
                                if (Math.abs(f2) > an.d1(false, 0.4f)) {
                                    this.W0 = false;
                                    this.X0 = true;
                                    return true;
                                }
                            } else if (this.X0 && (b92Var = this.h0) != null) {
                                b92Var.setTranslationY(b92Var.getTranslationY() + f2);
                                this.U0 = y;
                                abfVar.setTag(null);
                                Runnable runnable = this.C0;
                                if (runnable != null) {
                                    an.r(runnable);
                                    this.C0 = null;
                                }
                                if (meVar.getTag() == null) {
                                    meVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(meVar, property, 0.0f), ObjectAnimator.ofFloat(abfVar, property, 0.0f), ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 0.0f), ObjectAnimator.ofFloat(q82Var, property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(d93.f);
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
                            b92 b92Var2 = this.h0;
                            if (b92Var2 != null) {
                                if (Math.abs(b92Var2.getTranslationY()) > this.h0.getMeasuredHeight() / 6.0f) {
                                    r0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.h0, View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(meVar, property, 1.0f), ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(q82Var, property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.x0);
                                animatorSet2.start();
                                meVar.setTag(null);
                                return true;
                            }
                        } else {
                            b92 b92Var3 = this.h0;
                            if (b92Var3 != null && !this.S0) {
                                b92Var3.getLocationOnScreen(this.n0);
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
        t42 t42Var = this.d;
        n00 n00Var = t42Var.i3;
        if (n00Var.F > 0.0f) {
            f = n00Var.E;
        } else {
            f = n00Var.u;
        }
        return an.V1(t42Var.d.getY() + f, 0.0f, this.t0) - view.getY();
    }

    @Override
    public final void w() {
        e38.e().n(this, e38.u4);
        s35.a().c(this.u1);
        an.r(this.t1);
        this.s1 = null;
    }

    public final uo8 w0(int i) {
        q82 q82Var = this.T;
        int childCount = q82Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = q82Var.getChildAt(i2);
            if (childAt.getTop() < q82Var.getMeasuredHeight() - this.d.i0() && (childAt instanceof uo8)) {
                uo8 uo8Var = (uo8) childAt;
                if (uo8Var.getImageView().getTag() != null && ((Integer) uo8Var.getImageView().getTag()).intValue() == i) {
                    return uo8Var;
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
        xh5 xh5Var = this.d1;
        if (xh5Var != null) {
            xh5Var.c();
        }
        A0(true);
        return false;
    }

    public final t17 x0(int i) {
        if (i >= 0) {
            ArrayList arrayList = U1;
            int size = arrayList.size();
            if (i < size) {
                return (t17) arrayList.get(i);
            }
            int i2 = i - size;
            l25 l25Var = this.o1;
            if (l25Var != null) {
                o25[] o25VarArr = l25Var.e;
                if (i2 < o25VarArr.length) {
                    return Y1.a(o25VarArr[i2]);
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
            t0 = an.M(400.0f);
        } else {
            g92 g92Var = this.V;
            int i5 = 1;
            int b = g92Var.b() - 1;
            if (this.K0 && !this.k1 && g92Var.e && !this.j1) {
                int i6 = g92Var.s;
                if (i6 <= i) {
                    i5 = 0;
                }
                b = i6 + i5;
            }
            t0 = (t0(i) + i2) * ((int) Math.ceil(b / i));
        }
        boolean z = this.r;
        t42 t42Var = this.d;
        if (z) {
            i4 = 0;
        } else {
            i4 = t42Var.W.c;
        }
        return Math.max(0, (((i3 - i4) - this.f) - (an.M(6.0f) + t42Var.N0())) - t0);
    }
}
