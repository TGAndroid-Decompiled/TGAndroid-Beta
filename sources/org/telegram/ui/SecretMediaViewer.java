package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Property;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class SecretMediaViewer implements ss7, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener {
    public static volatile SecretMediaViewer z1;
    public float B0;
    public float C0;
    public float D0;
    public float E0;
    public float F0;
    public float G0;
    public hh8 H;
    public float H0;
    public boolean I;
    public float I0;
    public t30 J;
    public int[] J0;
    public AnimatorSet K;
    public boolean K0;
    public boolean L;
    public long L0;
    public boolean M;
    public AnimatorSet M0;
    public boolean N;
    public GestureDetector N0;
    public boolean O;
    public ys1 P;
    public float P0;
    public int Q;
    public int R;
    public float R0;
    public kof S;
    public float S0;
    public ti8 T;
    public float T0;
    public kpa U;
    public float U0;
    public View V;
    public float V0;
    public b2a W;
    public float W0;
    public ImageView X;
    public float X0;
    public vk8 Y;
    public float Y0;
    public FrameLayout Z;
    public float Z0;
    public int a;
    public qg8 a0;
    public float a1;
    private float animationValue;
    public Activity b;
    public di8 b0;
    public boolean b1;
    public WindowManager.LayoutParams c;
    public ph8 c0;
    public boolean c1;
    public ju5 d;
    public int d0;
    public boolean d1;
    public o2a e;
    public boolean e0;
    public boolean e1;
    public View f;
    public boolean f0;
    public float g0;
    public boolean g1;
    public long h0;
    public boolean h1;
    public WindowInsets i0;
    public ez9 i1;
    public z77 j0;
    public boolean j1;
    public vq5 k0;
    public boolean l0;
    public a2a n;
    public s56 n1;
    public byte o0;
    public boolean o1;
    public long p0;
    public int p1;
    public Runnable q0;
    public boolean q1;
    public wj5 r;
    public boolean r0;
    public Runnable r1;
    public boolean s;
    public float s0;
    public boolean s1;
    public float t0;
    public float u0;
    public float[] u1;
    public float v0;
    public long w;
    public float w0;
    public ny x;
    public float x0;
    public TextureView y;
    public float y0;
    public boolean y1;
    public float z0;
    public final ImageReceiver h = new ImageReceiver(null);
    public boolean m0 = true;
    public final PhotoBackgroundDrawable n0 = new PhotoBackgroundDrawable();
    public float A0 = 1.0f;
    public final DecelerateInterpolator O0 = new DecelerateInterpolator(1.5f);
    public float Q0 = 1.0f;
    public boolean f1 = true;
    public final u1a k1 = new u1a(this, (byte) 2);
    public final int[] l1 = new int[2];
    public final int[] m1 = new int[2];
    public final u1a t1 = new u1a(this, (byte) 3);
    private Path v1 = new Path();
    public final eo w1 = new eo("videoCrossfadeAlpha", (byte) 14);
    public final eo x1 = new eo("animationValue", (byte) 15);

    public static SecretMediaViewer d() {
        SecretMediaViewer secretMediaViewer;
        SecretMediaViewer secretMediaViewer2 = z1;
        if (secretMediaViewer2 == null) {
            synchronized (PhotoViewer.class) {
                secretMediaViewer = z1;
                if (secretMediaViewer == null) {
                    secretMediaViewer = new SecretMediaViewer();
                    z1 = secretMediaViewer;
                }
            }
            return secretMediaViewer;
        }
        return secretMediaViewer2;
    }

    public static boolean e() {
        if (z1 != null) {
            return true;
        }
        return false;
    }

    public final void a(float f, float f2, float f3, boolean z) {
        if (this.A0 == f && this.y0 == f2 && this.z0 == f3) {
            return;
        }
        this.g1 = z;
        this.D0 = f;
        this.B0 = f2;
        this.C0 = f3;
        this.L0 = System.currentTimeMillis();
        AnimatorSet animatorSet = new AnimatorSet();
        this.M0 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, "animationValue", 0.0f, 1.0f));
        this.M0.setInterpolator(this.O0);
        this.M0.setDuration(250L);
        this.M0.addListener(new z1a(this, (byte) 3));
        this.M0.start();
    }

    public final void b(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.SecretMediaViewer.b(boolean):void");
    }

    public final boolean c(boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.SecretMediaViewer.c(boolean, boolean):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.v) {
            if (!((Boolean) objArr[2]).booleanValue() && this.j0 != null && ((Long) objArr[1]).longValue() == 0 && ((ArrayList) objArr[0]).contains(Integer.valueOf(this.j0.j1()))) {
                if (this.N && !this.L) {
                    this.M = true;
                } else if (!c(true, true)) {
                    this.j1 = true;
                }
            }
        } else if (i == ws7.k0) {
            if (this.j0 != null && this.n != null && ((Long) objArr[0]).longValue() == this.w) {
                SparseArray sparseArray = (SparseArray) objArr[1];
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    int keyAt = sparseArray.keyAt(i3);
                    ArrayList arrayList = (ArrayList) sparseArray.get(keyAt);
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        if (this.j0.j1() == ((Integer) arrayList.get(i4)).intValue()) {
                            this.j0.k.destroyTime = keyAt;
                            this.n.invalidate();
                            return;
                        }
                    }
                }
            }
        } else if (i == ws7.n0 && this.j0.j1() == ((fac) objArr[0]).id) {
            if (this.N && !this.L) {
                this.M = true;
            } else if (!c(true, true)) {
                this.j1 = true;
            }
        }
    }

    public final WindowInsets f(WindowInsets windowInsets) {
        WindowInsets windowInsets2 = this.i0;
        this.i0 = windowInsets;
        if (windowInsets2 == null || !windowInsets2.toString().equals(windowInsets.toString())) {
            this.d.requestLayout();
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return WindowInsets.CONSUMED;
        }
        return windowInsets.consumeSystemWindowInsets();
    }

    public final void g(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.SecretMediaViewer.g(android.graphics.Canvas):void");
    }

    public float getAnimationValue() {
        return this.animationValue;
    }

    public float getVideoCrossfadeAlpha() {
        return this.g0;
    }

    public final void h(z77 z77Var, ys1 ys1Var, ym1 ym1Var, bf2 bf2Var) {
        li8 M;
        boolean z;
        int i;
        int i2;
        ?? r17;
        int[] iArr;
        String str;
        Bitmap bitmap;
        vq5 vq5Var;
        int i3;
        PhotoBackgroundDrawable photoBackgroundDrawable;
        float f;
        BitmapDrawable bitmapDrawable;
        boolean z2;
        int i4;
        float f2;
        File P;
        BitmapDrawable bitmapDrawable2;
        tq5 c;
        BitmapDrawable bitmapDrawable3;
        if (this.b != null && z77Var.C5() && ys1Var != null && (M = ys1Var.M(z77Var, null, 0, true, false)) != null) {
            if (z77Var.k.ttl == Integer.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            this.s1 = z;
            this.r1 = bf2Var;
            this.P = ys1Var;
            System.currentTimeMillis();
            this.m0 = true;
            this.l0 = true;
            this.r0 = false;
            ny nyVar = this.x;
            if (nyVar != null) {
                nyVar.setVisibility(4);
            }
            j();
            this.P0 = 0.0f;
            this.Q0 = 1.0f;
            this.R0 = 0.0f;
            this.S0 = 0.0f;
            this.T0 = 0.0f;
            this.U0 = 0.0f;
            this.V0 = 0.0f;
            this.W0 = 0.0f;
            this.b1 = false;
            this.c1 = false;
            this.d1 = false;
            this.e1 = false;
            this.f1 = true;
            o(this.A0);
            PhotoBackgroundDrawable photoBackgroundDrawable2 = this.n0;
            photoBackgroundDrawable2.setAlpha(0);
            this.e.setAlpha(1.0f);
            this.e.setVisibility(0);
            this.n.setAlpha(1.0f);
            this.N = false;
            this.L = false;
            this.M = false;
            this.O = true;
            ImageReceiver imageReceiver = this.h;
            imageReceiver.o1 = false;
            this.Q = 0;
            this.R = 0;
            RectF rectF = new RectF(M.a.T0);
            rectF.left = Math.max(rectF.left, M.a.O0);
            rectF.top = Math.max(rectF.top, M.a.P0);
            rectF.right = Math.min(rectF.right, M.a.v());
            rectF.bottom = Math.min(rectF.bottom, M.a.w());
            float width = rectF.width();
            float height = rectF.height();
            Point point = pm.q;
            this.A0 = Math.max(width / point.x, height / (point.y + pm.m));
            int[] iArr2 = M.h;
            if (iArr2 != null) {
                this.J0 = new int[iArr2.length];
                r17 = 1;
                int i5 = 0;
                while (true) {
                    int[] iArr3 = M.h;
                    if (i5 >= iArr3.length) {
                        break;
                    }
                    this.J0[i5] = iArr3[i5];
                    i5++;
                }
            } else {
                r17 = 1;
                this.J0 = null;
            }
            float f3 = rectF.left;
            this.y0 = ((width / 2.0f) + (M.b + f3)) - (i / 2);
            this.z0 = ((height / 2.0f) + (M.c + rectF.top)) - (i2 / 2);
            this.x0 = Math.abs(f3 - M.a.O0);
            M.d.getLocationInWindow(new int[2]);
            float f4 = (iArr[r17] - (M.c + rectF.top)) + M.j;
            this.t0 = f4;
            float abs = (int) Math.abs(rectF.top - M.a.P0);
            this.t0 = Math.max(0.0f, Math.max(f4, abs));
            float height2 = (((M.c + rectF.top) + ((int) height)) - (M.d.getHeight() + iArr[r17])) + M.i;
            this.u0 = height2;
            this.u0 = Math.max(0.0f, Math.max(height2, abs));
            this.v0 = 0.0f;
            this.v0 = Math.max(0.0f, Math.max(0.0f, abs));
            this.w0 = 0.0f;
            this.w0 = Math.max(0.0f, Math.max(0.0f, abs));
            this.L0 = System.currentTimeMillis();
            this.B0 = 0.0f;
            this.C0 = 0.0f;
            this.F0 = 0.0f;
            this.H0 = 0.0f;
            this.I0 = 0.0f;
            this.E0 = 0.0f;
            this.G0 = 0.0f;
            this.D0 = 1.0f;
            boolean z3 = r17;
            this.K0 = z3;
            this.g1 = z3;
            s56 s56Var = this.n1;
            if (s56Var != null) {
                s56Var.a();
                this.n1 = null;
            }
            this.n1 = LaunchActivity.d0();
            ws7.f(this.a).a(this, ws7.v);
            ws7.f(this.a).a(this, ws7.n0);
            ws7.f(this.a).a(this, ws7.k0);
            this.w = z77.G1(z77Var.k.peer_id);
            this.j0 = z77Var;
            TLRPC.Document I0 = z77Var.I0();
            vq5 vq5Var2 = this.k0;
            if (vq5Var2 != null) {
                vq5Var2.a();
                this.k0 = null;
            }
            ImageReceiver imageReceiver2 = M.a;
            Drawable drawable = imageReceiver2.e0;
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                str = imageReceiver2.c0;
            } else {
                Drawable drawable2 = imageReceiver2.q0;
                if (drawable2 instanceof BitmapDrawable) {
                    bitmap = ((BitmapDrawable) drawable2).getBitmap();
                    str = null;
                } else {
                    str = null;
                    bitmap = null;
                }
            }
            if (bitmap != null) {
                vq5Var = new vq5(bitmap, str, 0);
            } else {
                vq5Var = null;
            }
            this.k0 = vq5Var;
            this.W.setVisibility(8);
            if (I0 != null) {
                int i6 = 0;
                while (true) {
                    if (i6 >= I0.attributes.size()) {
                        break;
                    }
                    jvb jvbVar = I0.attributes.get(i6);
                    if (jvbVar instanceof qvb) {
                        qvb qvbVar = (qvb) jvbVar;
                        this.Q = qvbVar.w;
                        this.R = qvbVar.h;
                        break;
                    }
                    i6++;
                }
                if (z77.G3(I0, false)) {
                    this.J.setTitle(rf6.M0(2131751332, null));
                    String str2 = z77Var.k.attachPath;
                    if (str2 != null && z77Var.y0) {
                        c = tq5.g(str2);
                    } else {
                        c = tq5.c(I0);
                    }
                    if (this.k0 != null) {
                        bitmapDrawable3 = new BitmapDrawable(this.k0.c);
                    } else {
                        bitmapDrawable3 = null;
                    }
                    f = 1.0f;
                    photoBackgroundDrawable = photoBackgroundDrawable2;
                    i3 = 2;
                    imageReceiver.a0(c, null, bitmapDrawable3, -1L, null, z77Var, 1);
                } else {
                    i3 = 2;
                    photoBackgroundDrawable = photoBackgroundDrawable2;
                    f = 1.0f;
                    this.d0 = 1;
                    this.J.setTitle(rf6.M0(2131751330, null));
                    File file = new File(z77Var.k.attachPath);
                    if (file.exists()) {
                        i(file);
                    } else {
                        boolean R3 = z77Var.R3();
                        int i7 = this.a;
                        if (R3) {
                            le4.I(i7);
                            P = le4.M(I0, null, true, true);
                        } else {
                            le4.I(i7);
                            P = le4.P(z77Var.k, false, true);
                        }
                        File file2 = new File(P.getAbsolutePath() + ".enc");
                        if (file2.exists()) {
                            P = file2;
                        }
                        i(P);
                    }
                    this.N = true;
                    this.W.setVisibility(0);
                    if (this.k0 != null) {
                        bitmapDrawable2 = new BitmapDrawable(this.k0.c);
                    } else {
                        bitmapDrawable2 = null;
                    }
                    imageReceiver.a0(null, null, bitmapDrawable2, -1L, null, z77Var, 2);
                }
            } else {
                i3 = 2;
                photoBackgroundDrawable = photoBackgroundDrawable2;
                f = 1.0f;
                this.J.setTitle(rf6.M0(2131751331, null));
                TLRPC.PhotoSize y = le4.y(z77Var.p0, pm.b1(false), false, null, false);
                tq5 f5 = tq5.f(y, z77Var.n0);
                if (this.k0 != null) {
                    bitmapDrawable = new BitmapDrawable(this.k0.c);
                } else {
                    bitmapDrawable = null;
                }
                imageReceiver.a0(f5, null, bitmapDrawable, -1L, null, z77Var, 2);
                if (y != null) {
                    this.Q = y.w;
                    this.R = y.h;
                }
            }
            k(z77Var, "", false);
            k(z77Var, z77Var.z, true);
            n(true, false);
            l(false, false);
            this.Y.a(true, true);
            boolean z4 = this.s1;
            a2a a2aVar = this.n;
            if (z4) {
                a2aVar.e = true;
                TextPaint textPaint = a2aVar.r;
                textPaint.setTextSize(pm.M(13.0f));
                textPaint.setTypeface(pm.r1("fonts/num.otf"));
                textPaint.setColor(-1);
                StaticLayout staticLayout = new StaticLayout("1", textPaint, 999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                a2aVar.s = staticLayout;
                if (staticLayout.getLineCount() > 0) {
                    f2 = a2aVar.s.getLineWidth(0);
                } else {
                    f2 = 0.0f;
                }
                a2aVar.w = f2;
                a2aVar.x = a2aVar.s.getHeight();
                a2aVar.invalidate();
                this.n.setOnClickListener(new bo8(this, (byte) 25));
            } else {
                a2aVar.setOnClickListener(null);
            }
            try {
                if (this.d.getParent() != null) {
                    ((WindowManager) this.b.getSystemService("window")).removeView(this.d);
                }
                z2 = true;
            } catch (Exception e) {
                z2 = true;
                qe4.g(e, true);
            }
            ((WindowManager) this.b.getSystemService("window")).addView(this.d, this.c);
            this.n.invalidate();
            this.s = z2;
            Window window = this.b.getWindow();
            this.q1 = pm.Q0(window);
            pm.m3(this.b, false);
            pm.o3(this.d, false);
            Activity activity = this.b;
            if (activity instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) activity;
                if (Build.VERSION.SDK_INT >= 26) {
                    i4 = launchActivity.getWindow().getNavigationBarColor();
                } else {
                    i4 = 0;
                }
                this.p1 = i4;
                ((LaunchActivity) this.b).z(-16777216);
            } else {
                this.p1 = window.getNavigationBarColor();
                Activity activity2 = this.b;
                if (activity2 != null) {
                    pm.u3(activity2.getWindow(), -16777216, true, null);
                }
            }
            AnimatorSet animatorSet = new AnimatorSet();
            this.M0 = animatorSet;
            t30 t30Var = this.J;
            Property property = View.ALPHA;
            float[] fArr = new float[i3];
            
            fArr[0] = 0.0f;
            fArr[1] = 1.0f;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(t30Var, property, fArr);
            float[] fArr2 = new float[i3];
            
            fArr2[0] = 0.0f;
            fArr2[1] = 1.0f;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.c0, property, fArr2);
            float[] fArr3 = new float[i3];
            
            fArr3[0] = 0.0f;
            fArr3[1] = 1.0f;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.r, property, fArr3);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(photoBackgroundDrawable, hp.d, 0, 255);
            float[] fArr4 = new float[i3];
            
            fArr4[0] = 0.0f;
            fArr4[1] = 1.0f;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this, this.x1, fArr4);
            b2a b2aVar = this.W;
            int i8 = i3;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(b2aVar, b2aVar.n, f);
            b2a b2aVar2 = this.W;
            if (!this.N) {
                f = 0.0f;
            }
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(b2aVar2, property, f);
            Animator[] animatorArr = new Animator[7];
            animatorArr[0] = ofFloat;
            animatorArr[1] = ofFloat2;
            animatorArr[i8] = ofFloat3;
            animatorArr[3] = ofInt;
            animatorArr[4] = ofFloat4;
            animatorArr[5] = ofFloat5;
            animatorArr[6] = ofFloat6;
            animatorSet.playTogether(animatorArr);
            this.o0 = (byte) 3;
            this.q0 = new yy8(this, ym1Var, z77Var, (byte) 25);
            this.M0.setDuration(250L);
            this.M0.addListener(new z1a(this, (byte) 0));
            this.p0 = System.currentTimeMillis();
            if (oia.o() == 0) {
                this.e.setLayerType(i8, null);
            }
            this.M0.setInterpolator(new DecelerateInterpolator());
            photoBackgroundDrawable.b = 0;
            photoBackgroundDrawable.a = new cj9(this, M, (byte) 28);
            this.M0.start();
        }
    }

    public final void i(File file) {
        if (this.b == null) {
            return;
        }
        j();
        if (this.y == null) {
            ny nyVar = new ny(this.b);
            this.x = nyVar;
            nyVar.setVisibility(0);
            this.e.addView(this.x, 0, g2i.e(-1, -1, 17));
            TextureView textureView = new TextureView(this.b);
            this.y = textureView;
            textureView.setOpaque(false);
            this.x.addView(this.y, g2i.e(-1, -1, 17));
        }
        this.e0 = false;
        this.f0 = false;
        this.y.setAlpha(1.0f);
        hh8 hh8Var = this.H;
        if (hh8Var == null) {
            hh8 hh8Var2 = new hh8(this, (byte) 1);
            this.H = hh8Var2;
            hh8Var2.z0(this.y);
            hh8Var = this.H;
            hh8Var.N = new xc9(this, file, false, (byte) 5);
        }
        hh8Var.i0(Uri.fromFile(file), "other");
        this.H.t0(true);
        this.Y.a(true, true);
    }

    public final void j() {
        hh8 hh8Var = this.H;
        if (hh8Var != null) {
            this.d0 = 0;
            hh8Var.l0();
            this.H = null;
        }
        try {
            Activity activity = this.b;
            if (activity != null) {
                activity.getWindow().clearFlags(128);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        ny nyVar = this.x;
        if (nyVar != null) {
            this.e.removeView(nyVar);
            this.x = null;
        }
        if (this.y != null) {
            this.y = null;
        }
        this.I = false;
    }

    public final void k(z77 z77Var, CharSequence charSequence, boolean z) {
        TextView currentView;
        boolean z2;
        CharSequence cloneSpans = pn.cloneSpans(charSequence, 3);
        if (this.c0 == null) {
            FrameLayout frameLayout = new FrameLayout(this.e.getContext());
            this.Z = frameLayout;
            this.b0.setContainer(frameLayout);
            ph8 ph8Var = new ph8(this, this.e.getContext(), this.b0, this.Z, (byte) 1);
            this.c0 = ph8Var;
            this.b0.setScrollView(ph8Var);
            this.Z.setClipChildren(false);
            this.c0.addView(this.Z, new ViewGroup.LayoutParams(-1, -2));
            this.e.addView(this.c0, g2i.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
            this.a0.m(this.e.getContext()).bringToFront();
        }
        boolean z3 = true;
        if (this.b0.getParent() != this.Z) {
            this.b0.setMeasureAllChildren(true);
            this.Z.addView(this.b0, -1, -2);
        }
        boolean isEmpty = TextUtils.isEmpty(cloneSpans);
        boolean isEmpty2 = TextUtils.isEmpty(this.b0.getCurrentView().getText());
        di8 di8Var = this.b0;
        if (z) {
            currentView = di8Var.getNextView();
        } else {
            currentView = di8Var.getCurrentView();
        }
        int maxLines = currentView.getMaxLines();
        if (maxLines == 1) {
            this.b0.getCurrentView().setSingleLine(false);
            this.b0.getNextView().setSingleLine(false);
        }
        if (maxLines != Integer.MAX_VALUE) {
            this.b0.getCurrentView().setMaxLines(Integer.MAX_VALUE);
            this.b0.getNextView().setMaxLines(Integer.MAX_VALUE);
            this.b0.getCurrentView().setEllipsize(null);
            this.b0.getNextView().setEllipsize(null);
        }
        currentView.setScrollX(0);
        ph8 ph8Var2 = this.c0;
        ph8Var2.o0 = false;
        if (z) {
            TransitionManager.endTransitions(ph8Var2);
            TransitionSet duration = new TransitionSet().addTransition(new x1a(this, isEmpty2, isEmpty, (byte) 1)).addTransition(new x1a(this, isEmpty2, isEmpty, (byte) 0)).setDuration(200L);
            if (!isEmpty2) {
                this.c0.o0 = true;
                duration.addTransition(new sh8(this, (byte) 2));
            } else if (!isEmpty) {
                duration.addTarget((View) this.b0);
            }
            TransitionManager.beginDelayedTransition(this.c0, duration);
            z2 = true;
        } else {
            this.b0.getCurrentView().setText((CharSequence) null);
            ph8 ph8Var3 = this.c0;
            if (ph8Var3 != null) {
                ph8Var3.scrollTo(0, 0);
            }
            z2 = false;
        }
        int i = 4;
        if (!isEmpty) {
            ave.M();
            fac facVar = z77Var.k;
            if (facVar == null || facVar.translatedText == null || !TextUtils.equals(facVar.translatedToLanguage, paf.D0())) {
                if (!z77Var.k.entities.isEmpty()) {
                    SpannableString spannableString = new SpannableString(cloneSpans);
                    z77Var.c(spannableString, true, false);
                    if (z77.Z4(z77Var.k)) {
                        z77.h(z77Var.c4(), spannableString, false, 3, (int) z77Var.P0(), false);
                    }
                    cloneSpans = wx3.m(spannableString, currentView.getPaint().getFontMetricsInt(), false, null, 0);
                } else {
                    cloneSpans = wx3.m(new SpannableStringBuilder(cloneSpans), currentView.getPaint().getFontMetricsInt(), false, null, 0);
                }
            }
            this.b0.setTag(cloneSpans);
            try {
                this.b0.a(cloneSpans, z, false);
                ph8 ph8Var4 = this.c0;
                if (ph8Var4 != null) {
                    ph8Var4.H(ph8Var4.getWidth(), ph8Var4.getHeight());
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
            currentView.setScrollY(0);
            currentView.setTextColor(-1);
            di8 di8Var2 = this.b0;
            if (this.m0) {
                i = 0;
            }
            di8Var2.setVisibility(i);
        } else {
            this.b0.a(null, z, false);
            this.b0.getCurrentView().setTextColor(-1);
            di8 di8Var3 = this.b0;
            if (z2 && !isEmpty2) {
                z3 = false;
            }
            di8Var3.b(4, z3);
            this.b0.setTag(null);
        }
        if (this.b0.getCurrentView() instanceof ci8) {
            ((ci8) this.b0.getCurrentView()).setLoading(false);
        }
    }

    public final void l(boolean z, boolean z2) {
        boolean z3;
        float f;
        float f2;
        if (this.N && z) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.o1 == z3 && z2) {
            return;
        }
        this.o1 = z3;
        this.X.animate().cancel();
        ImageView imageView = this.X;
        float f3 = 0.0f;
        float f4 = 0.6f;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (z3) {
                f2 = 1.0f;
            } else {
                f2 = 0.6f;
            }
            ViewPropertyAnimator scaleX = animate.scaleX(f2);
            if (z3) {
                f4 = 1.0f;
            }
            ViewPropertyAnimator scaleY = scaleX.scaleY(f4);
            if (z3) {
                f3 = 1.0f;
            }
            scaleY.alpha(f3).setDuration(340L).setInterpolator(t43.h).start();
            return;
        }
        if (z3) {
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        imageView.setScaleX(f);
        ImageView imageView2 = this.X;
        if (z3) {
            f4 = 1.0f;
        }
        imageView2.setScaleY(f4);
        ImageView imageView3 = this.X;
        if (z3) {
            f3 = 1.0f;
        }
        imageView3.setAlpha(f3);
    }

    public final void m() {
        int i;
        this.r.r(true);
        if (this.N) {
            i = 2131742989;
        } else {
            i = 2131746794;
        }
        String M0 = rf6.M0(i, null);
        wj5 wj5Var = this.r;
        wj5Var.h = wj5.a(M0, wj5Var.getTextPaint());
        this.r.v(M0);
        this.r.o(12.0f, 7.0f, 11.0f, 7.0f);
        wj5 wj5Var2 = this.r;
        wj5Var2.getClass();
        wj5Var2.i0 = pm.M(2.0f);
        wj5 wj5Var3 = this.r;
        wj5Var3.getClass();
        wj5Var3.h0 = 0.0f;
        wj5Var3.m();
        this.r.y();
        gg7.g1().edit().putInt("viewoncehint", gg7.g1().getInt("viewoncehint", 0) + 1).commit();
    }

    public final void n(boolean z, boolean z2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        u1a u1aVar = this.t1;
        pm.r(u1aVar);
        if (z && this.N) {
            pm.i3(u1aVar, 3000L);
        }
        if (z) {
            this.J.setVisibility(0);
        }
        this.J.setEnabled(z);
        this.m0 = z;
        l(z, z2);
        float f8 = 0.0f;
        if (z2) {
            ArrayList arrayList = new ArrayList();
            t30 t30Var = this.J;
            Property property = View.ALPHA;
            if (z) {
                f4 = 1.0f;
            } else {
                f4 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(t30Var, property, f4));
            b2a b2aVar = this.W;
            eo eoVar = b2aVar.n;
            if (z) {
                f5 = 1.0f;
            } else {
                f5 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(b2aVar, eoVar, f5));
            ph8 ph8Var = this.c0;
            if (z) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(ph8Var, property, f6));
            View view = this.V;
            if (z) {
                f7 = 1.0f;
            } else {
                f7 = 0.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(view, property, f7));
            View view2 = this.f;
            if (z) {
                f8 = 1.0f;
            }
            arrayList.add(ObjectAnimator.ofFloat(view2, property, f8));
            AnimatorSet animatorSet = new AnimatorSet();
            this.K = animatorSet;
            animatorSet.playTogether(arrayList);
            if (!z) {
                this.K.addListener(new z1a(this, (byte) 1));
            }
            this.K.setDuration(200L);
            this.K.start();
            return;
        }
        t30 t30Var2 = this.J;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        t30Var2.setAlpha(f);
        ph8 ph8Var2 = this.c0;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        ph8Var2.setAlpha(f2);
        View view3 = this.V;
        if (z) {
            f3 = 1.0f;
        } else {
            f3 = 0.0f;
        }
        view3.setAlpha(f3);
        View view4 = this.f;
        if (z) {
            f8 = 1.0f;
        }
        view4.setAlpha(f8);
        if (!z) {
            this.J.setVisibility(8);
            this.c0.scrollTo(0, 0);
        }
    }

    public final void o(float f) {
        ImageReceiver imageReceiver = this.h;
        int width = ((int) ((imageReceiver.Q0 * f) - this.e.getWidth())) / 2;
        int height = ((int) ((imageReceiver.R0 * f) - this.e.getHeight())) / 2;
        if (width > 0) {
            this.X0 = -width;
            this.Y0 = width;
        } else {
            this.Y0 = 0.0f;
            this.X0 = 0.0f;
        }
        if (height > 0) {
            this.Z0 = -height;
            this.a1 = height;
            return;
        }
        this.a1 = 0.0f;
        this.Z0 = 0.0f;
    }

    @Override
    public final boolean onDoubleTap(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.SecretMediaViewer.onDoubleTap(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (this.A0 != 1.0f) {
            this.i1.a();
            this.i1.c(Math.round(this.y0), Math.round(this.z0), Math.round(f), Math.round(f2), (int) this.X0, (int) this.Y0, (int) this.Z0, (int) this.a1);
            this.e.postInvalidate();
            return false;
        }
        return false;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        if (this.h1) {
            return false;
        }
        if (this.H != null && this.m0 && motionEvent.getX() >= this.X.getX() && motionEvent.getY() >= this.X.getY() && motionEvent.getX() <= this.X.getX() + this.X.getMeasuredWidth() && motionEvent.getX() <= this.X.getX() + this.X.getMeasuredWidth()) {
            hh8 hh8Var = this.H;
            hh8Var.t0(!hh8Var.d.s());
            if (this.H.d.s()) {
                n(true, true);
                return true;
            }
            l(true, true);
            return true;
        }
        n(!this.m0, true);
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    public void setAnimationValue(float f) {
        this.animationValue = f;
        this.e.invalidate();
    }

    public void setVideoCrossfadeAlpha(float f) {
        this.g0 = f;
        this.e.invalidate();
    }

    public class PhotoBackgroundDrawable extends ColorDrawable {
        public cj9 a;
        public int b;

        public PhotoBackgroundDrawable() {
            super(-16777216);
        }

        @Override
        public final void draw(Canvas canvas) {
            cj9 cj9Var;
            super.draw(canvas);
            if (getAlpha() != 0) {
                if (this.b == 2 && (cj9Var = this.a) != null) {
                    cj9Var.run();
                    this.a = null;
                } else {
                    invalidateSelf();
                }
                this.b++;
            }
        }

        @Override
        public void setAlpha(int i) {
            boolean z;
            SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
            s56 s56Var = secretMediaViewer.n1;
            if (s56Var != null) {
                if (secretMediaViewer.l0 && i == 255) {
                    z = true;
                } else {
                    z = false;
                }
                s56Var.b(z);
            }
            super.setAlpha(i);
        }

        @Override
        public final void setBounds(Rect rect) {
            rect.bottom += pm.n;
            super.setBounds(rect);
        }

        @Override
        public final void setBounds(int i, int i2, int i3, int i4) {
            super.setBounds(i, i2, i3, i4 + pm.n);
        }
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
