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
public class ChatAttachAlertPhotoLayout extends x12 implements kr7 {
    public static boolean J1;
    public static final ArrayList K1 = new ArrayList();
    public static final HashMap L1 = new HashMap();
    public static final ArrayList M1 = new ArrayList();
    public static int N1 = -1;
    public static final eo3 O1 = new eo3((byte) 6);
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
    public final f62 K;
    public boolean K0;
    public final yr L;
    public boolean L0;
    public final u62 M;
    public float M0;
    public final k62 N;
    public float N0;
    public final TextView O;
    public boolean O0;
    public final Drawable P;
    public boolean P0;
    public final f62 Q;
    public final Rect Q0;
    public final lr0 R;
    public float R0;
    public final u62 S;
    public boolean S0;
    public final j44 T;
    public boolean T0;
    public final dd9 U;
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
    public p62 e0;
    public int e1;
    public final q62 f0;
    public hv4 f1;
    public final n62 g0;
    public hv4 g1;
    public final ImageView[] h0;
    public ArrayList h1;
    public boolean i0;
    public jw4 i1;
    public final float[] j0;
    public jw4 j1;
    public final int[] k0;
    public final s52 k1;
    public float l0;
    public final r62 l1;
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
    public final a97 s1;
    public c62 t0;
    public final boolean t1;
    public final DecelerateInterpolator u0;
    public final on u1;
    public final yc v0;
    public boolean v1;
    public final ShutterButton w0;
    public final i62 w1;
    public final k9d x0;
    public final ah x1;
    public AnimatorSet y0;
    public rr6 y1;
    public Runnable z0;
    public final s52 z1;

    public ChatAttachAlertPhotoLayout(j22 j22Var, Context context, boolean z, boolean z2, atb atbVar) {
        super(j22Var, atbVar, context);
        boolean z3;
        this.h0 = new ImageView[2];
        this.j0 = new float[2];
        this.k0 = new int[2];
        this.r0 = new int[5];
        this.u0 = new DecelerateInterpolator(1.5f);
        this.A0 = null;
        this.Q0 = new Rect();
        int M = gl.M(80.0f);
        this.W0 = M;
        this.X0 = M;
        this.Y0 = (byte) 3;
        this.k1 = new s52(this, (byte) 4);
        r62 r62Var = new r62(this);
        this.l1 = r62Var;
        this.m1 = true;
        this.u1 = new on((int[]) null);
        this.w1 = new i62(this);
        this.z1 = new s52(this, (byte) 5);
        this.t1 = z;
        this.J = z2;
        ArrayList arrayList = nw4.a().c;
        if (!arrayList.contains(r62Var)) {
            arrayList.add(r62Var);
        }
        or7.e().b(this, or7.o4);
        gy gyVar = j22Var.b;
        j22 j22Var2 = this.d;
        if (j22Var2.Z1 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.v1 = z3;
        k62 k62Var = new k62(this, context, j22Var2.g2.x(), atbVar, (byte) 0);
        this.N = k62Var;
        k62Var.setSubMenuOpenSide(1);
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i = etb.j5;
        cub.X(textView, i, atbVar);
        textView.setText(ue6.M0(2131752195, null));
        textView.setTypeface(gl.o());
        Drawable e = m00.e(context, 2131231259);
        this.P = e;
        cub.x(this, e, i, atbVar, PorterDuff.Mode.MULTIPLY);
        textView.setPadding(0, 0, gl.M(10.0f), 0);
        k62Var.addView(textView, vxe.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        this.d.F(true);
        j0(false);
        a97 a97Var = new a97(context, 2131624141, ue6.M0(2131752533, null), 2131624140, ue6.M0(2131752532, null), atbVar);
        this.s1 = a97Var;
        a97Var.a(!this.d.h1, false);
        this.r1 = this.d.q2.e(7, 2131232428, ue6.M0(2131753942, null));
        this.d.q2.a(5);
        this.d.q2.e(4, 2131232273, ue6.M0(2131747510, null));
        this.o1 = this.d.q2.e(1, 2131232140, ue6.M0(2131745300, null));
        this.d.q2.e(0, 2131232419, ue6.M0(2131745299, null));
        this.d.q2.a(6);
        this.n1 = this.d.q2.e(3, 2131232384, ue6.M0(2131751111, null));
        this.p1 = this.d.q2.e(2, 2131231872, ue6.M0(2131745336, null));
        r7 r7Var = this.d.q2;
        r7Var.q();
        a97Var.setMinimumWidth(gl.M(196.0f));
        a97Var.setTag(8);
        r7Var.b.addView(a97Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a97Var.getLayoutParams();
        if (ue6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = gl.M(48.0f);
        a97Var.setLayoutParams(layoutParams);
        a97Var.setOnClickListener(new s6(r7Var, (byte) 3));
        this.q1 = this.d.q2.e(9, 2131231816, ue6.M0(2131747444, null));
        this.d.q2.setFitSubItems(true);
        f62 f62Var = new f62(this, context, atbVar, (byte) 1);
        this.Q = f62Var;
        f62Var.setFastScrollEnabled(1);
        f62Var.setFastScrollVisible(true);
        f62Var.getFastScroll().setAlpha(0.0f);
        f62Var.getFastScroll().a = false;
        f62Var.getFastScroll().setOutlineProvider(ViewOutlineProvider.BOUNDS);
        f62Var.getFastScroll().setClipToOutline(true);
        f62Var.getFastScroll().i0 = this.d.N0();
        u62 u62Var = new u62(this, context, z2);
        this.S = u62Var;
        f62Var.setAdapter(u62Var);
        qc9 b = f62Var.getRecycledViewPool().b(0);
        b.b = (byte) 64;
        ArrayList arrayList2 = b.a;
        while (arrayList2.size() > 64) {
            nf4.w(1, arrayList2);
        }
        this.Q.i(new s62(this));
        f62 f62Var2 = this.Q;
        q62 q62Var = new q62(this, f62Var2);
        this.f0 = q62Var;
        f62Var2.i(q62Var);
        u62 u62Var2 = this.S;
        for (int i2 = 0; i2 < 8; i2++) {
            u62Var2.h.add(u62Var2.L());
        }
        u62Var2.getClass();
        this.Q.setClipToPadding(false);
        this.Q.setItemAnimator(null);
        this.Q.setLayoutAnimation(null);
        this.Q.setVerticalScrollBarEnabled(false);
        cub.H(this.Q, etb.A5, atbVar);
        addView(this.Q, vxe.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, -48.0f));
        this.Q.setOnScrollListener(new l62(this, (byte) 0));
        lr0 lr0Var = new lr0(this, this.W0, (byte) 2);
        this.R = lr0Var;
        lr0Var.O = new nr1(this, (byte) 2);
        this.Q.setLayoutManager(lr0Var);
        f62 f62Var3 = this.Q;
        ah ahVar = new ah(this, z2, atbVar, (byte) 5);
        this.x1 = ahVar;
        f62Var3.setOnItemClickListener(ahVar);
        this.Q.setOnItemLongClickListener(new t52(this, (byte) 2));
        dd9 dd9Var = new dd9(new xl6(this, (byte) 18));
        this.U = dd9Var;
        this.Q.F.add(dd9Var);
        setBlur3Capture(this.Q);
        this.n = true;
        j44 j44Var = new j44(context, atbVar);
        this.T = j44Var;
        j44Var.setText(ue6.M0(2131747898, null));
        j44Var.setOnTouchListener(null);
        j44Var.setTextSize(16);
        addView(j44Var, vxe.c(-2.0f, -1));
        if (this.m1) {
            j44Var.b();
        } else {
            j44Var.c();
        }
        Paint paint = new Paint(1);
        paint.setColor(-2468275);
        n62 n62Var = new n62(context, paint);
        this.g0 = n62Var;
        gl.U3(n62Var, false, 1.0f, true, false);
        n62Var.setBackgroundResource(2131232798);
        n62Var.getBackground().setColorFilter(new PorterDuffColorFilter(1711276032, PorterDuff.Mode.MULTIPLY));
        n62Var.setTextSize(1, 15.0f);
        n62Var.setTypeface(gl.o());
        n62Var.setAlpha(0.0f);
        n62Var.setTextColor(-1);
        n62Var.setPadding(gl.M(24.0f), gl.M(5.0f), gl.M(10.0f), gl.M(5.0f));
        gyVar.addView(n62Var, vxe.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        yc ycVar = new yc((byte) 11, context, this);
        this.v0 = ycVar;
        ycVar.setVisibility(8);
        ycVar.setAlpha(0.0f);
        gyVar.addView(ycVar, vxe.e(-1, 126, 83));
        TextView textView2 = new TextView(context);
        this.B0 = textView2;
        textView2.setBackgroundResource(2131232556);
        textView2.setVisibility(8);
        textView2.setTextColor(-1);
        textView2.setGravity(17);
        textView2.setPivotX(0.0f);
        textView2.setPivotY(0.0f);
        textView2.setTypeface(gl.o());
        textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 2131232554, 0);
        textView2.setCompoundDrawablePadding(gl.M(4.0f));
        textView2.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        gyVar.addView(textView2, vxe.d(-2, 38.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                p62 p62Var;
                p62 p62Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.i0 && (p62Var = chatAttachAlertPhotoLayout.e0) != null && p62Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, 0.0f, gl.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, property, -gl.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(q53.f);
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
                        if (!chatAttachAlertPhotoLayout.E0 && (p62Var2 = chatAttachAlertPhotoLayout.e0) != null && p62Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new e62(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        k9d k9dVar = new k9d(context);
        this.x0 = k9dVar;
        k9dVar.setVisibility(8);
        k9dVar.setAlpha(0.0f);
        gyVar.addView(k9dVar, vxe.d(-2, 50.0f, 51, 0.0f, 0.0f, 0.0f, 116.0f));
        k9dVar.setDelegate(new t52(this, (byte) 3));
        ?? view = new View(context);
        view.b = new DecelerateInterpolator();
        view.x = new apa((Object) view, (byte) 1);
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
        view.f = spa.a;
        this.w0 = view;
        ycVar.addView((View) view, vxe.e(84, 84, 17));
        view.setDelegate(new d62(this, atbVar, gyVar));
        view.setFocusable(true);
        view.setContentDescription(ue6.M0(2131754755, null));
        ImageView imageView = new ImageView(context);
        this.D0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ycVar.addView(imageView, vxe.e(48, 48, 21));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ChatAttachAlertPhotoLayout b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                p62 p62Var;
                p62 p62Var2;
                byte b2 = r2;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                switch (b2) {
                    case 0:
                        boolean z4 = ChatAttachAlertPhotoLayout.J1;
                        if (!chatAttachAlertPhotoLayout.i0 && (p62Var = chatAttachAlertPhotoLayout.e0) != null && p62Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, gl.M(48.0f));
                                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -gl.M(48.0f), 0.0f);
                                Property property2 = View.ALPHA;
                                animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                animatorSet.setDuration(220L);
                                animatorSet.setInterpolator(q53.f);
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
                        if (!chatAttachAlertPhotoLayout.E0 && (p62Var2 = chatAttachAlertPhotoLayout.e0) != null && p62Var2.isInited()) {
                            chatAttachAlertPhotoLayout.o0 = false;
                            chatAttachAlertPhotoLayout.e0.switchCamera();
                            ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, View.SCALE_X, 0.0f).setDuration(100L);
                            duration.addListener(new e62(chatAttachAlertPhotoLayout, (byte) 0));
                            duration.start();
                            return;
                        }
                        return;
                }
            }
        });
        imageView.setContentDescription(ue6.M0(2131754747, null));
        int i3 = 0;
        for (int i4 = 2; i3 < i4; i4 = 2) {
            this.h0[i3] = new ImageView(context);
            this.h0[i3].setScaleType(ImageView.ScaleType.CENTER);
            this.h0[i3].setVisibility(4);
            this.v0.addView(this.h0[i3], vxe.e(48, 48, 51));
            this.h0[i3].setOnClickListener(new View.OnClickListener(this) {
                public final ChatAttachAlertPhotoLayout b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    p62 p62Var;
                    p62 p62Var2;
                    byte b2 = r2;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.b;
                    switch (b2) {
                        case 0:
                            boolean z4 = ChatAttachAlertPhotoLayout.J1;
                            if (!chatAttachAlertPhotoLayout.i0 && (p62Var = chatAttachAlertPhotoLayout.e0) != null && p62Var.isInited() && chatAttachAlertPhotoLayout.n0) {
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
                                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view2, property, 0.0f, gl.M(48.0f));
                                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, property, -gl.M(48.0f), 0.0f);
                                    Property property2 = View.ALPHA;
                                    animatorSet.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(view2, property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, property2, 0.0f, 1.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(q53.f);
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
                            if (!chatAttachAlertPhotoLayout.E0 && (p62Var2 = chatAttachAlertPhotoLayout.e0) != null && p62Var2.isInited()) {
                                chatAttachAlertPhotoLayout.o0 = false;
                                chatAttachAlertPhotoLayout.e0.switchCamera();
                                ObjectAnimator duration = ObjectAnimator.ofFloat(chatAttachAlertPhotoLayout.D0, View.SCALE_X, 0.0f).setDuration(100L);
                                duration.addListener(new e62(chatAttachAlertPhotoLayout, (byte) 0));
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
        textView3.setText(ue6.M0(2131743910, null));
        textView3.setShadowLayer(gl.M(3.33333f), 0.0f, gl.M(0.666f), 1275068416);
        textView3.setPadding(gl.M(6.0f), 0, gl.M(6.0f), 0);
        this.v0.addView(textView3, vxe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        f62 f62Var4 = new f62(this, context, atbVar, (byte) 0);
        this.K = f62Var4;
        f62Var4.setVerticalScrollBarEnabled(true);
        u62 u62Var3 = new u62(this, context, false);
        this.M = u62Var3;
        f62Var4.setAdapter(u62Var3);
        for (int i5 = 0; i5 < 8; i5++) {
            u62Var3.h.add(u62Var3.L());
        }
        f62Var4.setClipToPadding(false);
        f62Var4.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        f62Var4.setItemAnimator(null);
        f62Var4.setLayoutAnimation(null);
        f62Var4.setOverScrollMode(2);
        f62Var4.setVisibility(4);
        f62Var4.setAlpha(0.0f);
        gyVar.addView(f62Var4, vxe.c(80.0f, -1));
        yr yrVar = new yr((byte) 3, 0, false);
        this.L = yrVar;
        f62Var4.setLayoutManager(yrVar);
        f62Var4.setOnItemClickListener(new m5((byte) 2));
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
                imageView.setContentDescription(ue6.M0(2131754909, null));
                return;
            case 1:
                imageView.setImageResource(2131231199);
                imageView.setContentDescription(ue6.M0(2131754910, null));
                return;
            case 2:
                imageView.setImageResource(2131231198);
                imageView.setContentDescription(ue6.M0(2131754911, null));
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
                if (entry.getValue() instanceof rr6) {
                    rr6 rr6Var = (rr6) entry.getValue();
                    if (rr6Var.d() && rr6Var.i()) {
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
            if (obj instanceof rr6) {
                charSequence = ((rr6) obj).a;
            } else if (obj instanceof vr6) {
                charSequence = ((vr6) obj).I;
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
                if ((entry.getValue() instanceof rr6) && ((rr6) entry.getValue()).d()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static void x0() {
        if (nw4.a().d == null) {
            MediaController.R();
        }
    }

    public final void A0(boolean z) {
        p62 p62Var;
        p62 p62Var2 = this.e0;
        if (p62Var2 != null && this.d0 == null) {
            j22 j22Var = this.d;
            if (!j22Var.N) {
                p62Var2.initTexture();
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
                f62 f62Var = this.K;
                if (isEmpty) {
                    textView2.setVisibility(4);
                    f62Var.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    f62Var.setVisibility(0);
                }
                if (j22Var.j0().w && isFocusable()) {
                    j22Var.j0().l();
                }
                k9d k9dVar = this.x0;
                k9dVar.setVisibility(0);
                k9dVar.setAlpha(0.0f);
                yc ycVar = this.v0;
                ycVar.setVisibility(0);
                ycVar.setTag(null);
                int[] iArr = this.r0;
                iArr[0] = 0;
                int i2 = this.W0;
                iArr[1] = i2;
                iArr[2] = gl.M(2.0f) + (i2 << 1);
                this.C1 = 0.0f;
                this.B1 = true;
                p62 p62Var3 = this.e0;
                if (p62Var3 != null) {
                    p62Var3.setFpsLimit(-1);
                }
                j22Var.j(this);
                gl.j3(j22Var, false);
                setAlertKeepScreenOn(true);
                f62 f62Var2 = this.Q;
                ImageView[] imageViewArr = this.h0;
                if (z) {
                    setCameraOpenProgress(0.0f);
                    this.p0 = true;
                    if (f62Var2 != null) {
                        f62Var2.invalidate();
                    }
                    this.u1.d();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f, 1.0f));
                    Property property = View.ALPHA;
                    arrayList.add(ObjectAnimator.ofFloat(ycVar, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(textView2, property, 1.0f));
                    arrayList.add(ObjectAnimator.ofFloat(f62Var, property, 1.0f));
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
                    animatorSet.setInterpolator(q53.f);
                    animatorSet.addListener(new e62(this, (byte) 2));
                    animatorSet.start();
                } else {
                    setCameraOpenProgress(1.0f);
                    ycVar.setAlpha(1.0f);
                    textView2.setAlpha(1.0f);
                    f62Var.setAlpha(1.0f);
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
                    j22Var.d3.b0();
                    p62 p62Var4 = this.e0;
                    if (p62Var4 != null) {
                        p62Var4.setSystemUiVisibility(1028);
                    }
                }
                this.n0 = true;
                q62 q62Var = this.f0;
                if (q62Var != null) {
                    q62Var.e = -1;
                }
                p62 p62Var5 = this.e0;
                if (p62Var5 != null) {
                    p62Var5.setImportantForAccessibility(2);
                }
                f62Var2.setImportantForAccessibility(4);
                f62Var2.invalidate();
                if (!mb6.e(360928) && (p62Var = this.e0) != null && p62Var.isInited()) {
                    this.e0.showTexture(true, z);
                }
            }
        }
    }

    @Override
    public final void B() {
        p62 p62Var = this.e0;
        if (p62Var != null) {
            p62Var.setVisibility(8);
        }
        for (Map.Entry entry : L1.entrySet()) {
            if (entry.getValue() instanceof rr6) {
                ((rr6) entry.getValue()).getClass();
            }
        }
        this.S.f();
    }

    public final void B0() {
        if (wja.v0) {
            A0(true);
            return;
        }
        j22 j22Var = this.d;
        d22 d22Var = j22Var.d3;
        if (d22Var != null) {
            d22Var.z0(0, false, true, 0, 0, 0L, j22Var.w0(), false, 0L);
        }
    }

    @Override
    public final void C() {
        boolean z;
        this.c0 = true;
        if (!(this.d.I1 instanceof c72) && !this.n0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            f62 f62Var = this.Q;
            int childCount = f62Var.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                } else if (f62Var.getChildAt(i) instanceof hc8) {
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
        ViewPropertyAnimator withEndAction = this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(q53.j).withEndAction(new s52(this, (byte) 0));
        this.H1 = withEndAction;
        withEndAction.start();
        if (z) {
            p62 p62Var = this.e0;
            v0(true);
            if (p62Var != null) {
                p62Var.setVisibility(4);
                return;
            }
            return;
        }
        D0();
    }

    public final void C0(rr6 rr6Var, boolean z, boolean z2) {
        int i;
        ov1 ov1Var;
        ov1 ov1Var2;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2 = K1;
        j22 j22Var = this.d;
        if (rr6Var != null) {
            int i3 = rr6Var.C;
            arrayList2.add(rr6Var);
            L1.put(Integer.valueOf(i3), rr6Var);
            M1.add(Integer.valueOf(i3));
            j22Var.m1(0);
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
            org.telegram.ui.ActionBar.e eVar = j22Var.k1;
            org.telegram.ui.ActionBar.e eVar2 = j22Var.k1;
            if (eVar == null) {
                eVar = LaunchActivity.Q();
            }
            if (eVar != null) {
                PhotoViewer.r0().T1(eVar.getParentActivity(), null, this.c);
                PhotoViewer.r0().U1(j22Var);
                PhotoViewer r0 = PhotoViewer.r0();
                int i4 = j22Var.W2;
                boolean z3 = j22Var.X2;
                r0.h = i4;
                r0.n = z3;
                if (j22Var.G0 && j22Var.H0) {
                    ov1Var = (ov1) eVar2;
                    i = 11;
                } else {
                    if (j22Var.Z1 != 0) {
                        i = 1;
                    } else if (eVar2 instanceof ov1) {
                        ov1Var = (ov1) eVar2;
                        i = 2;
                    } else {
                        i = 5;
                    }
                    ov1Var = null;
                }
                boolean z4 = j22Var.I0;
                if (z4) {
                    i = 13;
                    ov1Var2 = null;
                } else {
                    ov1Var2 = ov1Var;
                }
                int i5 = i;
                if (j22Var.Z1 == 0 && !z4) {
                    List<Object> allPhotosArray = getAllPhotosArray();
                    i2 = arrayList2.size() - 1;
                    arrayList = allPhotosArray;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(rr6Var);
                    i2 = 0;
                    arrayList = arrayList3;
                }
                List<Object> list = arrayList;
                wq5 wq5Var = j22Var.R0;
                if (wq5Var != null && rr6Var != null) {
                    wq5Var.e = rr6Var.b;
                }
                PhotoViewer.r0().o1(list, i2, i5, false, new g62(this, z), ov1Var2);
                PhotoViewer.r0().G1(j22Var.R0);
                if (j22Var.H0) {
                    PhotoViewer.r0().V(null, null, false, j22Var.K0);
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
            zd4.g(e, true);
        }
    }

    @Override
    public final void E(float f) {
        p62 p62Var = this.e0;
        if (p62Var != null) {
            p62Var.setAlpha(f);
            int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i != 0 && this.e0.getVisibility() != 0) {
                this.e0.setVisibility(0);
            } else if (i == 0 && this.e0.getVisibility() != 4) {
                this.e0.setVisibility(4);
            }
        }
    }

    public final void E0() {
        if (this.d.W0) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            this.h0[i].animate().alpha(1.0f).translationX(0.0f).setDuration(150L).setInterpolator(q53.f).start();
        }
        ViewPropertyAnimator duration = this.D0.animate().alpha(1.0f).translationX(0.0f).setDuration(150L);
        q53 q53Var = q53.f;
        duration.setInterpolator(q53Var).start();
        this.C0.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
        gl.S3(this.g0, false);
        gl.r(this.t0);
        this.t0 = null;
        gl.L3(gl.X(getContext()));
    }

    public final void F0() {
        try {
            j0(false);
            if (this.e0 != null) {
                CameraController.getInstance().startPreview(this.e0.getCameraSessionObject());
            }
        } catch (Exception e) {
            zd4.g(e, true);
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
        p62 p62Var = this.e0;
        if (p62Var != null) {
            p62Var.invalidateOutline();
            this.e0.invalidate();
        }
    }

    public final void I0(int i, final boolean z) {
        PhotoViewer r0 = PhotoViewer.r0();
        if (i == -1) {
            i = r0.O4;
        }
        AbstractList abstractList = r0.g7;
        if (abstractList != null && !abstractList.isEmpty() && i < abstractList.size() && (abstractList.get(i) instanceof rr6) && ((rr6) abstractList.get(i)).M) {
            final rr6 rr6Var = (rr6) abstractList.get(i);
            this.Q.N(new su2() {
                @Override
                public final void accept(Object obj) {
                    View view = (View) obj;
                    boolean z2 = ChatAttachAlertPhotoLayout.J1;
                    if (view instanceof nc8) {
                        nc8 nc8Var = (nc8) view;
                        if (nc8Var.getPhotoEntry() == rr6Var) {
                            nc8Var.d(z, Float.valueOf(250.0f));
                            long starsPrice = ChatAttachAlertPhotoLayout.this.getStarsPrice();
                            boolean z3 = true;
                            if (ChatAttachAlertPhotoLayout.L1.size() <= 1) {
                                z3 = false;
                            }
                            nc8Var.g(starsPrice, z3);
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
        j22 j22Var = this.d;
        if (i == 8) {
            j22Var.T0(!j22Var.h1, true);
            this.s1.a(!j22Var.h1, true);
            lqa lqaVar = j22Var.h2;
            if (lqaVar != null) {
                lqaVar.w(true);
            }
            r7 r7Var = j22Var.q2;
            if (r7Var != null) {
                r7Var.p();
            }
        } else if ((i == 0 || i == 1) && j22Var.W2 > 0 && M1.size() > 1 && (h0 = j22Var.h0()) != null && !ae2.N(h0) && h0.slowmode_enabled) {
            ij.L(getContext(), ue6.M0(2131745025, null), ue6.M0(2131745017, null), null, null, this.c).o();
        } else {
            atb atbVar = this.c;
            HashMap hashMap = L1;
            if (i == 0) {
                z77 z77Var = j22Var.L2;
                org.telegram.ui.ActionBar.e eVar = j22Var.k1;
                if (z77Var == null && (eVar instanceof ov1) && ((ov1) eVar).W7()) {
                    ij.I(getContext(), ((ov1) eVar).a(), new t52(this, (byte) 0), atbVar);
                } else {
                    ij.X(j22Var.N2, j22Var.k0(), j22Var.f0() + hashMap.size(), new vhc(this) {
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
                                    j22 j22Var2 = chatAttachAlertPhotoLayout.d;
                                    j22Var2.C();
                                    j22Var2.d3.z0(7, false, true, 0, 0, 0L, j22Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.J1;
                                    j22 j22Var3 = chatAttachAlertPhotoLayout.d;
                                    j22Var3.C();
                                    j22Var3.d3.z0(4, true, true, 0, 0, 0L, j22Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else if (i == 1) {
                z77 z77Var2 = j22Var.L2;
                org.telegram.ui.ActionBar.e eVar2 = j22Var.k1;
                if (z77Var2 == null && (eVar2 instanceof ov1) && ((ov1) eVar2).W7()) {
                    ij.I(getContext(), ((ov1) eVar2).a(), new t52(this, (byte) 1), atbVar);
                } else {
                    ij.X(j22Var.N2, j22Var.k0(), j22Var.f0() + hashMap.size(), new vhc(this) {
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
                                    j22 j22Var2 = chatAttachAlertPhotoLayout.d;
                                    j22Var2.C();
                                    j22Var2.d3.z0(7, false, true, 0, 0, 0L, j22Var2.w0(), false, l.longValue());
                                    return;
                                default:
                                    boolean z5 = ChatAttachAlertPhotoLayout.J1;
                                    j22 j22Var3 = chatAttachAlertPhotoLayout.d;
                                    j22Var3.C();
                                    j22Var3.d3.z0(4, true, true, 0, 0, 0L, j22Var3.w0(), false, l.longValue());
                                    return;
                            }
                        }
                    });
                }
            } else {
                u62 u62Var = this.S;
                f62 f62Var = this.Q;
                if (i == 3) {
                    c72 c72Var = j22Var.w1;
                    if (c72Var != null) {
                        c72Var.g0();
                    }
                    Iterator it = hashMap.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((rr6) ((Map.Entry) it.next()).getValue()).M) {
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
                                    boolean z6 = ChatAttachAlertPhotoLayout.J1;
                                    j22 j22Var2 = chatAttachAlertPhotoLayout.d;
                                    a8 a8Var = chatAttachAlertPhotoLayout.n1;
                                    if (z5) {
                                        i2 = 2131751387;
                                    } else {
                                        i2 = 2131751111;
                                    }
                                    a8Var.setText(ue6.M0(i2, null));
                                    if (z5) {
                                        a8Var.setIcon(2131232385);
                                        j22Var2.q2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            j22Var2.q2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    a8Var.setAnimatedIcon(2131624134);
                                    j22Var2.q2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        j22Var2.q2.S(6);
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
                                    a8Var2.setText(ue6.M0(i3, null));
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
                        if (entry.getValue() instanceof rr6) {
                            rr6 rr6Var = (rr6) entry.getValue();
                            rr6Var.M = z4;
                            rr6Var.R = false;
                            arrayList.add(Integer.valueOf(rr6Var.C));
                        }
                    }
                    f62Var.N(new w52((byte) 0, arrayList, z4));
                    if (j22Var.H1 != this) {
                        u62Var.f();
                    }
                    c72 c72Var2 = j22Var.w1;
                    if (c72Var2 != null) {
                        c72Var2.M.invalidate();
                    }
                } else if (i == 2) {
                    c72 c72Var3 = j22Var.w1;
                    if (c72Var3 != null) {
                        c72Var3.g0();
                    }
                    Iterator it2 = hashMap.entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((rr6) ((Map.Entry) it2.next()).getValue()).c()) {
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
                                    boolean z6 = ChatAttachAlertPhotoLayout.J1;
                                    j22 j22Var2 = chatAttachAlertPhotoLayout.d;
                                    a8 a8Var = chatAttachAlertPhotoLayout.n1;
                                    if (z52) {
                                        i2 = 2131751387;
                                    } else {
                                        i2 = 2131751111;
                                    }
                                    a8Var.setText(ue6.M0(i2, null));
                                    if (z52) {
                                        a8Var.setIcon(2131232385);
                                        j22Var2.q2.u(1);
                                        if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                            j22Var2.q2.u(6);
                                            return;
                                        }
                                        return;
                                    }
                                    a8Var.setAnimatedIcon(2131624134);
                                    j22Var2.q2.S(1);
                                    if (chatAttachAlertPhotoLayout.getSelectedItemsCount() <= 1) {
                                        j22Var2.q2.S(6);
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
                                    a8Var2.setText(ue6.M0(i3, null));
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
                        if (entry2.getValue() instanceof rr6) {
                            rr6 rr6Var2 = (rr6) entry2.getValue();
                            rr6Var2.z = Boolean.valueOf(z5);
                            rr6Var2.R = false;
                            arrayList2.add(Integer.valueOf(rr6Var2.C));
                        }
                    }
                    f62Var.N(new w52((byte) 1, arrayList2, z5));
                    if (j22Var.H1 != this) {
                        u62Var.f();
                    }
                    c72 c72Var4 = j22Var.w1;
                    if (c72Var4 != null) {
                        c72Var4.M.invalidate();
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
                            byte b = j22Var.Z1;
                            org.telegram.ui.ActionBar.e eVar3 = j22Var.k1;
                            if (b != 0) {
                                eVar3.startActivityForResult(createChooser, 14);
                            } else {
                                eVar3.startActivityForResult(createChooser, 1);
                            }
                        } else {
                            Intent intent3 = new Intent("android.intent.action.PICK");
                            intent3.setType("image/*");
                            byte b2 = j22Var.Z1;
                            org.telegram.ui.ActionBar.e eVar4 = j22Var.k1;
                            if (b2 != 0) {
                                eVar4.startActivityForResult(intent3, 14);
                            } else {
                                eVar4.startActivityForResult(intent3, 1);
                            }
                        }
                        j22Var.W(true);
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                } else if (i == 7) {
                    if (j22Var.H1 == j22Var.w1) {
                        z3 = false;
                    }
                    j22Var.s1(z3);
                } else if (i == 9) {
                    m4b.k1(getContext(), getStarsPrice(), true, new defpackage.c(this, (byte) 28), this.c);
                } else if (i >= 10) {
                    hv4 hv4Var = (hv4) this.h1.get(i - 10);
                    this.f1 = hv4Var;
                    hv4 hv4Var2 = this.g1;
                    TextView textView = this.O;
                    if (hv4Var == hv4Var2) {
                        textView.setText(ue6.M0(2131752195, null));
                    } else {
                        textView.setText(hv4Var.c);
                    }
                    j22Var.F(true);
                    u62Var.f();
                    this.M.f();
                    this.R.g1(0, -(f62Var.getPaddingTop() - getTopScrollOffset()));
                }
            }
        }
    }

    public final boolean J0() {
        if (!this.K0) {
            j22 j22Var = this.d;
            if (!j22Var.G0) {
                if (!(j22Var.k1 instanceof ov1) && !j22Var.c2 && j22Var.Z1 != 2) {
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
        j22 j22Var = this.d;
        if (j22Var != null && (j22Var.k1 instanceof ov1)) {
            z = true;
        } else {
            z = false;
        }
        j0(z);
    }

    public final void K0(ac0 ac0Var, TLRPC.VideoSize videoSize, long j) {
        boolean z;
        j22 j22Var = this.d;
        yb0 yb0Var = new yb0(j22Var.V0, j22Var.R0);
        wq5 wq5Var = j22Var.R0;
        if (wq5Var != null && wq5Var.c == 2) {
            z = false;
        } else {
            z = true;
        }
        yb0Var.R = z;
        j22Var.k1.presentFragment(yb0Var);
        if (ac0Var != null) {
            yb0Var.q0(ac0Var);
        }
        if (videoSize != null) {
            yb0Var.r0(videoSize);
        }
        if (j != 0) {
            yb0Var.p0(j);
        }
        yb0Var.J = new t01(this, yb0Var, (byte) 25);
    }

    @Override
    public final void L() {
        ShutterButton shutterButton = this.w0;
        if (shutterButton == null) {
            return;
        }
        boolean z = this.c1;
        p62 p62Var = this.e0;
        spa spaVar = spa.a;
        spa spaVar2 = spa.b;
        if (!z) {
            if (p62Var != null && shutterButton.getState() == spaVar2) {
                E0();
                CameraController.getInstance().stopVideoRecording(this.e0.getCameraSession(), false);
                shutterButton.a(spaVar);
            }
            if (this.n0) {
                p0(false);
            }
            v0(true);
            return;
        }
        if (p62Var != null && shutterButton.getState() == spaVar2) {
            shutterButton.a(spaVar);
        }
        this.c1 = false;
    }

    public final void L0() {
        boolean z;
        boolean z2;
        float f;
        j22 j22Var = this.d;
        if (!j22Var.g3 && this.H0 && CameraView.isCameraAllowed()) {
            if (this.e0 == null) {
                boolean z3 = !mb6.e(360928);
                Context context = getContext();
                Boolean bool = this.A0;
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    z = j22Var.Y2;
                }
                p62 p62Var = new p62(this, context, z, z3);
                this.e0 = p62Var;
                org.telegram.ui.ActionBar.e eVar = j22Var.k1;
                if ((eVar instanceof ov1) && ((ov1) eVar).y()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                p62Var.setRecordFile(gl.t0(z2));
                this.e0.setFocusable(true);
                this.e0.setFpsLimit(30);
                this.e0.setOutlineProvider(new ol0(this, (byte) 4));
                this.e0.setClipToOutline(true);
                this.e0.setContentDescription(ue6.M0(2131754847, null));
                gy gyVar = j22Var.b;
                int i = this.W0;
                gyVar.addView(this.e0, gyVar.indexOfChild(j22Var.d) + 1, new FrameLayout.LayoutParams(i, i));
                this.e0.setDelegate(new j62(this));
                p62 p62Var2 = this.e0;
                if (this.H0) {
                    f = 1.0f;
                } else {
                    f = 0.2f;
                }
                p62Var2.setAlpha(f);
                this.e0.setEnabled(this.H0);
                if (this.c0) {
                    this.e0.setVisibility(8);
                }
                if (!this.n0) {
                    k0();
                }
                f62 f62Var = this.Q;
                if (f62Var != null) {
                    f62Var.invalidate();
                }
                invalidate();
            }
            k9d k9dVar = this.x0;
            if (k9dVar != null) {
                k9dVar.b(false, 0.0f);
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
        k9d k9dVar = this.x0;
        if (k9dVar.getTag() != null && z) {
            Runnable runnable = this.z0;
            if (runnable != null) {
                gl.r(runnable);
            }
            s52 s52Var = new s52(this, (byte) 1);
            this.z0 = s52Var;
            gl.e3(s52Var, 2000L);
        } else if (k9dVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.y0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            k9dVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.y0 = animatorSet2;
            animatorSet2.setDuration(180L);
            AnimatorSet animatorSet3 = this.y0;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(k9dVar, View.ALPHA, f));
            this.y0.addListener(new e62(this, (byte) 1));
            this.y0.start();
            if (z) {
                s52 s52Var2 = new s52(this, (byte) 2);
                this.z0 = s52Var2;
                gl.e3(s52Var2, 2000L);
            }
        }
    }

    @Override
    public final void N(int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.N(int, int):void");
    }

    public final void N0() {
        List list;
        k62 k62Var = this.N;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = k62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        if (this.H0) {
            if (this.i1 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                boolean J0 = J0();
                jw4 jw4Var = this.i1;
                if (J0) {
                    list = jw4Var.h;
                } else {
                    list = jw4Var.i;
                }
            }
            ArrayList arrayList = new ArrayList(list);
            this.h1 = arrayList;
            Collections.sort(arrayList, new vz0(list, (byte) 2));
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
                hv4 hv4Var = (hv4) this.h1.get(i);
                kc kcVar = new kc(getContext(), O1.B(hv4Var.d), hv4Var.c, hv4Var.e.length, this.c);
                k62Var.getPopupLayout().addView(kcVar);
                kcVar.setOnClickListener(new w0(this, i + 10, (byte) 4));
            }
        }
        this.d.F(true);
    }

    @Override
    public final void O() {
        j22 j22Var = this.d;
        if (j22Var.isShowing() && !j22Var.N && !PhotoViewer.r0().V0()) {
            j0(false);
        }
    }

    public final void O0() {
        f62 f62Var = this.Q;
        if (f62Var != null) {
            for (int i = 0; i < f62Var.getChildCount(); i++) {
                View childAt = f62Var.getChildAt(i);
                if (childAt instanceof nc8) {
                    ((nc8) childAt).a.invalidate();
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
        if (this.d.k1 instanceof ov1) {
            f62 f62Var = this.Q;
            int childCount = f62Var.getChildCount();
            int i = 0;
            while (true) {
                arrayList = M1;
                if (i >= childCount) {
                    break;
                }
                View childAt = f62Var.getChildAt(i);
                if (childAt instanceof nc8) {
                    nc8 nc8Var = (nc8) childAt;
                    rr6 t0 = t0(((Integer) nc8Var.getTag()).intValue());
                    if (t0 != null) {
                        nc8Var.setNum(arrayList.indexOf(Integer.valueOf(t0.C)));
                    }
                }
                i++;
            }
            f62 f62Var2 = this.K;
            int childCount2 = f62Var2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = f62Var2.getChildAt(i2);
                if (childAt2 instanceof nc8) {
                    nc8 nc8Var2 = (nc8) childAt2;
                    rr6 t02 = t0(((Integer) nc8Var2.getTag()).intValue());
                    if (t02 != null) {
                        nc8Var2.setNum(arrayList.indexOf(Integer.valueOf(t02.C)));
                    }
                }
            }
        }
    }

    @Override
    public final boolean Q(int i) {
        if (this.n0) {
            if (i == 24 || i == 25 || i == 79 || i == 85) {
                ((d62) this.w0.getDelegate()).a();
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Q0() {
        ArrayList arrayList;
        u62 u62Var;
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
        j22 j22Var = this.d;
        org.telegram.ui.ActionBar.e eVar = j22Var.k1;
        org.telegram.ui.ActionBar.e eVar2 = j22Var.k1;
        if (eVar instanceof ov1) {
            f62 f62Var = this.Q;
            int childCount = f62Var.getChildCount();
            int i2 = 0;
            while (true) {
                arrayList = M1;
                u62Var = this.S;
                hashMap = L1;
                int i3 = -1;
                if (i2 >= childCount) {
                    break;
                }
                View childAt = f62Var.getChildAt(i2);
                if (childAt instanceof nc8) {
                    nc8 nc8Var = (nc8) childAt;
                    int S = RecyclerView.S(childAt);
                    if (u62Var.f && S > this.Y0) {
                        S--;
                    }
                    if (u62Var.d && this.f1 == this.g1) {
                        S--;
                    }
                    rr6 t0 = t0(S);
                    if (t0 != null && t0.M) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    nc8Var.setHasSpoiler(z5);
                    if (t0 != null && t0.c()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    nc8Var.setHighQuality(z6);
                    if ((eVar2 instanceof ov1) && j22Var.X2) {
                        if (t0 != null) {
                            i3 = arrayList.indexOf(Integer.valueOf(t0.C));
                        }
                        if (t0 != null && hashMap.containsKey(Integer.valueOf(t0.C))) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        nc8Var.c(i3, z8, true);
                    } else {
                        if (t0 != null && hashMap.containsKey(Integer.valueOf(t0.C))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        nc8Var.c(-1, z7, true);
                    }
                }
                i2++;
            }
            f62 f62Var2 = this.K;
            int childCount2 = f62Var2.getChildCount();
            for (int i4 = 0; i4 < childCount2; i4++) {
                View childAt2 = f62Var2.getChildAt(i4);
                if (childAt2 instanceof nc8) {
                    nc8 nc8Var2 = (nc8) childAt2;
                    int S2 = RecyclerView.S(childAt2);
                    if (u62Var.f && S2 > this.Y0) {
                        S2--;
                    }
                    if (u62Var.d && this.f1 == this.g1) {
                        S2--;
                    }
                    rr6 t02 = t0(S2);
                    if (t02 != null && t02.M) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nc8Var2.setHasSpoiler(z);
                    if (t02 != null && t02.c()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    nc8Var2.setHighQuality(z2);
                    if ((eVar2 instanceof ov1) && j22Var.X2) {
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
                        nc8Var2.c(i, z4, true);
                    } else {
                        if (t02 != null && hashMap.containsKey(Integer.valueOf(t02.C))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        nc8Var2.c(-1, z3, true);
                    }
                }
            }
        }
    }

    public final void R0(boolean z) {
        TextView textView = this.B0;
        if (textView != null) {
            j22 j22Var = this.d;
            byte b = j22Var.Z1;
            qx0 qx0Var = j22Var.v2;
            if (b == 0 && !j22Var.c2 && !j22Var.I0) {
                HashMap hashMap = L1;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                for (Map.Entry entry : hashMap.entrySet()) {
                    if (((rr6) entry.getValue()).b) {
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
                        textView.setText(ue6.G(hashMap.size(), "Media", new Object[0]).toUpperCase());
                        if (max != this.b0 || z) {
                            qx0Var.setText(ue6.G(max, "MediaSelected", new Object[0]));
                        }
                    } else {
                        textView.setText(ue6.G(hashMap.size(), "Videos", new Object[0]).toUpperCase());
                        if (max != this.b0 || z) {
                            qx0Var.setText(ue6.G(max, "VideosSelected", new Object[0]));
                        }
                    }
                } else {
                    textView.setText(ue6.G(hashMap.size(), "Photos", new Object[0]).toUpperCase());
                    if (max != this.b0 || z) {
                        qx0Var.setText(ue6.G(max, "PhotosSelected", new Object[0]));
                    }
                }
                if (max > 1) {
                    z2 = true;
                }
                j22Var.N0 = z2;
                j22Var.F(true);
                this.b0 = max;
            }
        }
    }

    @Override
    public final void T(x12 x12Var) {
        ViewPropertyAnimator viewPropertyAnimator = this.H1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.N.setVisibility(0);
        boolean z = x12Var instanceof c72;
        TextView textView = this.O;
        if (!z) {
            o0();
            textView.setAlpha(1.0f);
        } else {
            ViewPropertyAnimator interpolator = textView.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53.j);
            this.H1 = interpolator;
            interpolator.start();
        }
        j22 j22Var = this.d;
        j22Var.g2.setTitle("");
        j22Var.F(true);
        if (!z) {
            this.R.g1(0, 0);
        }
        k0();
        F0();
    }

    @Override
    public final void U() {
        this.c0 = false;
        p62 p62Var = this.e0;
        if (p62Var != null) {
            p62Var.setVisibility(0);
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
    public final void b0(hq hqVar) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (!this.p0 && !this.n0 && this.S.e && !this.a1 && !this.b1) {
            z = false;
        } else {
            z = true;
        }
        hqVar.d(z);
        p62 p62Var = this.e0;
        if (p62Var != null && p62Var.isInited() && !this.c0) {
            z2 = true;
        } else {
            z2 = false;
        }
        hqVar.d(z2);
        if (this.e0 == null) {
            z3 = false;
        }
        hqVar.d(z3);
    }

    @Override
    public final void c(Editable editable) {
        rr6 rr6Var;
        int i = 0;
        while (true) {
            ArrayList arrayList = M1;
            if (i < arrayList.size()) {
                if (i == 0) {
                    Object obj = arrayList.get(i);
                    HashMap hashMap = L1;
                    Object obj2 = hashMap.get(obj);
                    if (obj2 instanceof rr6) {
                        rr6 clone = ((rr6) obj2).clone();
                        CharSequence[] charSequenceArr = {editable};
                        clone.n = nv6.d0(dgc.t0).Y(charSequenceArr, false, true);
                        clone.a = charSequenceArr[0];
                        rr6Var = clone;
                    } else {
                        boolean z = obj2 instanceof vr6;
                        rr6Var = obj2;
                        if (z) {
                            vr6 clone2 = ((vr6) obj2).clone();
                            CharSequence[] charSequenceArr2 = {editable};
                            clone2.n = nv6.d0(dgc.t0).Y(charSequenceArr2, false, true);
                            clone2.I = charSequenceArr2[0];
                            rr6Var = clone2;
                        }
                    }
                    hashMap.put(obj, rr6Var);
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
        if (i == or7.o4) {
            j0(false);
        }
    }

    @Override
    public final boolean e() {
        for (Map.Entry entry : L1.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof rr6) {
                if (((rr6) value).x != 0) {
                    return false;
                }
            } else if ((value instanceof vr6) && ((vr6) value).x != 0) {
                return false;
            }
        }
        return true;
    }

    public final int e0(rr6 rr6Var, int i) {
        boolean z;
        Integer valueOf = Integer.valueOf(rr6Var.C);
        HashMap hashMap = L1;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = M1;
        if (containsKey) {
            rr6Var.N = 0L;
            rr6Var.M = false;
            rr6Var.O = null;
            rr6Var.z = null;
            hashMap.remove(valueOf);
            int indexOf = arrayList.indexOf(valueOf);
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
            }
            R0(false);
            P0();
            if (i >= 0) {
                rr6Var.e();
                this.w1.X(i);
            }
            return indexOf;
        }
        rr6Var.N = getStarsPrice();
        if (getStarsPrice() > 0) {
            z = true;
        } else {
            z = false;
        }
        rr6Var.M = z;
        rr6Var.R = false;
        if (u0()) {
            rr6Var.O = Boolean.valueOf(!h0());
        }
        rr6Var.z = Boolean.valueOf(rr6Var.c());
        boolean l0 = l0(true);
        hashMap.put(valueOf, rr6Var);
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
        p62 p62Var = this.e0;
        if (p62Var != null) {
            if (!this.n0) {
                p62Var.setTranslationX(this.j0[0]);
            }
            int i = this.W0;
            int M = gl.M(2.0f) + (i << 1);
            if (!this.n0) {
                this.e0.setClipTop((int) this.l0);
                this.e0.setClipBottom((int) this.m0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
                if (layoutParams.height != M || layoutParams.width != i) {
                    layoutParams.width = i;
                    layoutParams.height = M;
                    this.e0.setLayoutParams(layoutParams);
                    gl.d3(new sy1(this, layoutParams, (byte) 20));
                }
            }
        }
    }

    public final void g0() {
        boolean z;
        View view;
        kv4 kv4Var;
        int i;
        hv4 hv4Var;
        boolean z2;
        boolean z3;
        int i2;
        hv4 hv4Var2;
        hv4 hv4Var3;
        hv4 hv4Var4;
        if (this.j1 == null) {
            return;
        }
        if (PhotoViewer.r0().V0() && !MediaController.Z1) {
            gl.e3(this.k1, 500L);
            return;
        }
        jw4 jw4Var = this.j1;
        on onVar = null;
        this.j1 = null;
        hv4 hv4Var5 = this.f1;
        if (hv4Var5 == this.g1) {
            z = true;
        } else {
            z = false;
        }
        u62 u62Var = this.S;
        Object[] O = u62Var.O();
        lr0 lr0Var = this.R;
        int K0 = lr0Var.K0();
        if (K0 != -1) {
            view = lr0Var.m(K0);
        } else {
            view = null;
        }
        f62 f62Var = this.Q;
        if (view != null) {
            i = kc9.y(view) - f62Var.getPaddingTop();
            if (K0 < O.length) {
                Object obj = O[K0];
                if ((obj instanceof kv4) && (hv4Var4 = this.f1) != null) {
                    kv4[] kv4VarArr = hv4Var4.e;
                    if (kv4VarArr.length > 0 && obj != kv4VarArr[0]) {
                        kv4Var = (kv4) obj;
                    }
                }
            }
            kv4Var = null;
        } else {
            kv4Var = null;
            i = 0;
            K0 = -1;
        }
        this.i1 = jw4Var;
        O1.U(jw4Var, new x22((byte) 8));
        if (jw4Var == null) {
            hv4Var = null;
        } else if (J0()) {
            hv4Var = jw4Var.e;
        } else {
            hv4Var = jw4Var.f;
        }
        this.g1 = hv4Var;
        hv4 hv4Var6 = this.f1;
        j22 j22Var = this.d;
        if (hv4Var6 != null && !z && (j22Var == null || !j22Var.H0)) {
            hv4 d = jw4Var.d(hv4Var6);
            if (d != null) {
                hv4Var3 = d;
            } else {
                hv4Var3 = this.g1;
            }
            this.f1 = hv4Var3;
            if (d == null) {
                this.O.setText(ue6.M0(2131752195, null));
            }
        } else {
            this.f1 = hv4Var;
        }
        this.m1 = false;
        this.T.c();
        if (hv4Var5 != null && (hv4Var2 = this.f1) != null && hv4Var5.a == hv4Var2.a && hv4Var5.b == hv4Var2.b) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (f62Var.H && j22Var.isShowing() && j22Var.H1 == this) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && z3) {
            kv4[] kv4VarArr2 = hv4Var5.e;
            kv4[] kv4VarArr3 = this.f1.e;
            ?? obj2 = new Object();
            obj2.e = new int[24];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= kv4VarArr2.length && i4 >= kv4VarArr3.length) {
                    break;
                } else if (i3 < kv4VarArr2.length && i4 < kv4VarArr3.length) {
                    kv4 kv4Var2 = kv4VarArr2[i3];
                    kv4 kv4Var3 = kv4VarArr3[i4];
                    if (kv4Var2 != kv4Var3) {
                        int a = kv4.a(kv4Var2, kv4Var3);
                        if (a == 0) {
                            if (!kv4Var2.c(kv4Var3)) {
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
                } else if (i3 < kv4VarArr2.length) {
                    obj2.a(0, i4, kv4VarArr2.length - i3);
                    i3 = kv4VarArr2.length;
                } else {
                    obj2.a(1, i4, kv4VarArr3.length - i4);
                    i4 = kv4VarArr3.length;
                }
            }
            onVar = new on(obj2.a, obj2.b, obj2.c, (int[]) obj2.e);
        }
        Object[] O2 = u62Var.O();
        if (onVar != null && onVar.d + onVar.e <= 300) {
            i2 = 0;
            l28.a(new h62(O, O2), false).c(u62Var);
            u62Var.l(0, u62Var.b());
        } else {
            i2 = 0;
            u62Var.f();
        }
        if (K0 != -1 && z2 && z3) {
            if (kv4Var != null) {
                while (true) {
                    if (i2 >= O2.length) {
                        break;
                    }
                    Object obj3 = O2[i2];
                    if (obj3 instanceof kv4) {
                        kv4 kv4Var4 = (kv4) obj3;
                        if (kv4Var4.a == kv4Var.a && kv4Var4.c == kv4Var.c) {
                            K0 = i2;
                            break;
                        }
                    }
                    i2++;
                }
            }
            if (K0 < O2.length) {
                lr0Var.g1(K0, i);
            }
        }
        this.M.f();
        N0();
    }

    public List<Object> getAllPhotosArray() {
        hv4 hv4Var = this.f1;
        ArrayList arrayList = K1;
        if (hv4Var != null) {
            return new zv4(arrayList, this.f1.e, O1);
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
        f62 f62Var = this.Q;
        int childCount = f62Var.getChildCount();
        j44 j44Var = this.T;
        if (childCount <= 0) {
            f62Var.setTopGlowOffset(f62Var.getPaddingTop());
            j44Var.setTranslationY(0.0f);
            return Integer.MAX_VALUE;
        }
        View childAt = f62Var.getChildAt(0);
        eb9 eb9Var = (eb9) f62Var.H(childAt);
        int top = childAt.getTop() - this.I1;
        int M = gl.M(7.0f);
        if (top < gl.M(7.0f) || eb9Var == null || eb9Var.b() != 0) {
            top = M;
        }
        j44Var.setTranslationY(f62Var.getTranslationY() + ((((getMeasuredHeight() - top) - gl.M(50.0f)) - j44Var.getMeasuredHeight()) / 2.0f) + top);
        f62Var.setTopGlowOffset(top);
        return top;
    }

    @Override
    public int getFirstOffset() {
        return gl.M(56.0f) + getListTopPadding();
    }

    @Override
    public e22 getHeaderSpec() {
        CharSequence charSequence;
        e22 headerSpec = super.getHeaderSpec();
        s52 s52Var = null;
        TextView textView = this.O;
        if (textView != null) {
            charSequence = textView.getText();
        } else {
            charSequence = null;
        }
        headerSpec.a = charSequence;
        ArrayList arrayList = this.h1;
        if (arrayList != null && !arrayList.isEmpty()) {
            s52Var = this.z1;
        }
        headerSpec.b = s52Var;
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
            if (obj instanceof rr6) {
                rr6 rr6Var = (rr6) obj;
                if (!rr6Var.b && rr6Var.s == null) {
                    i++;
                }
            }
        }
        return i;
    }

    public int getSelectedPhotosHighQualityCount() {
        int i = 0;
        for (Object obj : L1.values()) {
            if (obj instanceof rr6) {
                rr6 rr6Var = (rr6) obj;
                if (rr6Var.c() && !rr6Var.b && rr6Var.s == null) {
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
            return ((rr6) ((Map.Entry) it.next()).getValue()).N;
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
            i = etb.Yg;
        } else {
            i = etb.j5;
        }
        int i5 = etb.c7;
        atb atbVar = this.c;
        this.T.setTextColor(etb.v0(i5, atbVar));
        int i6 = etb.A5;
        f62 f62Var = this.Q;
        cub.H(f62Var, i6, atbVar);
        f62Var.L(0);
        cub.X(this.O, i, atbVar);
        if (z) {
            i2 = etb.Yg;
        } else {
            i2 = etb.E8;
        }
        int v0 = etb.v0(i2, atbVar);
        k62 k62Var = this.N;
        k62Var.O(v0, false);
        if (z) {
            i3 = etb.Yg;
        } else {
            i3 = etb.E8;
        }
        k62Var.O(etb.v0(i3, atbVar), true);
        if (z) {
            i4 = etb.ah;
        } else {
            i4 = etb.G8;
        }
        k62Var.I(etb.v0(i4, atbVar));
        etb.A1(etb.v0(i, atbVar), this.P);
    }

    @Override
    public final void j(ArrayList arrayList) {
        super.j(arrayList);
        arrayList.add(this.T);
    }

    public final void j0(boolean z) {
        org.telegram.ui.ActionBar.e eVar;
        boolean z2;
        u62 u62Var;
        j22 j22Var = this.d;
        boolean z3 = j22Var.W0;
        org.telegram.ui.ActionBar.e eVar2 = j22Var.k1;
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
                if (!wja.v0) {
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
                        if (z || wja.L0) {
                            CameraController.getInstance().initCamera(null);
                        }
                        z6 = CameraController.getInstance().isCameraInitied();
                        this.Z0 = z6;
                    }
                }
                if ((z4 != z6 || z5 != this.a1) && (u62Var = this.S) != null) {
                    u62Var.f();
                }
                if (!j22Var.W0 && j22Var.isShowing() && this.Z0 && j22Var.f.b != 0 && !this.n0) {
                    L0();
                }
            }
        }
    }

    public final void k0() {
        zc9 L;
        float[] fArr;
        float f;
        float f2;
        float f3;
        if (!PhotoViewer.C0() || PhotoViewer.r0().o5 == null || !PhotoViewer.r0().o5.W) {
            p62 p62Var = this.e0;
            if (p62Var != null) {
                p62Var.invalidateOutline();
            }
            f62 f62Var = this.Q;
            zc9 L2 = f62Var.L(this.Y0 - 1);
            if (L2 != null) {
                L2.a.invalidateOutline();
            }
            if ((!this.S.d || !this.Z0 || this.f1 != this.g1) && (L = f62Var.L(0)) != null) {
                L.a.invalidateOutline();
            }
            p62 p62Var2 = this.e0;
            if (p62Var2 != null) {
                p62Var2.invalidate();
            }
            j22 j22Var = this.d;
            n62 n62Var = this.g0;
            if (n62Var != null) {
                ((ViewGroup.MarginLayoutParams) n62Var.getLayoutParams()).topMargin = gl.M(2.0f) + j22Var.T.c;
            }
            if (!this.Z0) {
                return;
            }
            int childCount = f62Var.getChildCount();
            int i = 0;
            while (true) {
                fArr = this.j0;
                if (i >= childCount) {
                    break;
                }
                View childAt = f62Var.getChildAt(i);
                if (childAt instanceof hc8) {
                    if (childAt.isAttachedToWindow()) {
                        float y = getY() + f62Var.getY() + childAt.getY();
                        float y2 = j22Var.d.getY() + y;
                        float x = (j22Var.d.getX() + (getX() + (f62Var.getX() + childAt.getX()))) - j22Var.T.b;
                        j22Var.T();
                        ky kyVar = j22Var.f3;
                        if (kyVar.F > 0.0f) {
                            f = kyVar.E;
                        } else {
                            f = kyVar.u;
                        }
                        zb1 zb1Var = j22Var.G4;
                        if (zb1Var != null && zb1Var.g()) {
                            f = Math.max(f, j22Var.G4.e() + j22Var.G4.getY());
                        }
                        if (y < f) {
                            f2 = f - y;
                        } else {
                            f2 = 0.0f;
                        }
                        if (f2 != this.l0) {
                            this.l0 = f2;
                            p62 p62Var3 = this.e0;
                            if (p62Var3 != null) {
                                p62Var3.invalidateOutline();
                                this.e0.invalidate();
                            }
                        }
                        if (kyVar.H > 0.0f) {
                            f3 = kyVar.G;
                        } else {
                            f3 = kyVar.e;
                        }
                        zb1 zb1Var2 = j22Var.G4;
                        if (zb1Var2 != null) {
                            f3 -= zb1Var2.d() - gl.M(6.0f);
                        }
                        if (childAt.getMeasuredHeight() + y > f3) {
                            this.m0 = Math.min(-gl.M(5.0f), y - f3) + childAt.getMeasuredHeight();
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
                p62 p62Var4 = this.e0;
                if (p62Var4 != null) {
                    p62Var4.invalidateOutline();
                    this.e0.invalidate();
                }
            }
            fArr[0] = gl.M(-400.0f);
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
                if (!(obj instanceof rr6)) {
                    break;
                }
                e0((rr6) obj, -1);
                z2 = true;
            } else {
                break;
            }
        }
        return z2;
    }

    public final boolean m0(rr6 rr6Var) {
        boolean z = this.I0;
        atb atbVar = this.c;
        j22 j22Var = this.d;
        if (!z && rr6Var.b) {
            if (!j22Var.L()) {
                psb.y(null, 2131749301, new p31(j22Var.y2, atbVar), null);
                return true;
            }
        } else if (!this.J0 && !rr6Var.b) {
            if (!j22Var.L()) {
                psb.y(null, 2131749305, new p31(j22Var.y2, atbVar), null);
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
        String M0 = ue6.M0(2131751111, null);
        a8 a8Var = this.n1;
        a8Var.setText(M0);
        a8Var.setAnimatedIcon(2131624134);
        this.d.q2.S(1);
        HashMap hashMap = L1;
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                ((rr6) entry.getValue()).e();
            }
            hashMap.clear();
            M1.clear();
        }
        ArrayList arrayList = K1;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                rr6 rr6Var = (rr6) arrayList.get(i);
                new File(rr6Var.I).delete();
                if (rr6Var.h != null) {
                    new File(rr6Var.h).delete();
                }
                if (rr6Var.c != null) {
                    new File(rr6Var.c).delete();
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
            u62 u62Var = this.S;
            if (u62Var != null) {
                u62Var.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        k0();
    }

    public final void p0(boolean z) {
        boolean z2;
        p62 p62Var;
        if (!this.E0 && this.e0 != null) {
            int i = this.W0;
            int[] iArr = this.r0;
            iArr[1] = i;
            iArr[2] = gl.M(2.0f) + (i << 1);
            Runnable runnable = this.z0;
            if (runnable != null) {
                gl.r(runnable);
                this.z0 = null;
            }
            if (gl.B(etb.v0(etb.a7, this.c)) > 0.721d) {
                z2 = true;
            } else {
                z2 = false;
            }
            gl.j3(this.d, z2);
            TextView textView = this.B0;
            f62 f62Var = this.K;
            yc ycVar = this.v0;
            f62 f62Var2 = this.Q;
            ImageView[] imageViewArr = this.h0;
            k9d k9dVar = this.x0;
            if (z) {
                this.C1 = this.e0.getTranslationY();
                this.p0 = true;
                if (f62Var2 != null) {
                    f62Var2.invalidate();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(this, "cameraOpenProgress", 0.0f));
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(ycVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(k9dVar, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(textView, property, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(f62Var, property, 0.0f));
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
                animatorSet.setInterpolator(q53.f);
                animatorSet.addListener(new e62(this, (byte) 3));
                animatorSet.start();
            } else {
                this.B1 = false;
                setAlertKeepScreenOn(false);
                setCameraOpenProgress(0.0f);
                iArr[0] = 0;
                setCameraOpenProgress(0.0f);
                ycVar.setAlpha(0.0f);
                ycVar.setVisibility(8);
                k9dVar.setAlpha(0.0f);
                k9dVar.setTag(null);
                k9dVar.setVisibility(8);
                f62Var.setAlpha(0.0f);
                textView.setAlpha(0.0f);
                f62Var.setVisibility(8);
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
                p62 p62Var2 = this.e0;
                if (p62Var2 != null) {
                    p62Var2.setFpsLimit(30);
                    this.e0.setSystemUiVisibility(1024);
                }
                if (f62Var2 != null) {
                    f62Var2.invalidate();
                }
            }
            p62 p62Var3 = this.e0;
            if (p62Var3 != null) {
                p62Var3.setImportantForAccessibility(0);
            }
            f62Var2.setImportantForAccessibility(0);
            if (!mb6.e(360928) && (p62Var = this.e0) != null) {
                p62Var.showTexture(false, z);
            }
        }
    }

    @Override
    public final int q() {
        return 1;
    }

    public final float q0(View view) {
        float f;
        j22 j22Var = this.d;
        ky kyVar = j22Var.f3;
        if (kyVar.H > 0.0f) {
            f = kyVar.G;
        } else {
            f = kyVar.e;
        }
        return gl.S1(j22Var.d.getY() + f, j22Var.b.getHeight(), this.q0) - view.getY();
    }

    public final float r0(View view) {
        float f;
        j22 j22Var = this.d;
        ky kyVar = j22Var.f3;
        if (kyVar.F > 0.0f) {
            f = kyVar.E;
        } else {
            f = kyVar.u;
        }
        return gl.S1(j22Var.d.getY() + f, 0.0f, this.q0) - view.getY();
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

    public final nc8 s0(int i) {
        f62 f62Var = this.Q;
        int childCount = f62Var.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = f62Var.getChildAt(i2);
            if (childAt.getTop() < f62Var.getMeasuredHeight() - this.d.i0() && (childAt instanceof nc8)) {
                nc8 nc8Var = (nc8) childAt;
                if (nc8Var.getImageView().getTag() != null && ((Integer) nc8Var.getImageView().getTag()).intValue() == i) {
                    return nc8Var;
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
        j22 j22Var = this.d;
        j22Var.getClass();
        gy gyVar = j22Var.b;
        float width = gyVar.getWidth();
        float height = gyVar.getHeight();
        float[] fArr = this.j0;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = this.C1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e0.getLayoutParams();
        float textureHeight = this.e0.getTextureHeight(f2, f3) / this.e0.getTextureHeight(width, height);
        float f7 = f3 / height;
        float f8 = f2 / width;
        boolean z = this.B1;
        p62 p62Var = this.e0;
        if (z) {
            i = (int) width;
            i2 = (int) height;
            float f9 = 1.0f - f;
            float f10 = (textureHeight * f9) + f;
            p62Var.getTextureView().setScaleX(f10);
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
            p62Var.getTextureView().setScaleX(1.0f);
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
                rr6 rr6Var = (rr6) entry.getValue();
                rr6Var.N = j;
                if (j > 0) {
                    z = true;
                } else {
                    z = false;
                }
                rr6Var.M = z;
                rr6Var.R = false;
            }
        }
        P(getSelectedItemsCount());
        if (l0(false)) {
            Q0();
        }
    }

    @Override
    public void setTranslationY(float f) {
        j22 j22Var = this.d;
        if (j22Var.E == 1) {
            float f2 = (f / 40.0f) * (-0.1f);
            f62 f62Var = this.Q;
            int childCount = f62Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = f62Var.getChildAt(i);
                if (childAt instanceof nc8) {
                    nc8 nc8Var = (nc8) childAt;
                    float f3 = 1.0f + f2;
                    nc8Var.getCheckBox().setScaleX(f3);
                    nc8Var.getCheckBox().setScaleY(f3);
                }
            }
        }
        super.setTranslationY(f);
        j22Var.d.invalidate();
        invalidate();
    }

    @Override
    public final void t() {
        k0();
        p62 p62Var = this.e0;
        if (p62Var != null) {
            p62Var.invalidateOutline();
            this.e0.invalidate();
        }
        invalidate();
    }

    public final rr6 t0(int i) {
        if (i >= 0) {
            ArrayList arrayList = K1;
            int size = arrayList.size();
            if (i < size) {
                return (rr6) arrayList.get(i);
            }
            int i2 = i - size;
            hv4 hv4Var = this.f1;
            if (hv4Var != null) {
                kv4[] kv4VarArr = hv4Var.e;
                if (i2 < kv4VarArr.length) {
                    return O1.B(kv4VarArr[i2]);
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
        p62 p62Var;
        if (!this.p0) {
            if (this.n0 && motionEvent != null) {
                boolean z = this.S0;
                k9d k9dVar = this.x0;
                if ((!z && motionEvent.getActionMasked() == 0) || motionEvent.getActionMasked() == 5) {
                    Rect rect = this.Q0;
                    k9dVar.getHitRect(rect);
                    if (k9dVar.getTag() == null || !rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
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
                    f62 f62Var = this.K;
                    TextView textView = this.B0;
                    Property property = View.ALPHA;
                    ImageView[] imageViewArr = this.h0;
                    yc ycVar = this.v0;
                    float f = 1.0f;
                    if (actionMasked == 2) {
                        if (this.O0 && motionEvent.getPointerCount() == 2 && !this.U0) {
                            float hypot = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                            if (!this.P0) {
                                if (Math.abs(hypot - this.M0) >= gl.a1(false, 0.4f)) {
                                    this.M0 = hypot;
                                    this.P0 = true;
                                    return true;
                                }
                            } else if (this.e0 != null) {
                                this.M0 = hypot;
                                float M = this.N0 + ((hypot - this.M0) / gl.M(100.0f));
                                this.N0 = M;
                                if (M < 0.0f) {
                                    this.N0 = 0.0f;
                                    f = 0.0f;
                                } else if (M > 1.0f) {
                                    this.N0 = 1.0f;
                                } else {
                                    f = M;
                                }
                                k9dVar.b(false, f);
                                this.d.d.invalidate();
                                this.e0.setZoom(this.N0);
                                M0(true);
                                return true;
                            }
                        } else {
                            float y = motionEvent.getY();
                            float f2 = y - this.R0;
                            if (this.T0) {
                                if (Math.abs(f2) > gl.a1(false, 0.4f)) {
                                    this.T0 = false;
                                    this.U0 = true;
                                    return true;
                                }
                            } else if (this.U0 && (p62Var = this.e0) != null) {
                                p62Var.setTranslationY(p62Var.getTranslationY() + f2);
                                this.R0 = y;
                                k9dVar.setTag(null);
                                Runnable runnable = this.z0;
                                if (runnable != null) {
                                    gl.r(runnable);
                                    this.z0 = null;
                                }
                                if (ycVar.getTag() == null) {
                                    ycVar.setTag(1);
                                    AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(ObjectAnimator.ofFloat(ycVar, property, 0.0f), ObjectAnimator.ofFloat(k9dVar, property, 0.0f), ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 0.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 0.0f), ObjectAnimator.ofFloat(f62Var, property, 0.0f));
                                    animatorSet.setDuration(220L);
                                    animatorSet.setInterpolator(q53.f);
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
                            p62 p62Var2 = this.e0;
                            if (p62Var2 != null) {
                                if (Math.abs(p62Var2.getTranslationY()) > this.e0.getMeasuredHeight() / 6.0f) {
                                    p0(true);
                                    return true;
                                }
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(ObjectAnimator.ofFloat(this.e0, View.TRANSLATION_Y, 0.0f), ObjectAnimator.ofFloat(ycVar, property, 1.0f), ObjectAnimator.ofFloat(textView, property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[0], property, 1.0f), ObjectAnimator.ofFloat(imageViewArr[1], property, 1.0f), ObjectAnimator.ofFloat(f62Var, property, 1.0f));
                                animatorSet2.setDuration(250L);
                                animatorSet2.setInterpolator(this.u0);
                                animatorSet2.start();
                                ycVar.setTag(null);
                                return true;
                            }
                        } else {
                            p62 p62Var3 = this.e0;
                            if (p62Var3 != null && !this.P0) {
                                p62Var3.getLocationOnScreen(this.k0);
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
            q62 q62Var = this.f0;
            q62Var.j();
            q62Var.e = -1;
            p62 p62Var = this.e0;
            p62Var.setDelegate(null);
            p62Var.destroy(z, null);
            AnimatorSet animatorSet = this.d0;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.d0 = null;
            }
            this.e0 = null;
            gl.e3(new sy1(this, p62Var, (byte) 19), 300L);
            this.o0 = false;
        }
    }

    @Override
    public final void w() {
        or7.e().n(this, or7.o4);
        nw4.a().c(this.l1);
        gl.r(this.k1);
        this.j1 = null;
    }

    public final boolean w0() {
        Activity X = gl.X(getContext());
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
        j22 j22Var = this.d;
        org.telegram.ui.ActionBar.e eVar = j22Var.k1;
        if ((eVar instanceof ov1) && ((ov1) eVar).g4 == 5) {
            return eVar.getMessagesController().l4.q0.f() - ((ov1) j22Var.k1).M6.size();
        }
        return Integer.MAX_VALUE;
    }

    public final void z0(int r13, android.content.Intent r14, java.lang.String r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.ChatAttachAlertPhotoLayout.z0(int, android.content.Intent, java.lang.String):void");
    }
}
