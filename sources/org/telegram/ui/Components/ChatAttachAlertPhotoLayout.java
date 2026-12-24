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
public class ChatAttachAlertPhotoLayout extends o42 implements f38 {
    public static boolean T1;
    public static final ArrayList U1 = new ArrayList();
    public static final HashMap V1 = new HashMap();
    public static final ArrayList W1 = new ArrayList();
    public static int X1 = -1;
    public static final up4 Y1 = new up4((byte) 4);
    public final urd A0;
    public final c8 A1;
    public AnimatorSet B0;
    public final fj7 B1;
    public Runnable C0;
    public final boolean C1;
    public Boolean D0;
    public final rp D1;
    public final TextView E0;
    public boolean E1;
    public final TextView F0;
    public final a92 F1;
    public final ImageView G0;
    public final wi G1;
    public boolean H0;
    public a27 H1;
    public boolean I0;
    public final k82 I1;
    public boolean J0;
    public ObjectAnimator J1;
    public boolean K0;
    public boolean K1;
    public boolean L0;
    public float L1;
    public final boolean M;
    public boolean M0;
    public float M1;
    public final x82 N;
    public boolean N0;
    public float N1;
    public final au O;
    public boolean O0;
    public float O1;
    public final n92 P;
    public float P0;
    public float P1;
    public final c92 Q;
    public float Q0;
    public int Q1;
    public final TextView R;
    public boolean R0;
    public ViewPropertyAnimator R1;
    public final Drawable S;
    public boolean S0;
    public int S1;
    public final x82 T;
    public final Rect T0;
    public final w52 U;
    public float U0;
    public final n92 V;
    public boolean V0;
    public final ca4 W;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public int Z0;
    public final zp9 a0;
    public int a1;
    public int b0;
    public final w42 b1;
    public boolean c0;
    public int c1;
    public byte d0;
    public final gi5 d1;
    public int e0;
    public final ki5 e1;
    public boolean f0;
    public final w42 f1;
    public AnimatorSet g0;
    public int g1;
    public i92 h0;
    public int h1;
    public final j92 i0;
    public boolean i1;
    public final g92 j0;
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
    public r25 o1;
    public float p0;
    public r25 p1;
    public boolean q0;
    public ArrayList q1;
    public boolean r0;
    public t35 r1;
    public boolean s0;
    public t35 s1;
    public float t0;
    public final k82 t1;
    public final int[] u0;
    public final k92 u1;
    public int v0;
    public boolean v1;
    public u82 w0;
    public final c8 w1;
    public final DecelerateInterpolator x0;
    public final c8 x1;
    public final me y0;
    public final c8 y1;
    public final ShutterButton z0;
    public final c8 z1;

    public ChatAttachAlertPhotoLayout(a52 a52Var, Context context, boolean z, boolean z2, h8c h8cVar) {
        super(a52Var, h8cVar, context);
        boolean z3;
        this.k0 = new ImageView[2];
        this.m0 = new float[2];
        this.n0 = new int[2];
        this.u0 = new int[5];
        this.x0 = new DecelerateInterpolator(1.5f);
        this.D0 = null;
        this.T0 = new Rect();
        this.Z0 = cn.M(80.0f);
        this.a1 = 3;
        this.b1 = new w42();
        this.f1 = new w42();
        this.t1 = new k82(this, (byte) 4);
        k92 k92Var = new k92(this);
        this.u1 = k92Var;
        this.v1 = true;
        this.D1 = new rp((int[]) null);
        this.F1 = new a92(this);
        this.I1 = new k82(this, (byte) 5);
        this.Q1 = 0;
        this.C1 = z;
        this.M = z2;
        ArrayList arrayList = x35.a().c;
        if (!arrayList.contains(k92Var)) {
            arrayList.add(k92Var);
        }
        j38.e().b(this, j38.u4);
        l00 l00Var = a52Var.b;
        a52 a52Var2 = this.d;
        if (a52Var2.c2 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.E1 = z3;
        c92 c92Var = new c92(this, context, a52Var2.j2.y(), h8cVar, (byte) 0);
        this.Q = c92Var;
        c92Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.R = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = l8c.d5;
        n9c.X(textView, i, h8cVar);
        textView.setText(xo6.M0(2131752162, null));
        textView.setTypeface(cn.o());
        Drawable e = y50.e(context, 2131231262);
        this.S = e;
        n9c.x(this, e, i, h8cVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, cn.M(10.0f), 0);
        c92Var.addView(textView, mgf.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.E(true);
        k0(false);
        fj7 fj7Var = new fj7(context, 2131624159, xo6.M0(2131752503, null), 2131624158, xo6.M0(2131752502, null), h8cVar);
        this.B1 = fj7Var;
        fj7Var.a(!this.d.k1, false);
        this.A1 = this.d.t2.e(7, 2131232435, xo6.M0(2131753910, null));
        this.d.t2.a(5);
        this.d.t2.e(4, 2131232280, xo6.M0(2131747358, null));
        this.x1 = this.d.t2.e(1, 2131232147, xo6.M0(2131745138, null));
        this.d.t2.e(0, 2131232426, xo6.M0(2131745137, null));
        this.d.t2.a(6);
        this.w1 = this.d.t2.e(3, 2131232391, xo6.M0(2131751077, null));
        this.y1 = this.d.t2.e(2, 2131231878, xo6.M0(2131745174, null));
        t7 t7Var = this.d.t2;
        t7Var.q();
        fj7Var.setMinimumWidth(cn.M(196.0f));
        fj7Var.setTag(8);
        t7Var.b.addView(fj7Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) fj7Var.getLayoutParams();
        if (xo6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = cn.M(48.0f);
        fj7Var.setLayoutParams(layoutParams);
        fj7Var.setOnClickListener(new u6(t7Var, (byte) 3));
        this.z1 = this.d.t2.e(9, 2131231822, xo6.M0(2131747292, null));
        this.d.t2.setFitSubItems(true);
        x82 x82Var = new x82(this, context, h8cVar, (byte) 1);
        this.T = x82Var;
        x82Var.setFastScrollEnabled(1);
        x82Var.setFastScrollVisible(true);
        x82Var.getFastScroll().setAlpha(0.0f);
        x82Var.getFastScroll().a = false;
        x82Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        x82Var.getFastScroll().setClipToOutline(true);
        x82Var.getFastScroll().l0 = this.d.N0();
        n92 n92Var = new n92(this, context, z2);
        this.V = n92Var;
        x82Var.setAdapter(n92Var);
        x82Var.j(new d92(this, (byte) 0));
        mp9 b = x82Var.getRecycledViewPool().b(0);
        b.b = (byte) 120;
        ArrayList arrayList2 = b.a;
        while (arrayList2.size() > 120) {
            rl4.v(1, arrayList2);
        }
        this.T.i(new l92(this));
        this.T.i(new mt(this.b1, (byte) 7));
        x82 x82Var2 = this.T;
        j92 j92Var = new j92(this, x82Var2);
        this.i0 = j92Var;
        x82Var2.i(j92Var);
        n92 n92Var2 = this.V;
        for (int i2 = 0; i2 < 8; i2++) {
            n92Var2.h.add(n92Var2.M());
        }
        n92Var2.getClass();
        this.T.setClipToPadding(false);
        this.T.setItemAnimator(null);
        this.T.setLayoutAnimation(null);
        this.T.setVerticalScrollBarEnabled(false);
        n9c.H(this.T, l8c.u5, h8cVar);
        addView(this.T, mgf.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.T.setOnScrollListener(new e92(this, (byte) 0));
        w52 w52Var = new w52(this, this.a1, (byte) 1);
        this.U = w52Var;
        w52Var.O = new wt0(this, (byte) 3);
        this.T.setLayoutManager(w52Var);
        x82 x82Var3 = this.T;
        wi wiVar = new wi(this, z2, h8cVar, (byte) 5);
        this.G1 = wiVar;
        x82Var3.setOnItemClickListener(wiVar);
        this.T.setOnItemLongClickListener(new l82(this, (byte) 2));
        zp9 zp9Var = new zp9(new ew6(this));
        this.a0 = zp9Var;
        this.T.k(zp9Var);
        x82 x82Var4 = this.T;
        n4a n4aVar = new n4a(this, (byte) 22);
        int[] iArr = new int[5];
        for (int i3 = 0; i3 < 5; i3++) {
            iArr[i3] = 2 + i3;
        }
        gi5 gi5Var = new gi5(x82Var4, n4aVar, new ii5(iArr));
        this.d1 = gi5Var;
        x82 x82Var5 = this.T;
        this.e1 = new ki5(x82Var5, gi5Var, new fxd(this, (byte) 19));
        x82Var5.k(gi5Var.d);
        setBlur3Capture(this.T);
        this.n = true;
        ca4 ca4Var = new ca4(context, h8cVar);
        this.W = ca4Var;
        ca4Var.setText(xo6.M0(2131747746, null));
        ca4Var.setOnTouchListener(null);
        ca4Var.setTextSize(16);
        addView(ca4Var, mgf.c(-2.0f, -1));
        if (this.v1) {
            ca4Var.b();
        } else {
            ca4Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        g92 g92Var = new g92(context, paint);
        this.j0 = g92Var;
        cn.X3(g92Var, false, 1.0f, true, false);
        g92Var.setBackgroundResource(2131232810);
        g92Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        g92Var.setTextSize(1, 15.0f);
        g92Var.setTypeface(cn.o());
        g92Var.setAlpha(0.0f);
        g92Var.setTextColor(-1);
        g92Var.setPadding(cn.M(24.0f), cn.M(5.0f), cn.M(10.0f), cn.M(5.0f));
        l00Var.addView(g92Var, mgf.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        me meVar = new me((byte) 11, context, this);
        this.y0 = meVar;
        meVar.setVisibility(8);
        meVar.setAlpha(0.0f);
        l00Var.addView(meVar, mgf.e(-1, 126, 83));
        TextView textView2 = new TextView(context);
        this.E0 = textView2;
        textView2.setBackgroundResource(2131232567);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(cn.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 2131232565, 0);
        textView2.setCompoundDrawablePadding(cn.M(4.0f));
        textView2.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        l00Var.addView(textView2, mgf.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                i92 i92Var;
                i92 i92Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (i92Var = chatAttachAlertPhotoLayout.h0) != null && i92Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, 0.0f, cn.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, property, -cn.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(m93.f);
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
                        if (!chatAttachAlertPhotoLayout.H0 && (i92Var2 = chatAttachAlertPhotoLayout.h0) != null && i92Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new w82(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        urd urdVar = new urd(context);
        this.A0 = urdVar;
        urdVar.setVisibility(8);
        urdVar.setAlpha(0.0f);
        l00Var.addView(urdVar, mgf.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        urdVar.setDelegate(new l82(this, (byte) 3));
        ?? view = new View(context);
        view.b = new DecelerateInterpolator();
        view.x = new l3b((Object) view, (byte) 0);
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
        view.f = n3b.a;
        this.z0 = view;
        meVar.addView((View) view, mgf.e(84, 84, 17));
        view.setDelegate(new v82(this, h8cVar, l00Var));
        view.setFocusable(true);
        view.setContentDescription(xo6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.G0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        meVar.addView(imageView, mgf.e(48, 48, 21));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                i92 i92Var;
                i92 i92Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.T1;
                        if (!chatAttachAlertPhotoLayout.l0 && (i92Var = chatAttachAlertPhotoLayout.h0) != null && i92Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, cn.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -cn.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(m93.f);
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
                        if (!chatAttachAlertPhotoLayout.H0 && (i92Var2 = chatAttachAlertPhotoLayout.h0) != null && i92Var2.isInited()) {
                            chatAttachAlertPhotoLayout.r0 = false;
                            chatAttachAlertPhotoLayout.h0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new w82(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setContentDescription(xo6.M0(2131754747, null));
        int i4 = 0;
        for (int i5 = 2; i4 < i5; i5 = 2) {
            this.k0[i4] = new ImageView(context);
            this.k0[i4].setScaleType(ImageView.ScaleType.CENTER);
            this.k0[i4].setVisibility(4);
            this.y0.addView(this.k0[i4], mgf.e(48, 48, 51));
            this.k0[i4].setOnClickListener(new View.OnClickListener(this) {
                public final ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    i92 i92Var;
                    i92 i92Var2;
                    byte b2 = r2;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    switch (b2) {
                        case 0:
                            boolean z4 = ChatAttachAlertPhotoLayout.T1;
                            if (!chatAttachAlertPhotoLayout.l0 && (i92Var = chatAttachAlertPhotoLayout.h0) != null && i92Var.isInited() && chatAttachAlertPhotoLayout.q0) {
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
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, cn.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -cn.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(m93.f);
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
                            if (!chatAttachAlertPhotoLayout.H0 && (i92Var2 = chatAttachAlertPhotoLayout.h0) != null && i92Var2.isInited()) {
                                chatAttachAlertPhotoLayout.r0 = false;
                                chatAttachAlertPhotoLayout.h0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.G0, View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new w82(chatAttachAlertPhotoLayout, (byte) 0));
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
        textView3.setText(xo6.M0(2131743716, null));
        textView3.setShadowLayer(cn.M(3.33333f), 0.0f, cn.M(0.666f), 1275068416);
        textView3.setPadding(cn.M(6.0f), 0, cn.M(6.0f), 0);
        this.y0.addView(textView3, mgf.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        x82 x82Var6 = new x82(this, context, h8cVar, (byte) 0);
        this.N = x82Var6;
        x82Var6.setVerticalScrollBarEnabled(true);
        n92 n92Var3 = new n92(this, context, false);
        this.P = n92Var3;
        x82Var6.setAdapter(n92Var3);
        for (int i6 = 0; i6 < 8; i6++) {
            n92Var3.h.add(n92Var3.M());
        }
        x82Var6.setClipToPadding(false);
        x82Var6.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        x82Var6.setItemAnimator(null);
        x82Var6.setLayoutAnimation(null);
        x82Var6.setOverScrollMode(2);
        x82Var6.setVisibility(4);
        x82Var6.setAlpha(0.0f);
        l00Var.addView(x82Var6, mgf.c(80.0f, -1));
        au auVar = new au((byte) 3, 0, false);
        this.O = auVar;
        x82Var6.setLayoutManager(auVar);
        x82Var6.setOnItemClickListener(new m5((byte) 2));
    }

    public static void D0() {
        if (x35.a().d == null) {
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
                imageView.setContentDescription(xo6.M0(2131754909, null));
                return;
            case 1:
                imageView.setImageResource(2131231202);
                imageView.setContentDescription(xo6.M0(2131754910, null));
                return;
            case 2:
                imageView.setImageResource(2131231201);
                imageView.setContentDescription(xo6.M0(2131754911, null));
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
                if (entry.getValue() instanceof a27) {
                    a27 a27Var = (a27) entry.getValue();
                    if (a27Var.d() && a27Var.i()) {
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
            if (obj instanceof a27) {
                charSequence = ((a27) obj).a;
            } else if (obj instanceof e27) {
                charSequence = ((e27) obj).I;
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
                if ((entry.getValue() instanceof a27) && ((a27) entry.getValue()).d()) {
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
            j92 j92Var = this.i0;
            j92Var.m();
            j92Var.e = -1;
            i92 i92Var = this.h0;
            i92Var.setDelegate(null);
            i92Var.destroy(z, null);
            AnimatorSet animatorSet = this.g0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.g0 = null;
            }
            this.h0 = null;
            cn.h3(new c12(this, i92Var, (byte) 20), 300L);
            this.r0 = false;
        }
    }

    public final boolean B0() {
        Activity X = cn.X(getContext());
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
        i92 i92Var = this.h0;
        if (i92Var != null) {
            i92Var.setVisibility(8);
        }
        for (Map.Entry entry : V1.entrySet()) {
            if (entry.getValue() instanceof a27) {
                ((a27) entry.getValue()).getClass();
            }
        }
        this.V.f();
    }

    public final boolean C0() {
        gi5 gi5Var = this.d1;
        if (gi5Var != null && gi5Var.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final void D() {
        boolean z;
        gi5 gi5Var = this.d1;
        if (gi5Var != null) {
            gi5Var.c();
        }
        this.f0 = true;
        if (!(this.d.L1 instanceof v92) && !this.q0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            x82 x82Var = this.T;
            int childCount = x82Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                } else if (x82Var.getChildAt(i) instanceof so8) {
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
        ViewPropertyAnimator withEndAction = this.R.animate().alpha(0.0f).setDuration(150L).setInterpolator(m93.j).withEndAction(new k82(this, (byte) 0));
        this.R1 = withEndAction;
        withEndAction.start();
        if (z) {
            i92 i92Var = this.h0;
            A0(true);
            if (i92Var != null) {
                i92Var.setVisibility(4);
                return;
            }
            return;
        }
        J0();
    }

    @Override
    public final void E(float f) {
        i92 i92Var = this.h0;
        if (i92Var != null) {
            i92Var.setAlpha(f);
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i != 0 && this.h0.getVisibility() != 0) {
                this.h0.setVisibility(0);
            } else if (i == 0 && this.h0.getVisibility() != 4) {
                this.h0.setVisibility(4);
            }
        }
    }

    public final int E0() {
        a52 a52Var = this.d;
        org.telegram.ui.ActionBar.e eVar = a52Var.n1;
        if ((eVar instanceof yx1) && ((yx1) eVar).k4 == 5) {
            return eVar.getMessagesController().r4.x0.f() - ((yx1) a52Var.n1).Q6.size();
        }
        return Integer.MAX_VALUE;
    }

    public final void F0(int r13, android.content.Intent r14, java.lang.String r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.F0(int, android.content.Intent, java.lang.String):void");
    }

    public final void G0(boolean z) {
        i92 i92Var;
        i92 i92Var2 = this.h0;
        if (i92Var2 != null && this.g0 == null) {
            a52 a52Var = this.d;
            if (!a52Var.Q) {
                i92Var2.initTexture();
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
                x82 x82Var = this.N;
                if (isEmpty) {
                    textView2.setVisibility(4);
                    x82Var.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    x82Var.setVisibility(0);
                }
                if (a52Var.i0().w && isFocusable()) {
                    a52Var.i0().l();
                }
                urd urdVar = this.A0;
                urdVar.setVisibility(0);
                urdVar.setAlpha(0.0f);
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
                i92 i92Var3 = this.h0;
                if (i92Var3 != null) {
                    i92Var3.setFpsLimit(-1);
                }
                a52Var.j(this);
                cn.m3(a52Var, false);
                setAlertKeepScreenOn(true);
                x82 x82Var2 = this.T;
                ImageView[] imageViewArr = this.k0;
                if (z) {
                    setCameraOpenProgress(0.0f);
                    this.s0 = true;
                    if (x82Var2 != null) {
                        x82Var2.invalidate();
                    }
                    this.D1.d();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(meVar, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(x82Var, property, 1.0f));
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
                    animatorSet.setInterpolator(m93.f);
                    animatorSet.addListener(new w82(this, (byte) 2));
                    animatorSet.start();
                } else {
                    setCameraOpenProgress(1.0f);
                    meVar.setAlpha(1.0f);
                    textView2.setAlpha(1.0f);
                    x82Var.setAlpha(1.0f);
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
                    a52Var.g3.k0();
                    i92 i92Var4 = this.h0;
                    if (i92Var4 != null) {
                        i92Var4.setSystemUiVisibility(1028);
                    }
                }
                this.q0 = true;
                j92 j92Var = this.i0;
                if (j92Var != null) {
                    j92Var.e = -1;
                }
                i92 i92Var5 = this.h0;
                if (i92Var5 != null) {
                    i92Var5.setImportantForAccessibility(2);
                }
                x82Var2.setImportantForAccessibility(4);
                x82Var2.invalidate();
                if (!ol6.e(360928) && (i92Var = this.h0) != null && i92Var.isInited()) {
                    this.h0.showTexture(true, z);
                }
            }
        }
    }

    public final void H0() {
        if (yxa.t0) {
            G0(true);
            return;
        }
        a52 a52Var = this.d;
        u42 u42Var = a52Var.g3;
        if (u42Var != null) {
            u42Var.J0(0, false, true, 0, 0, 0L, a52Var.w0(), false, 0L);
        }
    }

    @Override
    public final void I(boolean z) {
        l0();
        i92 i92Var = this.h0;
        if (i92Var != null) {
            i92Var.invalidateOutline();
            this.h0.invalidate();
        }
    }

    public final void I0(a27 a27Var, boolean z, boolean z2) {
        int i;
        yx1 yx1Var;
        yx1 yx1Var2;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2 = U1;
        a52 a52Var = this.d;
        if (a27Var != null) {
            int i3 = a27Var.C;
            arrayList2.add(a27Var);
            V1.put(Integer.valueOf(i3), a27Var);
            W1.add(Integer.valueOf(i3));
            a52Var.m1(0);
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
            org.telegram.ui.ActionBar.e eVar = a52Var.n1;
            org.telegram.ui.ActionBar.e eVar2 = a52Var.n1;
            if (eVar == null) {
                eVar = LaunchActivity.R();
            }
            if (eVar != null) {
                PhotoViewer.r0().U1(eVar.getParentActivity(), null, this.c);
                PhotoViewer.r0().V1(a52Var);
                PhotoViewer r0 = PhotoViewer.r0();
                int i4 = a52Var.Z2;
                boolean z3 = a52Var.a3;
                r0.h = i4;
                r0.n = z3;
                if (a52Var.J0 && a52Var.K0) {
                    yx1Var = (yx1) eVar2;
                    i = 11;
                } else {
                    if (a52Var.c2 != 0) {
                        i = 1;
                    } else if (eVar2 instanceof yx1) {
                        yx1Var = (yx1) eVar2;
                        i = 2;
                    } else {
                        i = 5;
                    }
                    yx1Var = null;
                }
                boolean z4 = a52Var.L0;
                if (z4) {
                    i = 13;
                    yx1Var2 = null;
                } else {
                    yx1Var2 = yx1Var;
                }
                int i5 = i;
                if (a52Var.c2 == 0 && !z4) {
                    List<Object> allPhotosArray = getAllPhotosArray();
                    i2 = arrayList2.size() - 1;
                    arrayList = allPhotosArray;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(a27Var);
                    i2 = 0;
                    arrayList = arrayList3;
                }
                List<Object> list = arrayList;
                k06 k06Var = a52Var.U0;
                if (k06Var != null && a27Var != null) {
                    k06Var.e = a27Var.b;
                }
                PhotoViewer.r0().p1(list, i2, i5, false, new y82(this, z), yx1Var2);
                PhotoViewer.r0().H1(a52Var.U0);
                if (a52Var.K0) {
                    PhotoViewer.r0().V(null, null, false, a52Var.N0);
                    PhotoViewer.r0().v1();
                }
            }
        }
    }

    @Override
    public final void J(int i) {
        TLRPC.Chat g0;
        boolean z;
        boolean z2;
        boolean z3 = true;
        a52 a52Var = this.d;
        if (i == 8) {
            a52Var.T0(!a52Var.k1, true);
            this.B1.a(!a52Var.k1, true);
            v4b v4bVar = a52Var.k2;
            if (v4bVar != null) {
                v4bVar.x(true);
            }
            t7 t7Var = a52Var.t2;
            if (t7Var != null) {
                t7Var.p();
            }
        } else if ((i == 0 || i == 1) && a52Var.Z2 > 0 && W1.size() > 1 && (g0 = a52Var.g0()) != null && !hh2.N(g0) && g0.slowmode_enabled) {
            el.L(getContext(), xo6.M0(2131744834, null), xo6.M0(2131744826, null), null, null, this.c).o();
        } else {
            h8c h8cVar = this.c;
            HashMap hashMap = V1;
            if (i == 0) {
                fi7 fi7Var = a52Var.O2;
                org.telegram.ui.ActionBar.e eVar = a52Var.n1;
                if (fi7Var == null && (eVar instanceof yx1) && ((yx1) eVar).b8()) {
                    el.I(getContext(), ((yx1) eVar).a(), new l82(this, (byte) 0), h8cVar);
                } else {
                    el.X(a52Var.Q2, a52Var.j0(), a52Var.e0() + hashMap.size(), new kyc(this) {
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
                                    a52 a52Var2 = chatAttachAlertPhotoLayout.d;
                                    a52Var2.C();
                                    a52Var2.g3.J0(7, false, true, 0, 0, 0L, a52Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.T1;
                                    a52 a52Var3 = chatAttachAlertPhotoLayout.d;
                                    a52Var3.C();
                                    a52Var3.g3.J0(4, true, true, 0, 0, 0L, a52Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else if (i == 1) {
                fi7 fi7Var2 = a52Var.O2;
                org.telegram.ui.ActionBar.e eVar2 = a52Var.n1;
                if (fi7Var2 == null && (eVar2 instanceof yx1) && ((yx1) eVar2).b8()) {
                    el.I(getContext(), ((yx1) eVar2).a(), new l82(this, (byte) 1), h8cVar);
                } else {
                    el.X(a52Var.Q2, a52Var.j0(), a52Var.e0() + hashMap.size(), new kyc(this) {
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
                                    a52 a52Var2 = chatAttachAlertPhotoLayout.d;
                                    a52Var2.C();
                                    a52Var2.g3.J0(7, false, true, 0, 0, 0L, a52Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.T1;
                                    a52 a52Var3 = chatAttachAlertPhotoLayout.d;
                                    a52Var3.C();
                                    a52Var3.g3.J0(4, true, true, 0, 0, 0L, a52Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else {
                n92 n92Var = this.V;
                x82 x82Var = this.T;
                if (i == 3) {
                    v92 v92Var = a52Var.z1;
                    if (v92Var != null) {
                        v92Var.g0();
                    }
                    Iterator it = hashMap.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((a27) ((Map.Entry) it.next()).getValue()).M) {
                                z2 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                    final boolean z4 = !z2;
                    cn.h3(new Runnable(this) {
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
                                    a52 a52Var2 = chatAttachAlertPhotoLayout.d;
                                    c8 c8Var = chatAttachAlertPhotoLayout.w1;
                                    if (z5) {
                                        i2 = 2131751353;
                                    } else {
                                        i2 = 2131751077;
                                    }
                                    c8Var.setText(xo6.M0(i2, null));
                                    if (z5) {
                                        c8Var.setIcon(2131232392);
                                        a52Var2.t2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            a52Var2.t2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    c8Var.setAnimatedIcon(2131624152);
                                    a52Var2.t2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        a52Var2.t2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.T1;
                                    c8 c8Var2 = chatAttachAlertPhotoLayout.y1;
                                    if (z5) {
                                        i3 = 2131745173;
                                    } else {
                                        i3 = 2131745174;
                                    }
                                    c8Var2.setText(xo6.M0(i3, null));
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
                        if (entry.getValue() instanceof a27) {
                            a27 a27Var = (a27) entry.getValue();
                            a27Var.M = z4;
                            a27Var.R = false;
                            arrayList.add(Integer.valueOf(a27Var.C));
                        }
                    }
                    x82Var.P(new o82((byte) 0, arrayList, z4));
                    if (a52Var.K1 != this) {
                        n92Var.f();
                    }
                    v92 v92Var2 = a52Var.z1;
                    if (v92Var2 != null) {
                        v92Var2.P.invalidate();
                    }
                } else if (i == 2) {
                    v92 v92Var3 = a52Var.z1;
                    if (v92Var3 != null) {
                        v92Var3.g0();
                    }
                    Iterator it2 = hashMap.entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((a27) ((Map.Entry) it2.next()).getValue()).c()) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    final boolean z5 = !z;
                    cn.h3(new Runnable(this) {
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
                                    a52 a52Var2 = chatAttachAlertPhotoLayout.d;
                                    c8 c8Var = chatAttachAlertPhotoLayout.w1;
                                    if (z52) {
                                        i2 = 2131751353;
                                    } else {
                                        i2 = 2131751077;
                                    }
                                    c8Var.setText(xo6.M0(i2, null));
                                    if (z52) {
                                        c8Var.setIcon(2131232392);
                                        a52Var2.t2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            a52Var2.t2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    c8Var.setAnimatedIcon(2131624152);
                                    a52Var2.t2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        a52Var2.t2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.T1;
                                    c8 c8Var2 = chatAttachAlertPhotoLayout.y1;
                                    if (z52) {
                                        i3 = 2131745173;
                                    } else {
                                        i3 = 2131745174;
                                    }
                                    c8Var2.setText(xo6.M0(i3, null));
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
                        if (entry2.getValue() instanceof a27) {
                            a27 a27Var2 = (a27) entry2.getValue();
                            a27Var2.z = Boolean.valueOf(z5);
                            a27Var2.R = false;
                            arrayList2.add(Integer.valueOf(a27Var2.C));
                        }
                    }
                    x82Var.P(new o82((byte) 1, arrayList2, z5));
                    if (a52Var.K1 != this) {
                        n92Var.f();
                    }
                    v92 v92Var4 = a52Var.z1;
                    if (v92Var4 != null) {
                        v92Var4.P.invalidate();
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
                            byte b = a52Var.c2;
                            org.telegram.ui.ActionBar.e eVar3 = a52Var.n1;
                            if (b != 0) {
                                eVar3.startActivityForResult(createChooser, 14);
                            } else {
                                eVar3.startActivityForResult(createChooser, 1);
                            }
                        } else {
                            Intent intent3 = new Intent("android.intent.action.PICK");
                            intent3.setType("image/*");
                            byte b2 = a52Var.c2;
                            org.telegram.ui.ActionBar.e eVar4 = a52Var.n1;
                            if (b2 != 0) {
                                eVar4.startActivityForResult(intent3, 14);
                            } else {
                                eVar4.startActivityForResult(intent3, 1);
                            }
                        }
                        a52Var.V(true);
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                } else if (i == 7) {
                    if (a52Var.K1 == a52Var.z1) {
                        z3 = false;
                    }
                    a52Var.s1(z3);
                } else if (i == 9) {
                    djb.s1(getContext(), getStarsPrice(), true, new defpackage.c(this, (byte) 28), this.c);
                } else if (i >= 10) {
                    gi5 gi5Var = this.d1;
                    if (gi5Var != null) {
                        gi5Var.c();
                    }
                    r25 r25Var = (r25) this.q1.get(i - 10);
                    this.o1 = r25Var;
                    r25 r25Var2 = this.p1;
                    TextView textView = this.R;
                    if (r25Var == r25Var2) {
                        textView.setText(xo6.M0(2131752162, null));
                    } else {
                        textView.setText(r25Var.c);
                    }
                    a52Var.E(true);
                    n92Var.f();
                    this.P.f();
                    this.U.g1(0, -(x82Var.getPaddingTop() - getTopScrollOffset()));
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
            tk4.g(e, true);
        }
    }

    @Override
    public final void K() {
        boolean z;
        a52 a52Var = this.d;
        if (a52Var != null && (a52Var.n1 instanceof yx1)) {
            z = true;
        } else {
            z = false;
        }
        k0(z);
    }

    public final void K0() {
        if (this.d.Z0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.k0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(m93.f).start();
        }
        ViewPropertyAnimator duration = this.G0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        m93 m93Var = m93.f;
        duration.setInterpolator(m93Var).start();
        this.F0.animate().alpha(1.0f).setDuration(150L).setInterpolator(m93Var).start();
        cn.V3(this.j0, false);
        cn.r(this.w0);
        this.w0 = null;
        cn.O3(cn.X(getContext()));
    }

    @Override
    public final void L() {
        gi5 gi5Var = this.d1;
        if (gi5Var != null) {
            gi5Var.c();
        }
        ShutterButton shutterButton = this.z0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.l1;
        i92 i92Var = this.h0;
        n3b n3bVar = n3b.a;
        n3b n3bVar2 = n3b.b;
        if (!z) {
            if (i92Var != null && shutterButton.getState() == n3bVar2) {
                K0();
                CameraController.getInstance().stopVideoRecording(this.h0.getCameraSession(), false);
                shutterButton.a(n3bVar);
            }
            if (this.q0) {
                q0(false);
            }
            A0(true);
            return;
        }
        if (i92Var != null && shutterButton.getState() == n3bVar2) {
            shutterButton.a(n3bVar);
        }
        this.l1 = false;
    }

    public final void L0() {
        try {
            k0(false);
            if (this.h0 != null) {
                CameraController.getInstance().startPreview(this.h0.getCameraSessionObject());
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
        a52 a52Var = this.d;
        if (a52Var.isShowing() && !a52Var.Q && !PhotoViewer.r0().W0()) {
            k0(false);
        }
    }

    @Override
    public final void O(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.O(int):void");
    }

    public final void O0(int i, final boolean z) {
        PhotoViewer r0 = PhotoViewer.r0();
        if (i == -1) {
            i = r0.R4;
        }
        AbstractList abstractList = r0.j7;
        if (abstractList != null && !abstractList.isEmpty() && i < abstractList.size() && (abstractList.get(i) instanceof a27) && ((a27) abstractList.get(i)).M) {
            final a27 a27Var = (a27) abstractList.get(i);
            this.T.P(new oy2() {
                @Override
                public final void accept(Object obj) {
                    View view = (View) obj;
                    boolean z2 = ChatAttachAlertPhotoLayout.T1;
                    if (view instanceof yo8) {
                        yo8 yo8Var = (yo8) view;
                        if (yo8Var.getPhotoEntry() == a27Var) {
                            yo8Var.g(z, Float.valueOf(250.0f));
                            long starsPrice = ChatAttachAlertPhotoLayout.this.getStarsPrice();
                            boolean z3 = true;
                            if (ChatAttachAlertPhotoLayout.V1.size() <= 1) {
                                z3 = false;
                            }
                            yo8Var.j(starsPrice, z3);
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
                ((v82) this.z0.getDelegate()).a();
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean P0() {
        if (!this.N0) {
            a52 a52Var = this.d;
            if (!a52Var.J0) {
                if (!(a52Var.n1 instanceof yx1) && !a52Var.f2 && a52Var.c2 != 2) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void Q0(ke0 ke0Var, TLRPC.VideoSize videoSize, long j) {
        boolean z;
        a52 a52Var = this.d;
        ie0 ie0Var = new ie0(a52Var.Y0, a52Var.U0);
        k06 k06Var = a52Var.U0;
        if (k06Var != null && k06Var.c == 2) {
            z = false;
        } else {
            z = true;
        }
        ie0Var.T = z;
        a52Var.n1.presentFragment(ie0Var);
        if (ke0Var != null) {
            ie0Var.z0(ke0Var);
        }
        if (videoSize != null) {
            ie0Var.A0(videoSize);
        }
        if (j != 0) {
            ie0Var.y0(j);
        }
        ie0Var.L = new g31(this, ie0Var, (byte) 25);
    }

    public final void R0() {
        boolean z;
        boolean z2;
        float f;
        a52 a52Var = this.d;
        if (!a52Var.j3 && this.K0 && CameraView.isCameraAllowed()) {
            if (this.h0 == null) {
                boolean z3 = !ol6.e(360928);
                Context context = getContext();
                Boolean bool = this.D0;
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    z = a52Var.b3;
                }
                i92 i92Var = new i92(this, context, z, z3);
                this.h0 = i92Var;
                org.telegram.ui.ActionBar.e eVar = a52Var.n1;
                if ((eVar instanceof yx1) && ((yx1) eVar).B()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i92Var.setRecordFile(cn.t0(z2));
                this.h0.setFocusable(true);
                this.h0.setFpsLimit(30);
                this.h0.setOutlineProvider(new co0(this, (byte) 4));
                this.h0.setClipToOutline(true);
                this.h0.setContentDescription(xo6.M0(2131754847, null));
                l00 l00Var = a52Var.b;
                int i = this.Z0;
                l00Var.addView(this.h0, l00Var.indexOfChild(a52Var.d) + 1, new FrameLayout.LayoutParams(i, i));
                this.h0.setDelegate(new b92(this));
                i92 i92Var2 = this.h0;
                if (this.K0) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                i92Var2.setAlpha(f);
                this.h0.setEnabled(this.K0);
                if (this.f0) {
                    this.h0.setVisibility(8);
                }
                if (!this.q0) {
                    l0();
                }
                x82 x82Var = this.T;
                if (x82Var != null) {
                    x82Var.invalidate();
                }
                invalidate();
            }
            urd urdVar = this.A0;
            if (urdVar != null) {
                urdVar.b(false, 0.0f);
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
        urd urdVar = this.A0;
        if (urdVar.getTag() != null && z) {
            Runnable runnable = this.C0;
            if (runnable != null) {
                cn.r(runnable);
            }
            k82 k82Var = new k82(this, (byte) 1);
            this.C0 = k82Var;
            cn.h3(k82Var, 2000L);
        } else if (urdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.B0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            urdVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.B0 = animatorSet2;
            animatorSet2.setDuration(180L);
            AnimatorSet animatorSet3 = this.B0;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(urdVar, View.ALPHA, f));
            this.B0.addListener(new w82(this, (byte) 1));
            this.B0.start();
            if (z) {
                k82 k82Var2 = new k82(this, (byte) 2);
                this.C0 = k82Var2;
                cn.h3(k82Var2, 2000L);
            }
        }
    }

    @Override
    public final void T(o42 o42Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.R1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.Q.setVisibility(0);
        boolean z = o42Var instanceof v92;
        TextView textView = this.R;
        if (!z) {
            p0();
            textView.setAlpha(1.0f);
        } else {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(m93.j);
            this.R1 = interpolator;
            interpolator.start();
        }
        a52 a52Var = this.d;
        a52Var.j2.setTitle("");
        a52Var.E(true);
        if (!z) {
            this.U.g1(0, 0);
        }
        l0();
        L0();
    }

    public final void T0() {
        eo9 eo9Var;
        x82 x82Var = this.T;
        if (x82Var.getScrollState() == 0 && !x82Var.isLayoutRequested()) {
            a52 a52Var = this.d;
            int p0 = a52Var.p0();
            int i = a52Var.s;
            if (((a52Var.i3.b[0] - i) - p0) + i < a52Var.N0() && (eo9Var = (eo9) x82Var.N(0)) != null) {
                View view = eo9Var.a;
                if (view.getTop() > getTopScrollOffset()) {
                    x82Var.C0(0, view.getTop() - getTopScrollOffset(), null);
                }
            }
        }
    }

    @Override
    public final void U() {
        this.f0 = false;
        i92 i92Var = this.h0;
        if (i92Var != null) {
            i92Var.setVisibility(0);
        }
        if (this.J0) {
            this.J0 = false;
            k0(true);
        }
    }

    public final void U0() {
        List list;
        c92 c92Var = this.Q;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c92Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.K0) {
            if (this.r1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean P0 = P0();
                t35 t35Var = this.r1;
                if (P0) {
                    list = t35Var.h;
                } else {
                    list = t35Var.i;
                }
            }
            ArrayList arrayList = new ArrayList(list);
            this.q1 = arrayList;
            Collections.sort(arrayList, new i21(list, (byte) 2));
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
                r25 r25Var = (r25) this.q1.get(i);
                xd xdVar = new xd(getContext(), Y1.B(r25Var.d), r25Var.c, r25Var.e.length, this.c);
                c92Var.getPopupLayout().addView(xdVar);
                xdVar.setOnClickListener(new v0(this, i + 10, (byte) 4));
            }
        }
        this.d.E(true);
    }

    @Override
    public final void V() {
        this.T.E0(0);
    }

    public final void V0(View view, float f) {
        if (view instanceof di5) {
            if (!C0()) {
                ((di5) view).a(1.0f, f);
            } else if (view.getWidth() > 0) {
                ((di5) view).a(this.d1.c.B / view.getWidth(), f);
            }
        }
    }

    public final void W0() {
        float r0 = r0();
        x82 x82Var = this.T;
        int childCount = x82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            V0(x82Var.getChildAt(i), r0);
        }
    }

    public final void X0() {
        x82 x82Var = this.T;
        if (x82Var != null) {
            for (int i = 0; i < x82Var.getChildCount(); i++) {
                View childAt = x82Var.getChildAt(i);
                if (childAt instanceof yo8) {
                    ((yo8) childAt).a.invalidate();
                }
            }
        }
    }

    public final void Y0() {
        ArrayList arrayList;
        if (this.d.n1 instanceof yx1) {
            x82 x82Var = this.T;
            int childCount = x82Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = W1;
                if (i >= childCount) {
                    break;
                }
                View childAt = x82Var.getChildAt(i);
                if (childAt instanceof yo8) {
                    yo8 yo8Var = (yo8) childAt;
                    a27 x0 = x0(((Integer) yo8Var.getTag()).intValue());
                    if (x0 != null) {
                        yo8Var.setNum(arrayList.indexOf(Integer.valueOf(x0.C)));
                    }
                }
                i++;
            }
            x82 x82Var2 = this.N;
            int childCount2 = x82Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = x82Var2.getChildAt(i2);
                if (childAt2 instanceof yo8) {
                    yo8 yo8Var2 = (yo8) childAt2;
                    a27 x02 = x0(((Integer) yo8Var2.getTag()).intValue());
                    if (x02 != null) {
                        yo8Var2.setNum(arrayList.indexOf(Integer.valueOf(x02.C)));
                    }
                }
            }
        }
    }

    public final void Z0() {
        ArrayList arrayList;
        n92 n92Var;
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
        a52 a52Var = this.d;
        org.telegram.ui.ActionBar.e eVar = a52Var.n1;
        org.telegram.ui.ActionBar.e eVar2 = a52Var.n1;
        if (eVar instanceof yx1) {
            x82 x82Var = this.T;
            int childCount = x82Var.getChildCount();
            int i2 = 0;
            while (true) {
                arrayList = W1;
                n92Var = this.V;
                hashMap = V1;
                int i3 = -1;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = x82Var.getChildAt(i2);
                if (childAt instanceof yo8) {
                    yo8 yo8Var = (yo8) childAt;
                    int U = RecyclerView.U(childAt);
                    if (n92Var.f && U > this.a1) {
                        U--;
                    }
                    if (n92Var.d && this.o1 == this.p1) {
                        U--;
                    }
                    a27 x0 = x0(U);
                    if (x0 != null && x0.M) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    yo8Var.setHasSpoiler(z5);
                    if (x0 != null && x0.c()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    yo8Var.setHighQuality(z6);
                    if ((eVar2 instanceof yx1) && a52Var.a3) {
                        if (x0 != null) {
                            i3 = arrayList.indexOf(Integer.valueOf(x0.C));
                        }
                        if (x0 != null && hashMap.containsKey(Integer.valueOf(x0.C))) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        yo8Var.e(i3, z8, true);
                    } else {
                        if (x0 != null && hashMap.containsKey(Integer.valueOf(x0.C))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        yo8Var.e(-1, z7, true);
                    }
                }
                i2++;
            }
            x82 x82Var2 = this.N;
            int childCount2 = x82Var2.getChildCount();
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = x82Var2.getChildAt(i4);
                if (childAt2 instanceof yo8) {
                    yo8 yo8Var2 = (yo8) childAt2;
                    int U2 = RecyclerView.U(childAt2);
                    if (n92Var.f && U2 > this.a1) {
                        U2--;
                    }
                    if (n92Var.d && this.o1 == this.p1) {
                        U2--;
                    }
                    a27 x02 = x0(U2);
                    if (x02 != null && x02.M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yo8Var2.setHasSpoiler(z);
                    if (x02 != null && x02.c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    yo8Var2.setHighQuality(z2);
                    if ((eVar2 instanceof yx1) && a52Var.a3) {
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
                        yo8Var2.e(i, z4, true);
                    } else {
                        if (x02 != null && hashMap.containsKey(Integer.valueOf(x02.C))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        yo8Var2.e(-1, z3, true);
                    }
                }
            }
        }
    }

    public final void a1(boolean z) {
        TextView textView = this.E0;
        if (textView != null) {
            a52 a52Var = this.d;
            byte b = a52Var.c2;
            a01 a01Var = a52Var.y2;
            if (b == 0 && !a52Var.f2 && !a52Var.L0) {
                HashMap hashMap = V1;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                for (Map.Entry entry : hashMap.entrySet()) {
                    if (((a27) entry.getValue()).b) {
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
                        textView.setText(xo6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                        if (max != this.e0 || z) {
                            a01Var.setText(xo6.G(max, "MediaSelected", new Object[0]));
                        }
                    } else {
                        textView.setText(xo6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                        if (max != this.e0 || z) {
                            a01Var.setText(xo6.G(max, "VideosSelected", new Object[0]));
                        }
                    }
                } else {
                    textView.setText(xo6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                    if (max != this.e0 || z) {
                        a01Var.setText(xo6.G(max, "PhotosSelected", new Object[0]));
                    }
                }
                if (max > 1) {
                    z2 = true;
                }
                a52Var.Q0 = z2;
                a52Var.E(true);
                this.e0 = max;
            }
        }
    }

    @Override
    public final void b0(js jsVar) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (!this.s0 && !this.q0 && this.V.e && !this.j1 && !this.k1) {
            z = false;
        } else {
            z = true;
        }
        jsVar.d(z);
        i92 i92Var = this.h0;
        if (i92Var != null && i92Var.isInited() && !this.f0) {
            z2 = true;
        } else {
            z2 = false;
        }
        jsVar.d(z2);
        if (this.h0 == null) {
            z3 = false;
        }
        jsVar.d(z3);
    }

    public final int b1(View view) {
        vp9 W;
        n92 n92Var;
        int Q;
        if ((view.getLayoutParams() instanceof hp9) && (W = this.T.W(view)) != null) {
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
            if (b != -1 && (Q = (n92Var = this.V).Q(b)) >= 0 && Q < n92Var.s - n92Var.r) {
                return Q;
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final void c(Editable editable) {
        a27 a27Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = W1;
            if (i < arrayList.size()) {
                if (i == 0) {
                    Object obj = arrayList.get(i);
                    HashMap hashMap = V1;
                    Object obj2 = hashMap.get(obj);
                    if (obj2 instanceof a27) {
                        a27 clone = ((a27) obj2).clone();
                        CharSequence[] charSequenceArr = {editable};
                        clone.n = x57.e0(hwc.w0).Z(charSequenceArr, false, true);
                        clone.a = charSequenceArr[0];
                        a27Var = clone;
                    } else {
                        boolean z = obj2 instanceof e27;
                        a27Var = obj2;
                        if (z) {
                            e27 clone2 = ((e27) obj2).clone();
                            CharSequence[] charSequenceArr2 = {editable};
                            clone2.n = x57.e0(hwc.w0).Z(charSequenceArr2, false, true);
                            clone2.I = charSequenceArr2[0];
                            a27Var = clone2;
                        }
                    }
                    hashMap.put(obj, a27Var);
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
        if (i == j38.u4) {
            k0(false);
        }
    }

    @Override
    public final boolean e() {
        for (Map.Entry entry : V1.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof a27) {
                if (((a27) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof e27) && ((e27) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final int e0(a27 a27Var, int i) {
        boolean z;
        Integer valueOf = Integer.valueOf(a27Var.C);
        HashMap hashMap = V1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = W1;
        if (containsKey) {
            a27Var.N = 0L;
            a27Var.M = false;
            a27Var.O = null;
            a27Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            a1(false);
            Y0();
            if (i >= 0) {
                a27Var.e();
                this.F1.X(i);
            }
            return indexOf;
        }
        a27Var.N = getStarsPrice();
        if (getStarsPrice() > 0) {
            z = true;
        } else {
            z = false;
        }
        a27Var.M = z;
        a27Var.R = false;
        if (z0()) {
            a27Var.O = Boolean.valueOf(!i0());
        }
        a27Var.z = Boolean.valueOf(a27Var.c());
        boolean m0 = m0(true);
        hashMap.put(valueOf, a27Var);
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
        x82 x82Var = this.T;
        bo9 fastScroll = x82Var.getFastScroll();
        if (f > 0.0f) {
            fastScroll.setIsVisible(this.V.E(x82Var));
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, View.ALPHA, fastScroll.getAlpha(), f);
        this.J1 = ofFloat;
        ofFloat.setDuration(100L);
        this.J1.start();
    }

    public final void g0() {
        int i;
        i92 i92Var = this.h0;
        if (i92Var != null) {
            if (!this.q0) {
                i92Var.setTranslationX(this.m0[0]);
            }
            int i2 = this.Z0;
            int i3 = (i2 << 1) + this.b1.b;
            if (C0() && (i = this.d1.c.d[2]) > i2) {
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
                    cn.g3(new c12(this, layoutParams, (byte) 21));
                }
            }
        }
    }

    public List<Object> getAllPhotosArray() {
        r25 r25Var = this.o1;
        ArrayList arrayList = U1;
        if (r25Var != null) {
            return new j35(arrayList, this.o1.e, Y1);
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
        x82 x82Var = this.T;
        int childCount = x82Var.getChildCount();
        ca4 ca4Var = this.W;
        if (childCount <= 0) {
            int paddingTop = x82Var.getPaddingTop();
            this.Q1 = paddingTop;
            x82Var.setTopGlowOffset(paddingTop);
            ca4Var.setTranslationY(0.0f);
            return Integer.MAX_VALUE;
        }
        View childAt = x82Var.getChildAt(0);
        eo9 eo9Var = (eo9) x82Var.J(childAt);
        int top = childAt.getTop() - this.S1;
        int M = cn.M(7.0f);
        if (top < cn.M(7.0f) || eo9Var == null || eo9Var.b() != 0) {
            top = M;
        }
        ca4Var.setTranslationY(x82Var.getTranslationY() + ((((getMeasuredHeight() - top) - cn.M(50.0f)) - ca4Var.getMeasuredHeight()) / 2.0f) + top);
        x82Var.setTopGlowOffset(top);
        this.Q1 = top;
        return top;
    }

    @Override
    public int getFirstOffset() {
        return cn.M(56.0f) + getListTopPadding();
    }

    @Override
    public v42 getHeaderSpec() {
        CharSequence charSequence;
        v42 headerSpec = super.getHeaderSpec();
        k82 k82Var = null;
        TextView textView = this.R;
        if (textView != null) {
            charSequence = textView.getText();
        } else {
            charSequence = null;
        }
        headerSpec.a = charSequence;
        ArrayList arrayList = this.q1;
        if (arrayList != null && !arrayList.isEmpty()) {
            k82Var = this.I1;
        }
        headerSpec.b = k82Var;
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
            if (obj instanceof a27) {
                a27 a27Var = (a27) obj;
                if (!a27Var.b && a27Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : V1.values()) {
            if (obj instanceof a27) {
                a27 a27Var = (a27) obj;
                if (a27Var.c() && !a27Var.b && a27Var.s == null) {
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
            return ((a27) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    public final void h0() {
        boolean z;
        View view;
        u25 u25Var;
        int i;
        r25 r25Var;
        boolean z2;
        boolean z3;
        int i2;
        r25 r25Var2;
        r25 r25Var3;
        r25 r25Var4;
        if (this.s1 == null) {
            return;
        }
        if (PhotoViewer.r0().W0() && !MediaController.Q1) {
            cn.h3(this.t1, 500L);
            return;
        }
        t35 t35Var = this.s1;
        rp rpVar = null;
        this.s1 = null;
        r25 r25Var5 = this.o1;
        if (r25Var5 == this.p1) {
            z = true;
        } else {
            z = false;
        }
        n92 n92Var = this.V;
        Object[] P = n92Var.P();
        w52 w52Var = this.U;
        int K0 = w52Var.K0();
        if (K0 != -1) {
            view = w52Var.m(K0);
        } else {
            view = null;
        }
        x82 x82Var = this.T;
        if (view != null) {
            i = gp9.y(view) - x82Var.getPaddingTop();
            if (K0 < P.length) {
                Object obj = P[K0];
                if ((obj instanceof u25) && (r25Var4 = this.o1) != null) {
                    u25[] u25VarArr = r25Var4.e;
                    if (u25VarArr.length > 0 && obj != u25VarArr[0]) {
                        u25Var = (u25) obj;
                    }
                }
            }
            u25Var = null;
        } else {
            u25Var = null;
            i = 0;
            K0 = -1;
        }
        this.r1 = t35Var;
        Y1.E(t35Var, new b02((byte) 11));
        if (t35Var == null) {
            r25Var = null;
        } else if (P0()) {
            r25Var = t35Var.e;
        } else {
            r25Var = t35Var.f;
        }
        this.p1 = r25Var;
        r25 r25Var6 = this.o1;
        a52 a52Var = this.d;
        if (r25Var6 != null && !z && (a52Var == null || !a52Var.K0)) {
            r25 d = t35Var.d(r25Var6);
            if (d != null) {
                r25Var3 = d;
            } else {
                r25Var3 = this.p1;
            }
            this.o1 = r25Var3;
            if (d == null) {
                this.R.setText(xo6.M0(2131752162, null));
            }
        } else {
            this.o1 = r25Var;
        }
        this.v1 = false;
        this.W.c();
        if (r25Var5 != null && (r25Var2 = this.o1) != null && r25Var5.a == r25Var2.a && r25Var5.b == r25Var2.b) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (x82Var.K && a52Var.isShowing() && a52Var.K1 == this) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && z3) {
            u25[] u25VarArr2 = r25Var5.e;
            u25[] u25VarArr3 = this.o1.e;
            ?? obj2 = new Object();
            obj2.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= u25VarArr2.length && i4 >= u25VarArr3.length) {
                    break;
                } else if (i3 < u25VarArr2.length && i4 < u25VarArr3.length) {
                    u25 u25Var2 = u25VarArr2[i3];
                    u25 u25Var3 = u25VarArr3[i4];
                    if (u25Var2 != u25Var3) {
                        int a = u25.a(u25Var2, u25Var3);
                        if (a == 0) {
                            if (!u25Var2.c(u25Var3)) {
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
                } else if (i3 < u25VarArr2.length) {
                    obj2.a(0, i4, u25VarArr2.length - i3);
                    i3 = u25VarArr2.length;
                } else {
                    obj2.a(1, i4, u25VarArr3.length - i4);
                    i4 = u25VarArr3.length;
                }
            }
            rpVar = new rp(obj2.a, obj2.b, obj2.c, (int[]) obj2.e);
        }
        Object[] P2 = n92Var.P();
        if (rpVar != null && rpVar.d + rpVar.e <= 300) {
            i2 = 0;
            v28.a(new z82(P, P2), false).c(n92Var);
            n92Var.m(0, n92Var.b());
        } else {
            i2 = 0;
            n92Var.f();
        }
        if (K0 != -1 && z2 && z3 && !C0()) {
            if (u25Var != null) {
                while (true) {
                    if (i2 >= P2.length) {
                        break;
                    }
                    Object obj3 = P2[i2];
                    if ((obj3 instanceof u25) && ((u25) obj3).d(u25Var)) {
                        K0 = i2;
                        break;
                    }
                    i2++;
                }
            }
            if (K0 < P2.length) {
                w52Var.g1(K0, i);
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
            i = l8c.Qg;
        } else {
            i = l8c.d5;
        }
        int i5 = l8c.W6;
        h8c h8cVar = this.c;
        this.W.setTextColor(l8c.u0(i5, h8cVar));
        int i6 = l8c.u5;
        x82 x82Var = this.T;
        n9c.H(x82Var, i6, h8cVar);
        x82Var.N(0);
        n9c.X(this.R, i, h8cVar);
        if (z) {
            i2 = l8c.Qg;
        } else {
            i2 = l8c.y8;
        }
        int u0 = l8c.u0(i2, h8cVar);
        c92 c92Var = this.Q;
        c92Var.O(u0, false);
        if (z) {
            i3 = l8c.Qg;
        } else {
            i3 = l8c.y8;
        }
        c92Var.O(l8c.u0(i3, h8cVar), true);
        if (z) {
            i4 = l8c.Sg;
        } else {
            i4 = l8c.A8;
        }
        c92Var.I(l8c.u0(i4, h8cVar));
        l8c.B1(l8c.u0(i, h8cVar), this.S);
        int i7 = this.d.i4;
        int childCount = x82Var.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = x82Var.getChildAt(i8);
            if (childAt instanceof yo8) {
                ((yo8) childAt).setUnderColor(i7);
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
        n92 n92Var;
        a52 a52Var = this.d;
        boolean z3 = a52Var.Z0;
        org.telegram.ui.ActionBar.e eVar2 = a52Var.n1;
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
                if (!yxa.t0) {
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
                        if (z || yxa.L0) {
                            CameraController.getInstance().initCamera(null);
                        }
                        z6 = CameraController.getInstance().isCameraInitied();
                        this.i1 = z6;
                    }
                }
                if ((z4 != z6 || z5 != this.j1) && (n92Var = this.V) != null) {
                    n92Var.f();
                }
                if (!a52Var.Z0 && a52Var.isShowing() && this.i1 && a52Var.f.b != 0 && !this.q0) {
                    R0();
                }
            }
        }
    }

    public final void l0() {
        vp9 N;
        float[] fArr;
        float f;
        float f2;
        float f3;
        if (!PhotoViewer.D0() || PhotoViewer.r0().r5 == null || !PhotoViewer.r0().r5.c0) {
            i92 i92Var = this.h0;
            if (i92Var != null) {
                i92Var.invalidateOutline();
            }
            x82 x82Var = this.T;
            vp9 N2 = x82Var.N(this.a1 - 1);
            if (N2 != null) {
                N2.a.invalidateOutline();
            }
            if ((!this.V.d || !this.i1 || this.o1 != this.p1) && (N = x82Var.N(0)) != null) {
                N.a.invalidateOutline();
            }
            i92 i92Var2 = this.h0;
            if (i92Var2 != null) {
                i92Var2.invalidate();
            }
            a52 a52Var = this.d;
            g92 g92Var = this.j0;
            if (g92Var != null) {
                ((ViewGroup.MarginLayoutParams) g92Var.getLayoutParams()).topMargin = cn.M(2.0f) + a52Var.W.c;
            }
            if (!this.i1) {
                return;
            }
            int childCount = x82Var.getChildCount();
            int i = 0;
            while (true) {
                fArr = this.m0;
                if (i >= childCount) {
                    break;
                }
                View childAt = x82Var.getChildAt(i);
                if (childAt instanceof so8) {
                    if (childAt.isAttachedToWindow()) {
                        float y = getY() + x82Var.getY() + childAt.getY();
                        float y2 = a52Var.d.getY() + y;
                        float x = (a52Var.d.getX() + (getX() + (x82Var.getX() + childAt.getX()))) - a52Var.W.b;
                        a52Var.S();
                        p00 p00Var = a52Var.i3;
                        if (p00Var.F > 0.0f) {
                            f = p00Var.E;
                        } else {
                            f = p00Var.u;
                        }
                        pe1 pe1Var = a52Var.J4;
                        if (pe1Var != null && pe1Var.g()) {
                            f = Math.max(f, a52Var.J4.e() + a52Var.J4.getY());
                        }
                        if (y < f) {
                            f2 = f - y;
                        } else {
                            f2 = 0.0f;
                        }
                        if (f2 != this.o0) {
                            this.o0 = f2;
                            i92 i92Var3 = this.h0;
                            if (i92Var3 != null) {
                                i92Var3.invalidateOutline();
                                this.h0.invalidate();
                            }
                        }
                        if (p00Var.H > 0.0f) {
                            f3 = p00Var.G;
                        } else {
                            f3 = p00Var.e;
                        }
                        pe1 pe1Var2 = a52Var.J4;
                        if (pe1Var2 != null) {
                            f3 -= pe1Var2.d() - cn.M(6.0f);
                        }
                        float measuredHeight = childAt.getMeasuredHeight() + this.b1.b;
                        if (y + measuredHeight > f3) {
                            this.p0 = Math.min(-cn.M(5.0f), y - f3) + measuredHeight;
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
                i92 i92Var4 = this.h0;
                if (i92Var4 != null) {
                    i92Var4.invalidateOutline();
                    this.h0.invalidate();
                }
            }
            fArr[0] = cn.M(-400.0f);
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
                if (!(obj instanceof a27)) {
                    break;
                }
                e0((a27) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean n0(a27 a27Var) {
        boolean z = this.L0;
        h8c h8cVar = this.c;
        a52 a52Var = this.d;
        if (!z && a27Var.b) {
            if (!a52Var.K()) {
                xyb.v(null, 2131749194, new d61(a52Var.B2, h8cVar), null);
                return true;
            }
        } else if (!this.M0 && !a27Var.b) {
            if (!a52Var.K()) {
                xyb.v(null, 2131749198, new d61(a52Var.B2, h8cVar), null);
                return true;
            }
        } else {
            return false;
        }
        return true;
    }

    public final void o0() {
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

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        if (this.n1 != i5) {
            this.n1 = i5;
            n92 n92Var = this.V;
            if (n92Var != null) {
                n92Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        l0();
    }

    public final void p0() {
        String M0 = xo6.M0(2131751077, null);
        c8 c8Var = this.w1;
        c8Var.setText(M0);
        c8Var.setAnimatedIcon(2131624152);
        this.d.t2.S(1);
        HashMap hashMap = V1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                ((a27) entry.getValue()).e();
            }
            hashMap.clear();
            W1.clear();
        }
        ArrayList arrayList = U1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                a27 a27Var = (a27) arrayList.get(i);
                new File(a27Var.I).delete();
                if (a27Var.h != null) {
                    new File(a27Var.h).delete();
                }
                if (a27Var.c != null) {
                    new File(a27Var.c).delete();
                }
            }
            arrayList.clear();
        }
        this.V.f();
        this.P.f();
    }

    public final void q0(boolean z) {
        boolean z2;
        i92 i92Var;
        if (!this.H0 && this.h0 != null) {
            int i = this.Z0;
            int[] iArr = this.u0;
            iArr[1] = i;
            iArr[2] = (i << 1) + this.b1.b;
            Runnable runnable = this.C0;
            if (runnable != null) {
                cn.r(runnable);
                this.C0 = null;
            }
            if (cn.B(l8c.u0(l8c.U6, this.c)) > 0.721d) {
                z2 = true;
            } else {
                z2 = false;
            }
            cn.m3(this.d, z2);
            TextView textView = this.E0;
            x82 x82Var = this.N;
            me meVar = this.y0;
            x82 x82Var2 = this.T;
            ImageView[] imageViewArr = this.k0;
            urd urdVar = this.A0;
            if (z) {
                this.L1 = this.h0.getTranslationY();
                this.s0 = true;
                if (x82Var2 != null) {
                    x82Var2.invalidate();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(meVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(urdVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(x82Var, property, 0.0f));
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
                animatorSet.setInterpolator(m93.f);
                animatorSet.addListener(new w82(this, (byte) 3));
                animatorSet.start();
            } else {
                this.K1 = false;
                setAlertKeepScreenOn(false);
                setCameraOpenProgress(0.0f);
                iArr[0] = 0;
                setCameraOpenProgress(0.0f);
                meVar.setAlpha(0.0f);
                meVar.setVisibility(8);
                urdVar.setAlpha(0.0f);
                urdVar.setTag(null);
                urdVar.setVisibility(8);
                x82Var.setAlpha(0.0f);
                textView.setAlpha(0.0f);
                x82Var.setVisibility(8);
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
                i92 i92Var2 = this.h0;
                if (i92Var2 != null) {
                    i92Var2.setFpsLimit(30);
                    this.h0.setSystemUiVisibility(1024);
                }
                if (x82Var2 != null) {
                    x82Var2.invalidate();
                }
            }
            i92 i92Var3 = this.h0;
            if (i92Var3 != null) {
                i92Var3.setImportantForAccessibility(0);
            }
            x82Var2.setImportantForAccessibility(0);
            if (!ol6.e(360928) && (i92Var = this.h0) != null) {
                i92Var.showTexture(false, z);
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
        if (!C0()) {
            if (this.a1 < 5) {
                return 1.0f;
            }
            return 0.85f;
        }
        ii5 ii5Var = this.d1.c;
        if (ii5Var.v >= 5) {
            f = 0.85f;
        } else {
            f = 1.0f;
        }
        if (ii5Var.w >= 5) {
            f2 = 0.85f;
        }
        return cn.V1(f, f2, ii5Var.G);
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
        int M = cn.M(2.0f);
        int M2 = cn.M(2.0f);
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
        a52 a52Var = this.d;
        a52Var.getClass();
        l00 l00Var = a52Var.b;
        float width = l00Var.getWidth();
        float height = l00Var.getHeight();
        float[] fArr = this.m0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.L1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h0.getLayoutParams();
        float textureHeight = this.h0.getTextureHeight(f2, f3) / this.h0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.K1;
        i92 i92Var = this.h0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            i92Var.getTextureView().setScaleX(f10);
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
            i92Var.getTextureView().setScaleX(1.0f);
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
                a27 a27Var = (a27) entry.getValue();
                a27Var.N = j;
                if (j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                a27Var.M = z;
                a27Var.R = false;
            }
        }
        O(getSelectedItemsCount());
        if (m0(false)) {
            Z0();
        }
    }

    @Override
    public void setTranslationY(float f) {
        a52 a52Var = this.d;
        if (a52Var.H == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            x82 x82Var = this.T;
            int childCount = x82Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = x82Var.getChildAt(i);
                if (childAt instanceof yo8) {
                    ((yo8) childAt).setMarkPulse(1.0f + f2);
                }
            }
        }
        super.setTranslationY(f);
        a52Var.d.invalidate();
        invalidate();
    }

    @Override
    public final void t() {
        l0();
        invalidate();
    }

    public final float t0(View view) {
        float f;
        a52 a52Var = this.d;
        p00 p00Var = a52Var.i3;
        if (p00Var.H > 0.0f) {
            f = p00Var.G;
        } else {
            f = p00Var.e;
        }
        return cn.V1(a52Var.d.getY() + f, a52Var.b.getHeight(), this.t0) - view.getY();
    }

    @Override
    public final void u() {
        l0();
        i92 i92Var = this.h0;
        if (i92Var != null) {
            i92Var.invalidateOutline();
            this.h0.invalidate();
        }
        invalidate();
    }

    public final float u0(View view) {
        float f;
        a52 a52Var = this.d;
        p00 p00Var = a52Var.i3;
        if (p00Var.F > 0.0f) {
            f = p00Var.E;
        } else {
            f = p00Var.u;
        }
        return cn.V1(a52Var.d.getY() + f, 0.0f, this.t0) - view.getY();
    }

    @Override
    public final boolean v(MotionEvent motionEvent) {
        int[] iArr;
        i92 i92Var;
        if (!this.s0) {
            if (this.q0 && motionEvent != null) {
                boolean z = this.V0;
                urd urdVar = this.A0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.T0;
                    urdVar.getHitRect(rect);
                    if (urdVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    x82 x82Var = this.N;
                    TextView textView = this.E0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.k0;
                    me meVar = this.y0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.R0 && motionEvent.getPointerCount() == 2 && !this.X0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (!this.S0) {
                                if (Math.abs(hypot - this.P0) >= cn.d1(false, 0.4f)) {
                                    this.P0 = hypot;
                                    this.S0 = true;
                                    return true;
                                }
                            } else if (this.h0 != null) {
                                this.P0 = hypot;
                                float M = this.Q0 + ((hypot - this.P0) / cn.M(100.0f));
                                this.Q0 = M;
                                if (M < 0.0f) {
                                    this.Q0 = 0.0f;
                                    f = 0.0f;
                                } else if (M > 1.0f) {
                                    this.Q0 = 1.0f;
                                } else {
                                    f = M;
                                }
                                urdVar.b(false, f);
                                this.d.d.invalidate();
                                this.h0.setZoom(this.Q0);
                                S0(true);
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f2 = y - this.U0;
                            if (this.W0) {
                                if (Math.abs(f2) > cn.d1(false, 0.4f)) {
                                    this.W0 = false;
                                    this.X0 = true;
                                    return true;
                                }
                            } else if (this.X0 && (i92Var = this.h0) != null) {
                                i92Var.setTranslationY(i92Var.getTranslationY() + f2);
                                this.U0 = y;
                                urdVar.setTag(null);
                                Runnable runnable = this.C0;
                                if (runnable != null) {
                                    cn.r(runnable);
                                    this.C0 = null;
                                }
                                if (meVar.getTag() == null) {
                                    meVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(meVar, property, 0.0f), ObjectAnimator.ofFloat(urdVar, property, 0.0f), ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 0.0f), ObjectAnimator.ofFloat(x82Var, property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(m93.f);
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
                            i92 i92Var2 = this.h0;
                            if (i92Var2 != null) {
                                if (Math.abs(i92Var2.getTranslationY()) > this.h0.getMeasuredHeight() / 6.0f) {
                                    q0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.h0, View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(meVar, property, 1.0f), ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(x82Var, property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.x0);
                                animatorSet2.start();
                                meVar.setTag(null);
                                return true;
                            }
                        } else {
                            i92 i92Var3 = this.h0;
                            if (i92Var3 != null && !this.S0) {
                                i92Var3.getLocationOnScreen(this.n0);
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

    public final yo8 w0(int i) {
        x82 x82Var = this.T;
        int childCount = x82Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = x82Var.getChildAt(i2);
            if (childAt.getTop() < x82Var.getMeasuredHeight() - this.d.h0() && (childAt instanceof yo8)) {
                yo8 yo8Var = (yo8) childAt;
                if (yo8Var.getImageView().getTag() != null && ((Integer) yo8Var.getImageView().getTag()).intValue() == i) {
                    return yo8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final void x() {
        j38.e().n(this, j38.u4);
        x35.a().c(this.u1);
        cn.r(this.t1);
        this.s1 = null;
    }

    public final a27 x0(int i) {
        if (i >= 0) {
            ArrayList arrayList = U1;
            int size = arrayList.size();
            if (i < size) {
                return (a27) arrayList.get(i);
            }
            int i2 = i - size;
            r25 r25Var = this.o1;
            if (r25Var != null) {
                u25[] u25VarArr = r25Var.e;
                if (i2 < u25VarArr.length) {
                    return Y1.B(u25VarArr[i2]);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean y() {
        if (this.s0) {
            return true;
        }
        if (this.q0) {
            q0(true);
            return true;
        }
        gi5 gi5Var = this.d1;
        if (gi5Var != null) {
            gi5Var.c();
        }
        A0(true);
        return false;
    }

    public final int y0(int i, int i2, int i3) {
        int s0;
        int i4;
        if (this.k1) {
            s0 = cn.M(400.0f);
        } else {
            n92 n92Var = this.V;
            int i5 = 1;
            int b = n92Var.b() - 1;
            if (this.K0 && !this.k1 && n92Var.e && !this.j1) {
                int i6 = n92Var.s;
                if (i6 <= i) {
                    i5 = 0;
                }
                b = i6 + i5;
            }
            s0 = (s0(i) + i2) * ((int) Math.ceil(b / i));
        }
        boolean z = this.r;
        a52 a52Var = this.d;
        if (z) {
            i4 = 0;
        } else {
            i4 = a52Var.W.c;
        }
        return Math.max(0, (((i3 - i4) - this.f) - (cn.M(6.0f) + a52Var.N0())) - s0);
    }

    @Override
    public final void z(int i) {
        boolean z;
        if (i != 0 && i != 2) {
            z = true;
        } else {
            z = false;
        }
        A0(z);
    }
}
