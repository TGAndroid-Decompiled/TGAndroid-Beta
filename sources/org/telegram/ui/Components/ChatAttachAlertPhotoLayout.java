package org.telegram.ui.Components;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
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
public class ChatAttachAlertPhotoLayout extends p22 implements qv7 {
    public static boolean W1;
    public static final ArrayList X1 = new ArrayList();
    public static final HashMap Y1 = new HashMap();
    public static final ArrayList Z1 = new ArrayList();
    public static int a2 = -1;
    public static final pd3 b2 = new pd3((byte) 9);
    public Boolean A0;
    public final c8 A1;
    public final TextView B0;
    public final c8 B1;
    public final TextView C0;
    public final c8 C1;
    public final ImageView D0;
    public final c8 D1;
    public boolean E0;
    public final ec7 E1;
    public boolean F0;
    public final boolean F1;
    public boolean G0;
    public final qo G1;
    public boolean H0;
    public boolean H1;
    public boolean I0;
    public final a72 I1;
    public final boolean J;
    public boolean J0;
    public final vh J1;
    public final cv K;
    public boolean K0;
    public wu6 K1;
    public final ys L;
    public boolean L0;
    public final l62 L1;
    public final n72 M;
    public float M0;
    public ObjectAnimator M1;
    public final c72 N;
    public float N0;
    public boolean N1;
    public final TextView O;
    public boolean O0;
    public float O1;
    public final Drawable P;
    public boolean P0;
    public float P1;
    public final x20 Q;
    public final Rect Q0;
    public float Q1;
    public final js0 R;
    public float R0;
    public float R1;
    public final n72 S;
    public boolean S0;
    public float S1;
    public final c64 T;
    public boolean T0;
    public int T1;
    public final lh9 U;
    public boolean U0;
    public ViewPropertyAnimator U1;
    public int V;
    public boolean V0;
    public int V1;
    public boolean W;
    public int W0;
    public int X0;
    public final x22 Y0;
    public int Z0;
    public byte a0;
    public final ic5 a1;
    public int b0;
    public final x22 b1;
    public boolean c0;
    public final float[] c1;
    public AnimatorSet d0;
    public final float[] d1;
    public i72 e0;
    private Path e1;
    public final j72 f0;
    public Paint f1;
    public final g72 g0;
    public Paint g1;
    public final ImageView[] h0;
    public final float[] h1;
    public boolean i0;
    public int i1;
    public final float[] j0;
    public int j1;
    public final int[] k0;
    public int k1;
    public float l0;
    public boolean l1;
    public float m0;
    public boolean m1;
    public boolean n0;
    public boolean n1;
    public boolean o0;
    public boolean o1;
    public boolean p0;
    public boolean p1;
    public float q0;
    public int q1;
    public final int[] r0;
    public kx4 r1;
    public int s0;
    public kx4 s1;
    public v62 t0;
    public ArrayList t1;
    public final DecelerateInterpolator u0;
    public oy4 u1;
    public final kd v0;
    public oy4 v1;
    public final ShutterButton w0;
    public final l62 w1;
    public final ued x0;
    public final k72 x1;
    public AnimatorSet y0;
    public boolean y1;
    public Runnable z0;
    public final c8 z1;

    public ChatAttachAlertPhotoLayout(b32 b32Var, Context context, boolean z, boolean z2, cyb cybVar) {
        super(b32Var, cybVar, context);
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
        this.Y0 = new x22();
        this.b1 = new x22();
        this.c1 = new float[8];
        this.d1 = new float[4];
        this.h1 = new float[3];
        this.w1 = new l62(this, (byte) 4);
        k72 k72Var = new k72(this);
        this.x1 = k72Var;
        this.y1 = true;
        this.G1 = new qo((int[]) null);
        this.I1 = new a72(this);
        this.L1 = new l62(this, (byte) 5);
        this.T1 = 0;
        this.F1 = z;
        this.J = z2;
        ArrayList arrayList = sy4.a().c;
        if (!arrayList.contains(k72Var)) {
            arrayList.add(k72Var);
        }
        uv7.e().b(this, uv7.q4);
        ez ezVar = b32Var.b;
        b32 b32Var2 = this.d;
        if (b32Var2.Z1 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.H1 = z3;
        c72 c72Var = new c72(this, context, b32Var2.g2.x(), cybVar, (byte) 0);
        this.N = c72Var;
        c72Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = gyb.d5;
        izb.X(textView, i, cybVar);
        textView.setText(ki6.M0(2131752197, null));
        textView.setTypeface(bm.o());
        Drawable e = o40.e(context, 2131231259);
        this.P = e;
        izb.x(this, e, i, cybVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, bm.M(10.0f), 0);
        c72Var.addView(textView, l3f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.F(true);
        l0(false);
        ec7 ec7Var = new ec7(context, 2131624142, ki6.M0(2131752535, null), 2131624141, ki6.M0(2131752534, null), cybVar);
        this.E1 = ec7Var;
        ec7Var.a(!this.d.h1, false);
        this.D1 = this.d.q2.e(7, 2131232430, ki6.M0(2131753942, null));
        this.d.q2.a(5);
        this.d.q2.e(4, 2131232275, ki6.M0(2131747438, null));
        this.A1 = this.d.q2.e(1, 2131232142, ki6.M0(2131745219, null));
        this.d.q2.e(0, 2131232421, ki6.M0(2131745218, null));
        this.d.q2.a(6);
        this.z1 = this.d.q2.e(3, 2131232386, ki6.M0(2131751113, null));
        this.B1 = this.d.q2.e(2, 2131231873, ki6.M0(2131745255, null));
        t7 t7Var = this.d.q2;
        t7Var.q();
        ec7Var.setMinimumWidth(bm.M(196.0f));
        ec7Var.setTag(8);
        t7Var.b.addView(ec7Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ec7Var.getLayoutParams();
        if (ki6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = bm.M(48.0f);
        ec7Var.setLayoutParams(layoutParams);
        ec7Var.setOnClickListener(new u6(t7Var, (byte) 3));
        this.C1 = this.d.q2.e(9, 2131231817, ki6.M0(2131747372, null));
        this.d.q2.setFitSubItems(true);
        x20 x20Var = new x20(this, context, cybVar);
        this.Q = x20Var;
        x20Var.setFastScrollEnabled(1);
        x20Var.setFastScrollVisible(true);
        x20Var.getFastScroll().setAlpha(0.0f);
        x20Var.getFastScroll().a = false;
        x20Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        x20Var.getFastScroll().setClipToOutline(true);
        x20Var.getFastScroll().i0 = this.d.N0();
        n72 n72Var = new n72(this, context, z2);
        this.S = n72Var;
        x20Var.setAdapter(n72Var);
        x20Var.j(new d72(this, (byte) 0));
        yg9 b = x20Var.getRecycledViewPool().b(0);
        b.b = (byte) 120;
        ArrayList arrayList2 = b.a;
        while (arrayList2.size() > 120) {
            jo4.v(1, arrayList2);
        }
        this.Q.i(new l72(this));
        this.Q.i(new ks(this.Y0, (byte) 6));
        x20 x20Var2 = this.Q;
        j72 j72Var = new j72(this, x20Var2);
        this.f0 = j72Var;
        x20Var2.i(j72Var);
        n72 n72Var2 = this.S;
        int i2 = 0;
        for (int i3 = 8; i2 < i3; i3 = 8) {
            n72Var2.h.add(n72Var2.M());
            i2++;
        }
        n72Var2.getClass();
        this.Q.setClipToPadding(false);
        this.Q.setItemAnimator(null);
        this.Q.setLayoutAnimation(null);
        this.Q.setVerticalScrollBarEnabled(false);
        izb.H(this.Q, gyb.u5, cybVar);
        addView(this.Q, l3f.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.Q.setOnScrollListener(new e72(this, (byte) 0));
        js0 js0Var = new js0(this, this.X0, (byte) 2);
        this.R = js0Var;
        js0Var.O = new is1(this, (byte) 2);
        this.Q.setLayoutManager(js0Var);
        x20 x20Var3 = this.Q;
        vh vhVar = new vh(this, z2, cybVar, (byte) 5);
        this.J1 = vhVar;
        x20Var3.setOnItemClickListener(vhVar);
        this.Q.setOnItemLongClickListener(new m62(this, (byte) 2));
        lh9 lh9Var = new lh9(new aj9(this));
        this.U = lh9Var;
        this.Q.F.add(lh9Var);
        ic5 ic5Var = new ic5(this.Q, new ekd(this));
        this.a1 = ic5Var;
        this.Q.F.add(ic5Var.d);
        setBlur3Capture(this.Q);
        this.n = true;
        c64 c64Var = new c64(context, cybVar);
        this.T = c64Var;
        c64Var.setText(ki6.M0(2131747826, null));
        c64Var.setOnTouchListener(null);
        c64Var.setTextSize(16);
        addView(c64Var, l3f.c(-2.0f, -1));
        if (this.y1) {
            c64Var.b();
        } else {
            c64Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        g72 g72Var = new g72(context, paint);
        this.g0 = g72Var;
        bm.W3(g72Var, false, 1.0f, true, false);
        g72Var.setBackgroundResource(2131232805);
        g72Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        g72Var.setTextSize(1, 15.0f);
        g72Var.setTypeface(bm.o());
        g72Var.setAlpha(0.0f);
        g72Var.setTextColor(-1);
        g72Var.setPadding(bm.M(24.0f), bm.M(5.0f), bm.M(10.0f), bm.M(5.0f));
        ezVar.addView(g72Var, l3f.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        kd kdVar = new kd((byte) 11, context, this);
        this.v0 = kdVar;
        kdVar.setVisibility(8);
        kdVar.setAlpha(0.0f);
        ezVar.addView(kdVar, l3f.e(-1, 126, 83));
        TextView textView2 = new TextView(context);
        this.B0 = textView2;
        textView2.setBackgroundResource(2131232562);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(bm.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 2131232560, 0);
        textView2.setCompoundDrawablePadding(bm.M(4.0f));
        textView2.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        ezVar.addView(textView2, l3f.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                i72 i72Var;
                i72 i72Var2;
                byte b3 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b3) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.W1;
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
                                ChatAttachAlertPhotoLayout.O0(imageView, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, 0.0f, bm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, property, -bm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(f73.f);
                                animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view, imageView));
                                animatorSet.start();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = ChatAttachAlertPhotoLayout.W1;
                        if (chatAttachAlertPhotoLayout.e0 != null) {
                            chatAttachAlertPhotoLayout.J0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.e0.getCameraSessionObject());
                            return;
                        }
                        return;
                    default:
                        boolean z6 = ChatAttachAlertPhotoLayout.W1;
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
        ued uedVar = new ued(context);
        this.x0 = uedVar;
        uedVar.setVisibility(8);
        uedVar.setAlpha(0.0f);
        ezVar.addView(uedVar, l3f.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        uedVar.setDelegate(new m62(this, (byte) 3));
        ?? view = new View(context);
        view.b = new DecelerateInterpolator();
        view.x = new dua((Object) view, (byte) 0);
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
        view.f = fua.a;
        this.w0 = view;
        kdVar.addView((View) view, l3f.e(84, 84, 17));
        view.setDelegate(new w62(this, cybVar, ezVar));
        view.setFocusable(true);
        view.setContentDescription(ki6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        kdVar.addView(imageView, l3f.e(48, 48, 21));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                i72 i72Var;
                i72 i72Var2;
                byte b3 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b3) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.W1;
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
                                ChatAttachAlertPhotoLayout.O0(imageView2, nextFlashMode);
                                AnimatorSet animatorSet = new AnimatorSet();
                                Property property = View.TRANSLATION_Y;
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, bm.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -bm.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(f73.f);
                                animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view2, imageView2));
                                animatorSet.start();
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        boolean z5 = ChatAttachAlertPhotoLayout.W1;
                        if (chatAttachAlertPhotoLayout.e0 != null) {
                            chatAttachAlertPhotoLayout.J0(null, false, false);
                            CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.e0.getCameraSessionObject());
                            return;
                        }
                        return;
                    default:
                        boolean z6 = ChatAttachAlertPhotoLayout.W1;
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
        imageView.setContentDescription(ki6.M0(2131754747, null));
        int i4 = 0;
        for (int i5 = 2; i4 < i5; i5 = 2) {
            this.h0[i4] = new ImageView(context);
            this.h0[i4].setScaleType(ImageView.ScaleType.CENTER);
            this.h0[i4].setVisibility(4);
            this.v0.addView(this.h0[i4], l3f.e(48, 48, 51));
            this.h0[i4].setOnClickListener(new View.OnClickListener(this) {
                public final ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    i72 i72Var;
                    i72 i72Var2;
                    byte b3 = r2;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    switch (b3) {
                        case 0:
                            boolean z4 = ChatAttachAlertPhotoLayout.W1;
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
                                    ChatAttachAlertPhotoLayout.O0(imageView2, nextFlashMode);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    Property property = View.TRANSLATION_Y;
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, bm.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -bm.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(f73.f);
                                    animatorSet.addListener(new k8(chatAttachAlertPhotoLayout, view2, imageView2));
                                    animatorSet.start();
                                    return;
                                }
                                return;
                            }
                            return;
                        case 1:
                            boolean z5 = ChatAttachAlertPhotoLayout.W1;
                            if (chatAttachAlertPhotoLayout.e0 != null) {
                                chatAttachAlertPhotoLayout.J0(null, false, false);
                                CameraController.getInstance().stopPreview(chatAttachAlertPhotoLayout.e0.getCameraSessionObject());
                                return;
                            }
                            return;
                        default:
                            boolean z6 = ChatAttachAlertPhotoLayout.W1;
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
            this.h0[i4].setContentDescription("flash mode " + i4);
            i4++;
        }
        TextView textView3 = new TextView(context);
        this.C0 = textView3;
        textView3.setTextSize(1, 15.0f);
        textView3.setTextColor(-1);
        textView3.setText(ki6.M0(2131743826, null));
        textView3.setShadowLayer(bm.M(3.33333f), 0.0f, bm.M(0.666f), 1275068416);
        textView3.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        this.v0.addView(textView3, l3f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        cv cvVar = new cv(this, context, cybVar, (byte) 10);
        this.K = cvVar;
        cvVar.setVerticalScrollBarEnabled(true);
        n72 n72Var3 = new n72(this, context, false);
        this.M = n72Var3;
        cvVar.setAdapter(n72Var3);
        for (int i6 = 0; i6 < 8; i6++) {
            n72Var3.h.add(n72Var3.M());
        }
        cvVar.setClipToPadding(false);
        cvVar.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        cvVar.setItemAnimator(null);
        cvVar.setLayoutAnimation(null);
        cvVar.setOverScrollMode(2);
        cvVar.setVisibility(4);
        cvVar.setAlpha(0.0f);
        ezVar.addView(cvVar, l3f.c(80.0f, -1));
        ys ysVar = new ys((byte) 3, 0, false);
        this.L = ysVar;
        cvVar.setLayoutManager(ysVar);
        cvVar.setOnItemClickListener(new m5((byte) 2));
    }

    public static boolean A0() {
        HashMap hashMap = Y1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                if ((entry.getValue() instanceof wu6) && ((wu6) entry.getValue()).d()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static void E0() {
        if (sy4.a().d == null) {
            MediaController.M();
        }
    }

    public static void O0(ImageView imageView, String str) {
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
                imageView.setContentDescription(ki6.M0(2131754909, null));
                return;
            case 1:
                imageView.setImageResource(2131231199);
                imageView.setContentDescription(ki6.M0(2131754910, null));
                return;
            case 2:
                imageView.setImageResource(2131231198);
                imageView.setContentDescription(ki6.M0(2131754911, null));
                return;
            default:
                return;
        }
    }

    public int getTopScrollOffset() {
        return this.d.l0() + this.V1;
    }

    public static boolean j0() {
        HashMap hashMap = Y1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                if (entry.getValue() instanceof wu6) {
                    wu6 wu6Var = (wu6) entry.getValue();
                    if (wu6Var.d() && wu6Var.i()) {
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
            ArrayList arrayList = Z1;
            if (i >= arrayList.size()) {
                break;
            }
            Object obj = Y1.get(arrayList.get(i));
            if (obj instanceof wu6) {
                charSequence = ((wu6) obj).a;
            } else if (obj instanceof av6) {
                charSequence = ((av6) obj).I;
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

    public final void B0(boolean z) {
        if (this.l1 && this.e0 != null) {
            N0();
            j72 j72Var = this.f0;
            j72Var.m();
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
            bm.g3(new kz1(this, i72Var, (byte) 18), 300L);
            this.o0 = false;
        }
    }

    @Override
    public final void C() {
        i72 i72Var = this.e0;
        if (i72Var != null) {
            i72Var.setVisibility(8);
        }
        for (Map.Entry entry : Y1.entrySet()) {
            if (entry.getValue() instanceof wu6) {
                ((wu6) entry.getValue()).getClass();
            }
        }
        this.S.f();
    }

    public final boolean C0() {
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
    public final void D() {
        boolean z;
        ic5 ic5Var = this.a1;
        if (ic5Var != null) {
            ic5Var.b();
        }
        this.c0 = true;
        if (!(this.d.I1 instanceof v72) && !this.n0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            x20 x20Var = this.Q;
            int childCount = x20Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                } else if (x20Var.getChildAt(i) instanceof qg8) {
                    N0();
                    break;
                } else {
                    this.f0.m();
                    i++;
                }
            }
        }
        ViewPropertyAnimator viewPropertyAnimator = this.U1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator withEndAction = this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73.j).withEndAction(new l62(this, (byte) 0));
        this.U1 = withEndAction;
        withEndAction.start();
        if (z) {
            i72 i72Var = this.e0;
            B0(true);
            if (i72Var != null) {
                i72Var.setVisibility(4);
                return;
            }
            return;
        }
        K0();
    }

    public final boolean D0() {
        ic5 ic5Var = this.a1;
        if (ic5Var != null && ic5Var.e != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void F(float f) {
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

    public final int F0() {
        b32 b32Var = this.d;
        org.telegram.ui.ActionBar.e eVar = b32Var.k1;
        if ((eVar instanceof gw1) && ((gw1) eVar).g4 == 5) {
            return eVar.getMessagesController().n4.s0.f() - ((gw1) b32Var.k1).M6.size();
        }
        return Integer.MAX_VALUE;
    }

    public final void G0(int r13, android.content.Intent r14, java.lang.String r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.G0(int, android.content.Intent, java.lang.String):void");
    }

    public final void H0(boolean z) {
        i72 i72Var;
        i72 i72Var2 = this.e0;
        if (i72Var2 != null && this.d0 == null) {
            b32 b32Var = this.d;
            if (!b32Var.N) {
                i72Var2.initTexture();
                boolean Q0 = Q0();
                int i = 0;
                TextView textView = this.C0;
                if (Q0) {
                    textView.setVisibility(0);
                } else {
                    textView.setVisibility(8);
                }
                boolean isEmpty = X1.isEmpty();
                TextView textView2 = this.B0;
                cv cvVar = this.K;
                if (isEmpty) {
                    textView2.setVisibility(4);
                    cvVar.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    cvVar.setVisibility(0);
                }
                if (b32Var.j0().w && isFocusable()) {
                    b32Var.j0().l();
                }
                ued uedVar = this.x0;
                uedVar.setVisibility(0);
                uedVar.setAlpha(0.0f);
                kd kdVar = this.v0;
                kdVar.setVisibility(0);
                kdVar.setTag(null);
                int[] iArr = this.r0;
                iArr[0] = 0;
                int i2 = this.W0;
                iArr[1] = i2;
                iArr[2] = (i2 << 1) + this.Y0.b;
                this.O1 = 0.0f;
                this.N1 = true;
                i72 i72Var3 = this.e0;
                if (i72Var3 != null) {
                    i72Var3.setFpsLimit(-1);
                }
                b32Var.j(this);
                bm.l3(b32Var, false);
                setAlertKeepScreenOn(true);
                x20 x20Var = this.Q;
                ImageView[] imageViewArr = this.h0;
                if (z) {
                    setCameraOpenProgress(0.0f);
                    this.p0 = true;
                    if (x20Var != null) {
                        x20Var.invalidate();
                    }
                    this.G1.d();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(kdVar, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(cvVar, property, 1.0f));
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
                    animatorSet.setInterpolator(f73.f);
                    animatorSet.addListener(new x62(this, (byte) 2));
                    animatorSet.start();
                } else {
                    setCameraOpenProgress(1.0f);
                    kdVar.setAlpha(1.0f);
                    textView2.setAlpha(1.0f);
                    cvVar.setAlpha(1.0f);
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
                    b32Var.d3.M0();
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
                x20Var.setImportantForAccessibility(4);
                x20Var.invalidate();
                if (!bf6.e(360928) && (i72Var = this.e0) != null && i72Var.isInited()) {
                    this.e0.showTexture(true, z);
                }
            }
        }
    }

    public final void I0() {
        if (joa.u0) {
            H0(true);
            return;
        }
        b32 b32Var = this.d;
        v22 v22Var = b32Var.d3;
        if (v22Var != null) {
            v22Var.C1(0, false, true, 0, 0, 0L, b32Var.w0(), false, 0L);
        }
    }

    @Override
    public final void J(boolean z) {
        m0();
        i72 i72Var = this.e0;
        if (i72Var != null) {
            i72Var.invalidateOutline();
            this.e0.invalidate();
        }
    }

    public final void J0(wu6 wu6Var, boolean z, boolean z2) {
        int i;
        gw1 gw1Var;
        gw1 gw1Var2;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2 = X1;
        b32 b32Var = this.d;
        if (wu6Var != null) {
            int i3 = wu6Var.C;
            arrayList2.add(wu6Var);
            Y1.put(Integer.valueOf(i3), wu6Var);
            Z1.add(Integer.valueOf(i3));
            b32Var.m1(0);
            this.S.f();
            this.M.f();
            if (!z2 && arrayList2.size() > 1) {
                b1(false);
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
                    gw1Var = (gw1) eVar2;
                    i = 11;
                } else {
                    if (b32Var.Z1 != 0) {
                        i = 1;
                    } else if (eVar2 instanceof gw1) {
                        gw1Var = (gw1) eVar2;
                        i = 2;
                    } else {
                        i = 5;
                    }
                    gw1Var = null;
                }
                boolean z4 = b32Var.I0;
                if (z4) {
                    i = 13;
                    gw1Var2 = null;
                } else {
                    gw1Var2 = gw1Var;
                }
                int i5 = i;
                if (b32Var.Z1 == 0 && !z4) {
                    List<Object> allPhotosArray = getAllPhotosArray();
                    i2 = arrayList2.size() - 1;
                    arrayList = allPhotosArray;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(wu6Var);
                    i2 = 0;
                    arrayList = arrayList3;
                }
                List<Object> list = arrayList;
                ju5 ju5Var = b32Var.R0;
                if (ju5Var != null && wu6Var != null) {
                    ju5Var.e = wu6Var.b;
                }
                PhotoViewer.r0().o1(list, i2, i5, false, new y62(this, z), gw1Var2);
                PhotoViewer.r0().G1(b32Var.R0);
                if (b32Var.H0) {
                    PhotoViewer.r0().V(null, null, false, b32Var.K0);
                    PhotoViewer.r0().u1();
                }
            }
        }
    }

    @Override
    public final void K(int i) {
        TLRPC.Chat h0;
        boolean z;
        boolean z2;
        boolean z3 = true;
        b32 b32Var = this.d;
        if (i == 8) {
            b32Var.T0(!b32Var.h1, true);
            this.E1.a(!b32Var.h1, true);
            eva evaVar = b32Var.h2;
            if (evaVar != null) {
                evaVar.w(true);
            }
            t7 t7Var = b32Var.q2;
            if (t7Var != null) {
                t7Var.p();
            }
        } else if ((i == 0 || i == 1) && b32Var.W2 > 0 && Z1.size() > 1 && (h0 = b32Var.h0()) != null && !bf2.N(h0) && h0.slowmode_enabled) {
            dk.L(getContext(), ki6.M0(2131744944, null), ki6.M0(2131744936, null), null, null, this.c).o();
        } else {
            cyb cybVar = this.c;
            HashMap hashMap = Y1;
            if (i == 0) {
                db7 db7Var = b32Var.L2;
                org.telegram.ui.ActionBar.e eVar = b32Var.k1;
                if (db7Var == null && (eVar instanceof gw1) && ((gw1) eVar).T7()) {
                    dk.I(getContext(), ((gw1) eVar).a(), new m62(this, (byte) 0), cybVar);
                } else {
                    dk.X(b32Var.N2, b32Var.k0(), b32Var.f0() + hashMap.size(), new cnc(this) {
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
                                    boolean z4 = ChatAttachAlertPhotoLayout.W1;
                                    b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                                    b32Var2.C();
                                    b32Var2.d3.C1(7, false, true, 0, 0, 0L, b32Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.W1;
                                    b32 b32Var3 = chatAttachAlertPhotoLayout.d;
                                    b32Var3.C();
                                    b32Var3.d3.C1(4, true, true, 0, 0, 0L, b32Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else if (i == 1) {
                db7 db7Var2 = b32Var.L2;
                org.telegram.ui.ActionBar.e eVar2 = b32Var.k1;
                if (db7Var2 == null && (eVar2 instanceof gw1) && ((gw1) eVar2).T7()) {
                    dk.I(getContext(), ((gw1) eVar2).a(), new m62(this, (byte) 1), cybVar);
                } else {
                    dk.X(b32Var.N2, b32Var.k0(), b32Var.f0() + hashMap.size(), new cnc(this) {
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
                                    boolean z4 = ChatAttachAlertPhotoLayout.W1;
                                    b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                                    b32Var2.C();
                                    b32Var2.d3.C1(7, false, true, 0, 0, 0L, b32Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.W1;
                                    b32 b32Var3 = chatAttachAlertPhotoLayout.d;
                                    b32Var3.C();
                                    b32Var3.d3.C1(4, true, true, 0, 0, 0L, b32Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else {
                n72 n72Var = this.S;
                x20 x20Var = this.Q;
                if (i == 3) {
                    v72 v72Var = b32Var.w1;
                    if (v72Var != null) {
                        v72Var.h0();
                    }
                    Iterator it = hashMap.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((wu6) ((Map.Entry) it.next()).getValue()).M) {
                                z2 = true;
                                break;
                            }
                        } else {
                            z2 = false;
                            break;
                        }
                    }
                    final boolean z4 = !z2;
                    bm.g3(new Runnable(this) {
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
                                    boolean z6 = ChatAttachAlertPhotoLayout.W1;
                                    b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                                    c8 c8Var = chatAttachAlertPhotoLayout.z1;
                                    if (z5) {
                                        i2 = 2131751389;
                                    } else {
                                        i2 = 2131751113;
                                    }
                                    c8Var.setText(ki6.M0(i2, null));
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
                                    boolean z7 = ChatAttachAlertPhotoLayout.W1;
                                    c8 c8Var2 = chatAttachAlertPhotoLayout.B1;
                                    if (z5) {
                                        i3 = 2131745254;
                                    } else {
                                        i3 = 2131745255;
                                    }
                                    c8Var2.setText(ki6.M0(i3, null));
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
                        if (entry.getValue() instanceof wu6) {
                            wu6 wu6Var = (wu6) entry.getValue();
                            wu6Var.M = z4;
                            wu6Var.R = false;
                            arrayList.add(Integer.valueOf(wu6Var.C));
                        }
                    }
                    x20Var.O(new p62((byte) 0, arrayList, z4));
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
                        v72Var3.h0();
                    }
                    Iterator it2 = hashMap.entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((wu6) ((Map.Entry) it2.next()).getValue()).c()) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    final boolean z5 = !z;
                    bm.g3(new Runnable(this) {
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
                                    boolean z6 = ChatAttachAlertPhotoLayout.W1;
                                    b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                                    c8 c8Var = chatAttachAlertPhotoLayout.z1;
                                    if (z52) {
                                        i2 = 2131751389;
                                    } else {
                                        i2 = 2131751113;
                                    }
                                    c8Var.setText(ki6.M0(i2, null));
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
                                    boolean z7 = ChatAttachAlertPhotoLayout.W1;
                                    c8 c8Var2 = chatAttachAlertPhotoLayout.B1;
                                    if (z52) {
                                        i3 = 2131745254;
                                    } else {
                                        i3 = 2131745255;
                                    }
                                    c8Var2.setText(ki6.M0(i3, null));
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
                        if (entry2.getValue() instanceof wu6) {
                            wu6 wu6Var2 = (wu6) entry2.getValue();
                            wu6Var2.z = Boolean.valueOf(z5);
                            wu6Var2.R = false;
                            arrayList2.add(Integer.valueOf(wu6Var2.C));
                        }
                    }
                    x20Var.O(new p62((byte) 1, arrayList2, z5));
                    if (b32Var.H1 != this) {
                        n72Var.f();
                    }
                    v72 v72Var4 = b32Var.w1;
                    if (v72Var4 != null) {
                        v72Var4.M.invalidate();
                    }
                } else if (i == 4) {
                    try {
                        if (Q0()) {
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
                            byte b3 = b32Var.Z1;
                            org.telegram.ui.ActionBar.e eVar4 = b32Var.k1;
                            if (b3 != 0) {
                                eVar4.startActivityForResult(intent3, 14);
                            } else {
                                eVar4.startActivityForResult(intent3, 1);
                            }
                        }
                        b32Var.W(true);
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                } else if (i == 7) {
                    if (b32Var.H1 == b32Var.w1) {
                        z3 = false;
                    }
                    b32Var.s1(z3);
                } else if (i == 9) {
                    m9b.l1(getContext(), getStarsPrice(), true, new defpackage.c(this, (byte) 28), this.c);
                } else if (i >= 10) {
                    ic5 ic5Var = this.a1;
                    if (ic5Var != null) {
                        ic5Var.b();
                    }
                    kx4 kx4Var = (kx4) this.t1.get(i - 10);
                    this.r1 = kx4Var;
                    kx4 kx4Var2 = this.s1;
                    TextView textView = this.O;
                    if (kx4Var == kx4Var2) {
                        textView.setText(ki6.M0(2131752197, null));
                    } else {
                        textView.setText(kx4Var.c);
                    }
                    b32Var.F(true);
                    n72Var.f();
                    this.M.f();
                    this.R.g1(0, -(x20Var.getPaddingTop() - getTopScrollOffset()));
                }
            }
        }
    }

    public final void K0() {
        try {
            if (this.e0 != null) {
                CameraController.getInstance().stopPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void L() {
        boolean z;
        b32 b32Var = this.d;
        if (b32Var != null && (b32Var.k1 instanceof gw1)) {
            z = true;
        } else {
            z = false;
        }
        l0(z);
    }

    public final void L0() {
        if (this.d.W0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.h0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(f73.f).start();
        }
        ViewPropertyAnimator duration = this.D0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        f73 f73Var = f73.f;
        duration.setInterpolator(f73Var).start();
        this.C0.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
        bm.U3(this.g0, false);
        bm.r(this.t0);
        this.t0 = null;
        bm.N3(bm.X(getContext()));
    }

    public final void M0() {
        try {
            l0(false);
            if (this.e0 != null) {
                CameraController.getInstance().startPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void N() {
        ic5 ic5Var = this.a1;
        if (ic5Var != null) {
            ic5Var.b();
        }
        ShutterButton shutterButton = this.w0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.o1;
        i72 i72Var = this.e0;
        fua fuaVar = fua.a;
        fua fuaVar2 = fua.b;
        if (!z) {
            if (i72Var != null && shutterButton.getState() == fuaVar2) {
                L0();
                CameraController.getInstance().stopVideoRecording(this.e0.getCameraSession(), false);
                shutterButton.a(fuaVar);
            }
            if (this.n0) {
                r0(false);
            }
            B0(true);
            return;
        }
        if (i72Var != null && shutterButton.getState() == fuaVar2) {
            shutterButton.a(fuaVar);
        }
        this.o1 = false;
    }

    public final void N0() {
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
    public final void O(int r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.O(int, int):void");
    }

    @Override
    public final void P() {
        b32 b32Var = this.d;
        if (b32Var.isShowing() && !b32Var.N && !PhotoViewer.r0().V0()) {
            l0(false);
        }
    }

    public final void P0(int i, final boolean z) {
        PhotoViewer r0 = PhotoViewer.r0();
        if (i == -1) {
            i = r0.O4;
        }
        AbstractList abstractList = r0.g7;
        if (abstractList != null && !abstractList.isEmpty() && i < abstractList.size() && (abstractList.get(i) instanceof wu6) && ((wu6) abstractList.get(i)).M) {
            final wu6 wu6Var = (wu6) abstractList.get(i);
            this.Q.O(new fw2() {
                @Override
                public final void accept(Object obj) {
                    View view = (View) obj;
                    boolean z2 = ChatAttachAlertPhotoLayout.W1;
                    if (view instanceof wg8) {
                        wg8 wg8Var = (wg8) view;
                        if (wg8Var.getPhotoEntry() == wu6Var) {
                            wg8Var.f(z, Float.valueOf(250.0f));
                            long starsPrice = ChatAttachAlertPhotoLayout.this.getStarsPrice();
                            boolean z3 = true;
                            if (ChatAttachAlertPhotoLayout.Y1.size() <= 1) {
                                z3 = false;
                            }
                            wg8Var.i(starsPrice, z3);
                        }
                    }
                }
            });
        }
    }

    @Override
    public final void Q(int r20) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.Q(int):void");
    }

    public final boolean Q0() {
        if (!this.K0) {
            b32 b32Var = this.d;
            if (!b32Var.G0) {
                if (!(b32Var.k1 instanceof gw1) && !b32Var.c2 && b32Var.Z1 != 2) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final boolean R(int i) {
        if (this.n0) {
            if (i == 24 || i == 25 || i == 79 || i == 85) {
                ((w62) this.w0.getDelegate()).a();
                return true;
            }
            return false;
        }
        return false;
    }

    public final void R0(zc0 zc0Var, TLRPC.VideoSize videoSize, long j) {
        boolean z;
        b32 b32Var = this.d;
        xc0 xc0Var = new xc0(b32Var.V0, b32Var.R0);
        ju5 ju5Var = b32Var.R0;
        if (ju5Var != null && ju5Var.c == 2) {
            z = false;
        } else {
            z = true;
        }
        xc0Var.Q = z;
        b32Var.k1.presentFragment(xc0Var);
        if (zc0Var != null) {
            xc0Var.s0(zc0Var);
        }
        if (videoSize != null) {
            xc0Var.t0(videoSize);
        }
        if (j != 0) {
            xc0Var.r0(j);
        }
        xc0Var.I = new q11(this, xc0Var, (byte) 25);
    }

    public final void S0() {
        boolean z;
        boolean z2;
        float f;
        b32 b32Var = this.d;
        if (!b32Var.g3 && this.H0 && CameraView.isCameraAllowed()) {
            if (this.e0 == null) {
                boolean z3 = !bf6.e(360928);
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
                if ((eVar instanceof gw1) && ((gw1) eVar).z()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i72Var.setRecordFile(bm.t0(z2));
                this.e0.setFocusable(true);
                this.e0.setFpsLimit(30);
                this.e0.setOutlineProvider(new lm0(this, (byte) 4));
                this.e0.setClipToOutline(true);
                this.e0.setContentDescription(ki6.M0(2131754847, null));
                ez ezVar = b32Var.b;
                int i = this.W0;
                ezVar.addView(this.e0, ezVar.indexOfChild(b32Var.d) + 1, new FrameLayout.LayoutParams(i, i));
                this.e0.setDelegate(new b72(this));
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
                    m0();
                }
                x20 x20Var = this.Q;
                if (x20Var != null) {
                    x20Var.invalidate();
                }
                invalidate();
            }
            ued uedVar = this.x0;
            if (uedVar != null) {
                uedVar.b(false, 0.0f);
                this.N0 = 0.0f;
            }
            if (!this.n0) {
                this.e0.setTranslationX(this.j0[0]);
            }
        }
    }

    public final void T0(boolean z) {
        Integer num;
        float f;
        ued uedVar = this.x0;
        if (uedVar.getTag() != null && z) {
            Runnable runnable = this.z0;
            if (runnable != null) {
                bm.r(runnable);
            }
            l62 l62Var = new l62(this, (byte) 1);
            this.z0 = l62Var;
            bm.g3(l62Var, 2000L);
        } else if (uedVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.y0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            uedVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.y0 = animatorSet2;
            animatorSet2.setDuration(180L);
            AnimatorSet animatorSet3 = this.y0;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(uedVar, View.ALPHA, f));
            this.y0.addListener(new x62(this, (byte) 1));
            this.y0.start();
            if (z) {
                l62 l62Var2 = new l62(this, (byte) 2);
                this.z0 = l62Var2;
                bm.g3(l62Var2, 2000L);
            }
        }
    }

    @Override
    public final void U(p22 p22Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.U1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.N.setVisibility(0);
        boolean z = p22Var instanceof v72;
        TextView textView = this.O;
        if (!z) {
            q0();
            textView.setAlpha(1.0f);
        } else {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73.j);
            this.U1 = interpolator;
            interpolator.start();
        }
        b32 b32Var = this.d;
        b32Var.g2.setTitle("");
        b32Var.F(true);
        if (!z) {
            this.R.g1(0, 0);
        }
        m0();
        M0();
    }

    public final void U0() {
        qf9 qf9Var;
        x20 x20Var = this.Q;
        if (x20Var.getScrollState() == 0 && !x20Var.isLayoutRequested()) {
            b32 b32Var = this.d;
            int q0 = b32Var.q0();
            int i = b32Var.s;
            if (((b32Var.f3.b[0] - i) - q0) + i < b32Var.N0() && (qf9Var = (qf9) x20Var.M(0)) != null) {
                View view = qf9Var.a;
                if (view.getTop() > getTopScrollOffset()) {
                    x20Var.B0(0, view.getTop() - getTopScrollOffset(), null);
                }
            }
        }
    }

    @Override
    public final void V() {
        this.c0 = false;
        i72 i72Var = this.e0;
        if (i72Var != null) {
            i72Var.setVisibility(0);
        }
        if (this.G0) {
            this.G0 = false;
            l0(true);
        }
    }

    public final void V0() {
        List list;
        c72 c72Var = this.N;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c72Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.H0) {
            if (this.u1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean Q0 = Q0();
                oy4 oy4Var = this.u1;
                if (Q0) {
                    list = oy4Var.h;
                } else {
                    list = oy4Var.i;
                }
            }
            ArrayList arrayList = new ArrayList(list);
            this.t1 = arrayList;
            Collections.sort(arrayList, new s01(list, (byte) 2));
        } else {
            this.t1 = new ArrayList();
        }
        boolean isEmpty = this.t1.isEmpty();
        TextView textView = this.O;
        if (isEmpty) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.P, (Drawable) null);
            int size = this.t1.size();
            for (int i = 0; i < size; i++) {
                kx4 kx4Var = (kx4) this.t1.get(i);
                wc wcVar = new wc(getContext(), b2.B(kx4Var.d), kx4Var.c, kx4Var.e.length, this.c);
                c72Var.getPopupLayout().addView(wcVar);
                wcVar.setOnClickListener(new w0(this, i + 10, (byte) 4));
            }
        }
        this.d.F(true);
    }

    @Override
    public final void W() {
        this.Q.D0(0);
    }

    public final void W0(View view, float f) {
        if (view instanceof gc5) {
            if (!D0()) {
                ((wg8) ((gc5) view)).j(1.0f, f);
            } else if (view.getWidth() > 0) {
                ((wg8) ((gc5) view)).j(this.a1.c.w / view.getWidth(), f);
            }
        }
    }

    public final void X0() {
        float s0 = s0();
        x20 x20Var = this.Q;
        int childCount = x20Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            W0(x20Var.getChildAt(i), s0);
        }
    }

    public final void Y0() {
        x20 x20Var = this.Q;
        if (x20Var != null) {
            for (int i = 0; i < x20Var.getChildCount(); i++) {
                View childAt = x20Var.getChildAt(i);
                if (childAt instanceof wg8) {
                    ((wg8) childAt).a.invalidate();
                }
            }
        }
    }

    public final void Z0() {
        ArrayList arrayList;
        if (this.d.k1 instanceof gw1) {
            x20 x20Var = this.Q;
            int childCount = x20Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = Z1;
                if (i >= childCount) {
                    break;
                }
                View childAt = x20Var.getChildAt(i);
                if (childAt instanceof wg8) {
                    wg8 wg8Var = (wg8) childAt;
                    wu6 y0 = y0(((Integer) wg8Var.getTag()).intValue());
                    if (y0 != null) {
                        wg8Var.setNum(arrayList.indexOf(Integer.valueOf(y0.C)));
                    }
                }
                i++;
            }
            cv cvVar = this.K;
            int childCount2 = cvVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = cvVar.getChildAt(i2);
                if (childAt2 instanceof wg8) {
                    wg8 wg8Var2 = (wg8) childAt2;
                    wu6 y02 = y0(((Integer) wg8Var2.getTag()).intValue());
                    if (y02 != null) {
                        wg8Var2.setNum(arrayList.indexOf(Integer.valueOf(y02.C)));
                    }
                }
            }
        }
    }

    public final void a1() {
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
        if (eVar instanceof gw1) {
            x20 x20Var = this.Q;
            int childCount = x20Var.getChildCount();
            int i2 = 0;
            while (true) {
                arrayList = Z1;
                n72Var = this.S;
                hashMap = Y1;
                int i3 = -1;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = x20Var.getChildAt(i2);
                if (childAt instanceof wg8) {
                    wg8 wg8Var = (wg8) childAt;
                    int T = RecyclerView.T(childAt);
                    if (n72Var.f && T > this.X0) {
                        T--;
                    }
                    if (n72Var.d && this.r1 == this.s1) {
                        T--;
                    }
                    wu6 y0 = y0(T);
                    if (y0 != null && y0.M) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    wg8Var.setHasSpoiler(z5);
                    if (y0 != null && y0.c()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    wg8Var.setHighQuality(z6);
                    if ((eVar2 instanceof gw1) && b32Var.X2) {
                        if (y0 != null) {
                            i3 = arrayList.indexOf(Integer.valueOf(y0.C));
                        }
                        if (y0 != null && hashMap.containsKey(Integer.valueOf(y0.C))) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        wg8Var.d(i3, z8, true);
                    } else {
                        if (y0 != null && hashMap.containsKey(Integer.valueOf(y0.C))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        wg8Var.d(-1, z7, true);
                    }
                }
                i2++;
            }
            cv cvVar = this.K;
            int childCount2 = cvVar.getChildCount();
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = cvVar.getChildAt(i4);
                if (childAt2 instanceof wg8) {
                    wg8 wg8Var2 = (wg8) childAt2;
                    int T2 = RecyclerView.T(childAt2);
                    if (n72Var.f && T2 > this.X0) {
                        T2--;
                    }
                    if (n72Var.d && this.r1 == this.s1) {
                        T2--;
                    }
                    wu6 y02 = y0(T2);
                    if (y02 != null && y02.M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    wg8Var2.setHasSpoiler(z);
                    if (y02 != null && y02.c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    wg8Var2.setHighQuality(z2);
                    if ((eVar2 instanceof gw1) && b32Var.X2) {
                        if (y02 != null) {
                            i = arrayList.indexOf(Integer.valueOf(y02.C));
                        } else {
                            i = -1;
                        }
                        if (y02 != null && hashMap.containsKey(Integer.valueOf(y02.C))) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        wg8Var2.d(i, z4, true);
                    } else {
                        if (y02 != null && hashMap.containsKey(Integer.valueOf(y02.C))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        wg8Var2.d(-1, z3, true);
                    }
                }
            }
        }
    }

    public final void b1(boolean z) {
        TextView textView = this.B0;
        if (textView != null) {
            b32 b32Var = this.d;
            byte b = b32Var.Z1;
            ny0 ny0Var = b32Var.v2;
            if (b == 0 && !b32Var.c2 && !b32Var.I0) {
                HashMap hashMap = Y1;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                for (Map.Entry entry : hashMap.entrySet()) {
                    if (((wu6) entry.getValue()).b) {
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
                        if (max != this.b0 || z) {
                            ny0Var.setText(ki6.G(max, "MediaSelected", new Object[0]));
                        }
                    } else {
                        textView.setText(ki6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                        if (max != this.b0 || z) {
                            ny0Var.setText(ki6.G(max, "VideosSelected", new Object[0]));
                        }
                    }
                } else {
                    textView.setText(ki6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                    if (max != this.b0 || z) {
                        ny0Var.setText(ki6.G(max, "PhotosSelected", new Object[0]));
                    }
                }
                if (max > 1) {
                    z2 = true;
                }
                b32Var.N0 = z2;
                b32Var.F(true);
                this.b0 = max;
            }
        }
    }

    @Override
    public final void c(Editable editable) {
        wu6 wu6Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = Z1;
            if (i < arrayList.size()) {
                if (i == 0) {
                    Object obj = arrayList.get(i);
                    HashMap hashMap = Y1;
                    Object obj2 = hashMap.get(obj);
                    if (obj2 instanceof wu6) {
                        wu6 clone = ((wu6) obj2).clone();
                        CharSequence[] charSequenceArr = {editable};
                        clone.n = sy6.d0(ilc.t0).Y(charSequenceArr, false, true);
                        clone.a = charSequenceArr[0];
                        wu6Var = clone;
                    } else {
                        boolean z = obj2 instanceof av6;
                        wu6Var = obj2;
                        if (z) {
                            av6 clone2 = ((av6) obj2).clone();
                            CharSequence[] charSequenceArr2 = {editable};
                            clone2.n = sy6.d0(ilc.t0).Y(charSequenceArr2, false, true);
                            clone2.I = charSequenceArr2[0];
                            wu6Var = clone2;
                        }
                    }
                    hashMap.put(obj, wu6Var);
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void c0(ir irVar) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (!this.p0 && !this.n0 && this.S.e && !this.m1 && !this.n1) {
            z = false;
        } else {
            z = true;
        }
        irVar.d(z);
        i72 i72Var = this.e0;
        if (i72Var != null && i72Var.isInited() && !this.c0) {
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

    public final int c1(View view) {
        hh9 V;
        n72 n72Var;
        int Q;
        if ((view.getLayoutParams() instanceof tg9) && (V = this.Q.V(view)) != null) {
            int i = V.f;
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
            int b = V.b();
            if (b != -1 && (Q = (n72Var = this.S).Q(b)) >= 0 && Q < n72Var.s - n72Var.r) {
                return Q;
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final boolean d() {
        return !this.n0;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.q4) {
            l0(false);
        }
    }

    @Override
    public final boolean e() {
        for (Map.Entry entry : Y1.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof wu6) {
                if (((wu6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof av6) && ((av6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        h(canvas, rectF, this.Q, true);
        h(canvas, rectF, this.T, false);
    }

    public final int f0(wu6 wu6Var, int i) {
        boolean z;
        Integer valueOf = Integer.valueOf(wu6Var.C);
        HashMap hashMap = Y1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = Z1;
        if (containsKey) {
            wu6Var.N = 0L;
            wu6Var.M = false;
            wu6Var.O = null;
            wu6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            b1(false);
            Z0();
            if (i >= 0) {
                wu6Var.e();
                this.I1.X(i);
            }
            return indexOf;
        }
        wu6Var.N = getStarsPrice();
        if (getStarsPrice() > 0) {
            z = true;
        } else {
            z = false;
        }
        wu6Var.M = z;
        wu6Var.R = false;
        if (A0()) {
            wu6Var.O = Boolean.valueOf(!j0());
        }
        wu6Var.z = Boolean.valueOf(wu6Var.c());
        boolean n0 = n0(true);
        hashMap.put(valueOf, wu6Var);
        arrayList.add(valueOf);
        if (n0) {
            a1();
            return -1;
        }
        b1(true);
        return -1;
    }

    public final void g0(float f) {
        ObjectAnimator objectAnimator = this.M1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        x20 x20Var = this.Q;
        nf9 fastScroll = x20Var.getFastScroll();
        if (f > 0.0f) {
            fastScroll.setIsVisible(this.S.E(x20Var));
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fastScroll, View.ALPHA, fastScroll.getAlpha(), f);
        this.M1 = ofFloat;
        ofFloat.setDuration(100L);
        this.M1.start();
    }

    public List<Object> getAllPhotosArray() {
        kx4 kx4Var = this.r1;
        ArrayList arrayList = X1;
        if (kx4Var != null) {
            return new ey4(arrayList, this.r1.e, b2);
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
        if (D0()) {
            return this.T1;
        }
        x20 x20Var = this.Q;
        int childCount = x20Var.getChildCount();
        c64 c64Var = this.T;
        if (childCount <= 0) {
            int paddingTop = x20Var.getPaddingTop();
            this.T1 = paddingTop;
            x20Var.setTopGlowOffset(paddingTop);
            c64Var.setTranslationY(0.0f);
            return Integer.MAX_VALUE;
        }
        View childAt = x20Var.getChildAt(0);
        qf9 qf9Var = (qf9) x20Var.I(childAt);
        int top = childAt.getTop() - this.V1;
        int M = bm.M(7.0f);
        if (top < bm.M(7.0f) || qf9Var == null || qf9Var.b() != 0) {
            top = M;
        }
        c64Var.setTranslationY(x20Var.getTranslationY() + ((((getMeasuredHeight() - top) - bm.M(50.0f)) - c64Var.getMeasuredHeight()) / 2.0f) + top);
        x20Var.setTopGlowOffset(top);
        this.T1 = top;
        return top;
    }

    @Override
    public int getFirstOffset() {
        return bm.M(56.0f) + getListTopPadding();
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
        ArrayList arrayList = this.t1;
        if (arrayList != null && !arrayList.isEmpty()) {
            l62Var = this.L1;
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
        return Z1.size();
    }

    public HashMap<Object, Object> getSelectedPhotos() {
        return Y1;
    }

    public int getSelectedPhotosCount() {
        int i = 0;
        for (Object obj : Y1.values()) {
            if (obj instanceof wu6) {
                wu6 wu6Var = (wu6) obj;
                if (!wu6Var.b && wu6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : Y1.values()) {
            if (obj instanceof wu6) {
                wu6 wu6Var = (wu6) obj;
                if (wu6Var.c() && !wu6Var.b && wu6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public ArrayList<Object> getSelectedPhotosOrder() {
        return Z1;
    }

    public long getStarsPrice() {
        Iterator it = Y1.entrySet().iterator();
        if (it.hasNext()) {
            return ((wu6) ((Map.Entry) it.next()).getValue()).N;
        }
        return 0L;
    }

    public final void h0() {
        int i;
        i72 i72Var = this.e0;
        if (i72Var != null) {
            if (!this.n0) {
                i72Var.setTranslationX(this.j0[0]);
            }
            int i2 = this.W0;
            int i3 = (i2 << 1) + this.Y0.b;
            if (D0() && (i = this.a1.c.a[2]) > i2) {
                i3 = u0(2) + (i << 1);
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
                    bm.f3(new kz1(this, layoutParams, (byte) 19));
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
        boolean z = this.F1;
        if (z) {
            i = gyb.Qg;
        } else {
            i = gyb.d5;
        }
        int i5 = gyb.W6;
        cyb cybVar = this.c;
        this.T.setTextColor(gyb.u0(i5, cybVar));
        int i6 = gyb.u5;
        x20 x20Var = this.Q;
        izb.H(x20Var, i6, cybVar);
        x20Var.M(0);
        izb.X(this.O, i, cybVar);
        if (z) {
            i2 = gyb.Qg;
        } else {
            i2 = gyb.y8;
        }
        int u0 = gyb.u0(i2, cybVar);
        c72 c72Var = this.N;
        c72Var.O(u0, false);
        if (z) {
            i3 = gyb.Qg;
        } else {
            i3 = gyb.y8;
        }
        c72Var.O(gyb.u0(i3, cybVar), true);
        if (z) {
            i4 = gyb.Sg;
        } else {
            i4 = gyb.A8;
        }
        c72Var.I(gyb.u0(i4, cybVar));
        gyb.A1(gyb.u0(i, cybVar), this.P);
    }

    public final void i0() {
        boolean z;
        View view;
        nx4 nx4Var;
        int i;
        kx4 kx4Var;
        boolean z2;
        boolean z3;
        int i2;
        kx4 kx4Var2;
        kx4 kx4Var3;
        kx4 kx4Var4;
        if (this.v1 == null) {
            return;
        }
        if (PhotoViewer.r0().V0() && !MediaController.N1) {
            bm.g3(this.w1, 500L);
            return;
        }
        oy4 oy4Var = this.v1;
        qo qoVar = null;
        this.v1 = null;
        kx4 kx4Var5 = this.r1;
        if (kx4Var5 == this.s1) {
            z = true;
        } else {
            z = false;
        }
        n72 n72Var = this.S;
        Object[] P = n72Var.P();
        js0 js0Var = this.R;
        int K0 = js0Var.K0();
        if (K0 != -1) {
            view = js0Var.m(K0);
        } else {
            view = null;
        }
        x20 x20Var = this.Q;
        if (view != null) {
            i = sg9.y(view) - x20Var.getPaddingTop();
            if (K0 < P.length) {
                Object obj = P[K0];
                if ((obj instanceof nx4) && (kx4Var4 = this.r1) != null) {
                    nx4[] nx4VarArr = kx4Var4.e;
                    if (nx4VarArr.length > 0 && obj != nx4VarArr[0]) {
                        nx4Var = (nx4) obj;
                    }
                }
            }
            nx4Var = null;
        } else {
            nx4Var = null;
            i = 0;
            K0 = -1;
        }
        this.u1 = oy4Var;
        b2.P(oy4Var, new p32((byte) 8));
        if (oy4Var == null) {
            kx4Var = null;
        } else if (Q0()) {
            kx4Var = oy4Var.e;
        } else {
            kx4Var = oy4Var.f;
        }
        this.s1 = kx4Var;
        kx4 kx4Var6 = this.r1;
        b32 b32Var = this.d;
        if (kx4Var6 != null && !z && (b32Var == null || !b32Var.H0)) {
            kx4 d = oy4Var.d(kx4Var6);
            if (d != null) {
                kx4Var3 = d;
            } else {
                kx4Var3 = this.s1;
            }
            this.r1 = kx4Var3;
            if (d == null) {
                this.O.setText(ki6.M0(2131752197, null));
            }
        } else {
            this.r1 = kx4Var;
        }
        this.y1 = false;
        this.T.c();
        if (kx4Var5 != null && (kx4Var2 = this.r1) != null && kx4Var5.a == kx4Var2.a && kx4Var5.b == kx4Var2.b) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (x20Var.H && b32Var.isShowing() && b32Var.H1 == this) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && z3) {
            nx4[] nx4VarArr2 = kx4Var5.e;
            nx4[] nx4VarArr3 = this.r1.e;
            ?? obj2 = new Object();
            obj2.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= nx4VarArr2.length && i4 >= nx4VarArr3.length) {
                    break;
                } else if (i3 < nx4VarArr2.length && i4 < nx4VarArr3.length) {
                    nx4 nx4Var2 = nx4VarArr2[i3];
                    nx4 nx4Var3 = nx4VarArr3[i4];
                    if (nx4Var2 != nx4Var3) {
                        int a = nx4.a(nx4Var2, nx4Var3);
                        if (a == 0) {
                            if (!nx4Var2.c(nx4Var3)) {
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
                } else if (i3 < nx4VarArr2.length) {
                    obj2.a(0, i4, nx4VarArr2.length - i3);
                    i3 = nx4VarArr2.length;
                } else {
                    obj2.a(1, i4, nx4VarArr3.length - i4);
                    i4 = nx4VarArr3.length;
                }
            }
            qoVar = new qo(obj2.a, obj2.b, obj2.c, (int[]) obj2.e);
        }
        Object[] P2 = n72Var.P();
        if (qoVar != null && qoVar.d + qoVar.e <= 300) {
            i2 = 0;
            t68.a(new z62(P, P2), false).c(n72Var);
            n72Var.m(0, n72Var.b());
        } else {
            i2 = 0;
            n72Var.f();
        }
        if (K0 != -1 && z2 && z3 && !D0()) {
            if (nx4Var != null) {
                while (true) {
                    if (i2 >= P2.length) {
                        break;
                    }
                    Object obj3 = P2[i2];
                    if ((obj3 instanceof nx4) && ((nx4) obj3).d(nx4Var)) {
                        K0 = i2;
                        break;
                    }
                    i2++;
                }
            }
            if (K0 < P2.length) {
                js0Var.g1(K0, i);
            }
        }
        this.M.f();
        V0();
    }

    @Override
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.T);
    }

    public final void l0(boolean z) {
        org.telegram.ui.ActionBar.e eVar;
        boolean z2;
        n72 n72Var;
        b32 b32Var = this.d;
        boolean z3 = b32Var.W0;
        org.telegram.ui.ActionBar.e eVar2 = b32Var.k1;
        if (!z3 && this.J) {
            boolean z4 = this.l1;
            boolean z5 = this.m1;
            if (eVar2 == null) {
                eVar = LaunchActivity.Q();
            } else {
                eVar = eVar2;
            }
            if (eVar != null && eVar.getParentActivity() != null) {
                boolean z6 = false;
                if (!joa.u0) {
                    this.l1 = false;
                } else {
                    if (eVar.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.m1 = z2;
                    if (z2) {
                        if (z) {
                            try {
                                eVar2.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE"}, 17);
                            } catch (Exception unused) {
                            }
                        }
                        this.l1 = false;
                    } else {
                        if (z || joa.L0) {
                            CameraController.getInstance().initCamera(null);
                        }
                        z6 = CameraController.getInstance().isCameraInitied();
                        this.l1 = z6;
                    }
                }
                if ((z4 != z6 || z5 != this.m1) && (n72Var = this.S) != null) {
                    n72Var.f();
                }
                if (!b32Var.W0 && b32Var.isShowing() && this.l1 && b32Var.f.b != 0 && !this.n0) {
                    S0();
                }
            }
        }
    }

    public final void m0() {
        hh9 M;
        float[] fArr;
        float f;
        float f2;
        float f3;
        if (!PhotoViewer.C0() || PhotoViewer.r0().o5 == null || !PhotoViewer.r0().o5.W) {
            i72 i72Var = this.e0;
            if (i72Var != null) {
                i72Var.invalidateOutline();
            }
            x20 x20Var = this.Q;
            hh9 M2 = x20Var.M(this.X0 - 1);
            if (M2 != null) {
                M2.a.invalidateOutline();
            }
            if ((!this.S.d || !this.l1 || this.r1 != this.s1) && (M = x20Var.M(0)) != null) {
                M.a.invalidateOutline();
            }
            i72 i72Var2 = this.e0;
            if (i72Var2 != null) {
                i72Var2.invalidate();
            }
            b32 b32Var = this.d;
            g72 g72Var = this.g0;
            if (g72Var != null) {
                ((ViewGroup.MarginLayoutParams) g72Var.getLayoutParams()).topMargin = bm.M(2.0f) + b32Var.T.c;
            }
            if (!this.l1) {
                return;
            }
            int childCount = x20Var.getChildCount();
            int i = 0;
            while (true) {
                fArr = this.j0;
                if (i >= childCount) {
                    break;
                }
                View childAt = x20Var.getChildAt(i);
                if (childAt instanceof qg8) {
                    if (childAt.isAttachedToWindow()) {
                        float y = getY() + x20Var.getY() + childAt.getY();
                        float y2 = b32Var.d.getY() + y;
                        float x = (b32Var.d.getX() + (getX() + (x20Var.getX() + childAt.getX()))) - b32Var.T.b;
                        b32Var.T();
                        iz izVar = b32Var.f3;
                        if (izVar.F > 0.0f) {
                            f = izVar.E;
                        } else {
                            f = izVar.u;
                        }
                        zc1 zc1Var = b32Var.G4;
                        if (zc1Var != null && zc1Var.g()) {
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
                        if (izVar.H > 0.0f) {
                            f3 = izVar.G;
                        } else {
                            f3 = izVar.e;
                        }
                        zc1 zc1Var2 = b32Var.G4;
                        if (zc1Var2 != null) {
                            f3 -= zc1Var2.d() - bm.M(6.0f);
                        }
                        float measuredHeight = childAt.getMeasuredHeight() + this.Y0.b;
                        if (y + measuredHeight > f3) {
                            this.m0 = Math.min(-bm.M(5.0f), y - f3) + measuredHeight;
                        } else {
                            this.m0 = 0.0f;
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
            if (this.l0 != 0.0f) {
                this.l0 = 0.0f;
                i72 i72Var4 = this.e0;
                if (i72Var4 != null) {
                    i72Var4.invalidateOutline();
                    this.e0.invalidate();
                }
            }
            fArr[0] = bm.M(-400.0f);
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
            HashMap hashMap = Y1;
            if (hashMap.size() <= 10 - (z ? 1 : 0)) {
                break;
            }
            ArrayList arrayList = Z1;
            if (!arrayList.isEmpty()) {
                Object obj = hashMap.get(arrayList.get(0));
                if (!(obj instanceof wu6)) {
                    break;
                }
                f0((wu6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean o0(wu6 wu6Var) {
        boolean z = this.I0;
        cyb cybVar = this.c;
        b32 b32Var = this.d;
        if (!z && wu6Var.b) {
            if (!b32Var.L()) {
                n4c.x(null, 2131749276, new m41(b32Var.y2, cybVar), null);
                return true;
            }
        } else if (!this.J0 && !wu6Var.b) {
            if (!b32Var.L()) {
                n4c.x(null, 2131749280, new m41(b32Var.y2, cybVar), null);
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
        if (this.q1 != i5) {
            this.q1 = i5;
            n72 n72Var = this.S;
            if (n72Var != null) {
                n72Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        m0();
    }

    public final void p0() {
        if (this.n1) {
            boolean C0 = C0();
            this.n1 = C0;
            if (!C0) {
                E0();
            }
            this.S.f();
            this.M.f();
        }
    }

    public final void q0() {
        String M0 = ki6.M0(2131751113, null);
        c8 c8Var = this.z1;
        c8Var.setText(M0);
        c8Var.setAnimatedIcon(2131624135);
        this.d.q2.S(1);
        HashMap hashMap = Y1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                ((wu6) entry.getValue()).e();
            }
            hashMap.clear();
            Z1.clear();
        }
        ArrayList arrayList = X1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                wu6 wu6Var = (wu6) arrayList.get(i);
                new File(wu6Var.I).delete();
                if (wu6Var.h != null) {
                    new File(wu6Var.h).delete();
                }
                if (wu6Var.c != null) {
                    new File(wu6Var.c).delete();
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
        i72 i72Var;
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
            if (bm.B(gyb.u0(gyb.U6, this.c)) > 0.721d) {
                z2 = true;
            } else {
                z2 = false;
            }
            bm.l3(this.d, z2);
            TextView textView = this.B0;
            cv cvVar = this.K;
            kd kdVar = this.v0;
            x20 x20Var = this.Q;
            ImageView[] imageViewArr = this.h0;
            ued uedVar = this.x0;
            if (z) {
                this.O1 = this.e0.getTranslationY();
                this.p0 = true;
                if (x20Var != null) {
                    x20Var.invalidate();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(kdVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(uedVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(cvVar, property, 0.0f));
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
                this.G1.d();
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayList);
                animatorSet.setDuration(220L);
                animatorSet.setInterpolator(f73.f);
                animatorSet.addListener(new x62(this, (byte) 3));
                animatorSet.start();
            } else {
                this.N1 = false;
                setAlertKeepScreenOn(false);
                setCameraOpenProgress(0.0f);
                iArr[0] = 0;
                setCameraOpenProgress(0.0f);
                kdVar.setAlpha(0.0f);
                kdVar.setVisibility(8);
                uedVar.setAlpha(0.0f);
                uedVar.setTag(null);
                uedVar.setVisibility(8);
                cvVar.setAlpha(0.0f);
                textView.setAlpha(0.0f);
                cvVar.setVisibility(8);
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
                if (x20Var != null) {
                    x20Var.invalidate();
                }
            }
            i72 i72Var3 = this.e0;
            if (i72Var3 != null) {
                i72Var3.setImportantForAccessibility(0);
            }
            x20Var.setImportantForAccessibility(0);
            if (!bf6.e(360928) && (i72Var = this.e0) != null) {
                i72Var.showTexture(false, z);
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.p1) {
            return;
        }
        super.requestLayout();
    }

    public final float s0() {
        float f;
        float f2 = 1.0f;
        if (!D0()) {
            if (this.X0 < 5) {
                return 1.0f;
            }
            return 0.85f;
        }
        kc5 kc5Var = this.a1.c;
        int i = kc5Var.r;
        if (i >= 5) {
            f = 0.85f;
        } else {
            f = 1.0f;
        }
        if (i + 1 >= 5) {
            f2 = 0.85f;
        }
        return bm.U1(f, f2, kc5Var.z);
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
        ez ezVar = b32Var.b;
        float width = ezVar.getWidth();
        float height = ezVar.getHeight();
        float[] fArr = this.j0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.O1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
        float textureHeight = this.e0.getTextureHeight(f2, f3) / this.e0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.N1;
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
            this.P1 = f12 - this.e0.getTranslationY();
            this.Q1 = (height * f) + (((f5 + f3) * f9) - this.e0.getTranslationY());
            this.S1 = f11 - this.e0.getTranslationX();
            this.R1 = (width * f) + (((f4 + f2) * f9) - this.e0.getTranslationX());
        } else {
            i = (int) f2;
            i2 = (int) f3;
            i72Var.getTextureView().setScaleX(1.0f);
            this.e0.getTextureView().setScaleY(1.0f);
            this.P1 = 0.0f;
            this.Q1 = height;
            this.S1 = 0.0f;
            this.R1 = width;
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
        HashMap hashMap = Y1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                wu6 wu6Var = (wu6) entry.getValue();
                wu6Var.N = j;
                if (j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                wu6Var.M = z;
                wu6Var.R = false;
            }
        }
        Q(getSelectedItemsCount());
        if (n0(false)) {
            a1();
        }
    }

    @Override
    public void setTranslationY(float f) {
        b32 b32Var = this.d;
        if (b32Var.E == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            x20 x20Var = this.Q;
            int childCount = x20Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = x20Var.getChildAt(i);
                if (childAt instanceof wg8) {
                    ((wg8) childAt).setMarkPulse(1.0f + f2);
                }
            }
        }
        super.setTranslationY(f);
        b32Var.d.invalidate();
        invalidate();
    }

    @Override
    public final void t() {
        m0();
        invalidate();
    }

    public final void t0(Canvas canvas, boolean z, int i) {
        int i2;
        int i3;
        Paint paint;
        kc5 kc5Var = this.a1.c;
        int M = bm.M(16.0f);
        float f = kc5Var.A;
        if (i == 0) {
            i2 = kc5Var.v;
        } else {
            i2 = 0;
        }
        float f2 = kc5Var.y;
        float f3 = (i2 * f2) + f;
        float[] fArr = this.h1;
        fArr[0] = f3;
        float f4 = kc5Var.B;
        if (i == 0) {
            i3 = kc5Var.u;
        } else {
            i3 = 0;
        }
        fArr[1] = (i3 * f2) + f4;
        fArr[2] = ((kc5Var.c(i) * kc5Var.y) + f3) - kc5Var.x;
        float f5 = fArr[1];
        float f6 = M;
        if (f5 + f6 >= 0.0f && f5 <= this.Q.getHeight()) {
            if (this.e1 == null || this.i1 != M) {
                this.i1 = M;
                Path path = new Path();
                this.e1 = path;
                path.moveTo(0.0f, 0.0f);
                this.e1.lineTo(f6, 0.0f);
                float f7 = M << 1;
                this.e1.arcTo(new RectF(0.0f, 0.0f, f7, f7), 270.0f, -90.0f, false);
                this.e1.close();
                this.f1 = new Paint(1);
                Paint paint2 = new Paint(1);
                this.g1 = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            }
            if (z) {
                paint = this.g1;
            } else {
                paint = this.f1;
                paint.setColor(this.d.f4);
            }
            float e = kc5Var.e();
            int[] iArr = kc5Var.d;
            int i4 = kc5Var.r;
            float g = kc5.g(iArr[i4], iArr[i4 + 1], kc5Var.z) + e;
            float max = Math.max(fArr[0], e);
            float min = Math.min(fArr[2], g);
            canvas.save();
            canvas.translate(max, f5);
            canvas.drawPath(this.e1, paint);
            canvas.restore();
            canvas.save();
            canvas.translate(min, f5);
            canvas.scale(-1.0f, 1.0f);
            canvas.drawPath(this.e1, paint);
            canvas.restore();
        }
    }

    public final int u0(int i) {
        int i2 = this.j1;
        int M = bm.M(2.0f);
        int M2 = bm.M(2.0f);
        int max = Math.max(1, i);
        return Math.max(Math.min(1, M2), Math.min(M2, Math.round(Math.max(0, (Math.max(0, i2 - (Math.max(M, M2) << 1)) - ((max - 1) * M2)) / max) * 0.017857144f)));
    }

    @Override
    public final void v() {
        m0();
        i72 i72Var = this.e0;
        if (i72Var != null) {
            i72Var.invalidateOutline();
            this.e0.invalidate();
        }
        invalidate();
    }

    public final float v0(View view) {
        float f;
        b32 b32Var = this.d;
        iz izVar = b32Var.f3;
        if (izVar.H > 0.0f) {
            f = izVar.G;
        } else {
            f = izVar.e;
        }
        return bm.U1(b32Var.d.getY() + f, b32Var.b.getHeight(), this.q0) - view.getY();
    }

    @Override
    public final boolean w(MotionEvent motionEvent) {
        int[] iArr;
        i72 i72Var;
        if (!this.p0) {
            if (this.n0 && motionEvent != null) {
                boolean z = this.S0;
                ued uedVar = this.x0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.Q0;
                    uedVar.getHitRect(rect);
                    if (uedVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    cv cvVar = this.K;
                    TextView textView = this.B0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.h0;
                    kd kdVar = this.v0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.O0 && motionEvent.getPointerCount() == 2 && !this.U0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (!this.P0) {
                                if (Math.abs(hypot - this.M0) >= bm.c1(false, 0.4f)) {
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
                                uedVar.b(false, f);
                                this.d.d.invalidate();
                                this.e0.setZoom(this.N0);
                                T0(true);
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f2 = y - this.R0;
                            if (this.T0) {
                                if (Math.abs(f2) > bm.c1(false, 0.4f)) {
                                    this.T0 = false;
                                    this.U0 = true;
                                    return true;
                                }
                            } else if (this.U0 && (i72Var = this.e0) != null) {
                                i72Var.setTranslationY(i72Var.getTranslationY() + f2);
                                this.R0 = y;
                                uedVar.setTag(null);
                                Runnable runnable = this.z0;
                                if (runnable != null) {
                                    bm.r(runnable);
                                    this.z0 = null;
                                }
                                if (kdVar.getTag() == null) {
                                    kdVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(kdVar, property, 0.0f), ObjectAnimator.ofFloat(uedVar, property, 0.0f), ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 0.0f), ObjectAnimator.ofFloat(cvVar, property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(f73.f);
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
                                    r0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.e0, View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(kdVar, property, 1.0f), ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(cvVar, property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.u0);
                                animatorSet2.start();
                                kdVar.setTag(null);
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

    public final float w0(View view) {
        float f;
        b32 b32Var = this.d;
        iz izVar = b32Var.f3;
        if (izVar.F > 0.0f) {
            f = izVar.E;
        } else {
            f = izVar.u;
        }
        return bm.U1(b32Var.d.getY() + f, 0.0f, this.q0) - view.getY();
    }

    @Override
    public final void x() {
        uv7.e().n(this, uv7.q4);
        sy4.a().c(this.x1);
        bm.r(this.w1);
        this.v1 = null;
    }

    public final wg8 x0(int i) {
        x20 x20Var = this.Q;
        int childCount = x20Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = x20Var.getChildAt(i2);
            if (childAt.getTop() < x20Var.getMeasuredHeight() - this.d.i0() && (childAt instanceof wg8)) {
                wg8 wg8Var = (wg8) childAt;
                if (wg8Var.getImageView().getTag() != null && ((Integer) wg8Var.getImageView().getTag()).intValue() == i) {
                    return wg8Var;
                }
            }
        }
        return null;
    }

    @Override
    public final boolean y() {
        if (this.p0) {
            return true;
        }
        if (this.n0) {
            r0(true);
            return true;
        }
        ic5 ic5Var = this.a1;
        if (ic5Var != null) {
            ic5Var.b();
        }
        B0(true);
        return false;
    }

    public final wu6 y0(int i) {
        if (i >= 0) {
            ArrayList arrayList = X1;
            int size = arrayList.size();
            if (i < size) {
                return (wu6) arrayList.get(i);
            }
            int i2 = i - size;
            kx4 kx4Var = this.r1;
            if (kx4Var != null) {
                nx4[] nx4VarArr = kx4Var.e;
                if (i2 < nx4VarArr.length) {
                    return b2.B(nx4VarArr[i2]);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void z(int i) {
        boolean z;
        if (i != 0 && i != 2) {
            z = true;
        } else {
            z = false;
        }
        B0(z);
    }

    public final int z0(int i, int i2, int i3) {
        int u0;
        int i4;
        if (this.n1) {
            u0 = bm.M(400.0f);
        } else {
            n72 n72Var = this.S;
            int i5 = 1;
            int b = n72Var.b() - 1;
            if (this.H0 && !this.n1 && n72Var.e && !this.m1) {
                int i6 = n72Var.s;
                if (i6 <= i) {
                    i5 = 0;
                }
                b = i6 + i5;
            }
            u0 = (u0(i) + i2) * ((int) Math.ceil(b / i));
        }
        boolean z = this.r;
        b32 b32Var = this.d;
        if (z) {
            i4 = 0;
        } else {
            i4 = b32Var.T.c;
        }
        return Math.max(0, (((i3 - i4) - this.f) - (bm.M(6.0f) + b32Var.N0())) - u0);
    }
}
