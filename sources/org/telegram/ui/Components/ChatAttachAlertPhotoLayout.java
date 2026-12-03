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
public class ChatAttachAlertPhotoLayout extends k22 implements zr7 {
    public static boolean J1;
    public static final ArrayList K1 = new ArrayList();
    public static final HashMap L1 = new HashMap();
    public static final ArrayList M1 = new ArrayList();
    public static int N1 = -1;
    public static final ww4 O1 = new ww4((byte) 0);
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
    public final s62 K;
    public boolean K0;
    public final ls L;
    public boolean L0;
    public final h72 M;
    public float M0;
    public final x62 N;
    public float N0;
    public final TextView O;
    public boolean O0;
    public final Drawable P;
    public boolean P0;
    public final s62 Q;
    public final Rect Q0;
    public final xr0 R;
    public float R0;
    public final h72 S;
    public boolean S0;
    public final e54 T;
    public boolean T0;
    public final sd9 U;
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
    public c72 e0;
    public int e1;
    public final d72 f0;
    public aw4 f1;
    public final a72 g0;
    public aw4 g1;
    public final ImageView[] h0;
    public ArrayList h1;
    public boolean i0;
    public dx4 i1;
    public final float[] j0;
    public dx4 j1;
    public final int[] k0;
    public final f62 k1;
    public float l0;
    public final e72 l1;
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
    public final t97 s1;
    public p62 t0;
    public final boolean t1;
    public final DecelerateInterpolator u0;
    public final bo u1;
    public final gd v0;
    public boolean v1;
    public final ShutterButton w0;
    public final v62 w1;
    public final iad x0;
    public final ih x1;
    public AnimatorSet y0;
    public ks6 y1;
    public Runnable z0;
    public final f62 z1;

    public ChatAttachAlertPhotoLayout(w22 w22Var, Context context, boolean z, boolean z2, rtb rtbVar) {
        super(w22Var, rtbVar, context);
        boolean z3;
        this.h0 = new ImageView[2];
        this.j0 = new float[2];
        this.k0 = new int[2];
        this.r0 = new int[5];
        this.u0 = new DecelerateInterpolator(1.5f);
        this.A0 = null;
        this.Q0 = new Rect();
        int M = ol.M(80.0f);
        this.W0 = M;
        this.X0 = M;
        this.Y0 = (byte) 3;
        this.k1 = new f62(this, (byte) 4);
        e72 e72Var = new e72(this);
        this.l1 = e72Var;
        this.m1 = true;
        this.u1 = new bo((int[]) null);
        this.w1 = new v62(this);
        this.z1 = new f62(this, (byte) 5);
        this.t1 = z;
        this.J = z2;
        ArrayList arrayList = hx4.a().c;
        if (!arrayList.contains(e72Var)) {
            arrayList.add(e72Var);
        }
        ds7.e().b(this, ds7.o4);
        ty tyVar = w22Var.b;
        w22 w22Var2 = this.d;
        if (w22Var2.Z1 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.v1 = z3;
        x62 x62Var = new x62(this, context, w22Var2.g2.w(), rtbVar, (byte) 0);
        this.N = x62Var;
        x62Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = wtb.j5;
        uub.X(textView, i, rtbVar);
        textView.setText(of6.M0(2131752195, null));
        textView.setTypeface(ol.o());
        Drawable e = z00.e(context, 2131231259);
        this.P = e;
        uub.x(this, e, i, rtbVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, ol.M(10.0f), 0);
        x62Var.addView(textView, sye.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.E(true);
        j0(false);
        t97 t97Var = new t97(context, 2131624141, of6.M0(2131752533, null), 2131624140, of6.M0(2131752532, null), rtbVar);
        this.s1 = t97Var;
        t97Var.a(!this.d.h1, false);
        this.r1 = this.d.q2.e(7, 2131232428, of6.M0(2131753942, null));
        this.d.q2.a(5);
        this.d.q2.e(4, 2131232273, of6.M0(2131747510, null));
        this.o1 = this.d.q2.e(1, 2131232140, of6.M0(2131745300, null));
        this.d.q2.e(0, 2131232419, of6.M0(2131745299, null));
        this.d.q2.a(6);
        this.n1 = this.d.q2.e(3, 2131232384, of6.M0(2131751111, null));
        this.p1 = this.d.q2.e(2, 2131231872, of6.M0(2131745336, null));
        r7 r7Var = this.d.q2;
        r7Var.q();
        t97Var.setMinimumWidth(ol.M(196.0f));
        t97Var.setTag(8);
        r7Var.b.addView(t97Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) t97Var.getLayoutParams();
        if (of6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = ol.M(48.0f);
        t97Var.setLayoutParams(layoutParams);
        t97Var.setOnClickListener(new s6(r7Var, (byte) 3));
        this.q1 = this.d.q2.e(9, 2131231816, of6.M0(2131747444, null));
        this.d.q2.setFitSubItems(true);
        s62 s62Var = new s62(this, context, rtbVar, (byte) 1);
        this.Q = s62Var;
        s62Var.setFastScrollEnabled(1);
        s62Var.setFastScrollVisible(true);
        s62Var.getFastScroll().setAlpha(0.0f);
        s62Var.getFastScroll().a = false;
        s62Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        s62Var.getFastScroll().setClipToOutline(true);
        s62Var.getFastScroll().i0 = this.d.N0();
        h72 h72Var = new h72(this, context, z2);
        this.S = h72Var;
        s62Var.setAdapter(h72Var);
        fd9 b = s62Var.getRecycledViewPool().b(0);
        b.b = (byte) 64;
        ArrayList arrayList2 = b.a;
        while (arrayList2.size() > 64) {
            ig4.v(1, arrayList2);
        }
        this.Q.i(new f72(this));
        s62 s62Var2 = this.Q;
        d72 d72Var = new d72(this, s62Var2);
        this.f0 = d72Var;
        s62Var2.i(d72Var);
        h72 h72Var2 = this.S;
        for (int i2 = 0; i2 < 8; i2++) {
            h72Var2.h.add(h72Var2.L());
        }
        h72Var2.getClass();
        this.Q.setClipToPadding(false);
        this.Q.setItemAnimator(null);
        this.Q.setLayoutAnimation(null);
        this.Q.setVerticalScrollBarEnabled(false);
        uub.H(this.Q, wtb.A5, rtbVar);
        addView(this.Q, sye.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.Q.setOnScrollListener(new y62(this, (byte) 0));
        xr0 xr0Var = new xr0(this, this.W0, (byte) 2);
        this.R = xr0Var;
        xr0Var.O = new as1(this, (byte) 2);
        this.Q.setLayoutManager(xr0Var);
        s62 s62Var3 = this.Q;
        ih ihVar = new ih(this, z2, rtbVar, (byte) 5);
        this.x1 = ihVar;
        s62Var3.setOnItemClickListener(ihVar);
        this.Q.setOnItemLongClickListener(new g62(this, (byte) 2));
        sd9 sd9Var = new sd9(new hf9(this, (byte) 18));
        this.U = sd9Var;
        this.Q.F.add(sd9Var);
        setBlur3Capture(this.Q);
        this.n = true;
        e54 e54Var = new e54(context, rtbVar);
        this.T = e54Var;
        e54Var.setText(of6.M0(2131747898, null));
        e54Var.setOnTouchListener(null);
        e54Var.setTextSize(16);
        addView(e54Var, sye.c(-2.0f, -1));
        if (this.m1) {
            e54Var.b();
        } else {
            e54Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        a72 a72Var = new a72(context, paint);
        this.g0 = a72Var;
        ol.U3(a72Var, false, 1.0f, true, false);
        a72Var.setBackgroundResource(2131232798);
        a72Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        a72Var.setTextSize(1, 15.0f);
        a72Var.setTypeface(ol.o());
        a72Var.setAlpha(0.0f);
        a72Var.setTextColor(-1);
        a72Var.setPadding(ol.M(24.0f), ol.M(5.0f), ol.M(10.0f), ol.M(5.0f));
        tyVar.addView(a72Var, sye.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        gd gdVar = new gd((byte) 11, context, this);
        this.v0 = gdVar;
        gdVar.setVisibility(8);
        gdVar.setAlpha(0.0f);
        tyVar.addView(gdVar, sye.e(-1, 126, 83));
        TextView textView2 = new TextView(context);
        this.B0 = textView2;
        textView2.setBackgroundResource(2131232556);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(ol.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 2131232554, 0);
        textView2.setCompoundDrawablePadding(ol.M(4.0f));
        textView2.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        tyVar.addView(textView2, sye.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                c72 c72Var;
                c72 c72Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.i0 && (c72Var = chatAttachAlertPhotoLayout.e0) != null && c72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, 0.0f, ol.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, property, -ol.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(j63.f);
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
                        if (!chatAttachAlertPhotoLayout.E0 && (c72Var2 = chatAttachAlertPhotoLayout.e0) != null && c72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new r62(chatAttachAlertPhotoLayout, (byte) 0));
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
        tyVar.addView(iadVar, sye.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        iadVar.setDelegate(new g62(this, (byte) 3));
        ?? view = new View(context);
        view.b = new DecelerateInterpolator();
        view.x = new opa((Object) view, (byte) 1);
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
        view.f = hqa.a;
        this.w0 = view;
        gdVar.addView((View) view, sye.e(84, 84, 17));
        view.setDelegate(new q62(this, rtbVar, tyVar));
        view.setFocusable(true);
        view.setContentDescription(of6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        gdVar.addView(imageView, sye.e(48, 48, 21));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                c72 c72Var;
                c72 c72Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.i0 && (c72Var = chatAttachAlertPhotoLayout.e0) != null && c72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, ol.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -ol.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(j63.f);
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
                        if (!chatAttachAlertPhotoLayout.E0 && (c72Var2 = chatAttachAlertPhotoLayout.e0) != null && c72Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new r62(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setContentDescription(of6.M0(2131754747, null));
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
                    c72 c72Var;
                    c72 c72Var2;
                    byte b2 = r2;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    switch (b2) {
                        case 0:
                            boolean z4 = ChatAttachAlertPhotoLayout.J1;
                            if (!chatAttachAlertPhotoLayout.i0 && (c72Var = chatAttachAlertPhotoLayout.e0) != null && c72Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, ol.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -ol.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(j63.f);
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
                            if (!chatAttachAlertPhotoLayout.E0 && (c72Var2 = chatAttachAlertPhotoLayout.e0) != null && c72Var2.isInited()) {
                                chatAttachAlertPhotoLayout.o0 = false;
                                chatAttachAlertPhotoLayout.e0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new r62(chatAttachAlertPhotoLayout, (byte) 0));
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
        textView3.setText(of6.M0(2131743909, null));
        textView3.setShadowLayer(ol.M(3.33333f), 0.0f, ol.M(0.666f), 1275068416);
        textView3.setPadding(ol.M(6.0f), 0, ol.M(6.0f), 0);
        this.v0.addView(textView3, sye.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        s62 s62Var4 = new s62(this, context, rtbVar, (byte) 0);
        this.K = s62Var4;
        s62Var4.setVerticalScrollBarEnabled(true);
        h72 h72Var3 = new h72(this, context, false);
        this.M = h72Var3;
        s62Var4.setAdapter(h72Var3);
        for (int i5 = 0; i5 < 8; i5++) {
            h72Var3.h.add(h72Var3.L());
        }
        s62Var4.setClipToPadding(false);
        s62Var4.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        s62Var4.setItemAnimator(null);
        s62Var4.setLayoutAnimation(null);
        s62Var4.setOverScrollMode(2);
        s62Var4.setVisibility(4);
        s62Var4.setAlpha(0.0f);
        tyVar.addView(s62Var4, sye.c(80.0f, -1));
        ls lsVar = new ls((byte) 3, 0, false);
        this.L = lsVar;
        s62Var4.setLayoutManager(lsVar);
        s62Var4.setOnItemClickListener(new m5((byte) 2));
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
                imageView.setContentDescription(of6.M0(2131754909, null));
                return;
            case 1:
                imageView.setImageResource(2131231199);
                imageView.setContentDescription(of6.M0(2131754910, null));
                return;
            case 2:
                imageView.setImageResource(2131231198);
                imageView.setContentDescription(of6.M0(2131754911, null));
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
                if (entry.getValue() instanceof ks6) {
                    ks6 ks6Var = (ks6) entry.getValue();
                    if (ks6Var.d() && ks6Var.i()) {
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
            if (obj instanceof ks6) {
                charSequence = ((ks6) obj).a;
            } else if (obj instanceof os6) {
                charSequence = ((os6) obj).I;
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
                if ((entry.getValue() instanceof ks6) && ((ks6) entry.getValue()).d()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static void x0() {
        if (hx4.a().d == null) {
            MediaController.Q();
        }
    }

    @Override
    public final void A() {
        c72 c72Var = this.e0;
        if (c72Var != null) {
            c72Var.setVisibility(8);
        }
        for (Map.Entry entry : L1.entrySet()) {
            if (entry.getValue() instanceof ks6) {
                ((ks6) entry.getValue()).getClass();
            }
        }
        this.S.f();
    }

    public final void A0(boolean z) {
        c72 c72Var;
        c72 c72Var2 = this.e0;
        if (c72Var2 != null && this.d0 == null) {
            w22 w22Var = this.d;
            if (!w22Var.N) {
                c72Var2.initTexture();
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
                s62 s62Var = this.K;
                if (isEmpty) {
                    textView2.setVisibility(4);
                    s62Var.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    s62Var.setVisibility(0);
                }
                if (w22Var.j0().w && isFocusable()) {
                    w22Var.j0().l();
                }
                iad iadVar = this.x0;
                iadVar.setVisibility(0);
                iadVar.setAlpha(0.0f);
                gd gdVar = this.v0;
                gdVar.setVisibility(0);
                gdVar.setTag(null);
                int[] iArr = this.r0;
                iArr[0] = 0;
                int i2 = this.W0;
                iArr[1] = i2;
                iArr[2] = ol.M(2.0f) + (i2 << 1);
                this.C1 = 0.0f;
                this.B1 = true;
                c72 c72Var3 = this.e0;
                if (c72Var3 != null) {
                    c72Var3.setFpsLimit(-1);
                }
                w22Var.j(this);
                ol.j3(w22Var, false);
                setAlertKeepScreenOn(true);
                s62 s62Var2 = this.Q;
                ImageView[] imageViewArr = this.h0;
                if (z) {
                    setCameraOpenProgress(0.0f);
                    this.p0 = true;
                    if (s62Var2 != null) {
                        s62Var2.invalidate();
                    }
                    this.u1.d();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(gdVar, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(s62Var, property, 1.0f));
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
                    animatorSet.setInterpolator(j63.f);
                    animatorSet.addListener(new r62(this, (byte) 2));
                    animatorSet.start();
                } else {
                    setCameraOpenProgress(1.0f);
                    gdVar.setAlpha(1.0f);
                    textView2.setAlpha(1.0f);
                    s62Var.setAlpha(1.0f);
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
                    w22Var.d3.b0();
                    c72 c72Var4 = this.e0;
                    if (c72Var4 != null) {
                        c72Var4.setSystemUiVisibility(1028);
                    }
                }
                this.n0 = true;
                d72 d72Var = this.f0;
                if (d72Var != null) {
                    d72Var.e = -1;
                }
                c72 c72Var5 = this.e0;
                if (c72Var5 != null) {
                    c72Var5.setImportantForAccessibility(2);
                }
                s62Var2.setImportantForAccessibility(4);
                s62Var2.invalidate();
                if (!fc6.e(360928) && (c72Var = this.e0) != null && c72Var.isInited()) {
                    this.e0.showTexture(true, z);
                }
            }
        }
    }

    @Override
    public final void B() {
        boolean z;
        this.c0 = true;
        if (!(this.d.I1 instanceof p72) && !this.n0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            s62 s62Var = this.Q;
            int childCount = s62Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                } else if (s62Var.getChildAt(i) instanceof wc8) {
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
        ViewPropertyAnimator withEndAction = this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63.j).withEndAction(new f62(this, (byte) 0));
        this.H1 = withEndAction;
        withEndAction.start();
        if (z) {
            c72 c72Var = this.e0;
            v0(true);
            if (c72Var != null) {
                c72Var.setVisibility(4);
                return;
            }
            return;
        }
        D0();
    }

    public final void B0() {
        if (lka.u0) {
            A0(true);
            return;
        }
        w22 w22Var = this.d;
        q22 q22Var = w22Var.d3;
        if (q22Var != null) {
            q22Var.t0(0, false, true, 0, 0, 0L, w22Var.w0(), false, 0L);
        }
    }

    @Override
    public final void C(float f) {
        c72 c72Var = this.e0;
        if (c72Var != null) {
            c72Var.setAlpha(f);
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i != 0 && this.e0.getVisibility() != 0) {
                this.e0.setVisibility(0);
            } else if (i == 0 && this.e0.getVisibility() != 4) {
                this.e0.setVisibility(4);
            }
        }
    }

    public final void C0(ks6 ks6Var, boolean z, boolean z2) {
        int i;
        bw1 bw1Var;
        bw1 bw1Var2;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2 = K1;
        w22 w22Var = this.d;
        if (ks6Var != null) {
            int i3 = ks6Var.C;
            arrayList2.add(ks6Var);
            L1.put(Integer.valueOf(i3), ks6Var);
            M1.add(Integer.valueOf(i3));
            w22Var.m1(0);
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
            org.telegram.ui.ActionBar.e eVar = w22Var.k1;
            org.telegram.ui.ActionBar.e eVar2 = w22Var.k1;
            if (eVar == null) {
                eVar = LaunchActivity.Q();
            }
            if (eVar != null) {
                PhotoViewer.r0().T1(eVar.getParentActivity(), null, this.c);
                PhotoViewer.r0().U1(w22Var);
                PhotoViewer r0 = PhotoViewer.r0();
                int i4 = w22Var.W2;
                boolean z3 = w22Var.X2;
                r0.h = i4;
                r0.n = z3;
                if (w22Var.G0 && w22Var.H0) {
                    bw1Var = (bw1) eVar2;
                    i = 11;
                } else {
                    if (w22Var.Z1 != 0) {
                        i = 1;
                    } else if (eVar2 instanceof bw1) {
                        bw1Var = (bw1) eVar2;
                        i = 2;
                    } else {
                        i = 5;
                    }
                    bw1Var = null;
                }
                boolean z4 = w22Var.I0;
                if (z4) {
                    i = 13;
                    bw1Var2 = null;
                } else {
                    bw1Var2 = bw1Var;
                }
                int i5 = i;
                if (w22Var.Z1 == 0 && !z4) {
                    List<Object> allPhotosArray = getAllPhotosArray();
                    i2 = arrayList2.size() - 1;
                    arrayList = allPhotosArray;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(ks6Var);
                    i2 = 0;
                    arrayList = arrayList3;
                }
                List<Object> list = arrayList;
                qr5 qr5Var = w22Var.R0;
                if (qr5Var != null && ks6Var != null) {
                    qr5Var.e = ks6Var.b;
                }
                PhotoViewer.r0().o1(list, i2, i5, false, new t62(this, z), bw1Var2);
                PhotoViewer.r0().G1(w22Var.R0);
                if (w22Var.H0) {
                    PhotoViewer.r0().V(null, null, false, w22Var.K0);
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
            ue4.g(e, true);
        }
    }

    public final void E0() {
        if (this.d.W0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.h0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(j63.f).start();
        }
        ViewPropertyAnimator duration = this.D0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        j63 j63Var = j63.f;
        duration.setInterpolator(j63Var).start();
        this.C0.animate().alpha(1.0f).setDuration(150L).setInterpolator(j63Var).start();
        ol.S3(this.g0, false);
        ol.r(this.t0);
        this.t0 = null;
        ol.L3(ol.X(getContext()));
    }

    public final void F0() {
        try {
            j0(false);
            if (this.e0 != null) {
                CameraController.getInstance().startPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            ue4.g(e, true);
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
        c72 c72Var = this.e0;
        if (c72Var != null) {
            c72Var.invalidateOutline();
            this.e0.invalidate();
        }
    }

    public final void I0(int i, final boolean z) {
        PhotoViewer r0 = PhotoViewer.r0();
        if (i == -1) {
            i = r0.O4;
        }
        AbstractList abstractList = r0.g7;
        if (abstractList != null && !abstractList.isEmpty() && i < abstractList.size() && (abstractList.get(i) instanceof ks6) && ((ks6) abstractList.get(i)).M) {
            final ks6 ks6Var = (ks6) abstractList.get(i);
            this.Q.N(new lv2() {
                @Override
                public final void accept(Object obj) {
                    View view = (View) obj;
                    boolean z2 = ChatAttachAlertPhotoLayout.J1;
                    if (view instanceof cd8) {
                        cd8 cd8Var = (cd8) view;
                        if (cd8Var.getPhotoEntry() == ks6Var) {
                            cd8Var.d(z, Float.valueOf(250.0f));
                            long starsPrice = ChatAttachAlertPhotoLayout.this.getStarsPrice();
                            boolean z3 = true;
                            if (ChatAttachAlertPhotoLayout.L1.size() <= 1) {
                                z3 = false;
                            }
                            cd8Var.g(starsPrice, z3);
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
        w22 w22Var = this.d;
        if (i == 8) {
            w22Var.T0(!w22Var.h1, true);
            this.s1.a(!w22Var.h1, true);
            ara araVar = w22Var.h2;
            if (araVar != null) {
                araVar.v(true);
            }
            r7 r7Var = w22Var.q2;
            if (r7Var != null) {
                r7Var.p();
            }
        } else if ((i == 0 || i == 1) && w22Var.W2 > 0 && M1.size() > 1 && (h0 = w22Var.h0()) != null && !ne2.N(h0) && h0.slowmode_enabled) {
            qj.L(getContext(), of6.M0(2131745025, null), of6.M0(2131745017, null), null, null, this.c).o();
        } else {
            rtb rtbVar = this.c;
            HashMap hashMap = L1;
            if (i == 0) {
                s87 s87Var = w22Var.L2;
                org.telegram.ui.ActionBar.e eVar = w22Var.k1;
                if (s87Var == null && (eVar instanceof bw1) && ((bw1) eVar).W7()) {
                    qj.I(getContext(), ((bw1) eVar).a(), new g62(this, (byte) 0), rtbVar);
                } else {
                    qj.X(w22Var.N2, w22Var.k0(), w22Var.f0() + hashMap.size(), new pic(this) {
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
                                    w22 w22Var2 = chatAttachAlertPhotoLayout.d;
                                    w22Var2.B();
                                    w22Var2.d3.t0(7, false, true, 0, 0, 0L, w22Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.J1;
                                    w22 w22Var3 = chatAttachAlertPhotoLayout.d;
                                    w22Var3.B();
                                    w22Var3.d3.t0(4, true, true, 0, 0, 0L, w22Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else if (i == 1) {
                s87 s87Var2 = w22Var.L2;
                org.telegram.ui.ActionBar.e eVar2 = w22Var.k1;
                if (s87Var2 == null && (eVar2 instanceof bw1) && ((bw1) eVar2).W7()) {
                    qj.I(getContext(), ((bw1) eVar2).a(), new g62(this, (byte) 1), rtbVar);
                } else {
                    qj.X(w22Var.N2, w22Var.k0(), w22Var.f0() + hashMap.size(), new pic(this) {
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
                                    w22 w22Var2 = chatAttachAlertPhotoLayout.d;
                                    w22Var2.B();
                                    w22Var2.d3.t0(7, false, true, 0, 0, 0L, w22Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.J1;
                                    w22 w22Var3 = chatAttachAlertPhotoLayout.d;
                                    w22Var3.B();
                                    w22Var3.d3.t0(4, true, true, 0, 0, 0L, w22Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else {
                h72 h72Var = this.S;
                s62 s62Var = this.Q;
                if (i == 3) {
                    p72 p72Var = w22Var.w1;
                    if (p72Var != null) {
                        p72Var.g0();
                    }
                    Iterator it = hashMap.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((ks6) ((Map.Entry) it.next()).getValue()).M) {
                                z2 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                    final boolean z4 = !z2;
                    ol.e3(new Runnable(this) {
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
                                    w22 w22Var2 = chatAttachAlertPhotoLayout.d;
                                    a8 a8Var = chatAttachAlertPhotoLayout.n1;
                                    if (z5) {
                                        i2 = 2131751387;
                                    } else {
                                        i2 = 2131751111;
                                    }
                                    a8Var.setText(of6.M0(i2, null));
                                    if (z5) {
                                        a8Var.setIcon(2131232385);
                                        w22Var2.q2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            w22Var2.q2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    a8Var.setAnimatedIcon(2131624134);
                                    w22Var2.q2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        w22Var2.q2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.J1;
                                    a8 a8Var2 = chatAttachAlertPhotoLayout.p1;
                                    if (z5) {
                                        i3 = 2131745335;
                                    } else {
                                        i3 = 2131745336;
                                    }
                                    a8Var2.setText(of6.M0(i3, null));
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
                        if (entry.getValue() instanceof ks6) {
                            ks6 ks6Var = (ks6) entry.getValue();
                            ks6Var.M = z4;
                            ks6Var.R = false;
                            arrayList.add(Integer.valueOf(ks6Var.C));
                        }
                    }
                    s62Var.N(new j62((byte) 0, arrayList, z4));
                    if (w22Var.H1 != this) {
                        h72Var.f();
                    }
                    p72 p72Var2 = w22Var.w1;
                    if (p72Var2 != null) {
                        p72Var2.M.invalidate();
                    }
                } else if (i == 2) {
                    p72 p72Var3 = w22Var.w1;
                    if (p72Var3 != null) {
                        p72Var3.g0();
                    }
                    Iterator it2 = hashMap.entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((ks6) ((Map.Entry) it2.next()).getValue()).c()) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    final boolean z5 = !z;
                    ol.e3(new Runnable(this) {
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
                                    w22 w22Var2 = chatAttachAlertPhotoLayout.d;
                                    a8 a8Var = chatAttachAlertPhotoLayout.n1;
                                    if (z52) {
                                        i2 = 2131751387;
                                    } else {
                                        i2 = 2131751111;
                                    }
                                    a8Var.setText(of6.M0(i2, null));
                                    if (z52) {
                                        a8Var.setIcon(2131232385);
                                        w22Var2.q2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            w22Var2.q2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    a8Var.setAnimatedIcon(2131624134);
                                    w22Var2.q2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        w22Var2.q2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.J1;
                                    a8 a8Var2 = chatAttachAlertPhotoLayout.p1;
                                    if (z52) {
                                        i3 = 2131745335;
                                    } else {
                                        i3 = 2131745336;
                                    }
                                    a8Var2.setText(of6.M0(i3, null));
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
                        if (entry2.getValue() instanceof ks6) {
                            ks6 ks6Var2 = (ks6) entry2.getValue();
                            ks6Var2.z = Boolean.valueOf(z5);
                            ks6Var2.R = false;
                            arrayList2.add(Integer.valueOf(ks6Var2.C));
                        }
                    }
                    s62Var.N(new j62((byte) 1, arrayList2, z5));
                    if (w22Var.H1 != this) {
                        h72Var.f();
                    }
                    p72 p72Var4 = w22Var.w1;
                    if (p72Var4 != null) {
                        p72Var4.M.invalidate();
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
                            byte b = w22Var.Z1;
                            org.telegram.ui.ActionBar.e eVar3 = w22Var.k1;
                            if (b != 0) {
                                eVar3.startActivityForResult(createChooser, 14);
                            } else {
                                eVar3.startActivityForResult(createChooser, 1);
                            }
                        } else {
                            Intent intent3 = new Intent("android.intent.action.PICK");
                            intent3.setType("image/*");
                            byte b2 = w22Var.Z1;
                            org.telegram.ui.ActionBar.e eVar4 = w22Var.k1;
                            if (b2 != 0) {
                                eVar4.startActivityForResult(intent3, 14);
                            } else {
                                eVar4.startActivityForResult(intent3, 1);
                            }
                        }
                        w22Var.W(true);
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                } else if (i == 7) {
                    if (w22Var.H1 == w22Var.w1) {
                        z3 = false;
                    }
                    w22Var.s1(z3);
                } else if (i == 9) {
                    e5b.k1(getContext(), getStarsPrice(), true, new defpackage.c(this, (byte) 28), this.c);
                } else if (i >= 10) {
                    aw4 aw4Var = (aw4) this.h1.get(i - 10);
                    this.f1 = aw4Var;
                    aw4 aw4Var2 = this.g1;
                    TextView textView = this.O;
                    if (aw4Var == aw4Var2) {
                        textView.setText(of6.M0(2131752195, null));
                    } else {
                        textView.setText(aw4Var.c);
                    }
                    w22Var.E(true);
                    h72Var.f();
                    this.M.f();
                    this.R.g1(0, -(s62Var.getPaddingTop() - getTopScrollOffset()));
                }
            }
        }
    }

    public final boolean J0() {
        if (!this.K0) {
            w22 w22Var = this.d;
            if (!w22Var.G0) {
                if (!(w22Var.k1 instanceof bw1) && !w22Var.c2 && w22Var.Z1 != 2) {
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
        w22 w22Var = this.d;
        if (w22Var != null && (w22Var.k1 instanceof bw1)) {
            z = true;
        } else {
            z = false;
        }
        j0(z);
    }

    public final void K0(nc0 nc0Var, TLRPC.VideoSize videoSize, long j) {
        boolean z;
        w22 w22Var = this.d;
        lc0 lc0Var = new lc0(w22Var.V0, w22Var.R0);
        qr5 qr5Var = w22Var.R0;
        if (qr5Var != null && qr5Var.c == 2) {
            z = false;
        } else {
            z = true;
        }
        lc0Var.R = z;
        w22Var.k1.presentFragment(lc0Var);
        if (nc0Var != null) {
            lc0Var.q0(nc0Var);
        }
        if (videoSize != null) {
            lc0Var.r0(videoSize);
        }
        if (j != 0) {
            lc0Var.p0(j);
        }
        lc0Var.J = new f11(this, lc0Var, (byte) 25);
    }

    @Override
    public final void L() {
        ShutterButton shutterButton = this.w0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.c1;
        c72 c72Var = this.e0;
        hqa hqaVar = hqa.a;
        hqa hqaVar2 = hqa.b;
        if (!z) {
            if (c72Var != null && shutterButton.getState() == hqaVar2) {
                E0();
                CameraController.getInstance().stopVideoRecording(this.e0.getCameraSession(), false);
                shutterButton.a(hqaVar);
            }
            if (this.n0) {
                p0(false);
            }
            v0(true);
            return;
        }
        if (c72Var != null && shutterButton.getState() == hqaVar2) {
            shutterButton.a(hqaVar);
        }
        this.c1 = false;
    }

    public final void L0() {
        boolean z;
        boolean z2;
        float f;
        w22 w22Var = this.d;
        if (!w22Var.g3 && this.H0 && CameraView.isCameraAllowed()) {
            if (this.e0 == null) {
                boolean z3 = !fc6.e(360928);
                Context context = getContext();
                Boolean bool = this.A0;
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    z = w22Var.Y2;
                }
                c72 c72Var = new c72(this, context, z, z3);
                this.e0 = c72Var;
                org.telegram.ui.ActionBar.e eVar = w22Var.k1;
                if ((eVar instanceof bw1) && ((bw1) eVar).y()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c72Var.setRecordFile(ol.t0(z2));
                this.e0.setFocusable(true);
                this.e0.setFpsLimit(30);
                this.e0.setOutlineProvider(new am0(this, (byte) 4));
                this.e0.setClipToOutline(true);
                this.e0.setContentDescription(of6.M0(2131754847, null));
                ty tyVar = w22Var.b;
                int i = this.W0;
                tyVar.addView(this.e0, tyVar.indexOfChild(w22Var.d) + 1, new FrameLayout.LayoutParams(i, i));
                this.e0.setDelegate(new w62(this));
                c72 c72Var2 = this.e0;
                if (this.H0) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                c72Var2.setAlpha(f);
                this.e0.setEnabled(this.H0);
                if (this.c0) {
                    this.e0.setVisibility(8);
                }
                if (!this.n0) {
                    k0();
                }
                s62 s62Var = this.Q;
                if (s62Var != null) {
                    s62Var.invalidate();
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
                ol.r(runnable);
            }
            f62 f62Var = new f62(this, (byte) 1);
            this.z0 = f62Var;
            ol.e3(f62Var, 2000L);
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
            this.y0.addListener(new r62(this, (byte) 1));
            this.y0.start();
            if (z) {
                f62 f62Var2 = new f62(this, (byte) 2);
                this.z0 = f62Var2;
                ol.e3(f62Var2, 2000L);
            }
        }
    }

    @Override
    public final void N(int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.N(int, int):void");
    }

    public final void N0() {
        List list;
        x62 x62Var = this.N;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = x62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.H0) {
            if (this.i1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean J0 = J0();
                dx4 dx4Var = this.i1;
                if (J0) {
                    list = dx4Var.h;
                } else {
                    list = dx4Var.i;
                }
            }
            ArrayList arrayList = new ArrayList(list);
            this.h1 = arrayList;
            Collections.sort(arrayList, new h01(list, (byte) 2));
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
                aw4 aw4Var = (aw4) this.h1.get(i);
                sc scVar = new sc(getContext(), O1.a(aw4Var.d), aw4Var.c, aw4Var.e.length, this.c);
                x62Var.getPopupLayout().addView(scVar);
                scVar.setOnClickListener(new w0(this, i + 10, (byte) 4));
            }
        }
        this.d.E(true);
    }

    @Override
    public final void O() {
        w22 w22Var = this.d;
        if (w22Var.isShowing() && !w22Var.N && !PhotoViewer.r0().V0()) {
            j0(false);
        }
    }

    public final void O0() {
        s62 s62Var = this.Q;
        if (s62Var != null) {
            for (int i = 0; i < s62Var.getChildCount(); i++) {
                View childAt = s62Var.getChildAt(i);
                if (childAt instanceof cd8) {
                    ((cd8) childAt).a.invalidate();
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
        if (this.d.k1 instanceof bw1) {
            s62 s62Var = this.Q;
            int childCount = s62Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = M1;
                if (i >= childCount) {
                    break;
                }
                View childAt = s62Var.getChildAt(i);
                if (childAt instanceof cd8) {
                    cd8 cd8Var = (cd8) childAt;
                    ks6 t0 = t0(((Integer) cd8Var.getTag()).intValue());
                    if (t0 != null) {
                        cd8Var.setNum(arrayList.indexOf(Integer.valueOf(t0.C)));
                    }
                }
                i++;
            }
            s62 s62Var2 = this.K;
            int childCount2 = s62Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = s62Var2.getChildAt(i2);
                if (childAt2 instanceof cd8) {
                    cd8 cd8Var2 = (cd8) childAt2;
                    ks6 t02 = t0(((Integer) cd8Var2.getTag()).intValue());
                    if (t02 != null) {
                        cd8Var2.setNum(arrayList.indexOf(Integer.valueOf(t02.C)));
                    }
                }
            }
        }
    }

    @Override
    public final boolean Q(int i) {
        if (this.n0) {
            if (i == 24 || i == 25 || i == 79 || i == 85) {
                ((q62) this.w0.getDelegate()).a();
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Q0() {
        ArrayList arrayList;
        h72 h72Var;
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
        w22 w22Var = this.d;
        org.telegram.ui.ActionBar.e eVar = w22Var.k1;
        org.telegram.ui.ActionBar.e eVar2 = w22Var.k1;
        if (eVar instanceof bw1) {
            s62 s62Var = this.Q;
            int childCount = s62Var.getChildCount();
            int i2 = 0;
            while (true) {
                arrayList = M1;
                h72Var = this.S;
                hashMap = L1;
                int i3 = -1;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = s62Var.getChildAt(i2);
                if (childAt instanceof cd8) {
                    cd8 cd8Var = (cd8) childAt;
                    int S = RecyclerView.S(childAt);
                    if (h72Var.f && S > this.Y0) {
                        S--;
                    }
                    if (h72Var.d && this.f1 == this.g1) {
                        S--;
                    }
                    ks6 t0 = t0(S);
                    if (t0 != null && t0.M) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    cd8Var.setHasSpoiler(z5);
                    if (t0 != null && t0.c()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    cd8Var.setHighQuality(z6);
                    if ((eVar2 instanceof bw1) && w22Var.X2) {
                        if (t0 != null) {
                            i3 = arrayList.indexOf(Integer.valueOf(t0.C));
                        }
                        if (t0 != null && hashMap.containsKey(Integer.valueOf(t0.C))) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        cd8Var.c(i3, z8, true);
                    } else {
                        if (t0 != null && hashMap.containsKey(Integer.valueOf(t0.C))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        cd8Var.c(-1, z7, true);
                    }
                }
                i2++;
            }
            s62 s62Var2 = this.K;
            int childCount2 = s62Var2.getChildCount();
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = s62Var2.getChildAt(i4);
                if (childAt2 instanceof cd8) {
                    cd8 cd8Var2 = (cd8) childAt2;
                    int S2 = RecyclerView.S(childAt2);
                    if (h72Var.f && S2 > this.Y0) {
                        S2--;
                    }
                    if (h72Var.d && this.f1 == this.g1) {
                        S2--;
                    }
                    ks6 t02 = t0(S2);
                    if (t02 != null && t02.M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cd8Var2.setHasSpoiler(z);
                    if (t02 != null && t02.c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    cd8Var2.setHighQuality(z2);
                    if ((eVar2 instanceof bw1) && w22Var.X2) {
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
                        cd8Var2.c(i, z4, true);
                    } else {
                        if (t02 != null && hashMap.containsKey(Integer.valueOf(t02.C))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        cd8Var2.c(-1, z3, true);
                    }
                }
            }
        }
    }

    public final void R0(boolean z) {
        TextView textView = this.B0;
        if (textView != null) {
            w22 w22Var = this.d;
            byte b = w22Var.Z1;
            cy0 cy0Var = w22Var.v2;
            if (b == 0 && !w22Var.c2 && !w22Var.I0) {
                HashMap hashMap = L1;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                for (Map.Entry entry : hashMap.entrySet()) {
                    if (((ks6) entry.getValue()).b) {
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
                        textView.setText(of6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                        if (max != this.b0 || z) {
                            cy0Var.setText(of6.G(max, "MediaSelected", new Object[0]));
                        }
                    } else {
                        textView.setText(of6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                        if (max != this.b0 || z) {
                            cy0Var.setText(of6.G(max, "VideosSelected", new Object[0]));
                        }
                    }
                } else {
                    textView.setText(of6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                    if (max != this.b0 || z) {
                        cy0Var.setText(of6.G(max, "PhotosSelected", new Object[0]));
                    }
                }
                if (max > 1) {
                    z2 = true;
                }
                w22Var.N0 = z2;
                w22Var.E(true);
                this.b0 = max;
            }
        }
    }

    @Override
    public final void T(k22 k22Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.H1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.N.setVisibility(0);
        boolean z = k22Var instanceof p72;
        TextView textView = this.O;
        if (!z) {
            o0();
            textView.setAlpha(1.0f);
        } else {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(j63.j);
            this.H1 = interpolator;
            interpolator.start();
        }
        w22 w22Var = this.d;
        w22Var.g2.setTitle("");
        w22Var.E(true);
        if (!z) {
            this.R.g1(0, 0);
        }
        k0();
        F0();
    }

    @Override
    public final void U() {
        this.c0 = false;
        c72 c72Var = this.e0;
        if (c72Var != null) {
            c72Var.setVisibility(0);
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
    public final void b0(uq uqVar) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (!this.p0 && !this.n0 && this.S.e && !this.a1 && !this.b1) {
            z = false;
        } else {
            z = true;
        }
        uqVar.d(z);
        c72 c72Var = this.e0;
        if (c72Var != null && c72Var.isInited() && !this.c0) {
            z2 = true;
        } else {
            z2 = false;
        }
        uqVar.d(z2);
        if (this.e0 == null) {
            z3 = false;
        }
        uqVar.d(z3);
    }

    @Override
    public final void c(Editable editable) {
        ks6 ks6Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = M1;
            if (i < arrayList.size()) {
                if (i == 0) {
                    Object obj = arrayList.get(i);
                    HashMap hashMap = L1;
                    Object obj2 = hashMap.get(obj);
                    if (obj2 instanceof ks6) {
                        ks6 clone = ((ks6) obj2).clone();
                        CharSequence[] charSequenceArr = {editable};
                        clone.n = gw6.d0(xgc.t0).Y(charSequenceArr, false, true);
                        clone.a = charSequenceArr[0];
                        ks6Var = clone;
                    } else {
                        boolean z = obj2 instanceof os6;
                        ks6Var = obj2;
                        if (z) {
                            os6 clone2 = ((os6) obj2).clone();
                            CharSequence[] charSequenceArr2 = {editable};
                            clone2.n = gw6.d0(xgc.t0).Y(charSequenceArr2, false, true);
                            clone2.I = charSequenceArr2[0];
                            ks6Var = clone2;
                        }
                    }
                    hashMap.put(obj, ks6Var);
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
        if (i == ds7.o4) {
            j0(false);
        }
    }

    @Override
    public final boolean e() {
        for (Map.Entry entry : L1.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof ks6) {
                if (((ks6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof os6) && ((os6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final int e0(ks6 ks6Var, int i) {
        boolean z;
        Integer valueOf = Integer.valueOf(ks6Var.C);
        HashMap hashMap = L1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = M1;
        if (containsKey) {
            ks6Var.N = 0L;
            ks6Var.M = false;
            ks6Var.O = null;
            ks6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            R0(false);
            P0();
            if (i >= 0) {
                ks6Var.e();
                this.w1.X(i);
            }
            return indexOf;
        }
        ks6Var.N = getStarsPrice();
        if (getStarsPrice() > 0) {
            z = true;
        } else {
            z = false;
        }
        ks6Var.M = z;
        ks6Var.R = false;
        if (u0()) {
            ks6Var.O = Boolean.valueOf(!h0());
        }
        ks6Var.z = Boolean.valueOf(ks6Var.c());
        boolean l0 = l0(true);
        hashMap.put(valueOf, ks6Var);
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
        c72 c72Var = this.e0;
        if (c72Var != null) {
            if (!this.n0) {
                c72Var.setTranslationX(this.j0[0]);
            }
            int i = this.W0;
            int M = ol.M(2.0f) + (i << 1);
            if (!this.n0) {
                this.e0.setClipTop((int) this.l0);
                this.e0.setClipBottom((int) this.m0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
                if (layoutParams.height != M || layoutParams.width != i) {
                    layoutParams.width = i;
                    layoutParams.height = M;
                    this.e0.setLayoutParams(layoutParams);
                    ol.d3(new fz1(this, layoutParams, (byte) 20));
                }
            }
        }
    }

    public final void g0() {
        boolean z;
        View view;
        dw4 dw4Var;
        int i;
        aw4 aw4Var;
        boolean z2;
        boolean z3;
        int i2;
        aw4 aw4Var2;
        aw4 aw4Var3;
        aw4 aw4Var4;
        if (this.j1 == null) {
            return;
        }
        if (PhotoViewer.r0().V0() && !MediaController.Z1) {
            ol.e3(this.k1, 500L);
            return;
        }
        dx4 dx4Var = this.j1;
        bo boVar = null;
        this.j1 = null;
        aw4 aw4Var5 = this.f1;
        if (aw4Var5 == this.g1) {
            z = true;
        } else {
            z = false;
        }
        h72 h72Var = this.S;
        Object[] O = h72Var.O();
        xr0 xr0Var = this.R;
        int K0 = xr0Var.K0();
        if (K0 != -1) {
            view = xr0Var.m(K0);
        } else {
            view = null;
        }
        s62 s62Var = this.Q;
        if (view != null) {
            i = zc9.y(view) - s62Var.getPaddingTop();
            if (K0 < O.length) {
                Object obj = O[K0];
                if ((obj instanceof dw4) && (aw4Var4 = this.f1) != null) {
                    dw4[] dw4VarArr = aw4Var4.e;
                    if (dw4VarArr.length > 0 && obj != dw4VarArr[0]) {
                        dw4Var = (dw4) obj;
                    }
                }
            }
            dw4Var = null;
        } else {
            dw4Var = null;
            i = 0;
            K0 = -1;
        }
        this.i1 = dx4Var;
        O1.c(dx4Var, new k32((byte) 8));
        if (dx4Var == null) {
            aw4Var = null;
        } else if (J0()) {
            aw4Var = dx4Var.e;
        } else {
            aw4Var = dx4Var.f;
        }
        this.g1 = aw4Var;
        aw4 aw4Var6 = this.f1;
        w22 w22Var = this.d;
        if (aw4Var6 != null && !z && (w22Var == null || !w22Var.H0)) {
            aw4 d = dx4Var.d(aw4Var6);
            if (d != null) {
                aw4Var3 = d;
            } else {
                aw4Var3 = this.g1;
            }
            this.f1 = aw4Var3;
            if (d == null) {
                this.O.setText(of6.M0(2131752195, null));
            }
        } else {
            this.f1 = aw4Var;
        }
        this.m1 = false;
        this.T.c();
        if (aw4Var5 != null && (aw4Var2 = this.f1) != null && aw4Var5.a == aw4Var2.a && aw4Var5.b == aw4Var2.b) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (s62Var.H && w22Var.isShowing() && w22Var.H1 == this) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && z3) {
            dw4[] dw4VarArr2 = aw4Var5.e;
            dw4[] dw4VarArr3 = this.f1.e;
            ?? obj2 = new Object();
            obj2.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= dw4VarArr2.length && i4 >= dw4VarArr3.length) {
                    break;
                } else if (i3 < dw4VarArr2.length && i4 < dw4VarArr3.length) {
                    dw4 dw4Var2 = dw4VarArr2[i3];
                    dw4 dw4Var3 = dw4VarArr3[i4];
                    if (dw4Var2 != dw4Var3) {
                        int a = dw4.a(dw4Var2, dw4Var3);
                        if (a == 0) {
                            if (!dw4Var2.c(dw4Var3)) {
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
                } else if (i3 < dw4VarArr2.length) {
                    obj2.a(0, i4, dw4VarArr2.length - i3);
                    i3 = dw4VarArr2.length;
                } else {
                    obj2.a(1, i4, dw4VarArr3.length - i4);
                    i4 = dw4VarArr3.length;
                }
            }
            boVar = new bo(obj2.a, obj2.b, obj2.c, (int[]) obj2.e);
        }
        Object[] O2 = h72Var.O();
        if (boVar != null && boVar.d + boVar.e <= 300) {
            i2 = 0;
            a38.a(new u62(O, O2), false).c(h72Var);
            h72Var.m(0, h72Var.b());
        } else {
            i2 = 0;
            h72Var.f();
        }
        if (K0 != -1 && z2 && z3) {
            if (dw4Var != null) {
                while (true) {
                    if (i2 >= O2.length) {
                        break;
                    }
                    Object obj3 = O2[i2];
                    if (obj3 instanceof dw4) {
                        dw4 dw4Var4 = (dw4) obj3;
                        if (dw4Var4.a == dw4Var.a && dw4Var4.c == dw4Var.c) {
                            K0 = i2;
                            break;
                        }
                    }
                    i2++;
                }
            }
            if (K0 < O2.length) {
                xr0Var.g1(K0, i);
            }
        }
        this.M.f();
        N0();
    }

    public List<Object> getAllPhotosArray() {
        aw4 aw4Var = this.f1;
        ArrayList arrayList = K1;
        if (aw4Var != null) {
            return new sw4(arrayList, this.f1.e, O1);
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
        s62 s62Var = this.Q;
        int childCount = s62Var.getChildCount();
        e54 e54Var = this.T;
        if (childCount <= 0) {
            s62Var.setTopGlowOffset(s62Var.getPaddingTop());
            e54Var.setTranslationY(0.0f);
            return Integer.MAX_VALUE;
        }
        View childAt = s62Var.getChildAt(0);
        vb9 vb9Var = (vb9) s62Var.H(childAt);
        int top = childAt.getTop() - this.I1;
        int M = ol.M(7.0f);
        if (top < ol.M(7.0f) || vb9Var == null || vb9Var.b() != 0) {
            top = M;
        }
        e54Var.setTranslationY(s62Var.getTranslationY() + ((((getMeasuredHeight() - top) - ol.M(50.0f)) - e54Var.getMeasuredHeight()) / 2.0f) + top);
        s62Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return ol.M(56.0f) + getListTopPadding();
    }

    @Override
    public r22 getHeaderSpec() {
        CharSequence charSequence;
        r22 headerSpec = super.getHeaderSpec();
        f62 f62Var = null;
        TextView textView = this.O;
        if (textView != null) {
            charSequence = textView.getText();
        } else {
            charSequence = null;
        }
        headerSpec.a = charSequence;
        ArrayList arrayList = this.h1;
        if (arrayList != null && !arrayList.isEmpty()) {
            f62Var = this.z1;
        }
        headerSpec.b = f62Var;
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
            if (obj instanceof ks6) {
                ks6 ks6Var = (ks6) obj;
                if (!ks6Var.b && ks6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : L1.values()) {
            if (obj instanceof ks6) {
                ks6 ks6Var = (ks6) obj;
                if (ks6Var.c() && !ks6Var.b && ks6Var.s == null) {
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
            return ((ks6) ((Map.Entry) it.next()).getValue()).N;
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
        rtb rtbVar = this.c;
        this.T.setTextColor(wtb.v0(i5, rtbVar));
        int i6 = wtb.A5;
        s62 s62Var = this.Q;
        uub.H(s62Var, i6, rtbVar);
        s62Var.L(0);
        uub.X(this.O, i, rtbVar);
        if (z) {
            i2 = wtb.Yg;
        } else {
            i2 = wtb.E8;
        }
        int v0 = wtb.v0(i2, rtbVar);
        x62 x62Var = this.N;
        x62Var.O(v0, false);
        if (z) {
            i3 = wtb.Yg;
        } else {
            i3 = wtb.E8;
        }
        x62Var.O(wtb.v0(i3, rtbVar), true);
        if (z) {
            i4 = wtb.ah;
        } else {
            i4 = wtb.G8;
        }
        x62Var.I(wtb.v0(i4, rtbVar));
        wtb.A1(wtb.v0(i, rtbVar), this.P);
    }

    @Override
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.T);
    }

    public final void j0(boolean z) {
        org.telegram.ui.ActionBar.e eVar;
        boolean z2;
        h72 h72Var;
        w22 w22Var = this.d;
        boolean z3 = w22Var.W0;
        org.telegram.ui.ActionBar.e eVar2 = w22Var.k1;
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
                if (!lka.u0) {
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
                        if (z || lka.K0) {
                            CameraController.getInstance().initCamera(null);
                        }
                        z6 = CameraController.getInstance().isCameraInitied();
                        this.Z0 = z6;
                    }
                }
                if ((z4 != z6 || z5 != this.a1) && (h72Var = this.S) != null) {
                    h72Var.f();
                }
                if (!w22Var.W0 && w22Var.isShowing() && this.Z0 && w22Var.f.b != 0 && !this.n0) {
                    L0();
                }
            }
        }
    }

    public final void k0() {
        od9 L;
        float[] fArr;
        float f;
        float f2;
        float f3;
        if (!PhotoViewer.C0() || PhotoViewer.r0().o5 == null || !PhotoViewer.r0().o5.W) {
            c72 c72Var = this.e0;
            if (c72Var != null) {
                c72Var.invalidateOutline();
            }
            s62 s62Var = this.Q;
            od9 L2 = s62Var.L(this.Y0 - 1);
            if (L2 != null) {
                L2.a.invalidateOutline();
            }
            if ((!this.S.d || !this.Z0 || this.f1 != this.g1) && (L = s62Var.L(0)) != null) {
                L.a.invalidateOutline();
            }
            c72 c72Var2 = this.e0;
            if (c72Var2 != null) {
                c72Var2.invalidate();
            }
            w22 w22Var = this.d;
            a72 a72Var = this.g0;
            if (a72Var != null) {
                ((ViewGroup.MarginLayoutParams) a72Var.getLayoutParams()).topMargin = ol.M(2.0f) + w22Var.T.c;
            }
            if (!this.Z0) {
                return;
            }
            int childCount = s62Var.getChildCount();
            int i = 0;
            while (true) {
                fArr = this.j0;
                if (i >= childCount) {
                    break;
                }
                View childAt = s62Var.getChildAt(i);
                if (childAt instanceof wc8) {
                    if (childAt.isAttachedToWindow()) {
                        float y = getY() + s62Var.getY() + childAt.getY();
                        float y2 = w22Var.d.getY() + y;
                        float x = (w22Var.d.getX() + (getX() + (s62Var.getX() + childAt.getX()))) - w22Var.T.b;
                        w22Var.T();
                        xy xyVar = w22Var.f3;
                        if (xyVar.F > 0.0f) {
                            f = xyVar.E;
                        } else {
                            f = xyVar.u;
                        }
                        lc1 lc1Var = w22Var.G4;
                        if (lc1Var != null && lc1Var.g()) {
                            f = Math.max(f, w22Var.G4.e() + w22Var.G4.getY());
                        }
                        if (y < f) {
                            f2 = f - y;
                        } else {
                            f2 = 0.0f;
                        }
                        if (f2 != this.l0) {
                            this.l0 = f2;
                            c72 c72Var3 = this.e0;
                            if (c72Var3 != null) {
                                c72Var3.invalidateOutline();
                                this.e0.invalidate();
                            }
                        }
                        if (xyVar.H > 0.0f) {
                            f3 = xyVar.G;
                        } else {
                            f3 = xyVar.e;
                        }
                        lc1 lc1Var2 = w22Var.G4;
                        if (lc1Var2 != null) {
                            f3 -= lc1Var2.d() - ol.M(6.0f);
                        }
                        if (childAt.getMeasuredHeight() + y > f3) {
                            this.m0 = Math.min(-ol.M(5.0f), y - f3) + childAt.getMeasuredHeight();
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
                c72 c72Var4 = this.e0;
                if (c72Var4 != null) {
                    c72Var4.invalidateOutline();
                    this.e0.invalidate();
                }
            }
            fArr[0] = ol.M(-400.0f);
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
                if (!(obj instanceof ks6)) {
                    break;
                }
                e0((ks6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean m0(ks6 ks6Var) {
        boolean z = this.I0;
        rtb rtbVar = this.c;
        w22 w22Var = this.d;
        if (!z && ks6Var.b) {
            if (!w22Var.L()) {
                ttb.x(null, 2131749301, new b41(w22Var.y2, rtbVar), null);
                return true;
            }
        } else if (!this.J0 && !ks6Var.b) {
            if (!w22Var.L()) {
                ttb.x(null, 2131749305, new b41(w22Var.y2, rtbVar), null);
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
        String M0 = of6.M0(2131751111, null);
        a8 a8Var = this.n1;
        a8Var.setText(M0);
        a8Var.setAnimatedIcon(2131624134);
        this.d.q2.S(1);
        HashMap hashMap = L1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                ((ks6) entry.getValue()).e();
            }
            hashMap.clear();
            M1.clear();
        }
        ArrayList arrayList = K1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ks6 ks6Var = (ks6) arrayList.get(i);
                new File(ks6Var.I).delete();
                if (ks6Var.h != null) {
                    new File(ks6Var.h).delete();
                }
                if (ks6Var.c != null) {
                    new File(ks6Var.c).delete();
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
            h72 h72Var = this.S;
            if (h72Var != null) {
                h72Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        k0();
    }

    public final void p0(boolean z) {
        boolean z2;
        c72 c72Var;
        if (!this.E0 && this.e0 != null) {
            int i = this.W0;
            int[] iArr = this.r0;
            iArr[1] = i;
            iArr[2] = ol.M(2.0f) + (i << 1);
            Runnable runnable = this.z0;
            if (runnable != null) {
                ol.r(runnable);
                this.z0 = null;
            }
            if (ol.B(wtb.v0(wtb.a7, this.c)) > 0.721d) {
                z2 = true;
            } else {
                z2 = false;
            }
            ol.j3(this.d, z2);
            TextView textView = this.B0;
            s62 s62Var = this.K;
            gd gdVar = this.v0;
            s62 s62Var2 = this.Q;
            ImageView[] imageViewArr = this.h0;
            iad iadVar = this.x0;
            if (z) {
                this.C1 = this.e0.getTranslationY();
                this.p0 = true;
                if (s62Var2 != null) {
                    s62Var2.invalidate();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(gdVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(iadVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(s62Var, property, 0.0f));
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
                animatorSet.setInterpolator(j63.f);
                animatorSet.addListener(new r62(this, (byte) 3));
                animatorSet.start();
            } else {
                this.B1 = false;
                setAlertKeepScreenOn(false);
                setCameraOpenProgress(0.0f);
                iArr[0] = 0;
                setCameraOpenProgress(0.0f);
                gdVar.setAlpha(0.0f);
                gdVar.setVisibility(8);
                iadVar.setAlpha(0.0f);
                iadVar.setTag(null);
                iadVar.setVisibility(8);
                s62Var.setAlpha(0.0f);
                textView.setAlpha(0.0f);
                s62Var.setVisibility(8);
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
                c72 c72Var2 = this.e0;
                if (c72Var2 != null) {
                    c72Var2.setFpsLimit(30);
                    this.e0.setSystemUiVisibility(1024);
                }
                if (s62Var2 != null) {
                    s62Var2.invalidate();
                }
            }
            c72 c72Var3 = this.e0;
            if (c72Var3 != null) {
                c72Var3.setImportantForAccessibility(0);
            }
            s62Var2.setImportantForAccessibility(0);
            if (!fc6.e(360928) && (c72Var = this.e0) != null) {
                c72Var.showTexture(false, z);
            }
        }
    }

    @Override
    public final int q() {
        return 1;
    }

    public final float q0(View view) {
        float f;
        w22 w22Var = this.d;
        xy xyVar = w22Var.f3;
        if (xyVar.H > 0.0f) {
            f = xyVar.G;
        } else {
            f = xyVar.e;
        }
        return ol.S1(w22Var.d.getY() + f, w22Var.b.getHeight(), this.q0) - view.getY();
    }

    public final float r0(View view) {
        float f;
        w22 w22Var = this.d;
        xy xyVar = w22Var.f3;
        if (xyVar.F > 0.0f) {
            f = xyVar.E;
        } else {
            f = xyVar.u;
        }
        return ol.S1(w22Var.d.getY() + f, 0.0f, this.q0) - view.getY();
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

    public final cd8 s0(int i) {
        s62 s62Var = this.Q;
        int childCount = s62Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = s62Var.getChildAt(i2);
            if (childAt.getTop() < s62Var.getMeasuredHeight() - this.d.i0() && (childAt instanceof cd8)) {
                cd8 cd8Var = (cd8) childAt;
                if (cd8Var.getImageView().getTag() != null && ((Integer) cd8Var.getImageView().getTag()).intValue() == i) {
                    return cd8Var;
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
        w22 w22Var = this.d;
        w22Var.getClass();
        ty tyVar = w22Var.b;
        float width = tyVar.getWidth();
        float height = tyVar.getHeight();
        float[] fArr = this.j0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.C1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
        float textureHeight = this.e0.getTextureHeight(f2, f3) / this.e0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.B1;
        c72 c72Var = this.e0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            c72Var.getTextureView().setScaleX(f10);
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
            c72Var.getTextureView().setScaleX(1.0f);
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
                ks6 ks6Var = (ks6) entry.getValue();
                ks6Var.N = j;
                if (j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                ks6Var.M = z;
                ks6Var.R = false;
            }
        }
        P(getSelectedItemsCount());
        if (l0(false)) {
            Q0();
        }
    }

    @Override
    public void setTranslationY(float f) {
        w22 w22Var = this.d;
        if (w22Var.E == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            s62 s62Var = this.Q;
            int childCount = s62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = s62Var.getChildAt(i);
                if (childAt instanceof cd8) {
                    cd8 cd8Var = (cd8) childAt;
                    float f3 = 1.0f + f2;
                    cd8Var.getCheckBox().setScaleX(f3);
                    cd8Var.getCheckBox().setScaleY(f3);
                }
            }
        }
        super.setTranslationY(f);
        w22Var.d.invalidate();
        invalidate();
    }

    @Override
    public final void t() {
        k0();
        c72 c72Var = this.e0;
        if (c72Var != null) {
            c72Var.invalidateOutline();
            this.e0.invalidate();
        }
        invalidate();
    }

    public final ks6 t0(int i) {
        if (i >= 0) {
            ArrayList arrayList = K1;
            int size = arrayList.size();
            if (i < size) {
                return (ks6) arrayList.get(i);
            }
            int i2 = i - size;
            aw4 aw4Var = this.f1;
            if (aw4Var != null) {
                dw4[] dw4VarArr = aw4Var.e;
                if (i2 < dw4VarArr.length) {
                    return O1.a(dw4VarArr[i2]);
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
        c72 c72Var;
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
                    s62 s62Var = this.K;
                    TextView textView = this.B0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.h0;
                    gd gdVar = this.v0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.O0 && motionEvent.getPointerCount() == 2 && !this.U0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (!this.P0) {
                                if (Math.abs(hypot - this.M0) >= ol.a1(false, 0.4f)) {
                                    this.M0 = hypot;
                                    this.P0 = true;
                                    return true;
                                }
                            } else if (this.e0 != null) {
                                this.M0 = hypot;
                                float M = this.N0 + ((hypot - this.M0) / ol.M(100.0f));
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
                                if (Math.abs(f2) > ol.a1(false, 0.4f)) {
                                    this.T0 = false;
                                    this.U0 = true;
                                    return true;
                                }
                            } else if (this.U0 && (c72Var = this.e0) != null) {
                                c72Var.setTranslationY(c72Var.getTranslationY() + f2);
                                this.R0 = y;
                                iadVar.setTag(null);
                                Runnable runnable = this.z0;
                                if (runnable != null) {
                                    ol.r(runnable);
                                    this.z0 = null;
                                }
                                if (gdVar.getTag() == null) {
                                    gdVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(gdVar, property, 0.0f), ObjectAnimator.ofFloat(iadVar, property, 0.0f), ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 0.0f), ObjectAnimator.ofFloat(s62Var, property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(j63.f);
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
                            c72 c72Var2 = this.e0;
                            if (c72Var2 != null) {
                                if (Math.abs(c72Var2.getTranslationY()) > this.e0.getMeasuredHeight() / 6.0f) {
                                    p0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.e0, View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(gdVar, property, 1.0f), ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(s62Var, property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.u0);
                                animatorSet2.start();
                                gdVar.setTag(null);
                                return true;
                            }
                        } else {
                            c72 c72Var3 = this.e0;
                            if (c72Var3 != null && !this.P0) {
                                c72Var3.getLocationOnScreen(this.k0);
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
        ds7.e().n(this, ds7.o4);
        hx4.a().c(this.l1);
        ol.r(this.k1);
        this.j1 = null;
    }

    public final void v0(boolean z) {
        if (this.Z0 && this.e0 != null) {
            G0();
            d72 d72Var = this.f0;
            d72Var.j();
            d72Var.e = -1;
            c72 c72Var = this.e0;
            c72Var.setDelegate(null);
            c72Var.destroy(z, null);
            AnimatorSet animatorSet = this.d0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.d0 = null;
            }
            this.e0 = null;
            ol.e3(new fz1(this, c72Var, (byte) 19), 300L);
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
        Activity X = ol.X(getContext());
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
        w22 w22Var = this.d;
        org.telegram.ui.ActionBar.e eVar = w22Var.k1;
        if ((eVar instanceof bw1) && ((bw1) eVar).g4 == 5) {
            return eVar.getMessagesController().l4.r0.f() - ((bw1) w22Var.k1).M6.size();
        }
        return Integer.MAX_VALUE;
    }

    public final void z0(int r13, android.content.Intent r14, java.lang.String r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.z0(int, android.content.Intent, java.lang.String):void");
    }
}
