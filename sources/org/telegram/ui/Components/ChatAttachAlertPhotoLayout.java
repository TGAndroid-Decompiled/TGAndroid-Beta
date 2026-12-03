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
public class ChatAttachAlertPhotoLayout extends l22 implements as7 {
    public static boolean J1;
    public static final ArrayList K1 = new ArrayList();
    public static final HashMap L1 = new HashMap();
    public static final ArrayList M1 = new ArrayList();
    public static int N1 = -1;
    public static final yw4 O1 = new yw4((byte) 0);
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
    public final t62 K;
    public boolean K0;
    public final ms L;
    public boolean L0;
    public final i72 M;
    public float M0;
    public final y62 N;
    public float N0;
    public final TextView O;
    public boolean O0;
    public final Drawable P;
    public boolean P0;
    public final t62 Q;
    public final Rect Q0;
    public final yr0 R;
    public float R0;
    public final i72 S;
    public boolean S0;
    public final f54 T;
    public boolean T0;
    public final td9 U;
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
    public d72 e0;
    public int e1;
    public final e72 f0;
    public cw4 f1;
    public final b72 g0;
    public cw4 g1;
    public final ImageView[] h0;
    public ArrayList h1;
    public boolean i0;
    public fx4 i1;
    public final float[] j0;
    public fx4 j1;
    public final int[] k0;
    public final g62 k1;
    public float l0;
    public final f72 l1;
    public float m0;
    public boolean m1;
    public boolean n0;
    public final a8 n1;
    public boolean o0;
    public final a8 o1;
    public boolean p0;
    public final a8 p1;
    public float q0;
    public final a8 q1;
    public final int[] r0;
    public final a8 r1;
    public int s0;
    public final v97 s1;
    public q62 t0;
    public final boolean t1;
    public final DecelerateInterpolator u0;
    public final co u1;
    public final hd v0;
    public boolean v1;
    public final ShutterButton w0;
    public final w62 w1;
    public final iad x0;
    public final jh x1;
    public AnimatorSet y0;
    public ms6 y1;
    public Runnable z0;
    public final g62 z1;

    public ChatAttachAlertPhotoLayout(x22 x22Var, Context context, boolean z, boolean z2, stb stbVar) {
        super(x22Var, stbVar, context);
        boolean z3;
        this.h0 = new ImageView[2];
        this.j0 = new float[2];
        this.k0 = new int[2];
        this.r0 = new int[5];
        this.u0 = new DecelerateInterpolator(1.5f);
        this.A0 = null;
        this.Q0 = new Rect();
        int M = pl.M(80.0f);
        this.W0 = M;
        this.X0 = M;
        this.Y0 = (byte) 3;
        this.k1 = new g62(this, (byte) 4);
        f72 f72Var = new f72(this);
        this.l1 = f72Var;
        this.m1 = true;
        this.u1 = new co((int[]) null);
        this.w1 = new w62(this);
        this.z1 = new g62(this, (byte) 5);
        this.t1 = z;
        this.J = z2;
        ArrayList arrayList = jx4.a().c;
        if (!arrayList.contains(f72Var)) {
            arrayList.add(f72Var);
        }
        es7.e().b(this, es7.o4);
        uy uyVar = x22Var.b;
        x22 x22Var2 = this.d;
        if (x22Var2.Z1 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.v1 = z3;
        y62 y62Var = new y62(this, context, x22Var2.g2.w(), stbVar, (byte) 0);
        this.N = y62Var;
        y62Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = wtb.j5;
        uub.X(textView, i, stbVar);
        textView.setText(qf6.M0(2131752195, null));
        textView.setTypeface(pl.o());
        Drawable e = a10.e(context, 2131231259);
        this.P = e;
        uub.x(this, e, i, stbVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, pl.M(10.0f), 0);
        y62Var.addView(textView, sye.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.E(true);
        j0(false);
        v97 v97Var = new v97(context, 2131624141, qf6.M0(2131752533, null), 2131624140, qf6.M0(2131752532, null), stbVar);
        this.s1 = v97Var;
        v97Var.a(!this.d.h1, false);
        this.r1 = this.d.q2.e(7, 2131232428, qf6.M0(2131753942, null));
        this.d.q2.a(5);
        this.d.q2.e(4, 2131232273, qf6.M0(2131747510, null));
        this.o1 = this.d.q2.e(1, 2131232140, qf6.M0(2131745297, null));
        this.d.q2.e(0, 2131232419, qf6.M0(2131745296, null));
        this.d.q2.a(6);
        this.n1 = this.d.q2.e(3, 2131232384, qf6.M0(2131751111, null));
        this.p1 = this.d.q2.e(2, 2131231872, qf6.M0(2131745333, null));
        r7 r7Var = this.d.q2;
        r7Var.q();
        v97Var.setMinimumWidth(pl.M(196.0f));
        v97Var.setTag(8);
        r7Var.b.addView(v97Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) v97Var.getLayoutParams();
        if (qf6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = pl.M(48.0f);
        v97Var.setLayoutParams(layoutParams);
        v97Var.setOnClickListener(new s6(r7Var, (byte) 3));
        this.q1 = this.d.q2.e(9, 2131231816, qf6.M0(2131747444, null));
        this.d.q2.setFitSubItems(true);
        t62 t62Var = new t62(this, context, stbVar, (byte) 1);
        this.Q = t62Var;
        t62Var.setFastScrollEnabled(1);
        t62Var.setFastScrollVisible(true);
        t62Var.getFastScroll().setAlpha(0.0f);
        t62Var.getFastScroll().a = false;
        t62Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        t62Var.getFastScroll().setClipToOutline(true);
        t62Var.getFastScroll().i0 = this.d.N0();
        i72 i72Var = new i72(this, context, z2);
        this.S = i72Var;
        t62Var.setAdapter(i72Var);
        gd9 b = t62Var.getRecycledViewPool().b(0);
        b.b = (byte) 64;
        ArrayList arrayList2 = b.a;
        while (arrayList2.size() > 64) {
            en4.v(1, arrayList2);
        }
        this.Q.i(new g72(this));
        t62 t62Var2 = this.Q;
        e72 e72Var = new e72(this, t62Var2);
        this.f0 = e72Var;
        t62Var2.i(e72Var);
        i72 i72Var2 = this.S;
        for (int i2 = 0; i2 < 8; i2++) {
            i72Var2.h.add(i72Var2.L());
        }
        i72Var2.getClass();
        this.Q.setClipToPadding(false);
        this.Q.setItemAnimator(null);
        this.Q.setLayoutAnimation(null);
        this.Q.setVerticalScrollBarEnabled(false);
        uub.H(this.Q, wtb.A5, stbVar);
        addView(this.Q, sye.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.Q.setOnScrollListener(new z62(this, (byte) 0));
        yr0 yr0Var = new yr0(this, this.W0, (byte) 2);
        this.R = yr0Var;
        yr0Var.O = new bs1(this, (byte) 2);
        this.Q.setLayoutManager(yr0Var);
        t62 t62Var3 = this.Q;
        jh jhVar = new jh(this, z2, stbVar, (byte) 5);
        this.x1 = jhVar;
        t62Var3.setOnItemClickListener(jhVar);
        this.Q.setOnItemLongClickListener(new h62(this, (byte) 2));
        td9 td9Var = new td9(new if9(this, (byte) 18));
        this.U = td9Var;
        this.Q.F.add(td9Var);
        setBlur3Capture(this.Q);
        this.n = true;
        f54 f54Var = new f54(context, stbVar);
        this.T = f54Var;
        f54Var.setText(qf6.M0(2131747898, null));
        f54Var.setOnTouchListener(null);
        f54Var.setTextSize(16);
        addView(f54Var, sye.c(-2.0f, -1));
        if (this.m1) {
            f54Var.b();
        } else {
            f54Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        b72 b72Var = new b72(context, paint);
        this.g0 = b72Var;
        pl.V3(b72Var, false, 1.0f, true, false);
        b72Var.setBackgroundResource(2131232798);
        b72Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        b72Var.setTextSize(1, 15.0f);
        b72Var.setTypeface(pl.o());
        b72Var.setAlpha(0.0f);
        b72Var.setTextColor(-1);
        b72Var.setPadding(pl.M(24.0f), pl.M(5.0f), pl.M(10.0f), pl.M(5.0f));
        uyVar.addView(b72Var, sye.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        hd hdVar = new hd((byte) 11, context, this);
        this.v0 = hdVar;
        hdVar.setVisibility(8);
        hdVar.setAlpha(0.0f);
        uyVar.addView(hdVar, sye.e(-1, 126, 83));
        TextView textView2 = new TextView(context);
        this.B0 = textView2;
        textView2.setBackgroundResource(2131232556);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(pl.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 2131232554, 0);
        textView2.setCompoundDrawablePadding(pl.M(4.0f));
        textView2.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        uyVar.addView(textView2, sye.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                d72 d72Var;
                d72 d72Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.i0 && (d72Var = chatAttachAlertPhotoLayout.e0) != null && d72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, 0.0f, pl.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, property, -pl.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(k63.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view, imageView));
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
                        if (!chatAttachAlertPhotoLayout.E0 && (d72Var2 = chatAttachAlertPhotoLayout.e0) != null && d72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new s62(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        iad iadVar = new iad(context);
        this.x0 = iadVar;
        iadVar.setVisibility(8);
        iadVar.setAlpha(0.0f);
        uyVar.addView(iadVar, sye.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        iadVar.setDelegate(new h62(this, (byte) 3));
        ?? view = new View(context);
        view.b = new DecelerateInterpolator();
        view.x = new ppa((Object) view, (byte) 1);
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
        view.f = iqa.a;
        this.w0 = view;
        hdVar.addView((View) view, sye.e(84, 84, 17));
        view.setDelegate(new r62(this, stbVar, uyVar));
        view.setFocusable(true);
        view.setContentDescription(qf6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hdVar.addView(imageView, sye.e(48, 48, 21));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                d72 d72Var;
                d72 d72Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.i0 && (d72Var = chatAttachAlertPhotoLayout.e0) != null && d72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, pl.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -pl.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(k63.f);
                                animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view2, imageView2));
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
                        if (!chatAttachAlertPhotoLayout.E0 && (d72Var2 = chatAttachAlertPhotoLayout.e0) != null && d72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new s62(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setContentDescription(qf6.M0(2131754747, null));
        int i3 = 0;
        for (int i4 = 2; i3 < i4; i4 = 2) {
            this.h0[i3] = new ImageView(context);
            this.h0[i3].setScaleType(ImageView.ScaleType.CENTER);
            this.h0[i3].setVisibility(4);
            this.v0.addView(this.h0[i3], sye.e(48, 48, 51));
            this.h0[i3].setOnClickListener(new View.OnClickListener(this) {
                public final ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    d72 d72Var;
                    d72 d72Var2;
                    byte b2 = r2;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    switch (b2) {
                        case 0:
                            boolean z4 = ChatAttachAlertPhotoLayout.J1;
                            if (!chatAttachAlertPhotoLayout.i0 && (d72Var = chatAttachAlertPhotoLayout.e0) != null && d72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, pl.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -pl.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(k63.f);
                                    animatorSet.addListener(new i8(chatAttachAlertPhotoLayout, view2, imageView2));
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
                            if (!chatAttachAlertPhotoLayout.E0 && (d72Var2 = chatAttachAlertPhotoLayout.e0) != null && d72Var2.isInited()) {
                                chatAttachAlertPhotoLayout.o0 = false;
                                chatAttachAlertPhotoLayout.e0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new s62(chatAttachAlertPhotoLayout, (byte) 0));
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
        textView3.setText(qf6.M0(2131743906, null));
        textView3.setShadowLayer(pl.M(3.33333f), 0.0f, pl.M(0.666f), 1275068416);
        textView3.setPadding(pl.M(6.0f), 0, pl.M(6.0f), 0);
        this.v0.addView(textView3, sye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        t62 t62Var4 = new t62(this, context, stbVar, (byte) 0);
        this.K = t62Var4;
        t62Var4.setVerticalScrollBarEnabled(true);
        i72 i72Var3 = new i72(this, context, false);
        this.M = i72Var3;
        t62Var4.setAdapter(i72Var3);
        for (int i5 = 0; i5 < 8; i5++) {
            i72Var3.h.add(i72Var3.L());
        }
        t62Var4.setClipToPadding(false);
        t62Var4.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        t62Var4.setItemAnimator(null);
        t62Var4.setLayoutAnimation(null);
        t62Var4.setOverScrollMode(2);
        t62Var4.setVisibility(4);
        t62Var4.setAlpha(0.0f);
        uyVar.addView(t62Var4, sye.c(80.0f, -1));
        ms msVar = new ms((byte) 3, 0, false);
        this.L = msVar;
        t62Var4.setLayoutManager(msVar);
        t62Var4.setOnItemClickListener(new m5((byte) 2));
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
                imageView.setContentDescription(qf6.M0(2131754909, null));
                return;
            case 1:
                imageView.setImageResource(2131231199);
                imageView.setContentDescription(qf6.M0(2131754910, null));
                return;
            case 2:
                imageView.setImageResource(2131231198);
                imageView.setContentDescription(qf6.M0(2131754911, null));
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
                if (entry.getValue() instanceof ms6) {
                    ms6 ms6Var = (ms6) entry.getValue();
                    if (ms6Var.d() && ms6Var.i()) {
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
            if (obj instanceof ms6) {
                charSequence = ((ms6) obj).a;
            } else if (obj instanceof qs6) {
                charSequence = ((qs6) obj).I;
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
                if ((entry.getValue() instanceof ms6) && ((ms6) entry.getValue()).d()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static void x0() {
        if (jx4.a().d == null) {
            MediaController.R();
        }
    }

    @Override
    public final void A() {
        d72 d72Var = this.e0;
        if (d72Var != null) {
            d72Var.setVisibility(8);
        }
        for (Map.Entry entry : L1.entrySet()) {
            if (entry.getValue() instanceof ms6) {
                ((ms6) entry.getValue()).getClass();
            }
        }
        this.S.f();
    }

    public final void A0(boolean z) {
        d72 d72Var;
        d72 d72Var2 = this.e0;
        if (d72Var2 != null && this.d0 == null) {
            x22 x22Var = this.d;
            if (!x22Var.N) {
                d72Var2.initTexture();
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
                t62 t62Var = this.K;
                if (isEmpty) {
                    textView2.setVisibility(4);
                    t62Var.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    t62Var.setVisibility(0);
                }
                if (x22Var.j0().w && isFocusable()) {
                    x22Var.j0().l();
                }
                iad iadVar = this.x0;
                iadVar.setVisibility(0);
                iadVar.setAlpha(0.0f);
                hd hdVar = this.v0;
                hdVar.setVisibility(0);
                hdVar.setTag(null);
                int[] iArr = this.r0;
                iArr[0] = 0;
                int i2 = this.W0;
                iArr[1] = i2;
                iArr[2] = pl.M(2.0f) + (i2 << 1);
                this.C1 = 0.0f;
                this.B1 = true;
                d72 d72Var3 = this.e0;
                if (d72Var3 != null) {
                    d72Var3.setFpsLimit(-1);
                }
                x22Var.j(this);
                pl.k3(x22Var, false);
                setAlertKeepScreenOn(true);
                t62 t62Var2 = this.Q;
                ImageView[] imageViewArr = this.h0;
                if (z) {
                    setCameraOpenProgress(0.0f);
                    this.p0 = true;
                    if (t62Var2 != null) {
                        t62Var2.invalidate();
                    }
                    this.u1.d();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(hdVar, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(t62Var, property, 1.0f));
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
                    animatorSet.setInterpolator(k63.f);
                    animatorSet.addListener(new s62(this, (byte) 2));
                    animatorSet.start();
                } else {
                    setCameraOpenProgress(1.0f);
                    hdVar.setAlpha(1.0f);
                    textView2.setAlpha(1.0f);
                    t62Var.setAlpha(1.0f);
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
                    x22Var.d3.b0();
                    d72 d72Var4 = this.e0;
                    if (d72Var4 != null) {
                        d72Var4.setSystemUiVisibility(1028);
                    }
                }
                this.n0 = true;
                e72 e72Var = this.f0;
                if (e72Var != null) {
                    e72Var.e = -1;
                }
                d72 d72Var5 = this.e0;
                if (d72Var5 != null) {
                    d72Var5.setImportantForAccessibility(2);
                }
                t62Var2.setImportantForAccessibility(4);
                t62Var2.invalidate();
                if (!hc6.e(360928) && (d72Var = this.e0) != null && d72Var.isInited()) {
                    this.e0.showTexture(true, z);
                }
            }
        }
    }

    @Override
    public final void B() {
        boolean z;
        this.c0 = true;
        if (!(this.d.I1 instanceof q72) && !this.n0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            t62 t62Var = this.Q;
            int childCount = t62Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                } else if (t62Var.getChildAt(i) instanceof xc8) {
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
        ViewPropertyAnimator withEndAction = this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(k63.j).withEndAction(new g62(this, (byte) 0));
        this.H1 = withEndAction;
        withEndAction.start();
        if (z) {
            d72 d72Var = this.e0;
            v0(true);
            if (d72Var != null) {
                d72Var.setVisibility(4);
                return;
            }
            return;
        }
        D0();
    }

    public final void B0() {
        if (mka.u0) {
            A0(true);
            return;
        }
        x22 x22Var = this.d;
        r22 r22Var = x22Var.d3;
        if (r22Var != null) {
            r22Var.t0(0, false, true, 0, 0, 0L, x22Var.w0(), false, 0L);
        }
    }

    @Override
    public final void C(float f) {
        d72 d72Var = this.e0;
        if (d72Var != null) {
            d72Var.setAlpha(f);
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i != 0 && this.e0.getVisibility() != 0) {
                this.e0.setVisibility(0);
            } else if (i == 0 && this.e0.getVisibility() != 4) {
                this.e0.setVisibility(4);
            }
        }
    }

    public final void C0(ms6 ms6Var, boolean z, boolean z2) {
        int i;
        cw1 cw1Var;
        cw1 cw1Var2;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2 = K1;
        x22 x22Var = this.d;
        if (ms6Var != null) {
            int i3 = ms6Var.C;
            arrayList2.add(ms6Var);
            L1.put(Integer.valueOf(i3), ms6Var);
            M1.add(Integer.valueOf(i3));
            x22Var.m1(0);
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
            org.telegram.ui.ActionBar.e eVar = x22Var.k1;
            org.telegram.ui.ActionBar.e eVar2 = x22Var.k1;
            if (eVar == null) {
                eVar = LaunchActivity.Q();
            }
            if (eVar != null) {
                PhotoViewer.r0().T1(eVar.getParentActivity(), null, this.c);
                PhotoViewer.r0().U1(x22Var);
                PhotoViewer r0 = PhotoViewer.r0();
                int i4 = x22Var.W2;
                boolean z3 = x22Var.X2;
                r0.h = i4;
                r0.n = z3;
                if (x22Var.G0 && x22Var.H0) {
                    cw1Var = (cw1) eVar2;
                    i = 11;
                } else {
                    if (x22Var.Z1 != 0) {
                        i = 1;
                    } else if (eVar2 instanceof cw1) {
                        cw1Var = (cw1) eVar2;
                        i = 2;
                    } else {
                        i = 5;
                    }
                    cw1Var = null;
                }
                boolean z4 = x22Var.I0;
                if (z4) {
                    i = 13;
                    cw1Var2 = null;
                } else {
                    cw1Var2 = cw1Var;
                }
                int i5 = i;
                if (x22Var.Z1 == 0 && !z4) {
                    List<Object> allPhotosArray = getAllPhotosArray();
                    i2 = arrayList2.size() - 1;
                    arrayList = allPhotosArray;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(ms6Var);
                    i2 = 0;
                    arrayList = arrayList3;
                }
                List<Object> list = arrayList;
                sr5 sr5Var = x22Var.R0;
                if (sr5Var != null && ms6Var != null) {
                    sr5Var.e = ms6Var.b;
                }
                PhotoViewer.r0().o1(list, i2, i5, false, new u62(this, z), cw1Var2);
                PhotoViewer.r0().G1(x22Var.R0);
                if (x22Var.H0) {
                    PhotoViewer.r0().V(null, null, false, x22Var.K0);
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
            ve4.g(e, true);
        }
    }

    public final void E0() {
        if (this.d.W0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.h0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(k63.f).start();
        }
        ViewPropertyAnimator duration = this.D0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        k63 k63Var = k63.f;
        duration.setInterpolator(k63Var).start();
        this.C0.animate().alpha(1.0f).setDuration(150L).setInterpolator(k63Var).start();
        pl.T3(this.g0, false);
        pl.r(this.t0);
        this.t0 = null;
        pl.M3(pl.X(getContext()));
    }

    public final void F0() {
        try {
            j0(false);
            if (this.e0 != null) {
                CameraController.getInstance().startPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            ve4.g(e, true);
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
        d72 d72Var = this.e0;
        if (d72Var != null) {
            d72Var.invalidateOutline();
            this.e0.invalidate();
        }
    }

    public final void I0(int i, final boolean z) {
        PhotoViewer r0 = PhotoViewer.r0();
        if (i == -1) {
            i = r0.O4;
        }
        AbstractList abstractList = r0.g7;
        if (abstractList != null && !abstractList.isEmpty() && i < abstractList.size() && (abstractList.get(i) instanceof ms6) && ((ms6) abstractList.get(i)).M) {
            final ms6 ms6Var = (ms6) abstractList.get(i);
            this.Q.N(new mv2() {
                @Override
                public final void accept(Object obj) {
                    View view = (View) obj;
                    boolean z2 = ChatAttachAlertPhotoLayout.J1;
                    if (view instanceof dd8) {
                        dd8 dd8Var = (dd8) view;
                        if (dd8Var.getPhotoEntry() == ms6Var) {
                            dd8Var.d(z, Float.valueOf(250.0f));
                            long starsPrice = ChatAttachAlertPhotoLayout.this.getStarsPrice();
                            boolean z3 = true;
                            if (ChatAttachAlertPhotoLayout.L1.size() <= 1) {
                                z3 = false;
                            }
                            dd8Var.g(starsPrice, z3);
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
        x22 x22Var = this.d;
        if (i == 8) {
            x22Var.T0(!x22Var.h1, true);
            this.s1.a(!x22Var.h1, true);
            bra braVar = x22Var.h2;
            if (braVar != null) {
                braVar.v(true);
            }
            r7 r7Var = x22Var.q2;
            if (r7Var != null) {
                r7Var.p();
            }
        } else if ((i == 0 || i == 1) && x22Var.W2 > 0 && M1.size() > 1 && (h0 = x22Var.h0()) != null && !oe2.N(h0) && h0.slowmode_enabled) {
            rj.L(getContext(), qf6.M0(2131745022, null), qf6.M0(2131745014, null), null, null, this.c).o();
        } else {
            stb stbVar = this.c;
            HashMap hashMap = L1;
            if (i == 0) {
                u87 u87Var = x22Var.L2;
                org.telegram.ui.ActionBar.e eVar = x22Var.k1;
                if (u87Var == null && (eVar instanceof cw1) && ((cw1) eVar).W7()) {
                    rj.I(getContext(), ((cw1) eVar).a(), new h62(this, (byte) 0), stbVar);
                } else {
                    rj.X(x22Var.N2, x22Var.k0(), x22Var.f0() + hashMap.size(), new qic(this) {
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
                                    x22 x22Var2 = chatAttachAlertPhotoLayout.d;
                                    x22Var2.B();
                                    x22Var2.d3.t0(7, false, true, 0, 0, 0L, x22Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.J1;
                                    x22 x22Var3 = chatAttachAlertPhotoLayout.d;
                                    x22Var3.B();
                                    x22Var3.d3.t0(4, true, true, 0, 0, 0L, x22Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else if (i == 1) {
                u87 u87Var2 = x22Var.L2;
                org.telegram.ui.ActionBar.e eVar2 = x22Var.k1;
                if (u87Var2 == null && (eVar2 instanceof cw1) && ((cw1) eVar2).W7()) {
                    rj.I(getContext(), ((cw1) eVar2).a(), new h62(this, (byte) 1), stbVar);
                } else {
                    rj.X(x22Var.N2, x22Var.k0(), x22Var.f0() + hashMap.size(), new qic(this) {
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
                                    x22 x22Var2 = chatAttachAlertPhotoLayout.d;
                                    x22Var2.B();
                                    x22Var2.d3.t0(7, false, true, 0, 0, 0L, x22Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.J1;
                                    x22 x22Var3 = chatAttachAlertPhotoLayout.d;
                                    x22Var3.B();
                                    x22Var3.d3.t0(4, true, true, 0, 0, 0L, x22Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else {
                i72 i72Var = this.S;
                t62 t62Var = this.Q;
                if (i == 3) {
                    q72 q72Var = x22Var.w1;
                    if (q72Var != null) {
                        q72Var.g0();
                    }
                    Iterator it = hashMap.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((ms6) ((Map.Entry) it.next()).getValue()).M) {
                                z2 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                    final boolean z4 = !z2;
                    pl.f3(new Runnable(this) {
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
                                    x22 x22Var2 = chatAttachAlertPhotoLayout.d;
                                    a8 a8Var = chatAttachAlertPhotoLayout.n1;
                                    if (z5) {
                                        i2 = 2131751387;
                                    } else {
                                        i2 = 2131751111;
                                    }
                                    a8Var.setText(qf6.M0(i2, null));
                                    if (z5) {
                                        a8Var.setIcon(2131232385);
                                        x22Var2.q2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            x22Var2.q2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    a8Var.setAnimatedIcon(2131624134);
                                    x22Var2.q2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        x22Var2.q2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.J1;
                                    a8 a8Var2 = chatAttachAlertPhotoLayout.p1;
                                    if (z5) {
                                        i3 = 2131745332;
                                    } else {
                                        i3 = 2131745333;
                                    }
                                    a8Var2.setText(qf6.M0(i3, null));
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
                        if (entry.getValue() instanceof ms6) {
                            ms6 ms6Var = (ms6) entry.getValue();
                            ms6Var.M = z4;
                            ms6Var.R = false;
                            arrayList.add(Integer.valueOf(ms6Var.C));
                        }
                    }
                    t62Var.N(new k62((byte) 0, arrayList, z4));
                    if (x22Var.H1 != this) {
                        i72Var.f();
                    }
                    q72 q72Var2 = x22Var.w1;
                    if (q72Var2 != null) {
                        q72Var2.M.invalidate();
                    }
                } else if (i == 2) {
                    q72 q72Var3 = x22Var.w1;
                    if (q72Var3 != null) {
                        q72Var3.g0();
                    }
                    Iterator it2 = hashMap.entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((ms6) ((Map.Entry) it2.next()).getValue()).c()) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    final boolean z5 = !z;
                    pl.f3(new Runnable(this) {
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
                                    x22 x22Var2 = chatAttachAlertPhotoLayout.d;
                                    a8 a8Var = chatAttachAlertPhotoLayout.n1;
                                    if (z52) {
                                        i2 = 2131751387;
                                    } else {
                                        i2 = 2131751111;
                                    }
                                    a8Var.setText(qf6.M0(i2, null));
                                    if (z52) {
                                        a8Var.setIcon(2131232385);
                                        x22Var2.q2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            x22Var2.q2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    a8Var.setAnimatedIcon(2131624134);
                                    x22Var2.q2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        x22Var2.q2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.J1;
                                    a8 a8Var2 = chatAttachAlertPhotoLayout.p1;
                                    if (z52) {
                                        i3 = 2131745332;
                                    } else {
                                        i3 = 2131745333;
                                    }
                                    a8Var2.setText(qf6.M0(i3, null));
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
                        if (entry2.getValue() instanceof ms6) {
                            ms6 ms6Var2 = (ms6) entry2.getValue();
                            ms6Var2.z = Boolean.valueOf(z5);
                            ms6Var2.R = false;
                            arrayList2.add(Integer.valueOf(ms6Var2.C));
                        }
                    }
                    t62Var.N(new k62((byte) 1, arrayList2, z5));
                    if (x22Var.H1 != this) {
                        i72Var.f();
                    }
                    q72 q72Var4 = x22Var.w1;
                    if (q72Var4 != null) {
                        q72Var4.M.invalidate();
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
                            byte b = x22Var.Z1;
                            org.telegram.ui.ActionBar.e eVar3 = x22Var.k1;
                            if (b != 0) {
                                eVar3.startActivityForResult(createChooser, 14);
                            } else {
                                eVar3.startActivityForResult(createChooser, 1);
                            }
                        } else {
                            Intent intent3 = new Intent("android.intent.action.PICK");
                            intent3.setType("image/*");
                            byte b2 = x22Var.Z1;
                            org.telegram.ui.ActionBar.e eVar4 = x22Var.k1;
                            if (b2 != 0) {
                                eVar4.startActivityForResult(intent3, 14);
                            } else {
                                eVar4.startActivityForResult(intent3, 1);
                            }
                        }
                        x22Var.W(true);
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                } else if (i == 7) {
                    if (x22Var.H1 == x22Var.w1) {
                        z3 = false;
                    }
                    x22Var.s1(z3);
                } else if (i == 9) {
                    f5b.k1(getContext(), getStarsPrice(), true, new defpackage.c(this, (byte) 28), this.c);
                } else if (i >= 10) {
                    cw4 cw4Var = (cw4) this.h1.get(i - 10);
                    this.f1 = cw4Var;
                    cw4 cw4Var2 = this.g1;
                    TextView textView = this.O;
                    if (cw4Var == cw4Var2) {
                        textView.setText(qf6.M0(2131752195, null));
                    } else {
                        textView.setText(cw4Var.c);
                    }
                    x22Var.E(true);
                    i72Var.f();
                    this.M.f();
                    this.R.g1(0, -(t62Var.getPaddingTop() - getTopScrollOffset()));
                }
            }
        }
    }

    public final boolean J0() {
        if (!this.K0) {
            x22 x22Var = this.d;
            if (!x22Var.G0) {
                if (!(x22Var.k1 instanceof cw1) && !x22Var.c2 && x22Var.Z1 != 2) {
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
        x22 x22Var = this.d;
        if (x22Var != null && (x22Var.k1 instanceof cw1)) {
            z = true;
        } else {
            z = false;
        }
        j0(z);
    }

    public final void K0(oc0 oc0Var, TLRPC.VideoSize videoSize, long j) {
        boolean z;
        x22 x22Var = this.d;
        mc0 mc0Var = new mc0(x22Var.V0, x22Var.R0);
        sr5 sr5Var = x22Var.R0;
        if (sr5Var != null && sr5Var.c == 2) {
            z = false;
        } else {
            z = true;
        }
        mc0Var.R = z;
        x22Var.k1.presentFragment(mc0Var);
        if (oc0Var != null) {
            mc0Var.q0(oc0Var);
        }
        if (videoSize != null) {
            mc0Var.r0(videoSize);
        }
        if (j != 0) {
            mc0Var.p0(j);
        }
        mc0Var.J = new g11(this, mc0Var, (byte) 25);
    }

    @Override
    public final void L() {
        ShutterButton shutterButton = this.w0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.c1;
        d72 d72Var = this.e0;
        iqa iqaVar = iqa.a;
        iqa iqaVar2 = iqa.b;
        if (!z) {
            if (d72Var != null && shutterButton.getState() == iqaVar2) {
                E0();
                CameraController.getInstance().stopVideoRecording(this.e0.getCameraSession(), false);
                shutterButton.a(iqaVar);
            }
            if (this.n0) {
                p0(false);
            }
            v0(true);
            return;
        }
        if (d72Var != null && shutterButton.getState() == iqaVar2) {
            shutterButton.a(iqaVar);
        }
        this.c1 = false;
    }

    public final void L0() {
        boolean z;
        boolean z2;
        float f;
        x22 x22Var = this.d;
        if (!x22Var.g3 && this.H0 && CameraView.isCameraAllowed()) {
            if (this.e0 == null) {
                boolean z3 = !hc6.e(360928);
                Context context = getContext();
                Boolean bool = this.A0;
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    z = x22Var.Y2;
                }
                d72 d72Var = new d72(this, context, z, z3);
                this.e0 = d72Var;
                org.telegram.ui.ActionBar.e eVar = x22Var.k1;
                if ((eVar instanceof cw1) && ((cw1) eVar).y()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                d72Var.setRecordFile(pl.t0(z2));
                this.e0.setFocusable(true);
                this.e0.setFpsLimit(30);
                this.e0.setOutlineProvider(new bm0(this, (byte) 4));
                this.e0.setClipToOutline(true);
                this.e0.setContentDescription(qf6.M0(2131754847, null));
                uy uyVar = x22Var.b;
                int i = this.W0;
                uyVar.addView(this.e0, uyVar.indexOfChild(x22Var.d) + 1, new FrameLayout.LayoutParams(i, i));
                this.e0.setDelegate(new x62(this));
                d72 d72Var2 = this.e0;
                if (this.H0) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                d72Var2.setAlpha(f);
                this.e0.setEnabled(this.H0);
                if (this.c0) {
                    this.e0.setVisibility(8);
                }
                if (!this.n0) {
                    k0();
                }
                t62 t62Var = this.Q;
                if (t62Var != null) {
                    t62Var.invalidate();
                }
                invalidate();
            }
            iad iadVar = this.x0;
            if (iadVar != null) {
                iadVar.b(false, 0.0f);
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
        iad iadVar = this.x0;
        if (iadVar.getTag() != null && z) {
            Runnable runnable = this.z0;
            if (runnable != null) {
                pl.r(runnable);
            }
            g62 g62Var = new g62(this, (byte) 1);
            this.z0 = g62Var;
            pl.f3(g62Var, 2000L);
        } else if (iadVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.y0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            iadVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.y0 = animatorSet2;
            animatorSet2.setDuration(180L);
            AnimatorSet animatorSet3 = this.y0;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(iadVar, View.ALPHA, f));
            this.y0.addListener(new s62(this, (byte) 1));
            this.y0.start();
            if (z) {
                g62 g62Var2 = new g62(this, (byte) 2);
                this.z0 = g62Var2;
                pl.f3(g62Var2, 2000L);
            }
        }
    }

    @Override
    public final void N(int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.N(int, int):void");
    }

    public final void N0() {
        List list;
        y62 y62Var = this.N;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = y62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.H0) {
            if (this.i1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean J0 = J0();
                fx4 fx4Var = this.i1;
                if (J0) {
                    list = fx4Var.h;
                } else {
                    list = fx4Var.i;
                }
            }
            ArrayList arrayList = new ArrayList(list);
            this.h1 = arrayList;
            Collections.sort(arrayList, new i01(list, (byte) 2));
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
                cw4 cw4Var = (cw4) this.h1.get(i);
                tc tcVar = new tc(getContext(), O1.a(cw4Var.d), cw4Var.c, cw4Var.e.length, this.c);
                y62Var.getPopupLayout().addView(tcVar);
                tcVar.setOnClickListener(new w0(this, i + 10, (byte) 4));
            }
        }
        this.d.E(true);
    }

    @Override
    public final void O() {
        x22 x22Var = this.d;
        if (x22Var.isShowing() && !x22Var.N && !PhotoViewer.r0().V0()) {
            j0(false);
        }
    }

    public final void O0() {
        t62 t62Var = this.Q;
        if (t62Var != null) {
            for (int i = 0; i < t62Var.getChildCount(); i++) {
                View childAt = t62Var.getChildAt(i);
                if (childAt instanceof dd8) {
                    ((dd8) childAt).a.invalidate();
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
        if (this.d.k1 instanceof cw1) {
            t62 t62Var = this.Q;
            int childCount = t62Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = M1;
                if (i >= childCount) {
                    break;
                }
                View childAt = t62Var.getChildAt(i);
                if (childAt instanceof dd8) {
                    dd8 dd8Var = (dd8) childAt;
                    ms6 t0 = t0(((Integer) dd8Var.getTag()).intValue());
                    if (t0 != null) {
                        dd8Var.setNum(arrayList.indexOf(Integer.valueOf(t0.C)));
                    }
                }
                i++;
            }
            t62 t62Var2 = this.K;
            int childCount2 = t62Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = t62Var2.getChildAt(i2);
                if (childAt2 instanceof dd8) {
                    dd8 dd8Var2 = (dd8) childAt2;
                    ms6 t02 = t0(((Integer) dd8Var2.getTag()).intValue());
                    if (t02 != null) {
                        dd8Var2.setNum(arrayList.indexOf(Integer.valueOf(t02.C)));
                    }
                }
            }
        }
    }

    @Override
    public final boolean Q(int i) {
        if (this.n0) {
            if (i == 24 || i == 25 || i == 79 || i == 85) {
                ((r62) this.w0.getDelegate()).a();
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Q0() {
        ArrayList arrayList;
        i72 i72Var;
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
        x22 x22Var = this.d;
        org.telegram.ui.ActionBar.e eVar = x22Var.k1;
        org.telegram.ui.ActionBar.e eVar2 = x22Var.k1;
        if (eVar instanceof cw1) {
            t62 t62Var = this.Q;
            int childCount = t62Var.getChildCount();
            int i2 = 0;
            while (true) {
                arrayList = M1;
                i72Var = this.S;
                hashMap = L1;
                int i3 = -1;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = t62Var.getChildAt(i2);
                if (childAt instanceof dd8) {
                    dd8 dd8Var = (dd8) childAt;
                    int S = RecyclerView.S(childAt);
                    if (i72Var.f && S > this.Y0) {
                        S--;
                    }
                    if (i72Var.d && this.f1 == this.g1) {
                        S--;
                    }
                    ms6 t0 = t0(S);
                    if (t0 != null && t0.M) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    dd8Var.setHasSpoiler(z5);
                    if (t0 != null && t0.c()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    dd8Var.setHighQuality(z6);
                    if ((eVar2 instanceof cw1) && x22Var.X2) {
                        if (t0 != null) {
                            i3 = arrayList.indexOf(Integer.valueOf(t0.C));
                        }
                        if (t0 != null && hashMap.containsKey(Integer.valueOf(t0.C))) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        dd8Var.c(i3, z8, true);
                    } else {
                        if (t0 != null && hashMap.containsKey(Integer.valueOf(t0.C))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        dd8Var.c(-1, z7, true);
                    }
                }
                i2++;
            }
            t62 t62Var2 = this.K;
            int childCount2 = t62Var2.getChildCount();
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = t62Var2.getChildAt(i4);
                if (childAt2 instanceof dd8) {
                    dd8 dd8Var2 = (dd8) childAt2;
                    int S2 = RecyclerView.S(childAt2);
                    if (i72Var.f && S2 > this.Y0) {
                        S2--;
                    }
                    if (i72Var.d && this.f1 == this.g1) {
                        S2--;
                    }
                    ms6 t02 = t0(S2);
                    if (t02 != null && t02.M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dd8Var2.setHasSpoiler(z);
                    if (t02 != null && t02.c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    dd8Var2.setHighQuality(z2);
                    if ((eVar2 instanceof cw1) && x22Var.X2) {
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
                        dd8Var2.c(i, z4, true);
                    } else {
                        if (t02 != null && hashMap.containsKey(Integer.valueOf(t02.C))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        dd8Var2.c(-1, z3, true);
                    }
                }
            }
        }
    }

    public final void R0(boolean z) {
        TextView textView = this.B0;
        if (textView != null) {
            x22 x22Var = this.d;
            byte b = x22Var.Z1;
            dy0 dy0Var = x22Var.v2;
            if (b == 0 && !x22Var.c2 && !x22Var.I0) {
                HashMap hashMap = L1;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                for (Map.Entry entry : hashMap.entrySet()) {
                    if (((ms6) entry.getValue()).b) {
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
                        textView.setText(qf6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                        if (max != this.b0 || z) {
                            dy0Var.setText(qf6.G(max, "MediaSelected", new Object[0]));
                        }
                    } else {
                        textView.setText(qf6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                        if (max != this.b0 || z) {
                            dy0Var.setText(qf6.G(max, "VideosSelected", new Object[0]));
                        }
                    }
                } else {
                    textView.setText(qf6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                    if (max != this.b0 || z) {
                        dy0Var.setText(qf6.G(max, "PhotosSelected", new Object[0]));
                    }
                }
                if (max > 1) {
                    z2 = true;
                }
                x22Var.N0 = z2;
                x22Var.E(true);
                this.b0 = max;
            }
        }
    }

    @Override
    public final void T(l22 l22Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.H1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.N.setVisibility(0);
        boolean z = l22Var instanceof q72;
        TextView textView = this.O;
        if (!z) {
            o0();
            textView.setAlpha(1.0f);
        } else {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(k63.j);
            this.H1 = interpolator;
            interpolator.start();
        }
        x22 x22Var = this.d;
        x22Var.g2.setTitle("");
        x22Var.E(true);
        if (!z) {
            this.R.g1(0, 0);
        }
        k0();
        F0();
    }

    @Override
    public final void U() {
        this.c0 = false;
        d72 d72Var = this.e0;
        if (d72Var != null) {
            d72Var.setVisibility(0);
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
    public final void b0(vq vqVar) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (!this.p0 && !this.n0 && this.S.e && !this.a1 && !this.b1) {
            z = false;
        } else {
            z = true;
        }
        vqVar.d(z);
        d72 d72Var = this.e0;
        if (d72Var != null && d72Var.isInited() && !this.c0) {
            z2 = true;
        } else {
            z2 = false;
        }
        vqVar.d(z2);
        if (this.e0 == null) {
            z3 = false;
        }
        vqVar.d(z3);
    }

    @Override
    public final void c(Editable editable) {
        ms6 ms6Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = M1;
            if (i < arrayList.size()) {
                if (i == 0) {
                    Object obj = arrayList.get(i);
                    HashMap hashMap = L1;
                    Object obj2 = hashMap.get(obj);
                    if (obj2 instanceof ms6) {
                        ms6 clone = ((ms6) obj2).clone();
                        CharSequence[] charSequenceArr = {editable};
                        clone.n = iw6.d0(ygc.t0).Y(charSequenceArr, false, true);
                        clone.a = charSequenceArr[0];
                        ms6Var = clone;
                    } else {
                        boolean z = obj2 instanceof qs6;
                        ms6Var = obj2;
                        if (z) {
                            qs6 clone2 = ((qs6) obj2).clone();
                            CharSequence[] charSequenceArr2 = {editable};
                            clone2.n = iw6.d0(ygc.t0).Y(charSequenceArr2, false, true);
                            clone2.I = charSequenceArr2[0];
                            ms6Var = clone2;
                        }
                    }
                    hashMap.put(obj, ms6Var);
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
        if (i == es7.o4) {
            j0(false);
        }
    }

    @Override
    public final boolean e() {
        for (Map.Entry entry : L1.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof ms6) {
                if (((ms6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof qs6) && ((qs6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final int e0(ms6 ms6Var, int i) {
        boolean z;
        Integer valueOf = Integer.valueOf(ms6Var.C);
        HashMap hashMap = L1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = M1;
        if (containsKey) {
            ms6Var.N = 0L;
            ms6Var.M = false;
            ms6Var.O = null;
            ms6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            R0(false);
            P0();
            if (i >= 0) {
                ms6Var.e();
                this.w1.X(i);
            }
            return indexOf;
        }
        ms6Var.N = getStarsPrice();
        if (getStarsPrice() > 0) {
            z = true;
        } else {
            z = false;
        }
        ms6Var.M = z;
        ms6Var.R = false;
        if (u0()) {
            ms6Var.O = Boolean.valueOf(!h0());
        }
        ms6Var.z = Boolean.valueOf(ms6Var.c());
        boolean l0 = l0(true);
        hashMap.put(valueOf, ms6Var);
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
        d72 d72Var = this.e0;
        if (d72Var != null) {
            if (!this.n0) {
                d72Var.setTranslationX(this.j0[0]);
            }
            int i = this.W0;
            int M = pl.M(2.0f) + (i << 1);
            if (!this.n0) {
                this.e0.setClipTop((int) this.l0);
                this.e0.setClipBottom((int) this.m0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
                if (layoutParams.height != M || layoutParams.width != i) {
                    layoutParams.width = i;
                    layoutParams.height = M;
                    this.e0.setLayoutParams(layoutParams);
                    pl.e3(new gz1(this, layoutParams, (byte) 20));
                }
            }
        }
    }

    public final void g0() {
        boolean z;
        View view;
        fw4 fw4Var;
        int i;
        cw4 cw4Var;
        boolean z2;
        boolean z3;
        int i2;
        cw4 cw4Var2;
        cw4 cw4Var3;
        cw4 cw4Var4;
        if (this.j1 == null) {
            return;
        }
        if (PhotoViewer.r0().V0() && !MediaController.Z1) {
            pl.f3(this.k1, 500L);
            return;
        }
        fx4 fx4Var = this.j1;
        co coVar = null;
        this.j1 = null;
        cw4 cw4Var5 = this.f1;
        if (cw4Var5 == this.g1) {
            z = true;
        } else {
            z = false;
        }
        i72 i72Var = this.S;
        Object[] O = i72Var.O();
        yr0 yr0Var = this.R;
        int K0 = yr0Var.K0();
        if (K0 != -1) {
            view = yr0Var.m(K0);
        } else {
            view = null;
        }
        t62 t62Var = this.Q;
        if (view != null) {
            i = ad9.y(view) - t62Var.getPaddingTop();
            if (K0 < O.length) {
                Object obj = O[K0];
                if ((obj instanceof fw4) && (cw4Var4 = this.f1) != null) {
                    fw4[] fw4VarArr = cw4Var4.e;
                    if (fw4VarArr.length > 0 && obj != fw4VarArr[0]) {
                        fw4Var = (fw4) obj;
                    }
                }
            }
            fw4Var = null;
        } else {
            fw4Var = null;
            i = 0;
            K0 = -1;
        }
        this.i1 = fx4Var;
        O1.c(fx4Var, new l32((byte) 8));
        if (fx4Var == null) {
            cw4Var = null;
        } else if (J0()) {
            cw4Var = fx4Var.e;
        } else {
            cw4Var = fx4Var.f;
        }
        this.g1 = cw4Var;
        cw4 cw4Var6 = this.f1;
        x22 x22Var = this.d;
        if (cw4Var6 != null && !z && (x22Var == null || !x22Var.H0)) {
            cw4 d = fx4Var.d(cw4Var6);
            if (d != null) {
                cw4Var3 = d;
            } else {
                cw4Var3 = this.g1;
            }
            this.f1 = cw4Var3;
            if (d == null) {
                this.O.setText(qf6.M0(2131752195, null));
            }
        } else {
            this.f1 = cw4Var;
        }
        this.m1 = false;
        this.T.c();
        if (cw4Var5 != null && (cw4Var2 = this.f1) != null && cw4Var5.a == cw4Var2.a && cw4Var5.b == cw4Var2.b) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (t62Var.H && x22Var.isShowing() && x22Var.H1 == this) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && z3) {
            fw4[] fw4VarArr2 = cw4Var5.e;
            fw4[] fw4VarArr3 = this.f1.e;
            ?? obj2 = new Object();
            obj2.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= fw4VarArr2.length && i4 >= fw4VarArr3.length) {
                    break;
                } else if (i3 < fw4VarArr2.length && i4 < fw4VarArr3.length) {
                    fw4 fw4Var2 = fw4VarArr2[i3];
                    fw4 fw4Var3 = fw4VarArr3[i4];
                    if (fw4Var2 != fw4Var3) {
                        int a = fw4.a(fw4Var2, fw4Var3);
                        if (a == 0) {
                            if (!fw4Var2.c(fw4Var3)) {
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
                } else if (i3 < fw4VarArr2.length) {
                    obj2.a(0, i4, fw4VarArr2.length - i3);
                    i3 = fw4VarArr2.length;
                } else {
                    obj2.a(1, i4, fw4VarArr3.length - i4);
                    i4 = fw4VarArr3.length;
                }
            }
            coVar = new co(obj2.a, obj2.b, obj2.c, (int[]) obj2.e);
        }
        Object[] O2 = i72Var.O();
        if (coVar != null && coVar.d + coVar.e <= 300) {
            i2 = 0;
            b38.a(new v62(O, O2), false).c(i72Var);
            i72Var.m(0, i72Var.b());
        } else {
            i2 = 0;
            i72Var.f();
        }
        if (K0 != -1 && z2 && z3) {
            if (fw4Var != null) {
                while (true) {
                    if (i2 >= O2.length) {
                        break;
                    }
                    Object obj3 = O2[i2];
                    if (obj3 instanceof fw4) {
                        fw4 fw4Var4 = (fw4) obj3;
                        if (fw4Var4.a == fw4Var.a && fw4Var4.c == fw4Var.c) {
                            K0 = i2;
                            break;
                        }
                    }
                    i2++;
                }
            }
            if (K0 < O2.length) {
                yr0Var.g1(K0, i);
            }
        }
        this.M.f();
        N0();
    }

    public List<Object> getAllPhotosArray() {
        cw4 cw4Var = this.f1;
        ArrayList arrayList = K1;
        if (cw4Var != null) {
            return new uw4(arrayList, this.f1.e, O1);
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
        t62 t62Var = this.Q;
        int childCount = t62Var.getChildCount();
        f54 f54Var = this.T;
        if (childCount <= 0) {
            t62Var.setTopGlowOffset(t62Var.getPaddingTop());
            f54Var.setTranslationY(0.0f);
            return Integer.MAX_VALUE;
        }
        View childAt = t62Var.getChildAt(0);
        wb9 wb9Var = (wb9) t62Var.H(childAt);
        int top = childAt.getTop() - this.I1;
        int M = pl.M(7.0f);
        if (top < pl.M(7.0f) || wb9Var == null || wb9Var.b() != 0) {
            top = M;
        }
        f54Var.setTranslationY(t62Var.getTranslationY() + ((((getMeasuredHeight() - top) - pl.M(50.0f)) - f54Var.getMeasuredHeight()) / 2.0f) + top);
        t62Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return pl.M(56.0f) + getListTopPadding();
    }

    @Override
    public s22 getHeaderSpec() {
        CharSequence charSequence;
        s22 headerSpec = super.getHeaderSpec();
        g62 g62Var = null;
        TextView textView = this.O;
        if (textView != null) {
            charSequence = textView.getText();
        } else {
            charSequence = null;
        }
        headerSpec.a = charSequence;
        ArrayList arrayList = this.h1;
        if (arrayList != null && !arrayList.isEmpty()) {
            g62Var = this.z1;
        }
        headerSpec.b = g62Var;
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
            if (obj instanceof ms6) {
                ms6 ms6Var = (ms6) obj;
                if (!ms6Var.b && ms6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : L1.values()) {
            if (obj instanceof ms6) {
                ms6 ms6Var = (ms6) obj;
                if (ms6Var.c() && !ms6Var.b && ms6Var.s == null) {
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
            return ((ms6) ((Map.Entry) it.next()).getValue()).N;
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
            i = wtb.Yg;
        } else {
            i = wtb.j5;
        }
        int i5 = wtb.c7;
        stb stbVar = this.c;
        this.T.setTextColor(wtb.v0(i5, stbVar));
        int i6 = wtb.A5;
        t62 t62Var = this.Q;
        uub.H(t62Var, i6, stbVar);
        t62Var.L(0);
        uub.X(this.O, i, stbVar);
        if (z) {
            i2 = wtb.Yg;
        } else {
            i2 = wtb.E8;
        }
        int v0 = wtb.v0(i2, stbVar);
        y62 y62Var = this.N;
        y62Var.O(v0, false);
        if (z) {
            i3 = wtb.Yg;
        } else {
            i3 = wtb.E8;
        }
        y62Var.O(wtb.v0(i3, stbVar), true);
        if (z) {
            i4 = wtb.ah;
        } else {
            i4 = wtb.G8;
        }
        y62Var.I(wtb.v0(i4, stbVar));
        wtb.A1(wtb.v0(i, stbVar), this.P);
    }

    @Override
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.T);
    }

    public final void j0(boolean z) {
        org.telegram.ui.ActionBar.e eVar;
        boolean z2;
        i72 i72Var;
        x22 x22Var = this.d;
        boolean z3 = x22Var.W0;
        org.telegram.ui.ActionBar.e eVar2 = x22Var.k1;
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
                if (!mka.u0) {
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
                        if (z || mka.K0) {
                            CameraController.getInstance().initCamera(null);
                        }
                        z6 = CameraController.getInstance().isCameraInitied();
                        this.Z0 = z6;
                    }
                }
                if ((z4 != z6 || z5 != this.a1) && (i72Var = this.S) != null) {
                    i72Var.f();
                }
                if (!x22Var.W0 && x22Var.isShowing() && this.Z0 && x22Var.f.b != 0 && !this.n0) {
                    L0();
                }
            }
        }
    }

    public final void k0() {
        pd9 L;
        float[] fArr;
        float f;
        float f2;
        float f3;
        if (!PhotoViewer.C0() || PhotoViewer.r0().o5 == null || !PhotoViewer.r0().o5.W) {
            d72 d72Var = this.e0;
            if (d72Var != null) {
                d72Var.invalidateOutline();
            }
            t62 t62Var = this.Q;
            pd9 L2 = t62Var.L(this.Y0 - 1);
            if (L2 != null) {
                L2.a.invalidateOutline();
            }
            if ((!this.S.d || !this.Z0 || this.f1 != this.g1) && (L = t62Var.L(0)) != null) {
                L.a.invalidateOutline();
            }
            d72 d72Var2 = this.e0;
            if (d72Var2 != null) {
                d72Var2.invalidate();
            }
            x22 x22Var = this.d;
            b72 b72Var = this.g0;
            if (b72Var != null) {
                ((ViewGroup.MarginLayoutParams) b72Var.getLayoutParams()).topMargin = pl.M(2.0f) + x22Var.T.c;
            }
            if (!this.Z0) {
                return;
            }
            int childCount = t62Var.getChildCount();
            int i = 0;
            while (true) {
                fArr = this.j0;
                if (i >= childCount) {
                    break;
                }
                View childAt = t62Var.getChildAt(i);
                if (childAt instanceof xc8) {
                    if (childAt.isAttachedToWindow()) {
                        float y = getY() + t62Var.getY() + childAt.getY();
                        float y2 = x22Var.d.getY() + y;
                        float x = (x22Var.d.getX() + (getX() + (t62Var.getX() + childAt.getX()))) - x22Var.T.b;
                        x22Var.T();
                        yy yyVar = x22Var.f3;
                        if (yyVar.F > 0.0f) {
                            f = yyVar.E;
                        } else {
                            f = yyVar.u;
                        }
                        mc1 mc1Var = x22Var.G4;
                        if (mc1Var != null && mc1Var.g()) {
                            f = Math.max(f, x22Var.G4.e() + x22Var.G4.getY());
                        }
                        if (y < f) {
                            f2 = f - y;
                        } else {
                            f2 = 0.0f;
                        }
                        if (f2 != this.l0) {
                            this.l0 = f2;
                            d72 d72Var3 = this.e0;
                            if (d72Var3 != null) {
                                d72Var3.invalidateOutline();
                                this.e0.invalidate();
                            }
                        }
                        if (yyVar.H > 0.0f) {
                            f3 = yyVar.G;
                        } else {
                            f3 = yyVar.e;
                        }
                        mc1 mc1Var2 = x22Var.G4;
                        if (mc1Var2 != null) {
                            f3 -= mc1Var2.d() - pl.M(6.0f);
                        }
                        if (childAt.getMeasuredHeight() + y > f3) {
                            this.m0 = Math.min(-pl.M(5.0f), y - f3) + childAt.getMeasuredHeight();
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
                d72 d72Var4 = this.e0;
                if (d72Var4 != null) {
                    d72Var4.invalidateOutline();
                    this.e0.invalidate();
                }
            }
            fArr[0] = pl.M(-400.0f);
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
                if (!(obj instanceof ms6)) {
                    break;
                }
                e0((ms6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean m0(ms6 ms6Var) {
        boolean z = this.I0;
        stb stbVar = this.c;
        x22 x22Var = this.d;
        if (!z && ms6Var.b) {
            if (!x22Var.L()) {
                zzb.x(null, 2131749301, new c41(x22Var.y2, stbVar), null);
                return true;
            }
        } else if (!this.J0 && !ms6Var.b) {
            if (!x22Var.L()) {
                zzb.x(null, 2131749305, new c41(x22Var.y2, stbVar), null);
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
        String M0 = qf6.M0(2131751111, null);
        a8 a8Var = this.n1;
        a8Var.setText(M0);
        a8Var.setAnimatedIcon(2131624134);
        this.d.q2.S(1);
        HashMap hashMap = L1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                ((ms6) entry.getValue()).e();
            }
            hashMap.clear();
            M1.clear();
        }
        ArrayList arrayList = K1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ms6 ms6Var = (ms6) arrayList.get(i);
                new File(ms6Var.I).delete();
                if (ms6Var.h != null) {
                    new File(ms6Var.h).delete();
                }
                if (ms6Var.c != null) {
                    new File(ms6Var.c).delete();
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
            i72 i72Var = this.S;
            if (i72Var != null) {
                i72Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        k0();
    }

    public final void p0(boolean z) {
        boolean z2;
        d72 d72Var;
        if (!this.E0 && this.e0 != null) {
            int i = this.W0;
            int[] iArr = this.r0;
            iArr[1] = i;
            iArr[2] = pl.M(2.0f) + (i << 1);
            Runnable runnable = this.z0;
            if (runnable != null) {
                pl.r(runnable);
                this.z0 = null;
            }
            if (pl.B(wtb.v0(wtb.a7, this.c)) > 0.721d) {
                z2 = true;
            } else {
                z2 = false;
            }
            pl.k3(this.d, z2);
            TextView textView = this.B0;
            t62 t62Var = this.K;
            hd hdVar = this.v0;
            t62 t62Var2 = this.Q;
            ImageView[] imageViewArr = this.h0;
            iad iadVar = this.x0;
            if (z) {
                this.C1 = this.e0.getTranslationY();
                this.p0 = true;
                if (t62Var2 != null) {
                    t62Var2.invalidate();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(hdVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(iadVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(t62Var, property, 0.0f));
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
                animatorSet.setInterpolator(k63.f);
                animatorSet.addListener(new s62(this, (byte) 3));
                animatorSet.start();
            } else {
                this.B1 = false;
                setAlertKeepScreenOn(false);
                setCameraOpenProgress(0.0f);
                iArr[0] = 0;
                setCameraOpenProgress(0.0f);
                hdVar.setAlpha(0.0f);
                hdVar.setVisibility(8);
                iadVar.setAlpha(0.0f);
                iadVar.setTag(null);
                iadVar.setVisibility(8);
                t62Var.setAlpha(0.0f);
                textView.setAlpha(0.0f);
                t62Var.setVisibility(8);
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
                d72 d72Var2 = this.e0;
                if (d72Var2 != null) {
                    d72Var2.setFpsLimit(30);
                    this.e0.setSystemUiVisibility(1024);
                }
                if (t62Var2 != null) {
                    t62Var2.invalidate();
                }
            }
            d72 d72Var3 = this.e0;
            if (d72Var3 != null) {
                d72Var3.setImportantForAccessibility(0);
            }
            t62Var2.setImportantForAccessibility(0);
            if (!hc6.e(360928) && (d72Var = this.e0) != null) {
                d72Var.showTexture(false, z);
            }
        }
    }

    @Override
    public final int q() {
        return 1;
    }

    public final float q0(View view) {
        float f;
        x22 x22Var = this.d;
        yy yyVar = x22Var.f3;
        if (yyVar.H > 0.0f) {
            f = yyVar.G;
        } else {
            f = yyVar.e;
        }
        return pl.T1(x22Var.d.getY() + f, x22Var.b.getHeight(), this.q0) - view.getY();
    }

    public final float r0(View view) {
        float f;
        x22 x22Var = this.d;
        yy yyVar = x22Var.f3;
        if (yyVar.F > 0.0f) {
            f = yyVar.E;
        } else {
            f = yyVar.u;
        }
        return pl.T1(x22Var.d.getY() + f, 0.0f, this.q0) - view.getY();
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

    public final dd8 s0(int i) {
        t62 t62Var = this.Q;
        int childCount = t62Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = t62Var.getChildAt(i2);
            if (childAt.getTop() < t62Var.getMeasuredHeight() - this.d.i0() && (childAt instanceof dd8)) {
                dd8 dd8Var = (dd8) childAt;
                if (dd8Var.getImageView().getTag() != null && ((Integer) dd8Var.getImageView().getTag()).intValue() == i) {
                    return dd8Var;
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
        x22 x22Var = this.d;
        x22Var.getClass();
        uy uyVar = x22Var.b;
        float width = uyVar.getWidth();
        float height = uyVar.getHeight();
        float[] fArr = this.j0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.C1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
        float textureHeight = this.e0.getTextureHeight(f2, f3) / this.e0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.B1;
        d72 d72Var = this.e0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            d72Var.getTextureView().setScaleX(f10);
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
            d72Var.getTextureView().setScaleX(1.0f);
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
                ms6 ms6Var = (ms6) entry.getValue();
                ms6Var.N = j;
                if (j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                ms6Var.M = z;
                ms6Var.R = false;
            }
        }
        P(getSelectedItemsCount());
        if (l0(false)) {
            Q0();
        }
    }

    @Override
    public void setTranslationY(float f) {
        x22 x22Var = this.d;
        if (x22Var.E == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            t62 t62Var = this.Q;
            int childCount = t62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = t62Var.getChildAt(i);
                if (childAt instanceof dd8) {
                    dd8 dd8Var = (dd8) childAt;
                    float f3 = 1.0f + f2;
                    dd8Var.getCheckBox().setScaleX(f3);
                    dd8Var.getCheckBox().setScaleY(f3);
                }
            }
        }
        super.setTranslationY(f);
        x22Var.d.invalidate();
        invalidate();
    }

    @Override
    public final void t() {
        k0();
        d72 d72Var = this.e0;
        if (d72Var != null) {
            d72Var.invalidateOutline();
            this.e0.invalidate();
        }
        invalidate();
    }

    public final ms6 t0(int i) {
        if (i >= 0) {
            ArrayList arrayList = K1;
            int size = arrayList.size();
            if (i < size) {
                return (ms6) arrayList.get(i);
            }
            int i2 = i - size;
            cw4 cw4Var = this.f1;
            if (cw4Var != null) {
                fw4[] fw4VarArr = cw4Var.e;
                if (i2 < fw4VarArr.length) {
                    return O1.a(fw4VarArr[i2]);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final boolean u(MotionEvent motionEvent) {
        int[] iArr;
        d72 d72Var;
        if (!this.p0) {
            if (this.n0 && motionEvent != null) {
                boolean z = this.S0;
                iad iadVar = this.x0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.Q0;
                    iadVar.getHitRect(rect);
                    if (iadVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    t62 t62Var = this.K;
                    TextView textView = this.B0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.h0;
                    hd hdVar = this.v0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.O0 && motionEvent.getPointerCount() == 2 && !this.U0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (!this.P0) {
                                if (Math.abs(hypot - this.M0) >= pl.b1(false, 0.4f)) {
                                    this.M0 = hypot;
                                    this.P0 = true;
                                    return true;
                                }
                            } else if (this.e0 != null) {
                                this.M0 = hypot;
                                float M = this.N0 + ((hypot - this.M0) / pl.M(100.0f));
                                this.N0 = M;
                                if (M < 0.0f) {
                                    this.N0 = 0.0f;
                                    f = 0.0f;
                                } else if (M > 1.0f) {
                                    this.N0 = 1.0f;
                                } else {
                                    f = M;
                                }
                                iadVar.b(false, f);
                                this.d.d.invalidate();
                                this.e0.setZoom(this.N0);
                                M0(true);
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f2 = y - this.R0;
                            if (this.T0) {
                                if (Math.abs(f2) > pl.b1(false, 0.4f)) {
                                    this.T0 = false;
                                    this.U0 = true;
                                    return true;
                                }
                            } else if (this.U0 && (d72Var = this.e0) != null) {
                                d72Var.setTranslationY(d72Var.getTranslationY() + f2);
                                this.R0 = y;
                                iadVar.setTag(null);
                                Runnable runnable = this.z0;
                                if (runnable != null) {
                                    pl.r(runnable);
                                    this.z0 = null;
                                }
                                if (hdVar.getTag() == null) {
                                    hdVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(hdVar, property, 0.0f), ObjectAnimator.ofFloat(iadVar, property, 0.0f), ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 0.0f), ObjectAnimator.ofFloat(t62Var, property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(k63.f);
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
                            d72 d72Var2 = this.e0;
                            if (d72Var2 != null) {
                                if (Math.abs(d72Var2.getTranslationY()) > this.e0.getMeasuredHeight() / 6.0f) {
                                    p0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.e0, View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(hdVar, property, 1.0f), ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(t62Var, property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.u0);
                                animatorSet2.start();
                                hdVar.setTag(null);
                                return true;
                            }
                        } else {
                            d72 d72Var3 = this.e0;
                            if (d72Var3 != null && !this.P0) {
                                d72Var3.getLocationOnScreen(this.k0);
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

    @Override
    public final void v() {
        es7.e().n(this, es7.o4);
        jx4.a().c(this.l1);
        pl.r(this.k1);
        this.j1 = null;
    }

    public final void v0(boolean z) {
        if (this.Z0 && this.e0 != null) {
            G0();
            e72 e72Var = this.f0;
            e72Var.j();
            e72Var.e = -1;
            d72 d72Var = this.e0;
            d72Var.setDelegate(null);
            d72Var.destroy(z, null);
            AnimatorSet animatorSet = this.d0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.d0 = null;
            }
            this.e0 = null;
            pl.f3(new gz1(this, d72Var, (byte) 19), 300L);
            this.o0 = false;
        }
    }

    @Override
    public final boolean w() {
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

    public final boolean w0() {
        Activity X = pl.X(getContext());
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
    public final void x(int i) {
        boolean z;
        if (i != 0 && i != 2) {
            z = true;
        } else {
            z = false;
        }
        v0(z);
    }

    public final int y0() {
        x22 x22Var = this.d;
        org.telegram.ui.ActionBar.e eVar = x22Var.k1;
        if ((eVar instanceof cw1) && ((cw1) eVar).g4 == 5) {
            return eVar.getMessagesController().n4.r0.f() - ((cw1) x22Var.k1).M6.size();
        }
        return Integer.MAX_VALUE;
    }

    public final void z0(int r13, android.content.Intent r14, java.lang.String r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.z0(int, android.content.Intent, java.lang.String):void");
    }
}
