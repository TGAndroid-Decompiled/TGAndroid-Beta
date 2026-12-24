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
public class ChatAttachAlertPhotoLayout extends i22 implements tw7 {
    public static boolean Q1;
    public static final ArrayList R1 = new ArrayList();
    public static final HashMap S1 = new HashMap();
    public static final ArrayList T1 = new ArrayList();
    public static int U1 = -1;
    public static final en4 V1 = new en4((byte) 2);
    public Boolean A0;
    public final qo A1;
    public final TextView B0;
    public boolean B1;
    public final TextView C0;
    public final v62 C1;
    public final ImageView D0;
    public final vh D1;
    public boolean E0;
    public xv6 E1;
    public boolean F0;
    public final f62 F1;
    public boolean G0;
    public ObjectAnimator G1;
    public boolean H0;
    public boolean H1;
    public boolean I0;
    public float I1;
    public final boolean J;
    public boolean J0;
    public float J1;
    public final s62 K;
    public boolean K0;
    public float K1;
    public final ys L;
    public boolean L0;
    public float L1;
    public final i72 M;
    public float M0;
    public float M1;
    public final x62 N;
    public float N0;
    public int N1;
    public final TextView O;
    public boolean O0;
    public ViewPropertyAnimator O1;
    public final Drawable P;
    public boolean P0;
    public int P1;
    public final s62 Q;
    public final Rect Q0;
    public final r32 R;
    public float R0;
    public final i72 S;
    public boolean S0;
    public final a64 T;
    public boolean T0;
    public final gj9 U;
    public boolean U0;
    public int V;
    public boolean V0;
    public boolean W;
    public int W0;
    public int X0;
    public final q22 Y0;
    public int Z0;
    public byte a0;
    public final pc5 a1;
    public int b0;
    public final tc5 b1;
    public boolean c0;
    public final q22 c1;
    public AnimatorSet d0;
    public int d1;
    public d72 e0;
    public int e1;
    public final e72 f0;
    public boolean f1;
    public final b72 g0;
    public boolean g1;
    public final ImageView[] h0;
    public boolean h1;
    public boolean i0;
    public boolean i1;
    public final float[] j0;
    public boolean j1;
    public final int[] k0;
    public int k1;
    public float l0;
    public px4 l1;
    public float m0;
    public px4 m1;
    public boolean n0;
    public ArrayList n1;
    public boolean o0;
    public sy4 o1;
    public boolean p0;
    public sy4 p1;
    public float q0;
    public final f62 q1;
    public final int[] r0;
    public final f72 r1;
    public int s0;
    public boolean s1;
    public p62 t0;
    public final c8 t1;
    public final DecelerateInterpolator u0;
    public final c8 u1;
    public final kd v0;
    public final c8 v1;
    public final ShutterButton w0;
    public final c8 w1;
    public final eid x0;
    public final c8 x1;
    public AnimatorSet y0;
    public final gd7 y1;
    public Runnable z0;
    public final boolean z1;

    public ChatAttachAlertPhotoLayout(u22 u22Var, Context context, boolean z, boolean z2, k0c k0cVar) {
        super(u22Var, k0cVar, context);
        boolean z3;
        this.h0 = new ImageView[2];
        this.j0 = new float[2];
        this.k0 = new int[2];
        this.r0 = new int[5];
        this.u0 = new DecelerateInterpolator(1.5f);
        this.A0 = null;
        this.Q0 = new Rect();
        this.W0 = bm.M(80.0f);
        this.X0 = 3;
        this.Y0 = new q22();
        this.c1 = new q22();
        this.q1 = new f62(this, (byte) 4);
        f72 f72Var = new f72(this);
        this.r1 = f72Var;
        this.s1 = true;
        this.A1 = new qo((int[]) null);
        this.C1 = new v62(this);
        this.F1 = new f62(this, (byte) 5);
        this.N1 = 0;
        this.z1 = z;
        this.J = z2;
        ArrayList arrayList = wy4.a().c;
        if (!arrayList.contains(f72Var)) {
            arrayList.add(f72Var);
        }
        xw7.e().b(this, xw7.t4);
        ez ezVar = u22Var.b;
        u22 u22Var2 = this.d;
        if (u22Var2.Z1 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.B1 = z3;
        x62 x62Var = new x62(this, context, u22Var2.g2.w(), k0cVar, (byte) 0);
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
        int i = p0c.d5;
        r1c.X(textView, i, k0cVar);
        textView.setText(wi6.M0(2131752194, null));
        textView.setTypeface(bm.o());
        Drawable e = o40.e(context, 2131231261);
        this.P = e;
        r1c.x(this, e, i, k0cVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, bm.M(10.0f), 0);
        x62Var.addView(textView, n6f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.E(true);
        k0(false);
        gd7 gd7Var = new gd7(context, 2131624143, wi6.M0(2131752535, null), 2131624142, wi6.M0(2131752534, null), k0cVar);
        this.y1 = gd7Var;
        gd7Var.a(!this.d.h1, false);
        this.x1 = this.d.q2.e(7, 2131232434, wi6.M0(2131753942, null));
        this.d.q2.a(5);
        this.d.q2.e(4, 2131232279, wi6.M0(2131747389, null));
        this.u1 = this.d.q2.e(1, 2131232146, wi6.M0(2131745169, null));
        this.d.q2.e(0, 2131232425, wi6.M0(2131745168, null));
        this.d.q2.a(6);
        this.t1 = this.d.q2.e(3, 2131232390, wi6.M0(2131751110, null));
        this.v1 = this.d.q2.e(2, 2131231877, wi6.M0(2131745205, null));
        t7 t7Var = this.d.q2;
        t7Var.q();
        gd7Var.setMinimumWidth(bm.M(196.0f));
        gd7Var.setTag(8);
        t7Var.b.addView(gd7Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) gd7Var.getLayoutParams();
        if (wi6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = bm.M(48.0f);
        gd7Var.setLayoutParams(layoutParams);
        gd7Var.setOnClickListener(new u6(t7Var, (byte) 3));
        this.w1 = this.d.q2.e(9, 2131231821, wi6.M0(2131747323, null));
        this.d.q2.setFitSubItems(true);
        s62 s62Var = new s62(this, context, k0cVar, (byte) 1);
        this.Q = s62Var;
        s62Var.setFastScrollEnabled(1);
        s62Var.setFastScrollVisible(true);
        s62Var.getFastScroll().setAlpha(0.0f);
        s62Var.getFastScroll().a = false;
        s62Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        s62Var.getFastScroll().setClipToOutline(true);
        s62Var.getFastScroll().i0 = this.d.N0();
        i72 i72Var = new i72(this, context, z2);
        this.S = i72Var;
        s62Var.setAdapter(i72Var);
        s62Var.j(new y62(this, (byte) 0));
        ti9 b = s62Var.getRecycledViewPool().b(0);
        b.b = (byte) 120;
        ArrayList arrayList2 = b.a;
        while (arrayList2.size() > 120) {
            ho4.v(1, arrayList2);
        }
        this.Q.i(new g72(this));
        this.Q.i(new ks(this.Y0, (byte) 7));
        s62 s62Var2 = this.Q;
        e72 e72Var = new e72(this, s62Var2);
        this.f0 = e72Var;
        s62Var2.i(e72Var);
        i72 i72Var2 = this.S;
        for (int i2 = 0; i2 < 8; i2++) {
            i72Var2.h.add(i72Var2.M());
        }
        i72Var2.getClass();
        this.Q.setClipToPadding(false);
        this.Q.setItemAnimator(null);
        this.Q.setLayoutAnimation(null);
        this.Q.setVerticalScrollBarEnabled(false);
        r1c.H(this.Q, p0c.u5, k0cVar);
        addView(this.Q, n6f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.Q.setOnScrollListener(new z62(this, (byte) 0));
        r32 r32Var = new r32(this, this.X0, (byte) 1);
        this.R = r32Var;
        r32Var.O = new es0(this, (byte) 3);
        this.Q.setLayoutManager(r32Var);
        s62 s62Var3 = this.Q;
        vh vhVar = new vh(this, z2, k0cVar, (byte) 5);
        this.D1 = vhVar;
        s62Var3.setOnItemClickListener(vhVar);
        this.Q.setOnItemLongClickListener(new g62(this, (byte) 2));
        gj9 gj9Var = new gj9(new cq6(this, (byte) 15));
        this.U = gj9Var;
        this.Q.k(gj9Var);
        s62 s62Var4 = this.Q;
        vx9 vx9Var = new vx9(this, (byte) 23);
        int[] iArr = new int[5];
        for (int i3 = 0; i3 < 5; i3++) {
            iArr[i3] = 2 + i3;
        }
        pc5 pc5Var = new pc5(s62Var4, vx9Var, new rc5(iArr));
        this.a1 = pc5Var;
        s62 s62Var5 = this.Q;
        this.b1 = new tc5(s62Var5, pc5Var, new mnd(this, (byte) 19));
        s62Var5.k(pc5Var.d);
        setBlur3Capture(this.Q);
        this.n = true;
        a64 a64Var = new a64(context, k0cVar);
        this.T = a64Var;
        a64Var.setText(wi6.M0(2131747777, null));
        a64Var.setOnTouchListener(null);
        a64Var.setTextSize(16);
        addView(a64Var, n6f.c(-2.0f, -1));
        if (this.s1) {
            a64Var.b();
        } else {
            a64Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        b72 b72Var = new b72(context, paint);
        this.g0 = b72Var;
        bm.X3(b72Var, false, 1.0f, true, false);
        b72Var.setBackgroundResource(2131232809);
        b72Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        b72Var.setTextSize(1, 15.0f);
        b72Var.setTypeface(bm.o());
        b72Var.setAlpha(0.0f);
        b72Var.setTextColor(-1);
        b72Var.setPadding(bm.M(24.0f), bm.M(5.0f), bm.M(10.0f), bm.M(5.0f));
        ezVar.addView(b72Var, n6f.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        kd kdVar = new kd((byte) 11, context, this);
        this.v0 = kdVar;
        kdVar.setVisibility(8);
        kdVar.setAlpha(0.0f);
        ezVar.addView(kdVar, n6f.e(-1, 126, 83));
        TextView textView2 = new TextView(context);
        this.B0 = textView2;
        textView2.setBackgroundResource(2131232566);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(bm.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 2131232564, 0);
        textView2.setCompoundDrawablePadding(bm.M(4.0f));
        textView2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        ezVar.addView(textView2, n6f.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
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
                        boolean z4 = ChatAttachAlertPhotoLayout.Q1;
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
                                ChatAttachAlertPhotoLayout.N0(imageView, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, 0.0f, bm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, property, -bm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(a73.f);
                                animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView));
                                animatorSet.start();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = ChatAttachAlertPhotoLayout.Q1;
                        if (chatAttachAlertPhotoLayout.e0 != null) {
                            chatAttachAlertPhotoLayout.I0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.e0.getCameraSessionObject());
                            return;
                        }
                        return;
                    default:
                        boolean z6 = ChatAttachAlertPhotoLayout.Q1;
                        if (!chatAttachAlertPhotoLayout.E0 && (d72Var2 = chatAttachAlertPhotoLayout.e0) != null && d72Var2.isInited()) {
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
        eid eidVar = new eid(context);
        this.x0 = eidVar;
        eidVar.setVisibility(8);
        eidVar.setAlpha(0.0f);
        ezVar.addView(eidVar, n6f.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        eidVar.setDelegate(new g62(this, (byte) 3));
        ?? view = new View(context);
        view.b = new DecelerateInterpolator();
        view.x = new uva((Object) view, (byte) 0);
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
        view.f = wva.a;
        this.w0 = view;
        kdVar.addView((View) view, n6f.e(84, 84, 17));
        view.setDelegate(new q62(this, k0cVar, ezVar));
        view.setFocusable(true);
        view.setContentDescription(wi6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        kdVar.addView(imageView, n6f.e(48, 48, 21));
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
                        boolean z4 = ChatAttachAlertPhotoLayout.Q1;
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
                                ChatAttachAlertPhotoLayout.N0(imageView2, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, bm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -bm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(a73.f);
                                animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view2, imageView2));
                                animatorSet.start();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = ChatAttachAlertPhotoLayout.Q1;
                        if (chatAttachAlertPhotoLayout.e0 != null) {
                            chatAttachAlertPhotoLayout.I0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.e0.getCameraSessionObject());
                            return;
                        }
                        return;
                    default:
                        boolean z6 = ChatAttachAlertPhotoLayout.Q1;
                        if (!chatAttachAlertPhotoLayout.E0 && (d72Var2 = chatAttachAlertPhotoLayout.e0) != null && d72Var2.isInited()) {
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
        imageView.setContentDescription(wi6.M0(2131754747, null));
        int i4 = 0;
        for (int i5 = 2; i4 < i5; i5 = 2) {
            this.h0[i4] = new ImageView(context);
            this.h0[i4].setScaleType(ImageView.ScaleType.CENTER);
            this.h0[i4].setVisibility(4);
            this.v0.addView(this.h0[i4], n6f.e(48, 48, 51));
            this.h0[i4].setOnClickListener(new View.OnClickListener(this) {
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
                            boolean z4 = ChatAttachAlertPhotoLayout.Q1;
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
                                    ChatAttachAlertPhotoLayout.N0(imageView2, nextFlashMode);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    Property property = View.TRANSLATION_Y;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, bm.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -bm.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(a73.f);
                                    animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view2, imageView2));
                                    animatorSet.start();
                                    return;
                                }
                                return;
                            }
                            return;
                        case 1:
                            boolean z5 = ChatAttachAlertPhotoLayout.Q1;
                            if (chatAttachAlertPhotoLayout.e0 != null) {
                                chatAttachAlertPhotoLayout.I0(null, false, false);
                                CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.e0.getCameraSessionObject());
                                return;
                            }
                            return;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.Q1;
                            if (!chatAttachAlertPhotoLayout.E0 && (d72Var2 = chatAttachAlertPhotoLayout.e0) != null && d72Var2.isInited()) {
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
            this.h0[i4].setContentDescription("flash mode " + i4);
            i4++;
        }
        TextView textView3 = new TextView(context);
        this.C0 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setText(wi6.M0(2131743747, null));
        textView3.setShadowLayer(bm.M(3.33333f), 0.0f, bm.M(0.666f), 1275068416);
        textView3.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        this.v0.addView(textView3, n6f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        s62 s62Var6 = new s62(this, context, k0cVar, (byte) 0);
        this.K = s62Var6;
        s62Var6.setVerticalScrollBarEnabled(true);
        i72 i72Var3 = new i72(this, context, false);
        this.M = i72Var3;
        s62Var6.setAdapter(i72Var3);
        for (int i6 = 0; i6 < 8; i6++) {
            i72Var3.h.add(i72Var3.M());
        }
        s62Var6.setClipToPadding(false);
        s62Var6.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        s62Var6.setItemAnimator(null);
        s62Var6.setLayoutAnimation(null);
        s62Var6.setOverScrollMode(2);
        s62Var6.setVisibility(4);
        s62Var6.setAlpha(0.0f);
        ezVar.addView(s62Var6, n6f.c(80.0f, -1));
        ys ysVar = new ys((byte) 3, 0, false);
        this.L = ysVar;
        s62Var6.setLayoutManager(ysVar);
        s62Var6.setOnItemClickListener(new m5((byte) 2));
    }

    public static void D0() {
        if (wy4.a().d == null) {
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
                imageView.setImageResource(2131231202);
                imageView.setContentDescription(wi6.M0(2131754909, null));
                return;
            case 1:
                imageView.setImageResource(2131231201);
                imageView.setContentDescription(wi6.M0(2131754910, null));
                return;
            case 2:
                imageView.setImageResource(2131231200);
                imageView.setContentDescription(wi6.M0(2131754911, null));
                return;
            default:
                return;
        }
    }

    public int getTopScrollOffset() {
        return this.d.k0() + this.P1;
    }

    public static boolean i0() {
        HashMap hashMap = S1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                if (entry.getValue() instanceof xv6) {
                    xv6 xv6Var = (xv6) entry.getValue();
                    if (xv6Var.d() && xv6Var.i()) {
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
            ArrayList arrayList = T1;
            if (i >= arrayList.size()) {
                break;
            }
            Object obj = S1.get(arrayList.get(i));
            if (obj instanceof xv6) {
                charSequence = ((xv6) obj).a;
            } else if (obj instanceof bw6) {
                charSequence = ((bw6) obj).I;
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
        HashMap hashMap = S1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                if ((entry.getValue() instanceof xv6) && ((xv6) entry.getValue()).d()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void A0(boolean z) {
        if (this.f1 && this.e0 != null) {
            M0();
            e72 e72Var = this.f0;
            e72Var.m();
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
            bm.h3(new dz1(this, d72Var, (byte) 18), 300L);
            this.o0 = false;
        }
    }

    public final boolean B0() {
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
    public final void C() {
        d72 d72Var = this.e0;
        if (d72Var != null) {
            d72Var.setVisibility(8);
        }
        for (Map.Entry entry : S1.entrySet()) {
            if (entry.getValue() instanceof xv6) {
                ((xv6) entry.getValue()).getClass();
            }
        }
        this.S.f();
    }

    public final boolean C0() {
        pc5 pc5Var = this.a1;
        if (pc5Var != null && pc5Var.g()) {
            return true;
        }
        return false;
    }

    @Override
    public final void D() {
        boolean z;
        pc5 pc5Var = this.a1;
        if (pc5Var != null) {
            pc5Var.c();
        }
        this.c0 = true;
        if (!(this.d.I1 instanceof q72) && !this.n0) {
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
                } else if (s62Var.getChildAt(i) instanceof fi8) {
                    M0();
                    break;
                } else {
                    this.f0.m();
                    i++;
                }
            }
        }
        ViewPropertyAnimator viewPropertyAnimator = this.O1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator withEndAction = this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(a73.j).withEndAction(new f62(this, (byte) 0));
        this.O1 = withEndAction;
        withEndAction.start();
        if (z) {
            d72 d72Var = this.e0;
            A0(true);
            if (d72Var != null) {
                d72Var.setVisibility(4);
                return;
            }
            return;
        }
        J0();
    }

    @Override
    public final void E(float f) {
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

    public final int E0() {
        u22 u22Var = this.d;
        org.telegram.ui.ActionBar.e eVar = u22Var.k1;
        if ((eVar instanceof zv1) && ((zv1) eVar).h4 == 5) {
            return eVar.getMessagesController().n4.x0.f() - ((zv1) u22Var.k1).N6.size();
        }
        return Integer.MAX_VALUE;
    }

    public final void F0(int r13, android.content.Intent r14, java.lang.String r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.F0(int, android.content.Intent, java.lang.String):void");
    }

    public final void G0(boolean z) {
        d72 d72Var;
        d72 d72Var2 = this.e0;
        if (d72Var2 != null && this.d0 == null) {
            u22 u22Var = this.d;
            if (!u22Var.N) {
                d72Var2.initTexture();
                boolean P0 = P0();
                int i = 0;
                TextView textView = this.C0;
                if (P0) {
                    textView.setVisibility(0);
                } else {
                    textView.setVisibility(8);
                }
                boolean isEmpty = R1.isEmpty();
                TextView textView2 = this.B0;
                s62 s62Var = this.K;
                if (isEmpty) {
                    textView2.setVisibility(4);
                    s62Var.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    s62Var.setVisibility(0);
                }
                if (u22Var.i0().w && isFocusable()) {
                    u22Var.i0().l();
                }
                eid eidVar = this.x0;
                eidVar.setVisibility(0);
                eidVar.setAlpha(0.0f);
                kd kdVar = this.v0;
                kdVar.setVisibility(0);
                kdVar.setTag(null);
                int[] iArr = this.r0;
                iArr[0] = 0;
                int i2 = this.W0;
                iArr[1] = i2;
                iArr[2] = (i2 << 1) + this.Y0.b;
                this.I1 = 0.0f;
                this.H1 = true;
                d72 d72Var3 = this.e0;
                if (d72Var3 != null) {
                    d72Var3.setFpsLimit(-1);
                }
                u22Var.j(this);
                bm.m3(u22Var, false);
                setAlertKeepScreenOn(true);
                s62 s62Var2 = this.Q;
                ImageView[] imageViewArr = this.h0;
                if (z) {
                    setCameraOpenProgress(0.0f);
                    this.p0 = true;
                    if (s62Var2 != null) {
                        s62Var2.invalidate();
                    }
                    this.A1.d();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(kdVar, property, 1.0f));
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
                    animatorSet.setInterpolator(a73.f);
                    animatorSet.addListener(new r62(this, (byte) 2));
                    animatorSet.start();
                } else {
                    setCameraOpenProgress(1.0f);
                    kdVar.setAlpha(1.0f);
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
                    u22Var.d3.T();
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
                s62Var2.setImportantForAccessibility(4);
                s62Var2.invalidate();
                if (!nf6.e(360928) && (d72Var = this.e0) != null && d72Var.isInited()) {
                    this.e0.showTexture(true, z);
                }
            }
        }
    }

    public final void H0() {
        if (hqa.t0) {
            G0(true);
            return;
        }
        u22 u22Var = this.d;
        o22 o22Var = u22Var.d3;
        if (o22Var != null) {
            o22Var.E0(0, false, true, 0, 0, 0L, u22Var.w0(), false, 0L);
        }
    }

    @Override
    public final void I(boolean z) {
        l0();
        d72 d72Var = this.e0;
        if (d72Var != null) {
            d72Var.invalidateOutline();
            this.e0.invalidate();
        }
    }

    public final void I0(xv6 xv6Var, boolean z, boolean z2) {
        int i;
        zv1 zv1Var;
        zv1 zv1Var2;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2 = R1;
        u22 u22Var = this.d;
        if (xv6Var != null) {
            int i3 = xv6Var.C;
            arrayList2.add(xv6Var);
            S1.put(Integer.valueOf(i3), xv6Var);
            T1.add(Integer.valueOf(i3));
            u22Var.m1(0);
            this.S.f();
            this.M.f();
            if (!z2 && arrayList2.size() > 1) {
                a1(false);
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
            org.telegram.ui.ActionBar.e eVar = u22Var.k1;
            org.telegram.ui.ActionBar.e eVar2 = u22Var.k1;
            if (eVar == null) {
                eVar = LaunchActivity.R();
            }
            if (eVar != null) {
                PhotoViewer.s0().U1(eVar.getParentActivity(), null, this.c);
                PhotoViewer.s0().V1(u22Var);
                PhotoViewer s0 = PhotoViewer.s0();
                int i4 = u22Var.W2;
                boolean z3 = u22Var.X2;
                s0.h = i4;
                s0.n = z3;
                if (u22Var.G0 && u22Var.H0) {
                    zv1Var = (zv1) eVar2;
                    i = 11;
                } else {
                    if (u22Var.Z1 != 0) {
                        i = 1;
                    } else if (eVar2 instanceof zv1) {
                        zv1Var = (zv1) eVar2;
                        i = 2;
                    } else {
                        i = 5;
                    }
                    zv1Var = null;
                }
                boolean z4 = u22Var.I0;
                if (z4) {
                    i = 13;
                    zv1Var2 = null;
                } else {
                    zv1Var2 = zv1Var;
                }
                int i5 = i;
                if (u22Var.Z1 == 0 && !z4) {
                    List<Object> allPhotosArray = getAllPhotosArray();
                    i2 = arrayList2.size() - 1;
                    arrayList = allPhotosArray;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(xv6Var);
                    i2 = 0;
                    arrayList = arrayList3;
                }
                List<Object> list = arrayList;
                tu5 tu5Var = u22Var.R0;
                if (tu5Var != null && xv6Var != null) {
                    tu5Var.e = xv6Var.b;
                }
                PhotoViewer.s0().p1(list, i2, i5, false, new t62(this, z), zv1Var2);
                PhotoViewer.s0().H1(u22Var.R0);
                if (u22Var.H0) {
                    PhotoViewer.s0().V(null, null, false, u22Var.K0);
                    PhotoViewer.s0().v1();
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
        u22 u22Var = this.d;
        if (i == 8) {
            u22Var.T0(!u22Var.h1, true);
            this.y1.a(!u22Var.h1, true);
            dxa dxaVar = u22Var.h2;
            if (dxaVar != null) {
                dxaVar.v(true);
            }
            t7 t7Var = u22Var.q2;
            if (t7Var != null) {
                t7Var.p();
            }
        } else if ((i == 0 || i == 1) && u22Var.W2 > 0 && T1.size() > 1 && (g0 = u22Var.g0()) != null && !bf2.N(g0) && g0.slowmode_enabled) {
            dk.L(getContext(), wi6.M0(2131744865, null), wi6.M0(2131744857, null), null, null, this.c).o();
        } else {
            k0c k0cVar = this.c;
            HashMap hashMap = S1;
            if (i == 0) {
                fc7 fc7Var = u22Var.L2;
                org.telegram.ui.ActionBar.e eVar = u22Var.k1;
                if (fc7Var == null && (eVar instanceof zv1) && ((zv1) eVar).U7()) {
                    dk.I(getContext(), ((zv1) eVar).a(), new g62(this, (byte) 0), k0cVar);
                } else {
                    dk.X(u22Var.N2, u22Var.j0(), u22Var.e0() + hashMap.size(), new cqc(this) {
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
                                    boolean z4 = ChatAttachAlertPhotoLayout.Q1;
                                    u22 u22Var2 = chatAttachAlertPhotoLayout.d;
                                    u22Var2.C();
                                    u22Var2.d3.E0(7, false, true, 0, 0, 0L, u22Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.Q1;
                                    u22 u22Var3 = chatAttachAlertPhotoLayout.d;
                                    u22Var3.C();
                                    u22Var3.d3.E0(4, true, true, 0, 0, 0L, u22Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else if (i == 1) {
                fc7 fc7Var2 = u22Var.L2;
                org.telegram.ui.ActionBar.e eVar2 = u22Var.k1;
                if (fc7Var2 == null && (eVar2 instanceof zv1) && ((zv1) eVar2).U7()) {
                    dk.I(getContext(), ((zv1) eVar2).a(), new g62(this, (byte) 1), k0cVar);
                } else {
                    dk.X(u22Var.N2, u22Var.j0(), u22Var.e0() + hashMap.size(), new cqc(this) {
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
                                    boolean z4 = ChatAttachAlertPhotoLayout.Q1;
                                    u22 u22Var2 = chatAttachAlertPhotoLayout.d;
                                    u22Var2.C();
                                    u22Var2.d3.E0(7, false, true, 0, 0, 0L, u22Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.Q1;
                                    u22 u22Var3 = chatAttachAlertPhotoLayout.d;
                                    u22Var3.C();
                                    u22Var3.d3.E0(4, true, true, 0, 0, 0L, u22Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else {
                i72 i72Var = this.S;
                s62 s62Var = this.Q;
                if (i == 3) {
                    q72 q72Var = u22Var.w1;
                    if (q72Var != null) {
                        q72Var.g0();
                    }
                    Iterator it = hashMap.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((xv6) ((Map.Entry) it.next()).getValue()).M) {
                                z2 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                    final boolean z4 = !z2;
                    bm.h3(new Runnable(this) {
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
                                    boolean z6 = ChatAttachAlertPhotoLayout.Q1;
                                    u22 u22Var2 = chatAttachAlertPhotoLayout.d;
                                    c8 c8Var = chatAttachAlertPhotoLayout.t1;
                                    if (z5) {
                                        i2 = 2131751386;
                                    } else {
                                        i2 = 2131751110;
                                    }
                                    c8Var.setText(wi6.M0(i2, null));
                                    if (z5) {
                                        c8Var.setIcon(2131232391);
                                        u22Var2.q2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            u22Var2.q2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    c8Var.setAnimatedIcon(2131624136);
                                    u22Var2.q2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        u22Var2.q2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.Q1;
                                    c8 c8Var2 = chatAttachAlertPhotoLayout.v1;
                                    if (z5) {
                                        i3 = 2131745204;
                                    } else {
                                        i3 = 2131745205;
                                    }
                                    c8Var2.setText(wi6.M0(i3, null));
                                    if (z5) {
                                        c8Var2.setIcon(2131231880);
                                        return;
                                    } else {
                                        c8Var2.setIcon(2131231877);
                                        return;
                                    }
                            }
                        }
                    }, 200L);
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : hashMap.entrySet()) {
                        if (entry.getValue() instanceof xv6) {
                            xv6 xv6Var = (xv6) entry.getValue();
                            xv6Var.M = z4;
                            xv6Var.R = false;
                            arrayList.add(Integer.valueOf(xv6Var.C));
                        }
                    }
                    s62Var.P(new j62((byte) 0, arrayList, z4));
                    if (u22Var.H1 != this) {
                        i72Var.f();
                    }
                    q72 q72Var2 = u22Var.w1;
                    if (q72Var2 != null) {
                        q72Var2.M.invalidate();
                    }
                } else if (i == 2) {
                    q72 q72Var3 = u22Var.w1;
                    if (q72Var3 != null) {
                        q72Var3.g0();
                    }
                    Iterator it2 = hashMap.entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((xv6) ((Map.Entry) it2.next()).getValue()).c()) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    final boolean z5 = !z;
                    bm.h3(new Runnable(this) {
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
                                    boolean z6 = ChatAttachAlertPhotoLayout.Q1;
                                    u22 u22Var2 = chatAttachAlertPhotoLayout.d;
                                    c8 c8Var = chatAttachAlertPhotoLayout.t1;
                                    if (z52) {
                                        i2 = 2131751386;
                                    } else {
                                        i2 = 2131751110;
                                    }
                                    c8Var.setText(wi6.M0(i2, null));
                                    if (z52) {
                                        c8Var.setIcon(2131232391);
                                        u22Var2.q2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            u22Var2.q2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    c8Var.setAnimatedIcon(2131624136);
                                    u22Var2.q2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        u22Var2.q2.S(6);
                                        return;
                                    }
                                    return;
                                default:
                                    boolean z7 = ChatAttachAlertPhotoLayout.Q1;
                                    c8 c8Var2 = chatAttachAlertPhotoLayout.v1;
                                    if (z52) {
                                        i3 = 2131745204;
                                    } else {
                                        i3 = 2131745205;
                                    }
                                    c8Var2.setText(wi6.M0(i3, null));
                                    if (z52) {
                                        c8Var2.setIcon(2131231880);
                                        return;
                                    } else {
                                        c8Var2.setIcon(2131231877);
                                        return;
                                    }
                            }
                        }
                    }, 200L);
                    ArrayList arrayList2 = new ArrayList();
                    for (Map.Entry entry2 : hashMap.entrySet()) {
                        if (entry2.getValue() instanceof xv6) {
                            xv6 xv6Var2 = (xv6) entry2.getValue();
                            xv6Var2.z = Boolean.valueOf(z5);
                            xv6Var2.R = false;
                            arrayList2.add(Integer.valueOf(xv6Var2.C));
                        }
                    }
                    s62Var.P(new j62((byte) 1, arrayList2, z5));
                    if (u22Var.H1 != this) {
                        i72Var.f();
                    }
                    q72 q72Var4 = u22Var.w1;
                    if (q72Var4 != null) {
                        q72Var4.M.invalidate();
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
                            byte b = u22Var.Z1;
                            org.telegram.ui.ActionBar.e eVar3 = u22Var.k1;
                            if (b != 0) {
                                eVar3.startActivityForResult(createChooser, 14);
                            } else {
                                eVar3.startActivityForResult(createChooser, 1);
                            }
                        } else {
                            Intent intent3 = new Intent("android.intent.action.PICK");
                            intent3.setType("image/*");
                            byte b2 = u22Var.Z1;
                            org.telegram.ui.ActionBar.e eVar4 = u22Var.k1;
                            if (b2 != 0) {
                                eVar4.startActivityForResult(intent3, 14);
                            } else {
                                eVar4.startActivityForResult(intent3, 1);
                            }
                        }
                        u22Var.V(true);
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                } else if (i == 7) {
                    if (u22Var.H1 == u22Var.w1) {
                        z3 = false;
                    }
                    u22Var.s1(z3);
                } else if (i == 9) {
                    fbb.l1(getContext(), getStarsPrice(), true, new defpackage.c(this, (byte) 28), this.c);
                } else if (i >= 10) {
                    pc5 pc5Var = this.a1;
                    if (pc5Var != null) {
                        pc5Var.c();
                    }
                    px4 px4Var = (px4) this.n1.get(i - 10);
                    this.l1 = px4Var;
                    px4 px4Var2 = this.m1;
                    TextView textView = this.O;
                    if (px4Var == px4Var2) {
                        textView.setText(wi6.M0(2131752194, null));
                    } else {
                        textView.setText(px4Var.c);
                    }
                    u22Var.E(true);
                    i72Var.f();
                    this.M.f();
                    this.R.g1(0, -(s62Var.getPaddingTop() - getTopScrollOffset()));
                }
            }
        }
    }

    public final void J0() {
        try {
            if (this.e0 != null) {
                CameraController.getInstance().stopPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void K() {
        boolean z;
        u22 u22Var = this.d;
        if (u22Var != null && (u22Var.k1 instanceof zv1)) {
            z = true;
        } else {
            z = false;
        }
        k0(z);
    }

    public final void K0() {
        if (this.d.W0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.h0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(a73.f).start();
        }
        ViewPropertyAnimator duration = this.D0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        a73 a73Var = a73.f;
        duration.setInterpolator(a73Var).start();
        this.C0.animate().alpha(1.0f).setDuration(150L).setInterpolator(a73Var).start();
        bm.V3(this.g0, false);
        bm.r(this.t0);
        this.t0 = null;
        bm.O3(bm.X(getContext()));
    }

    public final void L0() {
        try {
            k0(false);
            if (this.e0 != null) {
                CameraController.getInstance().startPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void M() {
        pc5 pc5Var = this.a1;
        if (pc5Var != null) {
            pc5Var.c();
        }
        ShutterButton shutterButton = this.w0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.i1;
        d72 d72Var = this.e0;
        wva wvaVar = wva.a;
        wva wvaVar2 = wva.b;
        if (!z) {
            if (d72Var != null && shutterButton.getState() == wvaVar2) {
                K0();
                CameraController.getInstance().stopVideoRecording(this.e0.getCameraSession(), false);
                shutterButton.a(wvaVar);
            }
            if (this.n0) {
                r0(false);
            }
            A0(true);
            return;
        }
        if (d72Var != null && shutterButton.getState() == wvaVar2) {
            shutterButton.a(wvaVar);
        }
        this.i1 = false;
    }

    public final void M0() {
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
    public final void N(int r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.N(int, int):void");
    }

    @Override
    public final void O() {
        u22 u22Var = this.d;
        if (u22Var.isShowing() && !u22Var.N && !PhotoViewer.s0().W0()) {
            k0(false);
        }
    }

    public final void O0(int i, final boolean z) {
        PhotoViewer s0 = PhotoViewer.s0();
        if (i == -1) {
            i = s0.O4;
        }
        AbstractList abstractList = s0.g7;
        if (abstractList != null && !abstractList.isEmpty() && i < abstractList.size() && (abstractList.get(i) instanceof xv6) && ((xv6) abstractList.get(i)).M) {
            final xv6 xv6Var = (xv6) abstractList.get(i);
            this.Q.P(new dw2() {
                @Override
                public final void accept(Object obj) {
                    View view = (View) obj;
                    boolean z2 = ChatAttachAlertPhotoLayout.Q1;
                    if (view instanceof li8) {
                        li8 li8Var = (li8) view;
                        if (li8Var.getPhotoEntry() == xv6Var) {
                            li8Var.g(z, Float.valueOf(250.0f));
                            long starsPrice = ChatAttachAlertPhotoLayout.this.getStarsPrice();
                            boolean z3 = true;
                            if (ChatAttachAlertPhotoLayout.S1.size() <= 1) {
                                z3 = false;
                            }
                            li8Var.j(starsPrice, z3);
                        }
                    }
                }
            });
        }
    }

    @Override
    public final void P(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.P(int):void");
    }

    public final boolean P0() {
        if (!this.K0) {
            u22 u22Var = this.d;
            if (!u22Var.G0) {
                if (!(u22Var.k1 instanceof zv1) && !u22Var.c2 && u22Var.Z1 != 2) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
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

    public final void Q0(zc0 zc0Var, TLRPC.VideoSize videoSize, long j) {
        boolean z;
        u22 u22Var = this.d;
        xc0 xc0Var = new xc0(u22Var.V0, u22Var.R0);
        tu5 tu5Var = u22Var.R0;
        if (tu5Var != null && tu5Var.c == 2) {
            z = false;
        } else {
            z = true;
        }
        xc0Var.Q = z;
        u22Var.k1.presentFragment(xc0Var);
        if (zc0Var != null) {
            xc0Var.s0(zc0Var);
        }
        if (videoSize != null) {
            xc0Var.t0(videoSize);
        }
        if (j != 0) {
            xc0Var.r0(j);
        }
        xc0Var.I = new n11(this, xc0Var, (byte) 25);
    }

    public final void R0() {
        boolean z;
        boolean z2;
        float f;
        u22 u22Var = this.d;
        if (!u22Var.g3 && this.H0 && CameraView.isCameraAllowed()) {
            if (this.e0 == null) {
                boolean z3 = !nf6.e(360928);
                Context context = getContext();
                Boolean bool = this.A0;
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    z = u22Var.Y2;
                }
                d72 d72Var = new d72(this, context, z, z3);
                this.e0 = d72Var;
                org.telegram.ui.ActionBar.e eVar = u22Var.k1;
                if ((eVar instanceof zv1) && ((zv1) eVar).z()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                d72Var.setRecordFile(bm.t0(z2));
                this.e0.setFocusable(true);
                this.e0.setFpsLimit(30);
                this.e0.setOutlineProvider(new km0(this, (byte) 4));
                this.e0.setClipToOutline(true);
                this.e0.setContentDescription(wi6.M0(2131754847, null));
                ez ezVar = u22Var.b;
                int i = this.W0;
                ezVar.addView(this.e0, ezVar.indexOfChild(u22Var.d) + 1, new FrameLayout.LayoutParams(i, i));
                this.e0.setDelegate(new w62(this));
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
                    l0();
                }
                s62 s62Var = this.Q;
                if (s62Var != null) {
                    s62Var.invalidate();
                }
                invalidate();
            }
            eid eidVar = this.x0;
            if (eidVar != null) {
                eidVar.b(false, 0.0f);
                this.N0 = 0.0f;
            }
            if (!this.n0) {
                this.e0.setTranslationX(this.j0[0]);
            }
        }
    }

    public final void S0(boolean z) {
        Integer num;
        float f;
        eid eidVar = this.x0;
        if (eidVar.getTag() != null && z) {
            Runnable runnable = this.z0;
            if (runnable != null) {
                bm.r(runnable);
            }
            f62 f62Var = new f62(this, (byte) 1);
            this.z0 = f62Var;
            bm.h3(f62Var, 2000L);
        } else if (eidVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.y0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            eidVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.y0 = animatorSet2;
            animatorSet2.setDuration(180L);
            AnimatorSet animatorSet3 = this.y0;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(eidVar, View.ALPHA, f));
            this.y0.addListener(new r62(this, (byte) 1));
            this.y0.start();
            if (z) {
                f62 f62Var2 = new f62(this, (byte) 2);
                this.z0 = f62Var2;
                bm.h3(f62Var2, 2000L);
            }
        }
    }

    @Override
    public final void T(i22 i22Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.O1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.N.setVisibility(0);
        boolean z = i22Var instanceof q72;
        TextView textView = this.O;
        if (!z) {
            q0();
            textView.setAlpha(1.0f);
        } else {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(a73.j);
            this.O1 = interpolator;
            interpolator.start();
        }
        u22 u22Var = this.d;
        u22Var.g2.setTitle("");
        u22Var.E(true);
        if (!z) {
            this.R.g1(0, 0);
        }
        l0();
        L0();
    }

    public final void T0() {
        lh9 lh9Var;
        s62 s62Var = this.Q;
        if (s62Var.getScrollState() == 0 && !s62Var.isLayoutRequested()) {
            u22 u22Var = this.d;
            int q0 = u22Var.q0();
            int i = u22Var.s;
            if (((u22Var.f3.b[0] - i) - q0) + i < u22Var.N0() && (lh9Var = (lh9) s62Var.N(0)) != null) {
                View view = lh9Var.a;
                if (view.getTop() > getTopScrollOffset()) {
                    s62Var.C0(0, view.getTop() - getTopScrollOffset(), null);
                }
            }
        }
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
            k0(true);
        }
    }

    public final void U0() {
        List list;
        x62 x62Var = this.N;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = x62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.H0) {
            if (this.o1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean P0 = P0();
                sy4 sy4Var = this.o1;
                if (P0) {
                    list = sy4Var.h;
                } else {
                    list = sy4Var.i;
                }
            }
            ArrayList arrayList = new ArrayList(list);
            this.n1 = arrayList;
            Collections.sort(arrayList, new p01(list, (byte) 2));
        } else {
            this.n1 = new ArrayList();
        }
        boolean isEmpty = this.n1.isEmpty();
        TextView textView = this.O;
        if (isEmpty) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.P, (Drawable) null);
            int size = this.n1.size();
            for (int i = 0; i < size; i++) {
                px4 px4Var = (px4) this.n1.get(i);
                wc wcVar = new wc(getContext(), V1.I(px4Var.d), px4Var.c, px4Var.e.length, this.c);
                x62Var.getPopupLayout().addView(wcVar);
                wcVar.setOnClickListener(new w0(this, i + 10, (byte) 4));
            }
        }
        this.d.E(true);
    }

    @Override
    public final void V() {
        this.Q.E0(0);
    }

    public final void V0(View view, float f) {
        if (view instanceof mc5) {
            if (!C0()) {
                ((mc5) view).a(1.0f, f);
            } else if (view.getWidth() > 0) {
                ((mc5) view).a(this.a1.c.B / view.getWidth(), f);
            }
        }
    }

    public final void W0() {
        float s0 = s0();
        s62 s62Var = this.Q;
        int childCount = s62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            V0(s62Var.getChildAt(i), s0);
        }
    }

    public final void X0() {
        s62 s62Var = this.Q;
        if (s62Var != null) {
            for (int i = 0; i < s62Var.getChildCount(); i++) {
                View childAt = s62Var.getChildAt(i);
                if (childAt instanceof li8) {
                    ((li8) childAt).a.invalidate();
                }
            }
        }
    }

    public final void Y0() {
        ArrayList arrayList;
        if (this.d.k1 instanceof zv1) {
            s62 s62Var = this.Q;
            int childCount = s62Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = T1;
                if (i >= childCount) {
                    break;
                }
                View childAt = s62Var.getChildAt(i);
                if (childAt instanceof li8) {
                    li8 li8Var = (li8) childAt;
                    xv6 x0 = x0(((Integer) li8Var.getTag()).intValue());
                    if (x0 != null) {
                        li8Var.setNum(arrayList.indexOf(Integer.valueOf(x0.C)));
                    }
                }
                i++;
            }
            s62 s62Var2 = this.K;
            int childCount2 = s62Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = s62Var2.getChildAt(i2);
                if (childAt2 instanceof li8) {
                    li8 li8Var2 = (li8) childAt2;
                    xv6 x02 = x0(((Integer) li8Var2.getTag()).intValue());
                    if (x02 != null) {
                        li8Var2.setNum(arrayList.indexOf(Integer.valueOf(x02.C)));
                    }
                }
            }
        }
    }

    public final void Z0() {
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
        u22 u22Var = this.d;
        org.telegram.ui.ActionBar.e eVar = u22Var.k1;
        org.telegram.ui.ActionBar.e eVar2 = u22Var.k1;
        if (eVar instanceof zv1) {
            s62 s62Var = this.Q;
            int childCount = s62Var.getChildCount();
            int i2 = 0;
            while (true) {
                arrayList = T1;
                i72Var = this.S;
                hashMap = S1;
                int i3 = -1;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = s62Var.getChildAt(i2);
                if (childAt instanceof li8) {
                    li8 li8Var = (li8) childAt;
                    int U = RecyclerView.U(childAt);
                    if (i72Var.f && U > this.X0) {
                        U--;
                    }
                    if (i72Var.d && this.l1 == this.m1) {
                        U--;
                    }
                    xv6 x0 = x0(U);
                    if (x0 != null && x0.M) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    li8Var.setHasSpoiler(z5);
                    if (x0 != null && x0.c()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    li8Var.setHighQuality(z6);
                    if ((eVar2 instanceof zv1) && u22Var.X2) {
                        if (x0 != null) {
                            i3 = arrayList.indexOf(Integer.valueOf(x0.C));
                        }
                        if (x0 != null && hashMap.containsKey(Integer.valueOf(x0.C))) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        li8Var.e(i3, z8, true);
                    } else {
                        if (x0 != null && hashMap.containsKey(Integer.valueOf(x0.C))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        li8Var.e(-1, z7, true);
                    }
                }
                i2++;
            }
            s62 s62Var2 = this.K;
            int childCount2 = s62Var2.getChildCount();
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = s62Var2.getChildAt(i4);
                if (childAt2 instanceof li8) {
                    li8 li8Var2 = (li8) childAt2;
                    int U2 = RecyclerView.U(childAt2);
                    if (i72Var.f && U2 > this.X0) {
                        U2--;
                    }
                    if (i72Var.d && this.l1 == this.m1) {
                        U2--;
                    }
                    xv6 x02 = x0(U2);
                    if (x02 != null && x02.M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    li8Var2.setHasSpoiler(z);
                    if (x02 != null && x02.c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    li8Var2.setHighQuality(z2);
                    if ((eVar2 instanceof zv1) && u22Var.X2) {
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
                        li8Var2.e(i, z4, true);
                    } else {
                        if (x02 != null && hashMap.containsKey(Integer.valueOf(x02.C))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        li8Var2.e(-1, z3, true);
                    }
                }
            }
        }
    }

    public final void a1(boolean z) {
        TextView textView = this.B0;
        if (textView != null) {
            u22 u22Var = this.d;
            byte b = u22Var.Z1;
            jy0 jy0Var = u22Var.v2;
            if (b == 0 && !u22Var.c2 && !u22Var.I0) {
                HashMap hashMap = S1;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                for (Map.Entry entry : hashMap.entrySet()) {
                    if (((xv6) entry.getValue()).b) {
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
                        textView.setText(wi6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                        if (max != this.b0 || z) {
                            jy0Var.setText(wi6.G(max, "MediaSelected", new Object[0]));
                        }
                    } else {
                        textView.setText(wi6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                        if (max != this.b0 || z) {
                            jy0Var.setText(wi6.G(max, "VideosSelected", new Object[0]));
                        }
                    }
                } else {
                    textView.setText(wi6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                    if (max != this.b0 || z) {
                        jy0Var.setText(wi6.G(max, "PhotosSelected", new Object[0]));
                    }
                }
                if (max > 1) {
                    z2 = true;
                }
                u22Var.N0 = z2;
                u22Var.E(true);
                this.b0 = max;
            }
        }
    }

    @Override
    public final void b0(ir irVar) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (!this.p0 && !this.n0 && this.S.e && !this.g1 && !this.h1) {
            z = false;
        } else {
            z = true;
        }
        irVar.d(z);
        d72 d72Var = this.e0;
        if (d72Var != null && d72Var.isInited() && !this.c0) {
            z2 = true;
        } else {
            z2 = false;
        }
        irVar.d(z2);
        if (this.e0 == null) {
            z3 = false;
        }
        irVar.d(z3);
    }

    public final int b1(View view) {
        cj9 W;
        i72 i72Var;
        int Q;
        if ((view.getLayoutParams() instanceof oi9) && (W = this.Q.W(view)) != null) {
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
            if (b != -1 && (Q = (i72Var = this.S).Q(b)) >= 0 && Q < i72Var.s - i72Var.r) {
                return Q;
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final void c(Editable editable) {
        xv6 xv6Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = T1;
            if (i < arrayList.size()) {
                if (i == 0) {
                    Object obj = arrayList.get(i);
                    HashMap hashMap = S1;
                    Object obj2 = hashMap.get(obj);
                    if (obj2 instanceof xv6) {
                        xv6 clone = ((xv6) obj2).clone();
                        CharSequence[] charSequenceArr = {editable};
                        clone.n = uz6.e0(znc.t0).Z(charSequenceArr, false, true);
                        clone.a = charSequenceArr[0];
                        xv6Var = clone;
                    } else {
                        boolean z = obj2 instanceof bw6;
                        xv6Var = obj2;
                        if (z) {
                            bw6 clone2 = ((bw6) obj2).clone();
                            CharSequence[] charSequenceArr2 = {editable};
                            clone2.n = uz6.e0(znc.t0).Z(charSequenceArr2, false, true);
                            clone2.I = charSequenceArr2[0];
                            xv6Var = clone2;
                        }
                    }
                    hashMap.put(obj, xv6Var);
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
        if (i == xw7.t4) {
            k0(false);
        }
    }

    @Override
    public final boolean e() {
        for (Map.Entry entry : S1.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof xv6) {
                if (((xv6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof bw6) && ((bw6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final int e0(xv6 xv6Var, int i) {
        boolean z;
        Integer valueOf = Integer.valueOf(xv6Var.C);
        HashMap hashMap = S1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = T1;
        if (containsKey) {
            xv6Var.N = 0L;
            xv6Var.M = false;
            xv6Var.O = null;
            xv6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            a1(false);
            Y0();
            if (i >= 0) {
                xv6Var.e();
                this.C1.X(i);
            }
            return indexOf;
        }
        xv6Var.N = getStarsPrice();
        if (getStarsPrice() > 0) {
            z = true;
        } else {
            z = false;
        }
        xv6Var.M = z;
        xv6Var.R = false;
        if (z0()) {
            xv6Var.O = Boolean.valueOf(!i0());
        }
        xv6Var.z = Boolean.valueOf(xv6Var.c());
        boolean m0 = m0(true);
        hashMap.put(valueOf, xv6Var);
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
        h(canvas, rectF, this.Q, true);
        h(canvas, rectF, this.T, false);
    }

    public final void f0(float f) {
        ObjectAnimator objectAnimator = this.G1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        s62 s62Var = this.Q;
        ih9 fastScroll = s62Var.getFastScroll();
        if (f > 0.0f) {
            fastScroll.setIsVisible(this.S.E(s62Var));
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, View.ALPHA, fastScroll.getAlpha(), f);
        this.G1 = ofFloat;
        ofFloat.setDuration(100L);
        this.G1.start();
    }

    public final void g0() {
        int i;
        d72 d72Var = this.e0;
        if (d72Var != null) {
            if (!this.n0) {
                d72Var.setTranslationX(this.j0[0]);
            }
            int i2 = this.W0;
            int i3 = (i2 << 1) + this.Y0.b;
            if (C0() && (i = this.a1.c.d[2]) > i2) {
                i3 = t0(2) + (i << 1);
                i2 = i;
            }
            if (!this.n0) {
                this.e0.setClipTop((int) this.l0);
                this.e0.setClipBottom((int) this.m0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
                if (layoutParams.height != i3 || layoutParams.width != i2) {
                    layoutParams.width = i2;
                    layoutParams.height = i3;
                    this.e0.setLayoutParams(layoutParams);
                    bm.g3(new dz1(this, layoutParams, (byte) 19));
                }
            }
        }
    }

    public List<Object> getAllPhotosArray() {
        px4 px4Var = this.l1;
        ArrayList arrayList = R1;
        if (px4Var != null) {
            return new iy4(arrayList, this.l1.e, V1);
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
        if (C0()) {
            return this.N1;
        }
        s62 s62Var = this.Q;
        int childCount = s62Var.getChildCount();
        a64 a64Var = this.T;
        if (childCount <= 0) {
            int paddingTop = s62Var.getPaddingTop();
            this.N1 = paddingTop;
            s62Var.setTopGlowOffset(paddingTop);
            a64Var.setTranslationY(0.0f);
            return Integer.MAX_VALUE;
        }
        View childAt = s62Var.getChildAt(0);
        lh9 lh9Var = (lh9) s62Var.J(childAt);
        int top = childAt.getTop() - this.P1;
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || lh9Var == null || lh9Var.b() != 0) {
            top = M;
        }
        a64Var.setTranslationY(s62Var.getTranslationY() + ((((getMeasuredHeight() - top) - bm.M(50.0f)) - a64Var.getMeasuredHeight()) / 2.0f) + top);
        s62Var.setTopGlowOffset(top);
        this.N1 = top;
        return top;
    }

    @Override
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
    }

    @Override
    public p22 getHeaderSpec() {
        CharSequence charSequence;
        p22 headerSpec = super.getHeaderSpec();
        f62 f62Var = null;
        TextView textView = this.O;
        if (textView != null) {
            charSequence = textView.getText();
        } else {
            charSequence = null;
        }
        headerSpec.a = charSequence;
        ArrayList arrayList = this.n1;
        if (arrayList != null && !arrayList.isEmpty()) {
            f62Var = this.F1;
        }
        headerSpec.b = f62Var;
        this.d.b0(headerSpec, false);
        return headerSpec;
    }

    @Override
    public int getListTopPadding() {
        return this.Q.getPaddingTop();
    }

    @Override
    public int getSelectedItemsCount() {
        return T1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return S1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : S1.values()) {
            if (obj instanceof xv6) {
                xv6 xv6Var = (xv6) obj;
                if (!xv6Var.b && xv6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : S1.values()) {
            if (obj instanceof xv6) {
                xv6 xv6Var = (xv6) obj;
                if (xv6Var.c() && !xv6Var.b && xv6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public ArrayList<Object> getSelectedPhotosOrder() {
        return T1;
    }

    public long getStarsPrice() {
        Iterator it = S1.entrySet().iterator();
        if (it.hasNext()) {
            return ((xv6) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    public final void h0() {
        boolean z;
        View view;
        sx4 sx4Var;
        int i;
        px4 px4Var;
        boolean z2;
        boolean z3;
        int i2;
        px4 px4Var2;
        px4 px4Var3;
        px4 px4Var4;
        if (this.p1 == null) {
            return;
        }
        if (PhotoViewer.s0().W0() && !MediaController.N1) {
            bm.h3(this.q1, 500L);
            return;
        }
        sy4 sy4Var = this.p1;
        qo qoVar = null;
        this.p1 = null;
        px4 px4Var5 = this.l1;
        if (px4Var5 == this.m1) {
            z = true;
        } else {
            z = false;
        }
        i72 i72Var = this.S;
        Object[] P = i72Var.P();
        r32 r32Var = this.R;
        int K0 = r32Var.K0();
        if (K0 != -1) {
            view = r32Var.m(K0);
        } else {
            view = null;
        }
        s62 s62Var = this.Q;
        if (view != null) {
            i = ni9.y(view) - s62Var.getPaddingTop();
            if (K0 < P.length) {
                Object obj = P[K0];
                if ((obj instanceof sx4) && (px4Var4 = this.l1) != null) {
                    sx4[] sx4VarArr = px4Var4.e;
                    if (sx4VarArr.length > 0 && obj != sx4VarArr[0]) {
                        sx4Var = (sx4) obj;
                    }
                }
            }
            sx4Var = null;
        } else {
            sx4Var = null;
            i = 0;
            K0 = -1;
        }
        this.o1 = sy4Var;
        V1.Y(sy4Var, new i32((byte) 8));
        if (sy4Var == null) {
            px4Var = null;
        } else if (P0()) {
            px4Var = sy4Var.e;
        } else {
            px4Var = sy4Var.f;
        }
        this.m1 = px4Var;
        px4 px4Var6 = this.l1;
        u22 u22Var = this.d;
        if (px4Var6 != null && !z && (u22Var == null || !u22Var.H0)) {
            px4 d = sy4Var.d(px4Var6);
            if (d != null) {
                px4Var3 = d;
            } else {
                px4Var3 = this.m1;
            }
            this.l1 = px4Var3;
            if (d == null) {
                this.O.setText(wi6.M0(2131752194, null));
            }
        } else {
            this.l1 = px4Var;
        }
        this.s1 = false;
        this.T.c();
        if (px4Var5 != null && (px4Var2 = this.l1) != null && px4Var5.a == px4Var2.a && px4Var5.b == px4Var2.b) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (s62Var.H && u22Var.isShowing() && u22Var.H1 == this) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && z3) {
            sx4[] sx4VarArr2 = px4Var5.e;
            sx4[] sx4VarArr3 = this.l1.e;
            ?? obj2 = new Object();
            obj2.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= sx4VarArr2.length && i4 >= sx4VarArr3.length) {
                    break;
                } else if (i3 < sx4VarArr2.length && i4 < sx4VarArr3.length) {
                    sx4 sx4Var2 = sx4VarArr2[i3];
                    sx4 sx4Var3 = sx4VarArr3[i4];
                    if (sx4Var2 != sx4Var3) {
                        int a = sx4.a(sx4Var2, sx4Var3);
                        if (a == 0) {
                            if (!sx4Var2.c(sx4Var3)) {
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
                } else if (i3 < sx4VarArr2.length) {
                    obj2.a(0, i4, sx4VarArr2.length - i3);
                    i3 = sx4VarArr2.length;
                } else {
                    obj2.a(1, i4, sx4VarArr3.length - i4);
                    i4 = sx4VarArr3.length;
                }
            }
            qoVar = new qo(obj2.a, obj2.b, obj2.c, (int[]) obj2.e);
        }
        Object[] P2 = i72Var.P();
        if (qoVar != null && qoVar.d + qoVar.e <= 300) {
            i2 = 0;
            kw7.a(new u62(P, P2), false).c(i72Var);
            i72Var.m(0, i72Var.b());
        } else {
            i2 = 0;
            i72Var.f();
        }
        if (K0 != -1 && z2 && z3 && !C0()) {
            if (sx4Var != null) {
                while (true) {
                    if (i2 >= P2.length) {
                        break;
                    }
                    Object obj3 = P2[i2];
                    if ((obj3 instanceof sx4) && ((sx4) obj3).d(sx4Var)) {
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
        this.M.f();
        U0();
    }

    @Override
    public final void i() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z = this.z1;
        if (z) {
            i = p0c.Qg;
        } else {
            i = p0c.d5;
        }
        int i5 = p0c.W6;
        k0c k0cVar = this.c;
        this.T.setTextColor(p0c.u0(i5, k0cVar));
        int i6 = p0c.u5;
        s62 s62Var = this.Q;
        r1c.H(s62Var, i6, k0cVar);
        s62Var.N(0);
        r1c.X(this.O, i, k0cVar);
        if (z) {
            i2 = p0c.Qg;
        } else {
            i2 = p0c.y8;
        }
        int u0 = p0c.u0(i2, k0cVar);
        x62 x62Var = this.N;
        x62Var.O(u0, false);
        if (z) {
            i3 = p0c.Qg;
        } else {
            i3 = p0c.y8;
        }
        x62Var.O(p0c.u0(i3, k0cVar), true);
        if (z) {
            i4 = p0c.Sg;
        } else {
            i4 = p0c.A8;
        }
        x62Var.I(p0c.u0(i4, k0cVar));
        p0c.A1(p0c.u0(i, k0cVar), this.P);
        int i7 = this.d.f4;
        int childCount = s62Var.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = s62Var.getChildAt(i8);
            if (childAt instanceof li8) {
                ((li8) childAt).setUnderColor(i7);
            }
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.T);
    }

    public final void k0(boolean z) {
        org.telegram.ui.ActionBar.e eVar;
        boolean z2;
        i72 i72Var;
        u22 u22Var = this.d;
        boolean z3 = u22Var.W0;
        org.telegram.ui.ActionBar.e eVar2 = u22Var.k1;
        if (!z3 && this.J) {
            boolean z4 = this.f1;
            boolean z5 = this.g1;
            if (eVar2 == null) {
                eVar = LaunchActivity.R();
            } else {
                eVar = eVar2;
            }
            if (eVar != null && eVar.getParentActivity() != null) {
                boolean z6 = false;
                if (!hqa.t0) {
                    this.f1 = false;
                } else {
                    if (eVar.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.g1 = z2;
                    if (z2) {
                        if (z) {
                            try {
                                eVar2.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE"}, 17);
                            } catch (Exception unused) {
                            }
                        }
                        this.f1 = false;
                    } else {
                        if (z || hqa.M0) {
                            CameraController.getInstance().initCamera(null);
                        }
                        z6 = CameraController.getInstance().isCameraInitied();
                        this.f1 = z6;
                    }
                }
                if ((z4 != z6 || z5 != this.g1) && (i72Var = this.S) != null) {
                    i72Var.f();
                }
                if (!u22Var.W0 && u22Var.isShowing() && this.f1 && u22Var.f.b != 0 && !this.n0) {
                    R0();
                }
            }
        }
    }

    public final void l0() {
        cj9 N;
        float[] fArr;
        float f;
        float f2;
        float f3;
        if (!PhotoViewer.D0() || PhotoViewer.s0().o5 == null || !PhotoViewer.s0().o5.W) {
            d72 d72Var = this.e0;
            if (d72Var != null) {
                d72Var.invalidateOutline();
            }
            s62 s62Var = this.Q;
            cj9 N2 = s62Var.N(this.X0 - 1);
            if (N2 != null) {
                N2.a.invalidateOutline();
            }
            if ((!this.S.d || !this.f1 || this.l1 != this.m1) && (N = s62Var.N(0)) != null) {
                N.a.invalidateOutline();
            }
            d72 d72Var2 = this.e0;
            if (d72Var2 != null) {
                d72Var2.invalidate();
            }
            u22 u22Var = this.d;
            b72 b72Var = this.g0;
            if (b72Var != null) {
                ((ViewGroup.MarginLayoutParams) b72Var.getLayoutParams()).topMargin = bm.M(2.0f) + u22Var.T.c;
            }
            if (!this.f1) {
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
                if (childAt instanceof fi8) {
                    if (childAt.isAttachedToWindow()) {
                        float y = getY() + s62Var.getY() + childAt.getY();
                        float y2 = u22Var.d.getY() + y;
                        float x = (u22Var.d.getX() + (getX() + (s62Var.getX() + childAt.getX()))) - u22Var.T.b;
                        u22Var.S();
                        iz izVar = u22Var.f3;
                        if (izVar.F > 0.0f) {
                            f = izVar.E;
                        } else {
                            f = izVar.u;
                        }
                        wc1 wc1Var = u22Var.G4;
                        if (wc1Var != null && wc1Var.g()) {
                            f = Math.max(f, u22Var.G4.e() + u22Var.G4.getY());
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
                        if (izVar.H > 0.0f) {
                            f3 = izVar.G;
                        } else {
                            f3 = izVar.e;
                        }
                        wc1 wc1Var2 = u22Var.G4;
                        if (wc1Var2 != null) {
                            f3 -= wc1Var2.d() - bm.M(6.0f);
                        }
                        float measuredHeight = childAt.getMeasuredHeight() + this.Y0.b;
                        if (y + measuredHeight > f3) {
                            this.m0 = Math.min(-bm.M(5.0f), y - f3) + measuredHeight;
                        } else {
                            this.m0 = 0.0f;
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
            if (this.l0 != 0.0f) {
                this.l0 = 0.0f;
                d72 d72Var4 = this.e0;
                if (d72Var4 != null) {
                    d72Var4.invalidateOutline();
                    this.e0.invalidate();
                }
            }
            fArr[0] = bm.M(-400.0f);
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
            HashMap hashMap = S1;
            if (hashMap.size() <= 10 - (z ? 1 : 0)) {
                break;
            }
            ArrayList arrayList = T1;
            if (!arrayList.isEmpty()) {
                Object obj = hashMap.get(arrayList.get(0));
                if (!(obj instanceof xv6)) {
                    break;
                }
                e0((xv6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean n0(xv6 xv6Var) {
        boolean z = this.I0;
        k0c k0cVar = this.c;
        u22 u22Var = this.d;
        if (!z && xv6Var.b) {
            if (!u22Var.K()) {
                m0c.x(null, 2131749227, new j41(u22Var.y2, k0cVar), null);
                return true;
            }
        } else if (!this.J0 && !xv6Var.b) {
            if (!u22Var.K()) {
                m0c.x(null, 2131749231, new j41(u22Var.y2, k0cVar), null);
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
        if (this.k1 != i5) {
            this.k1 = i5;
            i72 i72Var = this.S;
            if (i72Var != null) {
                i72Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        l0();
    }

    public final void p0() {
        if (this.h1) {
            boolean B0 = B0();
            this.h1 = B0;
            if (!B0) {
                D0();
            }
            this.S.f();
            this.M.f();
        }
    }

    public final void q0() {
        String M0 = wi6.M0(2131751110, null);
        c8 c8Var = this.t1;
        c8Var.setText(M0);
        c8Var.setAnimatedIcon(2131624136);
        this.d.q2.S(1);
        HashMap hashMap = S1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                ((xv6) entry.getValue()).e();
            }
            hashMap.clear();
            T1.clear();
        }
        ArrayList arrayList = R1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                xv6 xv6Var = (xv6) arrayList.get(i);
                new File(xv6Var.I).delete();
                if (xv6Var.h != null) {
                    new File(xv6Var.h).delete();
                }
                if (xv6Var.c != null) {
                    new File(xv6Var.c).delete();
                }
            }
            arrayList.clear();
        }
        this.S.f();
        this.M.f();
    }

    @Override
    public final int r() {
        return 1;
    }

    public final void r0(boolean z) {
        boolean z2;
        d72 d72Var;
        if (!this.E0 && this.e0 != null) {
            int i = this.W0;
            int[] iArr = this.r0;
            iArr[1] = i;
            iArr[2] = (i << 1) + this.Y0.b;
            Runnable runnable = this.z0;
            if (runnable != null) {
                bm.r(runnable);
                this.z0 = null;
            }
            if (bm.B(p0c.u0(p0c.U6, this.c)) > 0.721d) {
                z2 = true;
            } else {
                z2 = false;
            }
            bm.m3(this.d, z2);
            TextView textView = this.B0;
            s62 s62Var = this.K;
            kd kdVar = this.v0;
            s62 s62Var2 = this.Q;
            ImageView[] imageViewArr = this.h0;
            eid eidVar = this.x0;
            if (z) {
                this.I1 = this.e0.getTranslationY();
                this.p0 = true;
                if (s62Var2 != null) {
                    s62Var2.invalidate();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(kdVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(eidVar, property, 0.0f));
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
                this.A1.d();
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayList);
                animatorSet.setDuration(220L);
                animatorSet.setInterpolator(a73.f);
                animatorSet.addListener(new r62(this, (byte) 3));
                animatorSet.start();
            } else {
                this.H1 = false;
                setAlertKeepScreenOn(false);
                setCameraOpenProgress(0.0f);
                iArr[0] = 0;
                setCameraOpenProgress(0.0f);
                kdVar.setAlpha(0.0f);
                kdVar.setVisibility(8);
                eidVar.setAlpha(0.0f);
                eidVar.setTag(null);
                eidVar.setVisibility(8);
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
                d72 d72Var2 = this.e0;
                if (d72Var2 != null) {
                    d72Var2.setFpsLimit(30);
                    this.e0.setSystemUiVisibility(1024);
                }
                if (s62Var2 != null) {
                    s62Var2.invalidate();
                }
            }
            d72 d72Var3 = this.e0;
            if (d72Var3 != null) {
                d72Var3.setImportantForAccessibility(0);
            }
            s62Var2.setImportantForAccessibility(0);
            if (!nf6.e(360928) && (d72Var = this.e0) != null) {
                d72Var.showTexture(false, z);
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.j1) {
            return;
        }
        super.requestLayout();
    }

    public final float s0() {
        float f;
        float f2 = 1.0f;
        if (!C0()) {
            if (this.X0 < 5) {
                return 1.0f;
            }
            return 0.85f;
        }
        rc5 rc5Var = this.a1.c;
        if (rc5Var.v >= 5) {
            f = 0.85f;
        } else {
            f = 1.0f;
        }
        if (rc5Var.w >= 5) {
            f2 = 0.85f;
        }
        return bm.V1(f, f2, rc5Var.G);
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
        u22 u22Var = this.d;
        u22Var.getClass();
        ez ezVar = u22Var.b;
        float width = ezVar.getWidth();
        float height = ezVar.getHeight();
        float[] fArr = this.j0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.I1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
        float textureHeight = this.e0.getTextureHeight(f2, f3) / this.e0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.H1;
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
            this.J1 = f12 - this.e0.getTranslationY();
            this.K1 = (height * f) + (((f5 + f3) * f9) - this.e0.getTranslationY());
            this.M1 = f11 - this.e0.getTranslationX();
            this.L1 = (width * f) + (((f4 + f2) * f9) - this.e0.getTranslationX());
        } else {
            i = (int) f2;
            i2 = (int) f3;
            d72Var.getTextureView().setScaleX(1.0f);
            this.e0.getTextureView().setScaleY(1.0f);
            this.J1 = 0.0f;
            this.K1 = height;
            this.M1 = 0.0f;
            this.L1 = width;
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
        HashMap hashMap = S1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                xv6 xv6Var = (xv6) entry.getValue();
                xv6Var.N = j;
                if (j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                xv6Var.M = z;
                xv6Var.R = false;
            }
        }
        P(getSelectedItemsCount());
        if (m0(false)) {
            Z0();
        }
    }

    @Override
    public void setTranslationY(float f) {
        u22 u22Var = this.d;
        if (u22Var.E == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            s62 s62Var = this.Q;
            int childCount = s62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = s62Var.getChildAt(i);
                if (childAt instanceof li8) {
                    ((li8) childAt).setMarkPulse(1.0f + f2);
                }
            }
        }
        super.setTranslationY(f);
        u22Var.d.invalidate();
        invalidate();
    }

    @Override
    public final void t() {
        l0();
        invalidate();
    }

    public final int t0(int i) {
        int i2 = this.d1;
        int M = bm.M(2.0f);
        int M2 = bm.M(2.0f);
        int max = Math.max(1, i);
        return Math.max(Math.min(1, M2), Math.min(M2, Math.round(Math.max(0, (Math.max(0, i2 - (Math.max(M, M2) << 1)) - ((max - 1) * M2)) / max) * 0.017857144f)));
    }

    @Override
    public final void u() {
        l0();
        d72 d72Var = this.e0;
        if (d72Var != null) {
            d72Var.invalidateOutline();
            this.e0.invalidate();
        }
        invalidate();
    }

    public final float u0(View view) {
        float f;
        u22 u22Var = this.d;
        iz izVar = u22Var.f3;
        if (izVar.H > 0.0f) {
            f = izVar.G;
        } else {
            f = izVar.e;
        }
        return bm.V1(u22Var.d.getY() + f, u22Var.b.getHeight(), this.q0) - view.getY();
    }

    @Override
    public final boolean v(MotionEvent motionEvent) {
        int[] iArr;
        d72 d72Var;
        if (!this.p0) {
            if (this.n0 && motionEvent != null) {
                boolean z = this.S0;
                eid eidVar = this.x0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.Q0;
                    eidVar.getHitRect(rect);
                    if (eidVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    kd kdVar = this.v0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.O0 && motionEvent.getPointerCount() == 2 && !this.U0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (!this.P0) {
                                if (Math.abs(hypot - this.M0) >= bm.d1(false, 0.4f)) {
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
                                eidVar.b(false, f);
                                this.d.d.invalidate();
                                this.e0.setZoom(this.N0);
                                S0(true);
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f2 = y - this.R0;
                            if (this.T0) {
                                if (Math.abs(f2) > bm.d1(false, 0.4f)) {
                                    this.T0 = false;
                                    this.U0 = true;
                                    return true;
                                }
                            } else if (this.U0 && (d72Var = this.e0) != null) {
                                d72Var.setTranslationY(d72Var.getTranslationY() + f2);
                                this.R0 = y;
                                eidVar.setTag(null);
                                Runnable runnable = this.z0;
                                if (runnable != null) {
                                    bm.r(runnable);
                                    this.z0 = null;
                                }
                                if (kdVar.getTag() == null) {
                                    kdVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(kdVar, property, 0.0f), ObjectAnimator.ofFloat(eidVar, property, 0.0f), ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 0.0f), ObjectAnimator.ofFloat(s62Var, property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(a73.f);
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
                                    r0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.e0, View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(kdVar, property, 1.0f), ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(s62Var, property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.u0);
                                animatorSet2.start();
                                kdVar.setTag(null);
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

    public final float v0(View view) {
        float f;
        u22 u22Var = this.d;
        iz izVar = u22Var.f3;
        if (izVar.F > 0.0f) {
            f = izVar.E;
        } else {
            f = izVar.u;
        }
        return bm.V1(u22Var.d.getY() + f, 0.0f, this.q0) - view.getY();
    }

    @Override
    public final void w() {
        xw7.e().n(this, xw7.t4);
        wy4.a().c(this.r1);
        bm.r(this.q1);
        this.p1 = null;
    }

    public final li8 w0(int i) {
        s62 s62Var = this.Q;
        int childCount = s62Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = s62Var.getChildAt(i2);
            if (childAt.getTop() < s62Var.getMeasuredHeight() - this.d.h0() && (childAt instanceof li8)) {
                li8 li8Var = (li8) childAt;
                if (li8Var.getImageView().getTag() != null && ((Integer) li8Var.getImageView().getTag()).intValue() == i) {
                    return li8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean x() {
        if (this.p0) {
            return true;
        }
        if (this.n0) {
            r0(true);
            return true;
        }
        pc5 pc5Var = this.a1;
        if (pc5Var != null) {
            pc5Var.c();
        }
        A0(true);
        return false;
    }

    public final xv6 x0(int i) {
        if (i >= 0) {
            ArrayList arrayList = R1;
            int size = arrayList.size();
            if (i < size) {
                return (xv6) arrayList.get(i);
            }
            int i2 = i - size;
            px4 px4Var = this.l1;
            if (px4Var != null) {
                sx4[] sx4VarArr = px4Var.e;
                if (i2 < sx4VarArr.length) {
                    return V1.I(sx4VarArr[i2]);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final int y0(int i, int i2, int i3) {
        int t0;
        int i4;
        if (this.h1) {
            t0 = bm.M(400.0f);
        } else {
            i72 i72Var = this.S;
            int i5 = 1;
            int b = i72Var.b() - 1;
            if (this.H0 && !this.h1 && i72Var.e && !this.g1) {
                int i6 = i72Var.s;
                if (i6 <= i) {
                    i5 = 0;
                }
                b = i6 + i5;
            }
            t0 = (t0(i) + i2) * ((int) Math.ceil(b / i));
        }
        boolean z = this.r;
        u22 u22Var = this.d;
        if (z) {
            i4 = 0;
        } else {
            i4 = u22Var.T.c;
        }
        return Math.max(0, (((i3 - i4) - this.f) - (bm.M(6.0f) + u22Var.N0())) - t0);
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
