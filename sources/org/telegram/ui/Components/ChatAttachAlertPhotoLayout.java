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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public class ChatAttachAlertPhotoLayout extends g12 implements ss7 {
    public static boolean T1;
    public static final ArrayList U1 = new ArrayList();
    public static final HashMap V1 = new HashMap();
    public static final ArrayList W1 = new ArrayList();
    public static int X1 = -1;
    public static final bn3 Y1 = new bn3((byte) 7);
    public final ucg A0;
    public final c8 A1;
    public AnimatorSet B0;
    public final x87 B1;
    public Runnable C0;
    public final boolean C1;
    public Boolean D0;
    public final ep D1;
    public final TextView E0;
    public boolean E1;
    public final TextView F0;
    public final q52 F1;
    public final ImageView G0;
    public final li G1;
    public boolean H0;
    public ds6 H1;
    public boolean I0;
    public final a52 I1;
    public boolean J0;
    public ObjectAnimator J1;
    public boolean K0;
    public boolean K1;
    public boolean L0;
    public float L1;
    public final boolean M;
    public boolean M0;
    public float M1;
    public final n52 N;
    public boolean N0;
    public float N1;
    public final nt O;
    public boolean O0;
    public float O1;
    public final c62 P;
    public float P0;
    public float P1;
    public final s52 Q;
    public float Q0;
    public int Q1;
    public final TextView R;
    public boolean R0;
    public ViewPropertyAnimator R1;
    public final Drawable S;
    public boolean S0;
    public int S1;
    public final n52 T;
    public final Rect T0;
    public final o22 U;
    public float U0;
    public final c62 V;
    public boolean V0;
    public final j44 W;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public int Z0;
    public final vc9 a0;
    public int a1;
    public int b0;
    public final o12 b1;
    public boolean c0;
    public int c1;
    public byte d0;
    public final bb5 d1;
    public int e0;
    public final fb5 e1;
    public boolean f0;
    public final o12 f1;
    public AnimatorSet g0;
    public int g1;
    public x52 h0;
    public int h1;
    public final y52 i0;
    public boolean i1;
    public final v52 j0;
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
    public wv4 o1;
    public float p0;
    public wv4 p1;
    public boolean q0;
    public ArrayList q1;
    public boolean r0;
    public yw4 r1;
    public boolean s0;
    public yw4 s1;
    public float t0;
    public final a52 t1;
    public final int[] u0;
    public final z52 u1;
    public int v0;
    public boolean v1;
    public k52 w0;
    public final c8 w1;
    public final DecelerateInterpolator x0;
    public final c8 x1;
    public final ke y0;
    public final c8 y1;
    public final ShutterButton z0;
    public final c8 z1;

    public ChatAttachAlertPhotoLayout(s12 s12Var, Context context, boolean z, boolean z2, wue wueVar) {
        super(s12Var, wueVar, context);
        boolean z3;
        this.k0 = new ImageView[2];
        this.m0 = new float[2];
        this.n0 = new int[2];
        this.u0 = new int[5];
        this.x0 = new DecelerateInterpolator(1.5f);
        this.D0 = null;
        this.T0 = new Rect();
        this.Z0 = pm.M(80.0f);
        this.a1 = 3;
        this.b1 = new o12();
        this.f1 = new o12();
        this.t1 = new a52(this, (byte) 4);
        z52 z52Var = new z52(this);
        this.u1 = z52Var;
        this.v1 = true;
        this.D1 = new ep((int[]) null);
        this.F1 = new q52(this);
        this.I1 = new a52(this, (byte) 5);
        this.Q1 = 0;
        this.C1 = z;
        this.M = z2;
        ArrayList arrayList = cx4.a().c;
        if (!arrayList.contains(z52Var)) {
            arrayList.add(z52Var);
        }
        ws7.e().b(this, ws7.u4);
        qz qzVar = s12Var.b;
        s12 s12Var2 = this.d;
        if (s12Var2.c2 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.E1 = z3;
        s52 s52Var = new s52(this, context, s12Var2.j2.y(), wueVar, (byte) 0);
        this.Q = s52Var;
        s52Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.R = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = ave.d5;
        bwe.X(textView, i, wueVar);
        textView.setText(rf6.M0(2131752162, null));
        textView.setTypeface(pm.o());
        Drawable e = c50.e(context, 2131231262);
        this.S = e;
        bwe.x(this, e, i, wueVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, pm.M(10.0f), 0);
        s52Var.addView(textView, g2i.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.D(true);
        k0(false);
        x87 x87Var = new x87(context, 2131624159, rf6.M0(2131752503, null), 2131624158, rf6.M0(2131752502, null), wueVar);
        this.B1 = x87Var;
        x87Var.a(!this.d.k1, false);
        this.A1 = this.d.t2.e(7, 2131232435, rf6.M0(2131753910, null));
        this.d.t2.a(5);
        this.d.t2.e(4, 2131232280, rf6.M0(2131747328, null));
        this.x1 = this.d.t2.e(1, 2131232147, rf6.M0(2131745108, null));
        this.d.t2.e(0, 2131232426, rf6.M0(2131745107, null));
        this.d.t2.a(6);
        this.w1 = this.d.t2.e(3, 2131232391, rf6.M0(2131751077, null));
        this.y1 = this.d.t2.e(2, 2131231878, rf6.M0(2131745144, null));
        t7 t7Var = this.d.t2;
        t7Var.q();
        x87Var.setMinimumWidth(pm.M(196.0f));
        x87Var.setTag(8);
        t7Var.b.addView(x87Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) x87Var.getLayoutParams();
        if (rf6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = pm.M(48.0f);
        x87Var.setLayoutParams(layoutParams);
        x87Var.setOnClickListener(new v6(t7Var, (byte) 3));
        this.z1 = this.d.t2.e(9, 2131231822, rf6.M0(2131747262, null));
        this.d.t2.setFitSubItems(true);
        n52 n52Var = new n52(this, context, wueVar, (byte) 1);
        this.T = n52Var;
        n52Var.setFastScrollEnabled(1);
        n52Var.setFastScrollVisible(true);
        n52Var.getFastScroll().setAlpha(0.0f);
        n52Var.getFastScroll().a = false;
        n52Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        n52Var.getFastScroll().setClipToOutline(true);
        n52Var.getFastScroll().l0 = this.d.N0();
        c62 c62Var = new c62(this, context, z2);
        this.V = c62Var;
        n52Var.setAdapter(c62Var);
        n52Var.j(new t52(this, (byte) 0));
        ic9 b = n52Var.getRecycledViewPool().b(0);
        b.b = (byte) 120;
        ArrayList arrayList2 = b.a;
        while (arrayList2.size() > 120) {
            of4.w(1, arrayList2);
        }
        this.T.i(new a62(this));
        this.T.i(new ys(this.b1, (byte) 8));
        n52 n52Var2 = this.T;
        y52 y52Var = new y52(this, n52Var2);
        this.i0 = y52Var;
        n52Var2.i(y52Var);
        c62 c62Var2 = this.V;
        for (int i2 = 0; i2 < 8; i2++) {
            c62Var2.h.add(c62Var2.M());
        }
        c62Var2.getClass();
        this.T.setClipToPadding(false);
        this.T.setItemAnimator(null);
        this.T.setLayoutAnimation(null);
        this.T.setVerticalScrollBarEnabled(false);
        bwe.H(this.T, ave.u5, wueVar);
        addView(this.T, g2i.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.T.setOnScrollListener(new da1(this, (byte) 1));
        o22 o22Var = new o22(this, this.a1, (byte) 1);
        this.U = o22Var;
        o22Var.O = new rv(this, (byte) 4);
        this.T.setLayoutManager(o22Var);
        n52 n52Var3 = this.T;
        li liVar = new li(this, z2, wueVar, (byte) 5);
        this.G1 = liVar;
        n52Var3.setOnItemClickListener(liVar);
        this.T.setOnItemLongClickListener(new b52(this, (byte) 2));
        vc9 vc9Var = new vc9(new jt2(this, (byte) 21));
        this.a0 = vc9Var;
        this.T.k(vc9Var);
        n52 n52Var4 = this.T;
        dig digVar = new dig(this);
        int[] iArr = new int[5];
        for (int i3 = 0; i3 < 5; i3++) {
            iArr[i3] = 2 + i3;
        }
        bb5 bb5Var = new bb5(n52Var4, digVar, new db5(iArr));
        this.d1 = bb5Var;
        n52 n52Var5 = this.T;
        this.e1 = new fb5(n52Var5, bb5Var, new tm6(this, (byte) 18));
        n52Var5.k(bb5Var.d);
        setBlur3Capture(this.T);
        this.n = true;
        j44 j44Var = new j44(context, wueVar);
        this.W = j44Var;
        j44Var.setText(rf6.M0(2131747716, null));
        j44Var.setOnTouchListener(null);
        j44Var.setTextSize(16);
        addView(j44Var, g2i.c(-2.0f, -1));
        if (this.v1) {
            j44Var.b();
        } else {
            j44Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        v52 v52Var = new v52(context, paint);
        this.j0 = v52Var;
        pm.Y3(v52Var, false, 1.0f, true, false);
        v52Var.setBackgroundResource(2131232810);
        v52Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        v52Var.setTextSize(1, 15.0f);
        v52Var.setTypeface(pm.o());
        v52Var.setAlpha(0.0f);
        v52Var.setTextColor(-1);
        v52Var.setPadding(pm.M(24.0f), pm.M(5.0f), pm.M(10.0f), pm.M(5.0f));
        qzVar.addView(v52Var, g2i.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        ke keVar = new ke((byte) 12, context, this);
        this.y0 = keVar;
        keVar.setVisibility(8);
        keVar.setAlpha(0.0f);
        qzVar.addView(keVar, g2i.e(-1, 126, 83));
        TextView textView2 = new TextView(context);
        this.E0 = textView2;
        textView2.setBackgroundResource(2131232567);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(pm.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 2131232565, 0);
        textView2.setCompoundDrawablePadding(pm.M(4.0f));
        textView2.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        qzVar.addView(textView2, g2i.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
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
                        boolean z4 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (x52Var = chatAttachAlertPhotoLayout.h0) != null && x52Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, 0.0f, pm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, property, -pm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(t43.f);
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
                        if (!chatAttachAlertPhotoLayout.H0 && (x52Var2 = chatAttachAlertPhotoLayout.h0) != null && x52Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new m52(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        ucg ucgVar = new ucg(context);
        this.A0 = ucgVar;
        ucgVar.setVisibility(8);
        ucgVar.setAlpha(0.0f);
        qzVar.addView(ucgVar, g2i.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        ucgVar.setDelegate(new b52(this, (byte) 3));
        ?? view = new View(context);
        view.b = new DecelerateInterpolator();
        view.x = new o6a(view, (byte) 4);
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
        view.f = hna.a;
        this.z0 = view;
        keVar.addView((View) view, g2i.e(84, 84, 17));
        view.setDelegate(new l52(this, wueVar, qzVar));
        view.setFocusable(true);
        view.setContentDescription(rf6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.G0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        keVar.addView(imageView, g2i.e(48, 48, 21));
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
                        boolean z4 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (x52Var = chatAttachAlertPhotoLayout.h0) != null && x52Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, pm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -pm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(t43.f);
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
                        if (!chatAttachAlertPhotoLayout.H0 && (x52Var2 = chatAttachAlertPhotoLayout.h0) != null && x52Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new m52(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setContentDescription(rf6.M0(2131754747, null));
        int i4 = 0;
        for (int i5 = 2; i4 < i5; i5 = 2) {
            this.k0[i4] = new ImageView(context);
            this.k0[i4].setScaleType(ImageView.ScaleType.CENTER);
            this.k0[i4].setVisibility(4);
            this.y0.addView(this.k0[i4], g2i.e(48, 48, 51));
            this.k0[i4].setOnClickListener(new View.OnClickListener(this) {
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
                            boolean z4 = ChatAttachAlertPhotoLayout.T1;
                            if (!chatAttachAlertPhotoLayout.l0 && (x52Var = chatAttachAlertPhotoLayout.h0) != null && x52Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, pm.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -pm.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(t43.f);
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
                            if (!chatAttachAlertPhotoLayout.H0 && (x52Var2 = chatAttachAlertPhotoLayout.h0) != null && x52Var2.isInited()) {
                                chatAttachAlertPhotoLayout.r0 = false;
                                chatAttachAlertPhotoLayout.h0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new m52(chatAttachAlertPhotoLayout, (byte) 0));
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
        textView3.setText(rf6.M0(2131743683, null));
        textView3.setShadowLayer(pm.M(3.33333f), 0.0f, pm.M(0.666f), 1275068416);
        textView3.setPadding(pm.M(6.0f), 0, pm.M(6.0f), 0);
        this.y0.addView(textView3, g2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        n52 n52Var6 = new n52(this, context, wueVar, (byte) 0);
        this.N = n52Var6;
        n52Var6.setVerticalScrollBarEnabled(true);
        c62 c62Var3 = new c62(this, context, false);
        this.P = c62Var3;
        n52Var6.setAdapter(c62Var3);
        for (int i6 = 0; i6 < 8; i6++) {
            c62Var3.h.add(c62Var3.M());
        }
        n52Var6.setClipToPadding(false);
        n52Var6.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        n52Var6.setItemAnimator(null);
        n52Var6.setLayoutAnimation(null);
        n52Var6.setOverScrollMode(2);
        n52Var6.setVisibility(4);
        n52Var6.setAlpha(0.0f);
        qzVar.addView(n52Var6, g2i.c(80.0f, -1));
        nt ntVar = new nt((byte) 3, 0, false);
        this.O = ntVar;
        n52Var6.setLayoutManager(ntVar);
        n52Var6.setOnItemClickListener(new n5((byte) 2));
    }

    public static void C0() {
        if (cx4.a().d == null) {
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
                imageView.setContentDescription(rf6.M0(2131754909, null));
                return;
            case 1:
                imageView.setImageResource(2131231202);
                imageView.setContentDescription(rf6.M0(2131754910, null));
                return;
            case 2:
                imageView.setImageResource(2131231201);
                imageView.setContentDescription(rf6.M0(2131754911, null));
                return;
            default:
                return;
        }
    }

    public int getTopScrollOffset() {
        return this.d.k0() + this.S1;
    }

    public static boolean i0() {
        HashMap hashMap = V1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                if (entry.getValue() instanceof ds6) {
                    ds6 ds6Var = (ds6) entry.getValue();
                    if (ds6Var.d() && ds6Var.i()) {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean j0() {
        CharSequence charSequence;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = W1;
            if (i >= arrayList.size()) {
                break;
            }
            Object obj = V1.get(arrayList.get(i));
            if (obj instanceof ds6) {
                charSequence = ((ds6) obj).a;
            } else if (obj instanceof hs6) {
                charSequence = ((hs6) obj).I;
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

    public static boolean y0() {
        HashMap hashMap = V1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                if ((entry.getValue() instanceof ds6) && ((ds6) entry.getValue()).d()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final boolean A0() {
        Activity X = pm.X(getContext());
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
    public final void B() {
        x52 x52Var = this.h0;
        if (x52Var != null) {
            x52Var.setVisibility(8);
        }
        for (Map.Entry entry : V1.entrySet()) {
            if (entry.getValue() instanceof ds6) {
                ((ds6) entry.getValue()).getClass();
            }
        }
        this.V.f();
    }

    public final boolean B0() {
        bb5 bb5Var = this.d1;
        if (bb5Var != null && bb5Var.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final void C() {
        boolean z;
        bb5 bb5Var = this.d1;
        if (bb5Var != null) {
            bb5Var.c();
        }
        this.f0 = true;
        if (!(this.d.L1 instanceof k62) && !this.q0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            n52 n52Var = this.T;
            int childCount = n52Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                } else if (n52Var.getChildAt(i) instanceof bd8) {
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
        ViewPropertyAnimator withEndAction = this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(t43.j).withEndAction(new a52(this, (byte) 0));
        this.R1 = withEndAction;
        withEndAction.start();
        if (z) {
            x52 x52Var = this.h0;
            z0(true);
            if (x52Var != null) {
                x52Var.setVisibility(4);
                return;
            }
            return;
        }
        J0();
    }

    @Override
    public final void D(float f) {
        x52 x52Var = this.h0;
        if (x52Var != null) {
            x52Var.setAlpha(f);
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i != 0 && this.h0.getVisibility() != 0) {
                this.h0.setVisibility(0);
            } else if (i == 0 && this.h0.getVisibility() != 4) {
                this.h0.setVisibility(4);
            }
        }
    }

    public final int D0() {
        s12 s12Var = this.d;
        org.telegram.ui.ActionBar.e eVar = s12Var.n1;
        if ((eVar instanceof wu1) && ((wu1) eVar).k4 == 5) {
            return eVar.getMessagesController().r4.z0.f() - ((wu1) s12Var.n1).R6.size();
        }
        return Integer.MAX_VALUE;
    }

    public final void E0(int r13, android.content.Intent r14, java.lang.String r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.E0(int, android.content.Intent, java.lang.String):void");
    }

    public final void F0(boolean z) {
        x52 x52Var;
        x52 x52Var2 = this.h0;
        if (x52Var2 != null && this.g0 == null) {
            s12 s12Var = this.d;
            if (!s12Var.Q) {
                x52Var2.initTexture();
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
                n52 n52Var = this.N;
                if (isEmpty) {
                    textView2.setVisibility(4);
                    n52Var.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    n52Var.setVisibility(0);
                }
                if (s12Var.i0().w && isFocusable()) {
                    s12Var.i0().l();
                }
                ucg ucgVar = this.A0;
                ucgVar.setVisibility(0);
                ucgVar.setAlpha(0.0f);
                ke keVar = this.y0;
                keVar.setVisibility(0);
                keVar.setTag(null);
                int[] iArr = this.u0;
                iArr[0] = 0;
                int i2 = this.Z0;
                iArr[1] = i2;
                iArr[2] = (i2 << 1) + this.b1.b;
                this.L1 = 0.0f;
                this.K1 = true;
                x52 x52Var3 = this.h0;
                if (x52Var3 != null) {
                    x52Var3.setFpsLimit(-1);
                }
                s12Var.j(this);
                pm.n3(s12Var, false);
                setAlertKeepScreenOn(true);
                n52 n52Var2 = this.T;
                ImageView[] imageViewArr = this.k0;
                if (z) {
                    setCameraOpenProgress(0.0f);
                    this.s0 = true;
                    if (n52Var2 != null) {
                        n52Var2.invalidate();
                    }
                    this.D1.d();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(keVar, property, 1.0f));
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
                    animatorSet.setInterpolator(t43.f);
                    animatorSet.addListener(new m52(this, (byte) 2));
                    animatorSet.start();
                } else {
                    setCameraOpenProgress(1.0f);
                    keVar.setAlpha(1.0f);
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
                    s12Var.g3.A0();
                    x52 x52Var4 = this.h0;
                    if (x52Var4 != null) {
                        x52Var4.setSystemUiVisibility(1028);
                    }
                }
                this.q0 = true;
                y52 y52Var = this.i0;
                if (y52Var != null) {
                    y52Var.e = -1;
                }
                x52 x52Var5 = this.h0;
                if (x52Var5 != null) {
                    x52Var5.setImportantForAccessibility(2);
                }
                n52Var2.setImportantForAccessibility(4);
                n52Var2.invalidate();
                if (!a3i.e(360928) && (x52Var = this.h0) != null && x52Var.isInited()) {
                    this.h0.showTexture(true, z);
                }
            }
        }
    }

    @Override
    public final void H(boolean z) {
        l0();
        x52 x52Var = this.h0;
        if (x52Var != null) {
            x52Var.invalidateOutline();
            this.h0.invalidate();
        }
    }

    public final void H0() {
        if (oia.t0) {
            F0(true);
            return;
        }
        s12 s12Var = this.d;
        m12 m12Var = s12Var.g3;
        if (m12Var != null) {
            m12Var.l1(0, false, true, 0, 0, 0L, s12Var.v0(), false, 0L);
        }
    }

    @Override
    public final void I(int i) {
        iqb g0;
        boolean z;
        boolean z2;
        boolean z3 = true;
        s12 s12Var = this.d;
        if (i == 8) {
            s12Var.T0(!s12Var.k1, true);
            this.B1.a(!s12Var.k1, true);
            poa poaVar = s12Var.k2;
            if (poaVar != null) {
                poaVar.x(true);
            }
            t7 t7Var = s12Var.t2;
            if (t7Var != null) {
                t7Var.p();
            }
        } else if ((i == 0 || i == 1) && s12Var.Z2 > 0 && W1.size() > 1 && (g0 = s12Var.g0()) != null && !gd2.N(g0) && g0.slowmode_enabled) {
            sk.L(getContext(), rf6.M0(2131744802, null), rf6.M0(2131744794, null), null, null, this.c).o();
        } else {
            wue wueVar = this.c;
            HashMap hashMap = V1;
            if (i == 0) {
                z77 z77Var = s12Var.O2;
                org.telegram.ui.ActionBar.e eVar = s12Var.n1;
                if (z77Var == null && (eVar instanceof wu1) && ((wu1) eVar).f8()) {
                    sk.I(getContext(), ((wu1) eVar).a(), new b52(this, (byte) 0), wueVar);
                } else {
                    sk.X(s12Var.Q2, s12Var.j0(), s12Var.e0() + hashMap.size(), new yjf(this) {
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
                                    s12 s12Var2 = chatAttachAlertPhotoLayout.d;
                                    s12Var2.B();
                                    s12Var2.g3.l1(7, false, true, 0, 0, 0L, s12Var2.v0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.T1;
                                    s12 s12Var3 = chatAttachAlertPhotoLayout.d;
                                    s12Var3.B();
                                    s12Var3.g3.l1(4, true, true, 0, 0, 0L, s12Var3.v0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else if (i == 1) {
                z77 z77Var2 = s12Var.O2;
                org.telegram.ui.ActionBar.e eVar2 = s12Var.n1;
                if (z77Var2 == null && (eVar2 instanceof wu1) && ((wu1) eVar2).f8()) {
                    sk.I(getContext(), ((wu1) eVar2).a(), new b52(this, (byte) 1), wueVar);
                } else {
                    sk.X(s12Var.Q2, s12Var.j0(), s12Var.e0() + hashMap.size(), new yjf(this) {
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
                                    s12 s12Var2 = chatAttachAlertPhotoLayout.d;
                                    s12Var2.B();
                                    s12Var2.g3.l1(7, false, true, 0, 0, 0L, s12Var2.v0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.T1;
                                    s12 s12Var3 = chatAttachAlertPhotoLayout.d;
                                    s12Var3.B();
                                    s12Var3.g3.l1(4, true, true, 0, 0, 0L, s12Var3.v0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else {
                c62 c62Var = this.V;
                n52 n52Var = this.T;
                if (i == 3) {
                    k62 k62Var = s12Var.z1;
                    if (k62Var != null) {
                        k62Var.g0();
                    }
                    Iterator it = hashMap.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((ds6) ((Map.Entry) it.next()).getValue()).M) {
                                z2 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                    final boolean z4 = !z2;
                    pm.i3(new Runnable(this) {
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
                                    s12 s12Var2 = chatAttachAlertPhotoLayout.d;
                                    c8 c8Var = chatAttachAlertPhotoLayout.w1;
                                    if (z5) {
                                        i2 = 2131751353;
                                    } else {
                                        i2 = 2131751077;
                                    }
                                    c8Var.setText(rf6.M0(i2, null));
                                    if (z5) {
                                        c8Var.setIcon(2131232392);
                                        s12Var2.t2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            s12Var2.t2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    c8Var.setAnimatedIcon(2131624152);
                                    s12Var2.t2.T(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        s12Var2.t2.T(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.T1;
                                    c8 c8Var2 = chatAttachAlertPhotoLayout.y1;
                                    if (z5) {
                                        i3 = 2131745143;
                                    } else {
                                        i3 = 2131745144;
                                    }
                                    c8Var2.setText(rf6.M0(i3, null));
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
                        if (entry.getValue() instanceof ds6) {
                            ds6 ds6Var = (ds6) entry.getValue();
                            ds6Var.M = z4;
                            ds6Var.R = false;
                            arrayList.add(Integer.valueOf(ds6Var.C));
                        }
                    }
                    n52Var.P(new e52(arrayList, z4, (byte) 0));
                    if (s12Var.K1 != this) {
                        c62Var.f();
                    }
                    k62 k62Var2 = s12Var.z1;
                    if (k62Var2 != null) {
                        k62Var2.P.invalidate();
                    }
                } else if (i == 2) {
                    k62 k62Var3 = s12Var.z1;
                    if (k62Var3 != null) {
                        k62Var3.g0();
                    }
                    Iterator it2 = hashMap.entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((ds6) ((Map.Entry) it2.next()).getValue()).c()) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    final boolean z5 = !z;
                    pm.i3(new Runnable(this) {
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
                                    s12 s12Var2 = chatAttachAlertPhotoLayout.d;
                                    c8 c8Var = chatAttachAlertPhotoLayout.w1;
                                    if (z52) {
                                        i2 = 2131751353;
                                    } else {
                                        i2 = 2131751077;
                                    }
                                    c8Var.setText(rf6.M0(i2, null));
                                    if (z52) {
                                        c8Var.setIcon(2131232392);
                                        s12Var2.t2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            s12Var2.t2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    c8Var.setAnimatedIcon(2131624152);
                                    s12Var2.t2.T(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        s12Var2.t2.T(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.T1;
                                    c8 c8Var2 = chatAttachAlertPhotoLayout.y1;
                                    if (z52) {
                                        i3 = 2131745143;
                                    } else {
                                        i3 = 2131745144;
                                    }
                                    c8Var2.setText(rf6.M0(i3, null));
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
                        if (entry2.getValue() instanceof ds6) {
                            ds6 ds6Var2 = (ds6) entry2.getValue();
                            ds6Var2.z = Boolean.valueOf(z5);
                            ds6Var2.R = false;
                            arrayList2.add(Integer.valueOf(ds6Var2.C));
                        }
                    }
                    n52Var.P(new e52(arrayList2, z5, (byte) 1));
                    if (s12Var.K1 != this) {
                        c62Var.f();
                    }
                    k62 k62Var4 = s12Var.z1;
                    if (k62Var4 != null) {
                        k62Var4.P.invalidate();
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
                            byte b = s12Var.c2;
                            org.telegram.ui.ActionBar.e eVar3 = s12Var.n1;
                            if (b != 0) {
                                eVar3.startActivityForResult(createChooser, 14);
                            } else {
                                eVar3.startActivityForResult(createChooser, 1);
                            }
                        } else {
                            Intent intent3 = new Intent("android.intent.action.PICK");
                            intent3.setType("image/*");
                            byte b2 = s12Var.c2;
                            org.telegram.ui.ActionBar.e eVar4 = s12Var.n1;
                            if (b2 != 0) {
                                eVar4.startActivityForResult(intent3, 14);
                            } else {
                                eVar4.startActivityForResult(intent3, 1);
                            }
                        }
                        s12Var.V(true);
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                } else if (i == 7) {
                    if (s12Var.K1 == s12Var.z1) {
                        z3 = false;
                    }
                    s12Var.s1(z3);
                } else if (i == 9) {
                    n2b.s1(getContext(), getStarsPrice(), true, new defpackage.d(this, (byte) 28), this.c);
                } else if (i >= 10) {
                    bb5 bb5Var = this.d1;
                    if (bb5Var != null) {
                        bb5Var.c();
                    }
                    wv4 wv4Var = (wv4) this.q1.get(i - 10);
                    this.o1 = wv4Var;
                    wv4 wv4Var2 = this.p1;
                    TextView textView = this.R;
                    if (wv4Var == wv4Var2) {
                        textView.setText(rf6.M0(2131752162, null));
                    } else {
                        textView.setText(wv4Var.c);
                    }
                    s12Var.D(true);
                    c62Var.f();
                    this.P.f();
                    this.U.g1(0, -(n52Var.getPaddingTop() - getTopScrollOffset()));
                }
            }
        }
    }

    public final void I0(ds6 ds6Var, boolean z, boolean z2) {
        int i;
        wu1 wu1Var;
        wu1 wu1Var2;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2 = U1;
        s12 s12Var = this.d;
        if (ds6Var != null) {
            int i3 = ds6Var.C;
            arrayList2.add(ds6Var);
            V1.put(Integer.valueOf(i3), ds6Var);
            W1.add(Integer.valueOf(i3));
            s12Var.m1(0);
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
            org.telegram.ui.ActionBar.e eVar = s12Var.n1;
            org.telegram.ui.ActionBar.e eVar2 = s12Var.n1;
            if (eVar == null) {
                eVar = LaunchActivity.R();
            }
            if (eVar != null) {
                PhotoViewer.q0().U1(eVar.getParentActivity(), null, this.c);
                PhotoViewer.q0().V1(s12Var);
                PhotoViewer q0 = PhotoViewer.q0();
                int i4 = s12Var.Z2;
                boolean z3 = s12Var.a3;
                q0.h = i4;
                q0.n = z3;
                if (s12Var.J0 && s12Var.K0) {
                    wu1Var = (wu1) eVar2;
                    i = 11;
                } else {
                    if (s12Var.c2 != 0) {
                        i = 1;
                    } else if (eVar2 instanceof wu1) {
                        wu1Var = (wu1) eVar2;
                        i = 2;
                    } else {
                        i = 5;
                    }
                    wu1Var = null;
                }
                boolean z4 = s12Var.L0;
                if (z4) {
                    i = 13;
                    wu1Var2 = null;
                } else {
                    wu1Var2 = wu1Var;
                }
                int i5 = i;
                if (s12Var.c2 == 0 && !z4) {
                    List<Object> allPhotosArray = getAllPhotosArray();
                    i2 = arrayList2.size() - 1;
                    arrayList = allPhotosArray;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(ds6Var);
                    i2 = 0;
                    arrayList = arrayList3;
                }
                List<Object> list = arrayList;
                fr5 fr5Var = s12Var.U0;
                if (fr5Var != null && ds6Var != null) {
                    fr5Var.e = ds6Var.b;
                }
                PhotoViewer.q0().p1(list, i2, i5, false, new o52(this, z), wu1Var2);
                PhotoViewer.q0().H1(s12Var.U0);
                if (s12Var.K0) {
                    PhotoViewer.q0().U(null, null, false, s12Var.N0);
                    PhotoViewer.q0().v1();
                }
            }
        }
    }

    @Override
    public final void J() {
        boolean z;
        s12 s12Var = this.d;
        if (s12Var != null && (s12Var.n1 instanceof wu1)) {
            z = true;
        } else {
            z = false;
        }
        k0(z);
    }

    public final void J0() {
        try {
            if (this.h0 != null) {
                CameraController.getInstance().stopPreview(this.h0.getCameraSessionObject());
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void K() {
        bb5 bb5Var = this.d1;
        if (bb5Var != null) {
            bb5Var.c();
        }
        ShutterButton shutterButton = this.z0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.l1;
        x52 x52Var = this.h0;
        hna hnaVar = hna.a;
        hna hnaVar2 = hna.b;
        if (!z) {
            if (x52Var != null && shutterButton.getState() == hnaVar2) {
                K0();
                CameraController.getInstance().stopVideoRecording(this.h0.getCameraSession(), false);
                shutterButton.a(hnaVar);
            }
            if (this.q0) {
                q0(false);
            }
            z0(true);
            return;
        }
        if (x52Var != null && shutterButton.getState() == hnaVar2) {
            shutterButton.a(hnaVar);
        }
        this.l1 = false;
    }

    public final void K0() {
        if (this.d.Z0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.k0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(t43.f).start();
        }
        ViewPropertyAnimator duration = this.G0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        t43 t43Var = t43.f;
        duration.setInterpolator(t43Var).start();
        this.F0.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43Var).start();
        pm.W3(this.j0, false);
        pm.r(this.w0);
        this.w0 = null;
        pm.P3(pm.X(getContext()));
    }

    @Override
    public final void L(int r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.L(int, int):void");
    }

    public final void L0() {
        try {
            k0(false);
            if (this.h0 != null) {
                CameraController.getInstance().startPreview(this.h0.getCameraSessionObject());
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void M() {
        s12 s12Var = this.d;
        if (s12Var.isShowing() && !s12Var.Q && !PhotoViewer.q0().W0()) {
            k0(false);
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
                ((l52) this.z0.getDelegate()).a();
                return true;
            }
            return false;
        }
        return false;
    }

    public final void O0(int i, final boolean z) {
        PhotoViewer q0 = PhotoViewer.q0();
        if (i == -1) {
            i = q0.R4;
        }
        AbstractList abstractList = q0.j7;
        if (abstractList != null && !abstractList.isEmpty() && i < abstractList.size() && (abstractList.get(i) instanceof ds6) && ((ds6) abstractList.get(i)).M) {
            final ds6 ds6Var = (ds6) abstractList.get(i);
            this.T.P(new au2() {
                @Override
                public final void accept(Object obj) {
                    View view = (View) obj;
                    boolean z2 = ChatAttachAlertPhotoLayout.T1;
                    if (view instanceof id8) {
                        id8 id8Var = (id8) view;
                        if (id8Var.getPhotoEntry() == ds6Var) {
                            id8Var.g(z, Float.valueOf(250.0f));
                            long starsPrice = ChatAttachAlertPhotoLayout.this.getStarsPrice();
                            boolean z3 = true;
                            if (ChatAttachAlertPhotoLayout.V1.size() <= 1) {
                                z3 = false;
                            }
                            id8Var.j(starsPrice, z3);
                        }
                    }
                }
            });
        }
    }

    public final boolean P0() {
        if (!this.N0) {
            s12 s12Var = this.d;
            if (!s12Var.J0) {
                if (!(s12Var.n1 instanceof wu1) && !s12Var.f2 && s12Var.c2 != 2) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void Q0(md0 md0Var, dbd dbdVar, long j) {
        boolean z;
        s12 s12Var = this.d;
        ld0 ld0Var = new ld0(s12Var.Y0, s12Var.U0);
        fr5 fr5Var = s12Var.U0;
        if (fr5Var != null && fr5Var.c == 2) {
            z = false;
        } else {
            z = true;
        }
        ld0Var.T = z;
        s12Var.n1.presentFragment(ld0Var);
        if (md0Var != null) {
            ld0Var.y0(md0Var);
        }
        if (dbdVar != null) {
            ld0Var.z0(dbdVar);
        }
        if (j != 0) {
            ld0Var.x0(j);
        }
        ld0Var.L = new o11(this, ld0Var, (byte) 25);
    }

    public final void R0() {
        boolean z;
        boolean z2;
        float f;
        s12 s12Var = this.d;
        if (!s12Var.j3 && this.K0 && CameraView.isCameraAllowed()) {
            if (this.h0 == null) {
                boolean z3 = !a3i.e(360928);
                Context context = getContext();
                Boolean bool = this.D0;
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    z = s12Var.b3;
                }
                x52 x52Var = new x52(this, context, z, z3);
                this.h0 = x52Var;
                org.telegram.ui.ActionBar.e eVar = s12Var.n1;
                if ((eVar instanceof wu1) && ((wu1) eVar).B()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                x52Var.setRecordFile(pm.t0(z2));
                this.h0.setFocusable(true);
                this.h0.setFpsLimit(30);
                this.h0.setOutlineProvider(new wm0(this, (byte) 4));
                this.h0.setClipToOutline(true);
                this.h0.setContentDescription(rf6.M0(2131754847, null));
                qz qzVar = s12Var.b;
                int i = this.Z0;
                qzVar.addView(this.h0, qzVar.indexOfChild(s12Var.d) + 1, new FrameLayout.LayoutParams(i, i));
                this.h0.setDelegate(new r52(this));
                x52 x52Var2 = this.h0;
                if (this.K0) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                x52Var2.setAlpha(f);
                this.h0.setEnabled(this.K0);
                if (this.f0) {
                    this.h0.setVisibility(8);
                }
                if (!this.q0) {
                    l0();
                }
                n52 n52Var = this.T;
                if (n52Var != null) {
                    n52Var.invalidate();
                }
                invalidate();
            }
            ucg ucgVar = this.A0;
            if (ucgVar != null) {
                ucgVar.b(false, 0.0f);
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
        ucg ucgVar = this.A0;
        if (ucgVar.getTag() != null && z) {
            Runnable runnable = this.C0;
            if (runnable != null) {
                pm.r(runnable);
            }
            a52 a52Var = new a52(this, (byte) 1);
            this.C0 = a52Var;
            pm.i3(a52Var, 2000L);
        } else if (ucgVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.B0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            ucgVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.B0 = animatorSet2;
            animatorSet2.setDuration(180L);
            AnimatorSet animatorSet3 = this.B0;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(ucgVar, View.ALPHA, f));
            this.B0.addListener(new m52(this, (byte) 1));
            this.B0.start();
            if (z) {
                a52 a52Var2 = new a52(this, (byte) 2);
                this.C0 = a52Var2;
                pm.i3(a52Var2, 2000L);
            }
        }
    }

    @Override
    public final void T(g12 g12Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.R1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.Q.setVisibility(0);
        boolean z = g12Var instanceof k62;
        TextView textView = this.R;
        if (!z) {
            p0();
            textView.setAlpha(1.0f);
        } else {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43.j);
            this.R1 = interpolator;
            interpolator.start();
        }
        s12 s12Var = this.d;
        s12Var.j2.setTitle("");
        s12Var.D(true);
        if (!z) {
            this.U.g1(0, 0);
        }
        l0();
        L0();
    }

    public final void T0() {
        bb9 bb9Var;
        n52 n52Var = this.T;
        if (n52Var.getScrollState() == 0 && !n52Var.isLayoutRequested()) {
            s12 s12Var = this.d;
            int p0 = s12Var.p0();
            int i = s12Var.s;
            if (((s12Var.i3.b[0] - i) - p0) + i < s12Var.N0() && (bb9Var = (bb9) n52Var.N(0)) != null) {
                View view = bb9Var.a;
                if (view.getTop() > getTopScrollOffset()) {
                    n52Var.C0(0, view.getTop() - getTopScrollOffset(), null);
                }
            }
        }
    }

    @Override
    public final void U() {
        this.f0 = false;
        x52 x52Var = this.h0;
        if (x52Var != null) {
            x52Var.setVisibility(0);
        }
        if (this.J0) {
            this.J0 = false;
            k0(true);
        }
    }

    public final void U0() {
        List list;
        s52 s52Var = this.Q;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = s52Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.K0) {
            if (this.r1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean P0 = P0();
                yw4 yw4Var = this.r1;
                if (P0) {
                    list = yw4Var.h;
                } else {
                    list = yw4Var.i;
                }
            }
            ArrayList arrayList = new ArrayList(list);
            this.q1 = arrayList;
            Collections.sort(arrayList, new q01(list, (byte) 2));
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
                wv4 wv4Var = (wv4) this.q1.get(i);
                vd vdVar = new vd(getContext(), Y1.o(wv4Var.d), wv4Var.c, wv4Var.e.length, this.c);
                s52Var.getPopupLayout().addView(vdVar);
                vdVar.setOnClickListener(new v0(this, i + 10, (byte) 4));
            }
        }
        this.d.D(true);
    }

    @Override
    public final void V() {
        this.T.E0(0);
    }

    public final void V0(View view, float f) {
        if (view instanceof ya5) {
            if (!B0()) {
                ((ya5) view).a(1.0f, f);
            } else if (view.getWidth() > 0) {
                ((ya5) view).a(this.d1.c.B / view.getWidth(), f);
            }
        }
    }

    public final void W0() {
        float r0 = r0();
        n52 n52Var = this.T;
        int childCount = n52Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            V0(n52Var.getChildAt(i), r0);
        }
    }

    public final void X0() {
        n52 n52Var = this.T;
        if (n52Var != null) {
            for (int i = 0; i < n52Var.getChildCount(); i++) {
                View childAt = n52Var.getChildAt(i);
                if (childAt instanceof id8) {
                    ((id8) childAt).a.invalidate();
                }
            }
        }
    }

    public final void Y0() {
        ArrayList arrayList;
        if (this.d.n1 instanceof wu1) {
            n52 n52Var = this.T;
            int childCount = n52Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = W1;
                if (i >= childCount) {
                    break;
                }
                View childAt = n52Var.getChildAt(i);
                if (childAt instanceof id8) {
                    id8 id8Var = (id8) childAt;
                    ds6 w0 = w0(((Integer) id8Var.getTag()).intValue());
                    if (w0 != null) {
                        id8Var.setNum(arrayList.indexOf(Integer.valueOf(w0.C)));
                    }
                }
                i++;
            }
            n52 n52Var2 = this.N;
            int childCount2 = n52Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = n52Var2.getChildAt(i2);
                if (childAt2 instanceof id8) {
                    id8 id8Var2 = (id8) childAt2;
                    ds6 w02 = w0(((Integer) id8Var2.getTag()).intValue());
                    if (w02 != null) {
                        id8Var2.setNum(arrayList.indexOf(Integer.valueOf(w02.C)));
                    }
                }
            }
        }
    }

    public final void Z0() {
        ArrayList arrayList;
        c62 c62Var;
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
        s12 s12Var = this.d;
        org.telegram.ui.ActionBar.e eVar = s12Var.n1;
        org.telegram.ui.ActionBar.e eVar2 = s12Var.n1;
        if (eVar instanceof wu1) {
            n52 n52Var = this.T;
            int childCount = n52Var.getChildCount();
            int i2 = 0;
            while (true) {
                arrayList = W1;
                c62Var = this.V;
                hashMap = V1;
                int i3 = -1;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = n52Var.getChildAt(i2);
                if (childAt instanceof id8) {
                    id8 id8Var = (id8) childAt;
                    int U = RecyclerView.U(childAt);
                    if (c62Var.f && U > this.a1) {
                        U--;
                    }
                    if (c62Var.d && this.o1 == this.p1) {
                        U--;
                    }
                    ds6 w0 = w0(U);
                    if (w0 != null && w0.M) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    id8Var.setHasSpoiler(z5);
                    if (w0 != null && w0.c()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    id8Var.setHighQuality(z6);
                    if ((eVar2 instanceof wu1) && s12Var.a3) {
                        if (w0 != null) {
                            i3 = arrayList.indexOf(Integer.valueOf(w0.C));
                        }
                        if (w0 != null && hashMap.containsKey(Integer.valueOf(w0.C))) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        id8Var.e(i3, z8, true);
                    } else {
                        if (w0 != null && hashMap.containsKey(Integer.valueOf(w0.C))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        id8Var.e(-1, z7, true);
                    }
                }
                i2++;
            }
            n52 n52Var2 = this.N;
            int childCount2 = n52Var2.getChildCount();
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = n52Var2.getChildAt(i4);
                if (childAt2 instanceof id8) {
                    id8 id8Var2 = (id8) childAt2;
                    int U2 = RecyclerView.U(childAt2);
                    if (c62Var.f && U2 > this.a1) {
                        U2--;
                    }
                    if (c62Var.d && this.o1 == this.p1) {
                        U2--;
                    }
                    ds6 w02 = w0(U2);
                    if (w02 != null && w02.M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    id8Var2.setHasSpoiler(z);
                    if (w02 != null && w02.c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    id8Var2.setHighQuality(z2);
                    if ((eVar2 instanceof wu1) && s12Var.a3) {
                        if (w02 != null) {
                            i = arrayList.indexOf(Integer.valueOf(w02.C));
                        } else {
                            i = -1;
                        }
                        if (w02 != null && hashMap.containsKey(Integer.valueOf(w02.C))) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        id8Var2.e(i, z4, true);
                    } else {
                        if (w02 != null && hashMap.containsKey(Integer.valueOf(w02.C))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        id8Var2.e(-1, z3, true);
                    }
                }
            }
        }
    }

    public final void a1(boolean z) {
        TextView textView = this.E0;
        if (textView != null) {
            s12 s12Var = this.d;
            byte b = s12Var.c2;
            ky0 ky0Var = s12Var.y2;
            if (b == 0 && !s12Var.f2 && !s12Var.L0) {
                HashMap hashMap = V1;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                for (Map.Entry entry : hashMap.entrySet()) {
                    if (((ds6) entry.getValue()).b) {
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
                        textView.setText(rf6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                        if (max != this.e0 || z) {
                            ky0Var.setText(rf6.G(max, "MediaSelected", new Object[0]));
                        }
                    } else {
                        textView.setText(rf6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                        if (max != this.e0 || z) {
                            ky0Var.setText(rf6.G(max, "VideosSelected", new Object[0]));
                        }
                    }
                } else {
                    textView.setText(rf6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                    if (max != this.e0 || z) {
                        ky0Var.setText(rf6.G(max, "PhotosSelected", new Object[0]));
                    }
                }
                if (max > 1) {
                    z2 = true;
                }
                s12Var.Q0 = z2;
                s12Var.D(true);
                this.e0 = max;
            }
        }
    }

    @Override
    public final void b0(wr wrVar) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (!this.s0 && !this.q0 && this.V.e && !this.j1 && !this.k1) {
            z = false;
        } else {
            z = true;
        }
        wrVar.d(z);
        x52 x52Var = this.h0;
        if (x52Var != null && x52Var.isInited() && !this.f0) {
            z2 = true;
        } else {
            z2 = false;
        }
        wrVar.d(z2);
        if (this.h0 == null) {
            z3 = false;
        }
        wrVar.d(z3);
    }

    public final int b1(View view) {
        rc9 W;
        c62 c62Var;
        int Q;
        if ((view.getLayoutParams() instanceof dc9) && (W = this.T.W(view)) != null) {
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
            if (b != -1 && (Q = (c62Var = this.V).Q(b)) >= 0 && Q < c62Var.s - c62Var.r) {
                return Q;
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final void c(Editable editable) {
        ds6 ds6Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = W1;
            if (i < arrayList.size()) {
                if (i == 0) {
                    Object obj = arrayList.get(i);
                    HashMap hashMap = V1;
                    Object obj2 = hashMap.get(obj);
                    if (obj2 instanceof ds6) {
                        ds6 clone = ((ds6) obj2).clone();
                        CharSequence[] charSequenceArr = {editable};
                        clone.n = cw6.e0(zhf.w0).Z(charSequenceArr, false, true);
                        clone.a = charSequenceArr[0];
                        ds6Var = clone;
                    } else {
                        boolean z = obj2 instanceof hs6;
                        ds6Var = obj2;
                        if (z) {
                            hs6 clone2 = ((hs6) obj2).clone();
                            CharSequence[] charSequenceArr2 = {editable};
                            clone2.n = cw6.e0(zhf.w0).Z(charSequenceArr2, false, true);
                            clone2.I = charSequenceArr2[0];
                            ds6Var = clone2;
                        }
                    }
                    hashMap.put(obj, ds6Var);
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
        if (i == ws7.u4) {
            k0(false);
        }
    }

    @Override
    public final boolean e() {
        for (Map.Entry entry : V1.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof ds6) {
                if (((ds6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof hs6) && ((hs6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final int e0(ds6 ds6Var, int i) {
        boolean z;
        Integer valueOf = Integer.valueOf(ds6Var.C);
        HashMap hashMap = V1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = W1;
        if (containsKey) {
            ds6Var.N = 0L;
            ds6Var.M = false;
            ds6Var.O = null;
            ds6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            a1(false);
            Y0();
            if (i >= 0) {
                ds6Var.e();
                this.F1.X(i);
            }
            return indexOf;
        }
        ds6Var.N = getStarsPrice();
        if (getStarsPrice() > 0) {
            z = true;
        } else {
            z = false;
        }
        ds6Var.M = z;
        ds6Var.R = false;
        if (y0()) {
            ds6Var.O = Boolean.valueOf(!i0());
        }
        ds6Var.z = Boolean.valueOf(ds6Var.c());
        boolean m0 = m0(true);
        hashMap.put(valueOf, ds6Var);
        arrayList.add(valueOf);
        if (m0) {
            Z0();
            return -1;
        }
        a1(true);
        return -1;
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        h(canvas, rectF, this.T, true);
        h(canvas, rectF, this.W, false);
    }

    public final void f0(float f) {
        ObjectAnimator objectAnimator = this.J1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        n52 n52Var = this.T;
        ya9 fastScroll = n52Var.getFastScroll();
        if (f > 0.0f) {
            fastScroll.setIsVisible(this.V.E(n52Var));
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, View.ALPHA, fastScroll.getAlpha(), f);
        this.J1 = ofFloat;
        ofFloat.setDuration(100L);
        this.J1.start();
    }

    public final void g0() {
        int i;
        x52 x52Var = this.h0;
        if (x52Var != null) {
            if (!this.q0) {
                x52Var.setTranslationX(this.m0[0]);
            }
            int i2 = this.Z0;
            int i3 = (i2 << 1) + this.b1.b;
            if (B0() && (i = this.d1.c.d[2]) > i2) {
                i3 = s0(2) + (i << 1);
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
                    pm.h3(new ay1(this, layoutParams, (byte) 21));
                }
            }
        }
    }

    public List<Object> getAllPhotosArray() {
        wv4 wv4Var = this.o1;
        ArrayList arrayList = U1;
        if (wv4Var != null) {
            return new ow4(arrayList, this.o1.e, Y1);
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
        if (B0()) {
            return this.Q1;
        }
        n52 n52Var = this.T;
        int childCount = n52Var.getChildCount();
        j44 j44Var = this.W;
        if (childCount <= 0) {
            int paddingTop = n52Var.getPaddingTop();
            this.Q1 = paddingTop;
            n52Var.setTopGlowOffset(paddingTop);
            j44Var.setTranslationY(0.0f);
            return Integer.MAX_VALUE;
        }
        View childAt = n52Var.getChildAt(0);
        bb9 bb9Var = (bb9) n52Var.J(childAt);
        int top = childAt.getTop() - this.S1;
        int M = pm.M(7.0f);
        if (top < pm.M(7.0f) || bb9Var == null || bb9Var.b() != 0) {
            top = M;
        }
        j44Var.setTranslationY(n52Var.getTranslationY() + ((((getMeasuredHeight() - top) - pm.M(50.0f)) - j44Var.getMeasuredHeight()) / 2.0f) + top);
        n52Var.setTopGlowOffset(top);
        this.Q1 = top;
        return top;
    }

    @Override
    public int getFirstOffset() {
        return pm.M(56.0f) + getListTopPadding();
    }

    @Override
    public n12 getHeaderSpec() {
        CharSequence charSequence;
        n12 headerSpec = super.getHeaderSpec();
        a52 a52Var = null;
        TextView textView = this.R;
        if (textView != null) {
            charSequence = textView.getText();
        } else {
            charSequence = null;
        }
        headerSpec.a = charSequence;
        ArrayList arrayList = this.q1;
        if (arrayList != null && !arrayList.isEmpty()) {
            a52Var = this.I1;
        }
        headerSpec.b = a52Var;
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
            if (obj instanceof ds6) {
                ds6 ds6Var = (ds6) obj;
                if (!ds6Var.b && ds6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : V1.values()) {
            if (obj instanceof ds6) {
                ds6 ds6Var = (ds6) obj;
                if (ds6Var.c() && !ds6Var.b && ds6Var.s == null) {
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
            return ((ds6) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    public final void h0() {
        boolean z;
        View view;
        zv4 zv4Var;
        int i;
        wv4 wv4Var;
        boolean z2;
        boolean z3;
        int i2;
        wv4 wv4Var2;
        wv4 wv4Var3;
        wv4 wv4Var4;
        if (this.s1 == null) {
            return;
        }
        if (PhotoViewer.q0().W0() && !MediaController.Q1) {
            pm.i3(this.t1, 500L);
            return;
        }
        yw4 yw4Var = this.s1;
        ep epVar = null;
        this.s1 = null;
        wv4 wv4Var5 = this.o1;
        if (wv4Var5 == this.p1) {
            z = true;
        } else {
            z = false;
        }
        c62 c62Var = this.V;
        Object[] P = c62Var.P();
        o22 o22Var = this.U;
        int K0 = o22Var.K0();
        if (K0 != -1) {
            view = o22Var.m(K0);
        } else {
            view = null;
        }
        n52 n52Var = this.T;
        if (view != null) {
            i = cc9.y(view) - n52Var.getPaddingTop();
            if (K0 < P.length) {
                Object obj = P[K0];
                if ((obj instanceof zv4) && (wv4Var4 = this.o1) != null) {
                    zv4[] zv4VarArr = wv4Var4.e;
                    if (zv4VarArr.length > 0 && obj != zv4VarArr[0]) {
                        zv4Var = (zv4) obj;
                    }
                }
            }
            zv4Var = null;
        } else {
            zv4Var = null;
            i = 0;
            K0 = -1;
        }
        this.r1 = yw4Var;
        Y1.E(yw4Var, new zw1((byte) 11));
        if (yw4Var == null) {
            wv4Var = null;
        } else if (P0()) {
            wv4Var = yw4Var.e;
        } else {
            wv4Var = yw4Var.f;
        }
        this.p1 = wv4Var;
        wv4 wv4Var6 = this.o1;
        s12 s12Var = this.d;
        if (wv4Var6 != null && !z && (s12Var == null || !s12Var.K0)) {
            wv4 d = yw4Var.d(wv4Var6);
            if (d != null) {
                wv4Var3 = d;
            } else {
                wv4Var3 = this.p1;
            }
            this.o1 = wv4Var3;
            if (d == null) {
                this.R.setText(rf6.M0(2131752162, null));
            }
        } else {
            this.o1 = wv4Var;
        }
        this.v1 = false;
        this.W.c();
        if (wv4Var5 != null && (wv4Var2 = this.o1) != null && wv4Var5.a == wv4Var2.a && wv4Var5.b == wv4Var2.b) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (n52Var.K && s12Var.isShowing() && s12Var.K1 == this) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && z3) {
            zv4[] zv4VarArr2 = wv4Var5.e;
            zv4[] zv4VarArr3 = this.o1.e;
            ?? obj2 = new Object();
            obj2.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= zv4VarArr2.length && i4 >= zv4VarArr3.length) {
                    break;
                } else if (i3 < zv4VarArr2.length && i4 < zv4VarArr3.length) {
                    zv4 zv4Var2 = zv4VarArr2[i3];
                    zv4 zv4Var3 = zv4VarArr3[i4];
                    if (zv4Var2 != zv4Var3) {
                        int a = zv4.a(zv4Var2, zv4Var3);
                        if (a == 0) {
                            if (!zv4Var2.c(zv4Var3)) {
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
                } else if (i3 < zv4VarArr2.length) {
                    obj2.a(0, i4, zv4VarArr2.length - i3);
                    i3 = zv4VarArr2.length;
                } else {
                    obj2.a(1, i4, zv4VarArr3.length - i4);
                    i4 = zv4VarArr3.length;
                }
            }
            epVar = new ep(obj2.a, obj2.b, obj2.c, (int[]) obj2.e);
        }
        Object[] P2 = c62Var.P();
        if (epVar != null && epVar.d + epVar.e <= 300) {
            i2 = 0;
            f48.a(new p52(P, P2), false).c(c62Var);
            c62Var.m(0, c62Var.b());
        } else {
            i2 = 0;
            c62Var.f();
        }
        if (K0 != -1 && z2 && z3 && !B0()) {
            if (zv4Var != null) {
                while (true) {
                    if (i2 >= P2.length) {
                        break;
                    }
                    Object obj3 = P2[i2];
                    if ((obj3 instanceof zv4) && ((zv4) obj3).d(zv4Var)) {
                        K0 = i2;
                        break;
                    }
                    i2++;
                }
            }
            if (K0 < P2.length) {
                o22Var.g1(K0, i);
            }
        }
        this.P.f();
        U0();
    }

    @Override
    public final void i() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z = this.C1;
        if (z) {
            i = ave.Qg;
        } else {
            i = ave.d5;
        }
        int i5 = ave.W6;
        wue wueVar = this.c;
        this.W.setTextColor(ave.u0(i5, wueVar));
        int i6 = ave.u5;
        n52 n52Var = this.T;
        bwe.H(n52Var, i6, wueVar);
        n52Var.N(0);
        bwe.X(this.R, i, wueVar);
        if (z) {
            i2 = ave.Qg;
        } else {
            i2 = ave.y8;
        }
        int u0 = ave.u0(i2, wueVar);
        s52 s52Var = this.Q;
        s52Var.P(u0, false);
        if (z) {
            i3 = ave.Qg;
        } else {
            i3 = ave.y8;
        }
        s52Var.P(ave.u0(i3, wueVar), true);
        if (z) {
            i4 = ave.Sg;
        } else {
            i4 = ave.A8;
        }
        s52Var.J(ave.u0(i4, wueVar));
        ave.B1(ave.u0(i, wueVar), this.S);
        int i7 = this.d.i4;
        int childCount = n52Var.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = n52Var.getChildAt(i8);
            if (childAt instanceof id8) {
                ((id8) childAt).setUnderColor(i7);
            }
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.W);
    }

    public final void k0(boolean z) {
        org.telegram.ui.ActionBar.e eVar;
        boolean z2;
        c62 c62Var;
        s12 s12Var = this.d;
        boolean z3 = s12Var.Z0;
        org.telegram.ui.ActionBar.e eVar2 = s12Var.n1;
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
                if (!oia.t0) {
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
                        if (z || oia.L0) {
                            CameraController.getInstance().initCamera(null);
                        }
                        z6 = CameraController.getInstance().isCameraInitied();
                        this.i1 = z6;
                    }
                }
                if ((z4 != z6 || z5 != this.j1) && (c62Var = this.V) != null) {
                    c62Var.f();
                }
                if (!s12Var.Z0 && s12Var.isShowing() && this.i1 && s12Var.f.b != 0 && !this.q0) {
                    R0();
                }
            }
        }
    }

    public final void l0() {
        rc9 N;
        float[] fArr;
        float f;
        float f2;
        float f3;
        if (!PhotoViewer.B0() || PhotoViewer.q0().r5 == null || !PhotoViewer.q0().r5.c0) {
            x52 x52Var = this.h0;
            if (x52Var != null) {
                x52Var.invalidateOutline();
            }
            n52 n52Var = this.T;
            rc9 N2 = n52Var.N(this.a1 - 1);
            if (N2 != null) {
                N2.a.invalidateOutline();
            }
            if ((!this.V.d || !this.i1 || this.o1 != this.p1) && (N = n52Var.N(0)) != null) {
                N.a.invalidateOutline();
            }
            x52 x52Var2 = this.h0;
            if (x52Var2 != null) {
                x52Var2.invalidate();
            }
            s12 s12Var = this.d;
            v52 v52Var = this.j0;
            if (v52Var != null) {
                ((ViewGroup.MarginLayoutParams) v52Var.getLayoutParams()).topMargin = pm.M(2.0f) + s12Var.W.c;
            }
            if (!this.i1) {
                return;
            }
            int childCount = n52Var.getChildCount();
            int i = 0;
            while (true) {
                fArr = this.m0;
                if (i >= childCount) {
                    break;
                }
                View childAt = n52Var.getChildAt(i);
                if (childAt instanceof bd8) {
                    if (childAt.isAttachedToWindow()) {
                        float y = getY() + n52Var.getY() + childAt.getY();
                        float y2 = s12Var.d.getY() + y;
                        float x = (s12Var.d.getX() + (getX() + (n52Var.getX() + childAt.getX()))) - s12Var.W.b;
                        s12Var.S();
                        uz uzVar = s12Var.i3;
                        if (uzVar.F > 0.0f) {
                            f = uzVar.E;
                        } else {
                            f = uzVar.u;
                        }
                        mc1 mc1Var = s12Var.J4;
                        if (mc1Var != null && mc1Var.g()) {
                            f = Math.max(f, s12Var.J4.e() + s12Var.J4.getY());
                        }
                        if (y < f) {
                            f2 = f - y;
                        } else {
                            f2 = 0.0f;
                        }
                        if (f2 != this.o0) {
                            this.o0 = f2;
                            x52 x52Var3 = this.h0;
                            if (x52Var3 != null) {
                                x52Var3.invalidateOutline();
                                this.h0.invalidate();
                            }
                        }
                        if (uzVar.H > 0.0f) {
                            f3 = uzVar.G;
                        } else {
                            f3 = uzVar.e;
                        }
                        mc1 mc1Var2 = s12Var.J4;
                        if (mc1Var2 != null) {
                            f3 -= mc1Var2.d() - pm.M(6.0f);
                        }
                        float measuredHeight = childAt.getMeasuredHeight() + this.b1.b;
                        if (y + measuredHeight > f3) {
                            this.p0 = Math.min(-pm.M(5.0f), y - f3) + measuredHeight;
                        } else {
                            this.p0 = 0.0f;
                        }
                        fArr[0] = x;
                        fArr[1] = y2;
                        g0();
                        return;
                    }
                } else {
                    i++;
                }
            }
            if (this.o0 != 0.0f) {
                this.o0 = 0.0f;
                x52 x52Var4 = this.h0;
                if (x52Var4 != null) {
                    x52Var4.invalidateOutline();
                    this.h0.invalidate();
                }
            }
            fArr[0] = pm.M(-400.0f);
            fArr[1] = 0.0f;
            g0();
        }
    }

    public final boolean m0(boolean z) {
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
                if (!(obj instanceof ds6)) {
                    break;
                }
                e0((ds6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean n0(ds6 ds6Var) {
        boolean z = this.L0;
        wue wueVar = this.c;
        s12 s12Var = this.d;
        if (!z && ds6Var.b) {
            if (!s12Var.J()) {
                loa.v(null, 2131749197, new j41(s12Var.B2, wueVar), null);
                return true;
            }
        } else if (!this.M0 && !ds6Var.b) {
            if (!s12Var.J()) {
                loa.v(null, 2131749201, new j41(s12Var.B2, wueVar), null);
                return true;
            }
        } else {
            return false;
        }
        return true;
    }

    public final void o0() {
        if (this.k1) {
            boolean A0 = A0();
            this.k1 = A0;
            if (!A0) {
                C0();
            }
            this.V.f();
            this.P.f();
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.n1 != i5) {
            this.n1 = i5;
            c62 c62Var = this.V;
            if (c62Var != null) {
                c62Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        l0();
    }

    public final void p0() {
        String M0 = rf6.M0(2131751077, null);
        c8 c8Var = this.w1;
        c8Var.setText(M0);
        c8Var.setAnimatedIcon(2131624152);
        this.d.t2.T(1);
        HashMap hashMap = V1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                ((ds6) entry.getValue()).e();
            }
            hashMap.clear();
            W1.clear();
        }
        ArrayList arrayList = U1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ds6 ds6Var = (ds6) arrayList.get(i);
                new File(ds6Var.I).delete();
                if (ds6Var.h != null) {
                    new File(ds6Var.h).delete();
                }
                if (ds6Var.c != null) {
                    new File(ds6Var.c).delete();
                }
            }
            arrayList.clear();
        }
        this.V.f();
        this.P.f();
    }

    public final void q0(boolean z) {
        boolean z2;
        x52 x52Var;
        if (!this.H0 && this.h0 != null) {
            int i = this.Z0;
            int[] iArr = this.u0;
            iArr[1] = i;
            iArr[2] = (i << 1) + this.b1.b;
            Runnable runnable = this.C0;
            if (runnable != null) {
                pm.r(runnable);
                this.C0 = null;
            }
            if (pm.B(ave.u0(ave.U6, this.c)) > 0.721d) {
                z2 = true;
            } else {
                z2 = false;
            }
            pm.n3(this.d, z2);
            TextView textView = this.E0;
            n52 n52Var = this.N;
            ke keVar = this.y0;
            n52 n52Var2 = this.T;
            ImageView[] imageViewArr = this.k0;
            ucg ucgVar = this.A0;
            if (z) {
                this.L1 = this.h0.getTranslationY();
                this.s0 = true;
                if (n52Var2 != null) {
                    n52Var2.invalidate();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(keVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(ucgVar, property, 0.0f));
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
                this.D1.d();
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayList);
                animatorSet.setDuration(220L);
                animatorSet.setInterpolator(t43.f);
                animatorSet.addListener(new m52(this, (byte) 3));
                animatorSet.start();
            } else {
                this.K1 = false;
                setAlertKeepScreenOn(false);
                setCameraOpenProgress(0.0f);
                iArr[0] = 0;
                setCameraOpenProgress(0.0f);
                keVar.setAlpha(0.0f);
                keVar.setVisibility(8);
                ucgVar.setAlpha(0.0f);
                ucgVar.setTag(null);
                ucgVar.setVisibility(8);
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
                this.q0 = false;
                x52 x52Var2 = this.h0;
                if (x52Var2 != null) {
                    x52Var2.setFpsLimit(30);
                    this.h0.setSystemUiVisibility(1024);
                }
                if (n52Var2 != null) {
                    n52Var2.invalidate();
                }
            }
            x52 x52Var3 = this.h0;
            if (x52Var3 != null) {
                x52Var3.setImportantForAccessibility(0);
            }
            n52Var2.setImportantForAccessibility(0);
            if (!a3i.e(360928) && (x52Var = this.h0) != null) {
                x52Var.showTexture(false, z);
            }
        }
    }

    @Override
    public final int r() {
        return 1;
    }

    public final float r0() {
        float f;
        float f2 = 1.0f;
        if (!B0()) {
            if (this.a1 < 5) {
                return 1.0f;
            }
            return 0.85f;
        }
        db5 db5Var = this.d1.c;
        if (db5Var.v >= 5) {
            f = 0.85f;
        } else {
            f = 1.0f;
        }
        if (db5Var.w >= 5) {
            f2 = 0.85f;
        }
        return pm.V1(f, f2, db5Var.G);
    }

    @Override
    public final void requestLayout() {
        if (this.m1) {
            return;
        }
        super.requestLayout();
    }

    public final int s0(int i) {
        int i2 = this.g1;
        int M = pm.M(2.0f);
        int M2 = pm.M(2.0f);
        int max = Math.max(1, i);
        return Math.max(Math.min(1, M2), Math.min(M2, Math.round(Math.max(0, (Math.max(0, i2 - (Math.max(M, M2) << 1)) - ((max - 1) * M2)) / max) * 0.017857144f)));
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
        s12 s12Var = this.d;
        s12Var.getClass();
        qz qzVar = s12Var.b;
        float width = qzVar.getWidth();
        float height = qzVar.getHeight();
        float[] fArr = this.m0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.L1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h0.getLayoutParams();
        float textureHeight = this.h0.getTextureHeight(f2, f3) / this.h0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.K1;
        x52 x52Var = this.h0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            x52Var.getTextureView().setScaleX(f10);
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
            x52Var.getTextureView().setScaleX(1.0f);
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
                ds6 ds6Var = (ds6) entry.getValue();
                ds6Var.N = j;
                if (j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                ds6Var.M = z;
                ds6Var.R = false;
            }
        }
        N(getSelectedItemsCount());
        if (m0(false)) {
            Z0();
        }
    }

    @Override
    public void setTranslationY(float f) {
        s12 s12Var = this.d;
        if (s12Var.H == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            n52 n52Var = this.T;
            int childCount = n52Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = n52Var.getChildAt(i);
                if (childAt instanceof id8) {
                    ((id8) childAt).setMarkPulse(1.0f + f2);
                }
            }
        }
        super.setTranslationY(f);
        s12Var.d.invalidate();
        invalidate();
    }

    @Override
    public final void t() {
        l0();
        invalidate();
    }

    public final float t0(View view) {
        float f;
        s12 s12Var = this.d;
        uz uzVar = s12Var.i3;
        if (uzVar.H > 0.0f) {
            f = uzVar.G;
        } else {
            f = uzVar.e;
        }
        return pm.V1(s12Var.d.getY() + f, s12Var.b.getHeight(), this.t0) - view.getY();
    }

    @Override
    public final void u() {
        l0();
        x52 x52Var = this.h0;
        if (x52Var != null) {
            x52Var.invalidateOutline();
            this.h0.invalidate();
        }
        invalidate();
    }

    public final float u0(View view) {
        float f;
        s12 s12Var = this.d;
        uz uzVar = s12Var.i3;
        if (uzVar.F > 0.0f) {
            f = uzVar.E;
        } else {
            f = uzVar.u;
        }
        return pm.V1(s12Var.d.getY() + f, 0.0f, this.t0) - view.getY();
    }

    @Override
    public final boolean v(MotionEvent motionEvent) {
        int[] iArr;
        x52 x52Var;
        if (!this.s0) {
            if (this.q0 && motionEvent != null) {
                boolean z = this.V0;
                ucg ucgVar = this.A0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.T0;
                    ucgVar.getHitRect(rect);
                    if (ucgVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    n52 n52Var = this.N;
                    TextView textView = this.E0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.k0;
                    ke keVar = this.y0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.R0 && motionEvent.getPointerCount() == 2 && !this.X0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (!this.S0) {
                                if (Math.abs(hypot - this.P0) >= pm.d1(false, 0.4f)) {
                                    this.P0 = hypot;
                                    this.S0 = true;
                                    return true;
                                }
                            } else if (this.h0 != null) {
                                this.P0 = hypot;
                                float M = this.Q0 + ((hypot - this.P0) / pm.M(100.0f));
                                this.Q0 = M;
                                if (M < 0.0f) {
                                    this.Q0 = 0.0f;
                                    f = 0.0f;
                                } else if (M > 1.0f) {
                                    this.Q0 = 1.0f;
                                } else {
                                    f = M;
                                }
                                ucgVar.b(false, f);
                                this.d.d.invalidate();
                                this.h0.setZoom(this.Q0);
                                S0(true);
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f2 = y - this.U0;
                            if (this.W0) {
                                if (Math.abs(f2) > pm.d1(false, 0.4f)) {
                                    this.W0 = false;
                                    this.X0 = true;
                                    return true;
                                }
                            } else if (this.X0 && (x52Var = this.h0) != null) {
                                x52Var.setTranslationY(x52Var.getTranslationY() + f2);
                                this.U0 = y;
                                ucgVar.setTag(null);
                                Runnable runnable = this.C0;
                                if (runnable != null) {
                                    pm.r(runnable);
                                    this.C0 = null;
                                }
                                if (keVar.getTag() == null) {
                                    keVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(keVar, property, 0.0f), ObjectAnimator.ofFloat(ucgVar, property, 0.0f), ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 0.0f), ObjectAnimator.ofFloat(n52Var, property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(t43.f);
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
                            x52 x52Var2 = this.h0;
                            if (x52Var2 != null) {
                                if (Math.abs(x52Var2.getTranslationY()) > this.h0.getMeasuredHeight() / 6.0f) {
                                    q0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.h0, View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(keVar, property, 1.0f), ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(n52Var, property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.x0);
                                animatorSet2.start();
                                keVar.setTag(null);
                                return true;
                            }
                        } else {
                            x52 x52Var3 = this.h0;
                            if (x52Var3 != null && !this.S0) {
                                x52Var3.getLocationOnScreen(this.n0);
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

    public final id8 v0(int i) {
        n52 n52Var = this.T;
        int childCount = n52Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = n52Var.getChildAt(i2);
            if (childAt.getTop() < n52Var.getMeasuredHeight() - this.d.h0() && (childAt instanceof id8)) {
                id8 id8Var = (id8) childAt;
                if (id8Var.getImageView().getTag() != null && ((Integer) id8Var.getImageView().getTag()).intValue() == i) {
                    return id8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final void w() {
        ws7.e().n(this, ws7.u4);
        cx4.a().c(this.u1);
        pm.r(this.t1);
        this.s1 = null;
    }

    public final ds6 w0(int i) {
        if (i >= 0) {
            ArrayList arrayList = U1;
            int size = arrayList.size();
            if (i < size) {
                return (ds6) arrayList.get(i);
            }
            int i2 = i - size;
            wv4 wv4Var = this.o1;
            if (wv4Var != null) {
                zv4[] zv4VarArr = wv4Var.e;
                if (i2 < zv4VarArr.length) {
                    return Y1.o(zv4VarArr[i2]);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean x() {
        if (this.s0) {
            return true;
        }
        if (this.q0) {
            q0(true);
            return true;
        }
        bb5 bb5Var = this.d1;
        if (bb5Var != null) {
            bb5Var.c();
        }
        z0(true);
        return false;
    }

    public final int x0(int i, int i2, int i3) {
        int s0;
        int i4;
        if (this.k1) {
            s0 = pm.M(400.0f);
        } else {
            c62 c62Var = this.V;
            int i5 = 1;
            int b = c62Var.b() - 1;
            if (this.K0 && !this.k1 && c62Var.e && !this.j1) {
                int i6 = c62Var.s;
                if (i6 <= i) {
                    i5 = 0;
                }
                b = i6 + i5;
            }
            s0 = (s0(i) + i2) * ((int) Math.ceil(b / i));
        }
        boolean z = this.r;
        s12 s12Var = this.d;
        if (z) {
            i4 = 0;
        } else {
            i4 = s12Var.W.c;
        }
        return Math.max(0, (((i3 - i4) - this.f) - (pm.M(6.0f) + s12Var.N0())) - s0);
    }

    @Override
    public final void y(int i) {
        boolean z;
        if (i != 0 && i != 2) {
            z = true;
        } else {
            z = false;
        }
        z0(z);
    }

    public final void z0(boolean z) {
        if (this.i1 && this.h0 != null) {
            M0();
            y52 y52Var = this.i0;
            y52Var.m();
            y52Var.e = -1;
            x52 x52Var = this.h0;
            x52Var.setDelegate(null);
            x52Var.destroy(z, null);
            AnimatorSet animatorSet = this.g0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.g0 = null;
            }
            this.h0 = null;
            pm.i3(new ay1(this, x52Var, (byte) 20), 300L);
            this.r0 = false;
        }
    }
}
