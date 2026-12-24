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
public class wb1 extends e {
    public boolean E;
    public l1b F;
    public float G;
    public final PointF[] H;
    public final PointF[] I;
    public final PointF[] J;
    public final PointF[] K;
    public final RectF L;
    public final RectF M;
    public long N;
    public vb1 O;
    public boolean P;
    public long Q;
    public int R;
    public int S;
    public String T;
    public final byte U;
    public boolean V;
    public wh8 W;
    public jg0 X;
    public final byte Y;
    public ValueAnimator Z;
    public zd3 a;
    public float a0;
    public ub1 b;
    public float b0;
    public TextView c;
    public l1b c0;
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

    public wb1(int i) {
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
        if (f0()) {
            Utilities.e.b(new ob1(this, (byte) 7));
        }
        int o = hqa.o();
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

    public static Bitmap e0(Bitmap bitmap) {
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

    public static Bitmap g0(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public static void i0(RectF rectF, PointF[] pointFArr) {
        pointFArr[0].set(rectF.left, rectF.top);
        pointFArr[1].set(rectF.right, rectF.top);
        pointFArr[2].set(rectF.right, rectF.bottom);
        pointFArr[3].set(rectF.left, rectF.bottom);
    }

    public static sb1 j0(Activity activity, int i, vb1 vb1Var) {
        if (activity == null) {
            return null;
        }
        sb1 sb1Var = new sb1(activity, new tr5[]{new ActionBarLayout(activity, false)}, i, vb1Var);
        sb1Var.w0(false);
        bm.m3(sb1Var, false);
        bm.s3(sb1Var, -16777216, false, null);
        sb1Var.w0(false);
        sb1Var.getWindow().addFlags(512);
        sb1Var.show();
        return sb1Var;
    }

    public static PointF[] k0(Point[] pointArr, int i, int i2) {
        PointF[] pointFArr = new PointF[pointArr.length];
        for (int i3 = 0; i3 < pointArr.length; i3++) {
            Point point = pointArr[i3];
            pointFArr[i3] = new PointF(point.x / i, point.y / i2);
        }
        return pointFArr;
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231248);
        boolean z = this.E;
        a aVar = this.actionBar;
        byte b = this.Y;
        i48 i48Var = null;
        if (z) {
            aVar.K(-1, false);
            this.actionBar.J(-1, false);
            this.actionBar.setTitleColor(-1);
        } else if (b == 0) {
            r1c.l(aVar, 1, p0c.t6, null);
            r1c.l(this.actionBar, 3, p0c.o8, null);
            r1c.l(this.actionBar, 5, p0c.u8, null);
        } else {
            aVar.K(p0c.v0(null, p0c.t6, false), false);
            this.actionBar.J(p0c.v0(null, p0c.o8, false), false);
            this.actionBar.setTitleColor(p0c.v0(null, p0c.u8, false));
        }
        this.actionBar.setCastShadows(false);
        if (!bm.S1() && !f0()) {
            a aVar2 = this.actionBar;
            if (aVar2.J && aVar2.w == null) {
                View view = new View(aVar2.getContext());
                aVar2.w = view;
                r1c.h(p0c.r8, aVar2.K0, view);
                aVar2.addView(aVar2.w);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aVar2.w.getLayoutParams();
                layoutParams.height = aVar2.getStatusBarInset();
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                aVar2.w.setLayoutParams(layoutParams);
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 18));
        this.n.setColor(2130706432);
        Paint paint = this.r;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        tb1 tb1Var = new tb1(this, context);
        tb1Var.setOnTouchListener(new s8((byte) 20));
        this.fragmentView = tb1Var;
        if (f0()) {
            this.fragmentView.postDelayed(new ob1(this, (byte) 6), 450L);
        } else {
            d0();
        }
        a aVar3 = this.actionBar;
        if (b == 0) {
            int i = p0c.X5;
            r1c.h(i, null, aVar3);
            r1c.h(i, null, this.fragmentView);
        } else {
            aVar3.setBackgroundDrawable(null);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitleColor(-1);
            this.actionBar.K(-1, false);
            this.actionBar.J(587202559, false);
            tb1Var.setBackgroundColor(-16777216);
            tb1Var.addView(this.actionBar);
        }
        if (b == 2 || b == 3) {
            this.actionBar.setTitle(wi6.M0(2131753871, null));
        }
        Paint paint2 = new Paint(1);
        paint2.setPathEffect(kd6.c());
        paint2.setColor(fp2.p(-1, 40));
        ub1 ub1Var = new ub1(context, paint2);
        this.b = ub1Var;
        ub1Var.setGravity(1);
        this.b.setTextSize(1, 24.0f);
        tb1Var.addView(this.b);
        TextView textView = new TextView(context);
        this.c = textView;
        if (b == 3) {
            textView.setTextColor(p0c.v0(null, p0c.x6, false));
        } else {
            r1c.X(textView, p0c.x6, null);
        }
        this.c.setGravity(1);
        this.c.setTextSize(1, 16.0f);
        tb1Var.addView(this.c);
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextColor(-1);
        this.h.setGravity(81);
        this.h.setAlpha(0.0f);
        if (b == 0) {
            this.b.setText(wi6.M0(2131747063, null));
            this.c.setText(wi6.M0(2131747062, null));
            r1c.X(this.b, p0c.A6, null);
            this.h.setTypeface(Typeface.MONOSPACE);
        } else {
            if (b != 1 && b != 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131753874, null));
                String[] strArr = {wi6.M0(2131753879, null), wi6.M0(2131753869, null)};
                int i2 = 0;
                for (int i3 = 2; i2 < i3; i3 = 2) {
                    String spannableStringBuilder2 = spannableStringBuilder.toString();
                    int indexOf = spannableStringBuilder2.indexOf(42);
                    int i4 = indexOf + 1;
                    int indexOf2 = spannableStringBuilder2.indexOf(42, i4);
                    if (indexOf == -1 || indexOf2 == -1 || indexOf == indexOf2) {
                        break;
                    }
                    this.b.setMovementMethod(new xl((byte) 0));
                    spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) " ");
                    spannableStringBuilder.replace(indexOf, i4, (CharSequence) " ");
                    spannableStringBuilder.setSpan(new clc(strArr[i2], 0), i4, indexOf2, 33);
                    spannableStringBuilder.setSpan(new vkc(bm.o()), i4, indexOf2, 33);
                    i2++;
                }
                this.b.setLinkTextColor(-1);
                this.b.setTextSize(1, 16.0f);
                this.b.setLineSpacing(bm.M(2.0f), 1.0f);
                this.b.setPadding(0, 0, 0, 0);
                this.b.setText(spannableStringBuilder);
            } else {
                this.b.setText(wi6.M0(2131753871, null));
            }
            this.b.setTextColor(-1);
            if (b == 3) {
                this.c.setTextColor(-1711276033);
            }
            this.h.setTextSize(1, 16.0f);
            this.h.setPadding(bm.M(10.0f), 0, bm.M(10.0f), bm.M(10.0f));
            i48Var = null;
            this.h.setText(wi6.M0(2131753873, null));
            tb1Var.addView(this.h);
            ImageView imageView = new ImageView(context);
            this.w = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.w.setImageResource(2131232659);
            this.w.setBackgroundDrawable(p0c.I(bm.M(60.0f), 587202559));
            tb1Var.addView(this.w);
            this.w.setOnClickListener(new u81(this, (byte) 3));
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            i48Var = ((LaunchActivity) parentActivity).x1;
        }
        if (i48Var != null && this.a == null) {
            zd3 zd3Var = new zd3(i48Var);
            i48Var.b.add(zd3Var);
            i48Var.a();
            this.a = zd3Var;
        }
        this.fragmentView.setKeepScreenOn(true);
        return this.fragmentView;
    }

    public final void d0() {
        TextView textView;
        if (this.fragmentView != null && CameraView.isCameraAllowed()) {
            CameraController.getInstance().initCamera(null);
            CameraView cameraView = new CameraView(this.fragmentView.getContext(), false);
            this.d = cameraView;
            cameraView.setUseMaxPreview(true);
            this.d.setOptimizeForBarcode(true);
            this.d.setDelegate(new mh0(this, (byte) 27));
            ((ViewGroup) this.fragmentView).addView(this.d, 0, o6f.c(-1.0f, -1));
            if (this.Y == 0 && (textView = this.h) != null) {
                this.d.addView(textView);
            }
        }
    }

    public final boolean f0() {
        byte b = this.Y;
        if (b == 1 || b == 2 || b == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        if (f0()) {
            return arrayList;
        }
        arrayList.add(new t1c(this.b, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.A6));
        arrayList.add(new t1c(this.c, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.x6));
        return arrayList;
    }

    public final void h0(android.graphics.Bitmap r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wb1.h0(android.graphics.Bitmap):void");
    }

    public final b57 l0(Size size, int i, int i2, int i3, Bitmap bitmap) {
        b57 b57Var;
        b57 b57Var2;
        int i4;
        int i5;
        vp6 vp6Var;
        PointF[] pointFArr;
        String str;
        ue3 ue3Var;
        b57 b57Var3 = null;
        try {
            RectF rectF = new RectF();
            jg0 jg0Var = this.X;
            float f = Float.MIN_VALUE;
            float f2 = Float.MAX_VALUE;
            int i6 = 0;
            try {
                if (jg0Var != null && jg0Var.b.k()) {
                    if (bitmap != null) {
                        ue3Var = new ue3((byte) 5);
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        ue3Var.d = bitmap;
                        ae0 ae0Var = (ae0) ue3Var.b;
                        ae0Var.a = width;
                        ae0Var.b = height;
                        i4 = bitmap.getWidth();
                        i5 = bitmap.getHeight();
                    } else {
                        ue3Var = new ue3((byte) 5);
                        ByteBuffer wrap = ByteBuffer.wrap(null);
                        int width2 = size.getWidth();
                        int height2 = size.getHeight();
                        if (wrap != null) {
                            if (wrap.capacity() >= width2 * height2) {
                                ue3Var.c = wrap;
                                ae0 ae0Var2 = (ae0) ue3Var.b;
                                ae0Var2.a = width2;
                                ae0Var2.b = height2;
                                i4 = size.getWidth();
                                i5 = size.getWidth();
                            } else {
                                throw new IllegalArgumentException("Invalid image data size.");
                            }
                        } else {
                            throw new IllegalArgumentException("Null image data supplied.");
                        }
                    }
                    SparseArray h = this.X.h(ue3Var);
                    if (h.size() > 0) {
                        ig0 ig0Var = (ig0) h.valueAt(0);
                        String str2 = ig0Var.b;
                        Point[] pointArr = ig0Var.e;
                        pointFArr = k0(pointArr, i4, i5);
                        if (pointArr.length == 0) {
                            rectF = null;
                            b57Var2 = null;
                            str = str2;
                        } else {
                            int length = pointArr.length;
                            float f3 = Float.MIN_VALUE;
                            float f4 = Float.MAX_VALUE;
                            while (i6 < length) {
                                Point point = pointArr[i6];
                                b57 b57Var4 = b57Var3;
                                f2 = Math.min(f2, point.x);
                                f = Math.max(f, point.x);
                                f4 = Math.min(f4, point.y);
                                f3 = Math.max(f3, point.y);
                                i6++;
                                b57Var3 = b57Var4;
                            }
                            b57Var2 = b57Var3;
                            rectF.set(f2, f4, f, f3);
                            str = str2;
                        }
                    } else {
                        b57Var2 = null;
                        if (bitmap != null) {
                            Bitmap e0 = e0(bitmap);
                            bitmap.recycle();
                            ue3 ue3Var2 = new ue3((byte) 5);
                            int width3 = e0.getWidth();
                            int height3 = e0.getHeight();
                            ue3Var2.d = e0;
                            ae0 ae0Var3 = (ae0) ue3Var2.b;
                            ae0Var3.a = width3;
                            ae0Var3.b = height3;
                            i4 = e0.getWidth();
                            i5 = e0.getHeight();
                            SparseArray h2 = this.X.h(ue3Var2);
                            if (h2.size() > 0) {
                                ig0 ig0Var2 = (ig0) h2.valueAt(0);
                                String str3 = ig0Var2.b;
                                Point[] pointArr2 = ig0Var2.e;
                                pointFArr = k0(pointArr2, i4, i5);
                                if (pointArr2.length == 0) {
                                    rectF = null;
                                    str = str3;
                                } else {
                                    int length2 = pointArr2.length;
                                    float f5 = Float.MIN_VALUE;
                                    float f6 = Float.MAX_VALUE;
                                    while (i6 < length2) {
                                        Point point2 = pointArr2[i6];
                                        f2 = Math.min(f2, point2.x);
                                        f = Math.max(f, point2.x);
                                        f6 = Math.min(f6, point2.y);
                                        f5 = Math.max(f5, point2.y);
                                        i6++;
                                    }
                                    rectF.set(f2, f6, f, f5);
                                    str = str3;
                                }
                            } else {
                                Bitmap g0 = g0(e0);
                                e0.recycle();
                                ue3 ue3Var3 = new ue3((byte) 5);
                                int width4 = g0.getWidth();
                                int height4 = g0.getHeight();
                                ue3Var3.d = g0;
                                ae0 ae0Var4 = (ae0) ue3Var3.b;
                                ae0Var4.a = width4;
                                ae0Var4.b = height4;
                                int width5 = e0.getWidth();
                                int height5 = e0.getHeight();
                                SparseArray h3 = this.X.h(ue3Var3);
                                if (h3.size() > 0) {
                                    ig0 ig0Var3 = (ig0) h3.valueAt(0);
                                    String str4 = ig0Var3.b;
                                    Point[] pointArr3 = ig0Var3.e;
                                    PointF[] k0 = k0(pointArr3, width5, height5);
                                    if (pointArr3.length == 0) {
                                        rectF = null;
                                    } else {
                                        int length3 = pointArr3.length;
                                        float f7 = Float.MIN_VALUE;
                                        float f8 = Float.MAX_VALUE;
                                        while (i6 < length3) {
                                            Point point3 = pointArr3[i6];
                                            f2 = Math.min(f2, point3.x);
                                            f = Math.max(f, point3.x);
                                            f8 = Math.min(f8, point3.y);
                                            f7 = Math.max(f7, point3.y);
                                            i6++;
                                        }
                                        rectF.set(f2, f8, f, f7);
                                    }
                                    pointFArr = k0;
                                    i5 = height5;
                                    str = str4;
                                    i4 = width5;
                                } else {
                                    i4 = width5;
                                    i5 = height5;
                                }
                            }
                        }
                        b57 b57Var5 = b57Var2;
                        pointFArr = b57Var5;
                        str = b57Var5;
                    }
                } else {
                    b57Var2 = null;
                    if (this.W != null) {
                        if (bitmap != null) {
                            int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
                            bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                            vp6Var = new xc9(bitmap.getWidth(), bitmap.getHeight(), iArr);
                            i4 = bitmap.getWidth();
                            i5 = bitmap.getHeight();
                        } else {
                            rp8 rp8Var = new rp8(size.getWidth(), size.getHeight(), i, i2, i3, i3);
                            i4 = size.getWidth();
                            i5 = size.getHeight();
                            vp6Var = rp8Var;
                        }
                        on9 n0 = this.W.n0(new vj2(new b57(vp6Var), (byte) 9));
                        ep9[] ep9VarArr = (ep9[]) n0.c;
                        String str5 = (String) n0.b;
                        if (ep9VarArr.length == 0) {
                            pointFArr = null;
                            rectF = null;
                        } else {
                            float f9 = Float.MIN_VALUE;
                            float f10 = Float.MAX_VALUE;
                            for (ep9 ep9Var : ep9VarArr) {
                                float f11 = ep9Var.a;
                                float f12 = ep9Var.b;
                                f2 = Math.min(f2, f11);
                                f = Math.max(f, ep9Var.a);
                                f10 = Math.min(f10, f12);
                                f9 = Math.max(f9, f12);
                            }
                            rectF.set(f2, f10, f, f9);
                            if (ep9VarArr.length == 4) {
                                pointFArr = new PointF[4];
                                for (int i7 = 0; i7 < 4; i7++) {
                                    ep9 ep9Var2 = ep9VarArr[i7];
                                    pointFArr[i7] = new PointF(ep9Var2.a / i4, ep9Var2.b / i5);
                                }
                            } else {
                                pointFArr = null;
                            }
                        }
                        str = str5;
                    } else {
                        i4 = 1;
                        i5 = 1;
                        b57 b57Var52 = b57Var2;
                        pointFArr = b57Var52;
                        str = b57Var52;
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    bm.g3(new ob1(this, (byte) 8));
                    return b57Var2;
                } else if (this.Y == 2 && !str.startsWith("tg://login?token=")) {
                    bm.g3(new ob1(this, (byte) 8));
                    return b57Var2;
                } else {
                    b57 b57Var6 = new b57((byte) 13);
                    if (rectF != null) {
                        float M = bm.M(25.0f);
                        float M2 = bm.M(15.0f);
                        rectF.set(rectF.left - M, rectF.top - M2, rectF.right + M, rectF.bottom + M2);
                        float f13 = i4;
                        float f14 = i5;
                        rectF.set(rectF.left / f13, rectF.top / f14, rectF.right / f13, rectF.bottom / f14);
                    }
                    b57Var6.d = pointFArr;
                    b57Var6.c = rectF;
                    b57Var6.b = str;
                    return b57Var6;
                }
            } catch (Throwable unused) {
                bm.g3(new ob1(this, (byte) 8));
                return b57Var;
            }
        } catch (Throwable unused2) {
            b57Var = b57Var3;
        }
    }

    public final void m0() {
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
                Point f1 = bm.f1();
                b57 l0 = l0(null, 0, 0, 0, fu5.H(null, intent.getData(), f1.x, f1.y, true));
                if (l0 != null) {
                    vb1 vb1Var = this.O;
                    if (vb1Var != null) {
                        vb1Var.x((String) l0.b);
                    }
                    finishFragment();
                }
            } catch (Throwable th) {
                zf4.g(th, true);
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
        zd3 zd3Var = this.a;
        if (zd3Var != null) {
            i48 i48Var = (i48) zd3Var.a;
            if (i48Var.b.remove(zd3Var)) {
                i48Var.a();
            }
            this.a = null;
        }
        jg0 jg0Var = this.X;
        if (jg0Var != null) {
            jg0Var.d();
        }
    }
}
