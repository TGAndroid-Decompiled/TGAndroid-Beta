package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.messenger.camera.Size;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class za1 extends e {
    public boolean E;
    public tua F;
    public float G;
    public final PointF[] H;
    public final PointF[] I;
    public final PointF[] J;
    public final PointF[] K;
    public final RectF L;
    public final RectF M;
    public long N;
    public ya1 O;
    public boolean P;
    public long Q;
    public int R;
    public int S;
    public String T;
    public final byte U;
    public boolean V;
    public fo3 W;
    public kf0 X;
    public final byte Y;
    public ValueAnimator Z;
    public mi4 a;
    public float a0;
    public xa1 b;
    public float b0;
    public TextView c;
    public tua c0;
    public CameraView d;
    public float d0;
    public final HandlerThread e;
    public RectF e0;
    public Handler f;
    public final p1 f0;
    public float g0;
    public TextView h;
    public long h0;
    public final Paint n;
    public final Paint r;
    private Path s;
    public ImageView w;
    public AnimatorSet x;
    public float y;

    public za1(int i) {
        super(null);
        this.e = new HandlerThread("ScanCamera");
        this.n = new Paint();
        this.r = new Paint(1);
        this.s = new Path();
        this.y = 0.5f;
        this.E = false;
        this.F = null;
        this.G = 0.0f;
        this.H = new PointF[4];
        this.I = new PointF[4];
        this.J = new PointF[4];
        this.K = new PointF[4];
        for (int i2 = 0; i2 < 4; i2++) {
            this.H[i2] = new PointF(-1.0f, -1.0f);
            this.I[i2] = new PointF(-1.0f, -1.0f);
            this.J[i2] = new PointF(-1.0f, -1.0f);
            this.K[i2] = new PointF(-1.0f, -1.0f);
        }
        this.L = new RectF();
        this.M = new RectF();
        this.N = 0L;
        this.R = 0;
        this.S = 0;
        this.V = false;
        this.W = null;
        this.X = null;
        this.a0 = 0.0f;
        this.b0 = 0.0f;
        this.d0 = 0.0f;
        this.f0 = new p1(this, (byte) 12);
        this.g0 = 0.0f;
        this.h0 = 0L;
        this.Y = i;
        if (e0()) {
            Utilities.e.c(new ra1(this, (byte) 7));
        }
        int o = vja.o();
        if (o != 0) {
            if (o != 1) {
                this.U = (byte) 40;
                return;
            } else {
                this.U = (byte) 24;
                return;
            }
        }
        this.U = (byte) 8;
    }

    public static Bitmap d0(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        ColorMatrix colorMatrix2 = new ColorMatrix();
        colorMatrix2.set(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        colorMatrix2.preConcat(colorMatrix);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public static Bitmap f0(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public static void h0(RectF rectF, PointF[] pointFArr) {
        pointFArr[0].set(rectF.left, rectF.top);
        pointFArr[1].set(rectF.right, rectF.top);
        pointFArr[2].set(rectF.right, rectF.bottom);
        pointFArr[3].set(rectF.left, rectF.bottom);
    }

    public static va1 i0(Activity activity, int i, ya1 ya1Var) {
        if (activity == null) {
            return null;
        }
        va1 va1Var = new va1(activity, new xn5[]{new ActionBarLayout(activity, false)}, i, ya1Var);
        va1Var.v0(false);
        gl.j3(va1Var, false);
        gl.p3(va1Var, -16777216, false, null);
        va1Var.v0(false);
        va1Var.getWindow().addFlags(512);
        va1Var.show();
        return va1Var;
    }

    public static PointF[] j0(Point[] pointArr, int i, int i2) {
        PointF[] pointFArr = new PointF[pointArr.length];
        for (int i3 = 0; i3 < pointArr.length; i3++) {
            Point point = pointArr[i3];
            pointFArr[i3] = new PointF(point.x / i, point.y / i2);
        }
        return pointFArr;
    }

    public final void c0() {
        TextView textView;
        if (this.fragmentView != null && CameraView.isCameraAllowed()) {
            CameraController.getInstance().initCamera(null);
            CameraView cameraView = new CameraView(this.fragmentView.getContext(), false);
            this.d = cameraView;
            cameraView.setUseMaxPreview(true);
            this.d.setOptimizeForBarcode(true);
            this.d.setDelegate(new ng0(this, (byte) 27));
            ((ViewGroup) this.fragmentView).addView(this.d, 0, uxe.c(-1.0f, -1));
            if (this.Y == 0 && (textView = this.h) != null) {
                this.d.addView(textView);
            }
        }
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        boolean z = this.E;
        a aVar = this.actionBar;
        byte b = this.Y;
        my7 my7Var = null;
        if (z) {
            aVar.L(-1, false);
            this.actionBar.K(-1, false);
            this.actionBar.setTitleColor(-1);
        } else if (b == 0) {
            aub.l(aVar, 1, ctb.z6, null);
            aub.l(this.actionBar, 3, ctb.u8, null);
            aub.l(this.actionBar, 5, ctb.A8, null);
        } else {
            aVar.L(ctb.w0(null, ctb.z6, false), false);
            this.actionBar.K(ctb.w0(null, ctb.u8, false), false);
            this.actionBar.setTitleColor(ctb.w0(null, ctb.A8, false));
        }
        this.actionBar.setCastShadows(false);
        if (!gl.P1() && !e0()) {
            a aVar2 = this.actionBar;
            if (aVar2.J && aVar2.w == null) {
                View view = new View(aVar2.getContext());
                aVar2.w = view;
                aub.h(ctb.x8, aVar2.K0, view);
                aVar2.addView(aVar2.w);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aVar2.w.getLayoutParams();
                layoutParams.height = aVar2.getStatusBarInset();
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                aVar2.w.setLayoutParams(layoutParams);
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 17));
        this.n.setColor(2130706432);
        Paint paint = this.r;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        wa1 wa1Var = new wa1(this, context);
        wa1Var.setOnTouchListener(new p8((byte) 21));
        this.fragmentView = wa1Var;
        if (e0()) {
            this.fragmentView.postDelayed(new ra1(this, (byte) 6), 450L);
        } else {
            c0();
        }
        a aVar3 = this.actionBar;
        if (b == 0) {
            int i = ctb.d6;
            aub.h(i, null, aVar3);
            aub.h(i, null, this.fragmentView);
        } else {
            aVar3.setBackgroundDrawable(null);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitleColor(-1);
            this.actionBar.L(-1, false);
            this.actionBar.K(587202559, false);
            wa1Var.setBackgroundColor(-16777216);
            wa1Var.addView(this.actionBar);
        }
        if (b == 2 || b == 3) {
            this.actionBar.setTitle(ve6.M0(2131753870, null));
        }
        Paint paint2 = new Paint(1);
        paint2.setPathEffect(j96.c());
        paint2.setColor(yn2.o(-1, 40));
        xa1 xa1Var = new xa1(context, paint2);
        this.b = xa1Var;
        xa1Var.setGravity(1);
        this.b.setTextSize(1, 24.0f);
        wa1Var.addView(this.b);
        TextView textView = new TextView(context);
        this.c = textView;
        if (b == 3) {
            textView.setTextColor(ctb.w0(null, ctb.D6, false));
        } else {
            aub.X(textView, ctb.D6, null);
        }
        this.c.setGravity(1);
        this.c.setTextSize(1, 16.0f);
        wa1Var.addView(this.c);
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextColor(-1);
        this.h.setGravity(81);
        this.h.setAlpha(0.0f);
        if (b == 0) {
            this.b.setText(ve6.M0(2131747189, null));
            this.c.setText(ve6.M0(2131747188, null));
            aub.X(this.b, ctb.G6, null);
            this.h.setTypeface(Typeface.MONOSPACE);
        } else {
            if (b != 1 && b != 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.M0(2131753873, null));
                String[] strArr = {ve6.M0(2131753878, null), ve6.M0(2131753868, null)};
                int i2 = 0;
                for (int i3 = 2; i2 < i3; i3 = 2) {
                    String spannableStringBuilder2 = spannableStringBuilder.toString();
                    int indexOf = spannableStringBuilder2.indexOf(42);
                    int i4 = indexOf + 1;
                    int indexOf2 = spannableStringBuilder2.indexOf(42, i4);
                    if (indexOf == -1 || indexOf2 == -1 || indexOf == indexOf2) {
                        break;
                    }
                    this.b.setMovementMethod(new cl((byte) 0));
                    spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) " ");
                    spannableStringBuilder.replace(indexOf, i4, (CharSequence) " ");
                    spannableStringBuilder.setSpan(new jdc(strArr[i2], 0), i4, indexOf2, 33);
                    spannableStringBuilder.setSpan(new cdc(gl.o()), i4, indexOf2, 33);
                    i2++;
                }
                this.b.setLinkTextColor(-1);
                this.b.setTextSize(1, 16.0f);
                this.b.setLineSpacing(gl.M(2.0f), 1.0f);
                this.b.setPadding(0, 0, 0, 0);
                this.b.setText(spannableStringBuilder);
            } else {
                this.b.setText(ve6.M0(2131753870, null));
            }
            this.b.setTextColor(-1);
            if (b == 3) {
                this.c.setTextColor(-1711276033);
            }
            this.h.setTextSize(1, 16.0f);
            this.h.setPadding(gl.M(10.0f), 0, gl.M(10.0f), gl.M(10.0f));
            my7Var = null;
            this.h.setText(ve6.M0(2131753872, null));
            wa1Var.addView(this.h);
            ImageView imageView = new ImageView(context);
            this.w = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.w.setImageResource(2131232648);
            this.w.setBackgroundDrawable(ctb.K(gl.M(60.0f), 587202559));
            wa1Var.addView(this.w);
            this.w.setOnClickListener(new f91(this, (byte) 2));
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            my7Var = ((LaunchActivity) parentActivity).t1;
        }
        if (my7Var != null && this.a == null) {
            mi4 mi4Var = new mi4(my7Var, (byte) 20);
            my7Var.b.add(mi4Var);
            my7Var.a();
            this.a = mi4Var;
        }
        this.fragmentView.setKeepScreenOn(true);
        return this.fragmentView;
    }

    public final boolean e0() {
        byte b = this.Y;
        if (b == 1 || b == 2 || b == 3) {
            return true;
        }
        return false;
    }

    public final void g0(android.graphics.Bitmap r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za1.g0(android.graphics.Bitmap):void");
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        if (e0()) {
            return arrayList;
        }
        arrayList.add(new cub(this.b, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.G6));
        arrayList.add(new cub(this.c, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.D6));
        return arrayList;
    }

    public final v07 k0(Size size, int i, int i2, int i3, Bitmap bitmap) {
        v07 v07Var;
        RectF rectF;
        kf0 kf0Var;
        float f;
        float f2;
        int i4;
        v07 v07Var2;
        int i5;
        int i6;
        rl6 rl6Var;
        ?? r5;
        String str;
        vn3 vn3Var;
        v07 v07Var3 = null;
        try {
            rectF = new RectF();
            kf0Var = this.X;
            f = Float.MIN_VALUE;
            f2 = Float.MAX_VALUE;
            i4 = 0;
        } catch (Throwable unused) {
            v07Var = v07Var3;
        }
        try {
            if (kf0Var != null && kf0Var.b.k()) {
                if (bitmap != null) {
                    vn3Var = new vn3((byte) 4);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    vn3Var.d = bitmap;
                    bd0 bd0Var = (bd0) vn3Var.b;
                    bd0Var.a = width;
                    bd0Var.b = height;
                    i5 = bitmap.getWidth();
                    i6 = bitmap.getHeight();
                } else {
                    vn3Var = new vn3((byte) 4);
                    ByteBuffer wrap = ByteBuffer.wrap(null);
                    int width2 = size.getWidth();
                    int height2 = size.getHeight();
                    if (wrap != null) {
                        if (wrap.capacity() >= width2 * height2) {
                            vn3Var.c = wrap;
                            bd0 bd0Var2 = (bd0) vn3Var.b;
                            bd0Var2.a = width2;
                            bd0Var2.b = height2;
                            i5 = size.getWidth();
                            i6 = size.getWidth();
                        } else {
                            throw new IllegalArgumentException("Invalid image data size.");
                        }
                    } else {
                        throw new IllegalArgumentException("Null image data supplied.");
                    }
                }
                SparseArray h = this.X.h(vn3Var);
                if (h.size() > 0) {
                    jf0 jf0Var = (jf0) h.valueAt(0);
                    String str2 = jf0Var.b;
                    Point[] pointArr = jf0Var.e;
                    r5 = j0(pointArr, i5, i6);
                    if (pointArr.length == 0) {
                        rectF = null;
                        v07Var2 = null;
                        str = str2;
                    } else {
                        int length = pointArr.length;
                        float f3 = Float.MIN_VALUE;
                        float f4 = Float.MAX_VALUE;
                        while (i4 < length) {
                            Point point = pointArr[i4];
                            v07 v07Var4 = v07Var3;
                            f2 = Math.min(f2, point.x);
                            f = Math.max(f, point.x);
                            f4 = Math.min(f4, point.y);
                            f3 = Math.max(f3, point.y);
                            i4++;
                            v07Var3 = v07Var4;
                        }
                        v07Var2 = v07Var3;
                        rectF.set(f2, f4, f, f3);
                        str = str2;
                    }
                } else {
                    v07Var2 = null;
                    if (bitmap != null) {
                        Bitmap d0 = d0(bitmap);
                        bitmap.recycle();
                        vn3 vn3Var2 = new vn3((byte) 4);
                        int width3 = d0.getWidth();
                        int height3 = d0.getHeight();
                        vn3Var2.d = d0;
                        bd0 bd0Var3 = (bd0) vn3Var2.b;
                        bd0Var3.a = width3;
                        bd0Var3.b = height3;
                        i5 = d0.getWidth();
                        i6 = d0.getHeight();
                        SparseArray h2 = this.X.h(vn3Var2);
                        if (h2.size() > 0) {
                            jf0 jf0Var2 = (jf0) h2.valueAt(0);
                            String str3 = jf0Var2.b;
                            Point[] pointArr2 = jf0Var2.e;
                            r5 = j0(pointArr2, i5, i6);
                            if (pointArr2.length == 0) {
                                rectF = null;
                                str = str3;
                            } else {
                                int length2 = pointArr2.length;
                                float f5 = Float.MIN_VALUE;
                                float f6 = Float.MAX_VALUE;
                                while (i4 < length2) {
                                    Point point2 = pointArr2[i4];
                                    f2 = Math.min(f2, point2.x);
                                    f = Math.max(f, point2.x);
                                    f6 = Math.min(f6, point2.y);
                                    f5 = Math.max(f5, point2.y);
                                    i4++;
                                }
                                rectF.set(f2, f6, f, f5);
                                str = str3;
                            }
                        } else {
                            Bitmap f0 = f0(d0);
                            d0.recycle();
                            vn3 vn3Var3 = new vn3((byte) 4);
                            int width4 = f0.getWidth();
                            int height4 = f0.getHeight();
                            vn3Var3.d = f0;
                            bd0 bd0Var4 = (bd0) vn3Var3.b;
                            bd0Var4.a = width4;
                            bd0Var4.b = height4;
                            int width5 = d0.getWidth();
                            int height5 = d0.getHeight();
                            SparseArray h3 = this.X.h(vn3Var3);
                            if (h3.size() > 0) {
                                jf0 jf0Var3 = (jf0) h3.valueAt(0);
                                String str4 = jf0Var3.b;
                                Point[] pointArr3 = jf0Var3.e;
                                r5 = j0(pointArr3, width5, height5);
                                if (pointArr3.length == 0) {
                                    rectF = null;
                                } else {
                                    int length3 = pointArr3.length;
                                    float f7 = Float.MIN_VALUE;
                                    float f8 = Float.MAX_VALUE;
                                    while (i4 < length3) {
                                        Point point3 = pointArr3[i4];
                                        f2 = Math.min(f2, point3.x);
                                        f = Math.max(f, point3.x);
                                        f8 = Math.min(f8, point3.y);
                                        f7 = Math.max(f7, point3.y);
                                        i4++;
                                    }
                                    rectF.set(f2, f8, f, f7);
                                }
                                i6 = height5;
                                str = str4;
                                i5 = width5;
                            } else {
                                i5 = width5;
                                i6 = height5;
                            }
                        }
                    }
                    v07 v07Var5 = v07Var2;
                    r5 = v07Var5;
                    str = v07Var5;
                }
            } else {
                v07Var2 = null;
                if (this.W != null) {
                    if (bitmap != null) {
                        int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
                        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                        rl6Var = new n69(bitmap.getWidth(), bitmap.getHeight(), iArr);
                        int width6 = bitmap.getWidth();
                        i6 = bitmap.getHeight();
                        i5 = width6;
                    } else {
                        sj8 sj8Var = new sj8(size.getWidth(), size.getHeight(), i, i2, i3, i3);
                        i5 = size.getWidth();
                        i6 = size.getHeight();
                        rl6Var = sj8Var;
                    }
                    vn3 A = this.W.A(new ni2(new v07(rl6Var), (byte) 9));
                    fj9[] fj9VarArr = (fj9[]) A.b;
                    String str5 = (String) A.c;
                    if (fj9VarArr.length == 0) {
                        r5 = null;
                        rectF = null;
                    } else {
                        float f9 = Float.MIN_VALUE;
                        float f10 = Float.MAX_VALUE;
                        for (fj9 fj9Var : fj9VarArr) {
                            float f11 = fj9Var.a;
                            float f12 = fj9Var.b;
                            f2 = Math.min(f2, f11);
                            f = Math.max(f, fj9Var.a);
                            f10 = Math.min(f10, f12);
                            f9 = Math.max(f9, f12);
                        }
                        rectF.set(f2, f10, f, f9);
                        if (fj9VarArr.length == 4) {
                            r5 = new PointF[4];
                            for (int i7 = 0; i7 < 4; i7++) {
                                fj9 fj9Var2 = fj9VarArr[i7];
                                r5[i7] = new PointF(fj9Var2.a / i5, fj9Var2.b / i6);
                            }
                        } else {
                            r5 = null;
                        }
                    }
                    str = str5;
                } else {
                    i5 = 1;
                    i6 = 1;
                    v07 v07Var52 = v07Var2;
                    r5 = v07Var52;
                    str = v07Var52;
                }
            }
            if (TextUtils.isEmpty(str)) {
                gl.d3(new ra1(this, (byte) 8));
                return v07Var2;
            } else if (this.Y == 2 && !str.startsWith("tg://login?token=")) {
                gl.d3(new ra1(this, (byte) 8));
                return v07Var2;
            } else {
                v07 v07Var6 = new v07((byte) 13);
                if (rectF != null) {
                    float M = gl.M(25.0f);
                    float M2 = gl.M(15.0f);
                    rectF.set(rectF.left - M, rectF.top - M2, rectF.right + M, rectF.bottom + M2);
                    float f13 = i5;
                    float f14 = i6;
                    rectF.set(rectF.left / f13, rectF.top / f14, rectF.right / f13, rectF.bottom / f14);
                }
                v07Var6.d = r5;
                v07Var6.c = rectF;
                v07Var6.b = str;
                return v07Var6;
            }
        } catch (Throwable unused2) {
            gl.d3(new ra1(this, (byte) 8));
            return v07Var;
        }
    }

    public final void l0() {
        int height;
        if (this.e0 == null) {
            this.e0 = new RectF();
        }
        int width = this.fragmentView.getWidth();
        int min = (int) (Math.min(width, height) / 1.5f);
        float f = width;
        float height2 = this.fragmentView.getHeight();
        this.e0.set(((width - min) / 2.0f) / f, ((height - min) / 2.0f) / height2, ((width + min) / 2.0f) / f, ((height + min) / 2.0f) / height2);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1 && i == 11 && intent != null && intent.getData() != null) {
            try {
                Point c1 = gl.c1();
                v07 k0 = k0(null, 0, 0, 0, iq5.G(null, intent.getData(), c1.x, c1.y, true));
                if (k0 != null) {
                    ya1 ya1Var = this.O;
                    if (ya1Var != null) {
                        ya1Var.v((String) k0.b);
                    }
                    finishFragment();
                }
            } catch (Throwable th) {
                ae4.g(th, true);
            }
        }
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        CameraView cameraView = this.d;
        if (cameraView != null) {
            cameraView.destroy(false, null);
            this.d = null;
        }
        this.e.quitSafely();
        mi4 mi4Var = this.a;
        if (mi4Var != null) {
            my7 my7Var = (my7) mi4Var.b;
            if (my7Var.b.remove(mi4Var)) {
                my7Var.a();
            }
            this.a = null;
        }
        kf0 kf0Var = this.X;
        if (kf0Var != null) {
            kf0Var.d();
        }
    }
}
