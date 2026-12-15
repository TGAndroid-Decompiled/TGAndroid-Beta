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
public class zb1 extends e {
    public boolean E;
    public mza F;
    public float G;
    public final PointF[] H;
    public final PointF[] I;
    public final PointF[] J;
    public final PointF[] K;
    public final RectF L;
    public final RectF M;
    public long N;
    public yb1 O;
    public boolean P;
    public long Q;
    public int R;
    public int S;
    public String T;
    public final byte U;
    public boolean V;
    public kx8 W;
    public jg0 X;
    public final byte Y;
    public ValueAnimator Z;
    public v64 a;
    public float a0;
    public xb1 b;
    public float b0;
    public TextView c;
    public mza c0;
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

    public zb1(int i) {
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
        if (g0()) {
            Utilities.e.b(new rb1(this, (byte) 7));
        }
        int o = goa.o();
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

    public static Bitmap f0(Bitmap bitmap) {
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

    public static Bitmap h0(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public static void j0(RectF rectF, PointF[] pointFArr) {
        pointFArr[0].set(rectF.left, rectF.top);
        pointFArr[1].set(rectF.right, rectF.top);
        pointFArr[2].set(rectF.right, rectF.bottom);
        pointFArr[3].set(rectF.left, rectF.bottom);
    }

    public static vb1 k0(Activity activity, int i, yb1 yb1Var) {
        if (activity == null) {
            return null;
        }
        vb1 vb1Var = new vb1(activity, new fr5[]{new ActionBarLayout(activity, false)}, i, yb1Var);
        vb1Var.v0(false);
        bm.l3(vb1Var, false);
        bm.r3(vb1Var, -16777216, false, null);
        vb1Var.v0(false);
        vb1Var.getWindow().addFlags(512);
        vb1Var.show();
        return vb1Var;
    }

    public static PointF[] l0(Point[] pointArr, int i, int i2) {
        PointF[] pointFArr = new PointF[pointArr.length];
        for (int i3 = 0; i3 < pointArr.length; i3++) {
            Point point = pointArr[i3];
            pointFArr[i3] = new PointF(point.x / i, point.y / i2);
        }
        return pointFArr;
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        boolean z = this.E;
        a aVar = this.actionBar;
        byte b = this.Y;
        s28 s28Var = null;
        if (z) {
            aVar.L(-1, false);
            this.actionBar.K(-1, false);
            this.actionBar.setTitleColor(-1);
        } else if (b == 0) {
            ezb.l(aVar, 1, cyb.t6, null);
            ezb.l(this.actionBar, 3, cyb.o8, null);
            ezb.l(this.actionBar, 5, cyb.u8, null);
        } else {
            aVar.L(cyb.v0(null, cyb.t6, false), false);
            this.actionBar.K(cyb.v0(null, cyb.o8, false), false);
            this.actionBar.setTitleColor(cyb.v0(null, cyb.u8, false));
        }
        this.actionBar.setCastShadows(false);
        if (!bm.R1() && !g0()) {
            a aVar2 = this.actionBar;
            if (aVar2.J && aVar2.w == null) {
                View view = new View(aVar2.getContext());
                aVar2.w = view;
                ezb.h(cyb.r8, aVar2.K0, view);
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
        wb1 wb1Var = new wb1(this, context);
        wb1Var.setOnTouchListener(new s8((byte) 20));
        this.fragmentView = wb1Var;
        if (g0()) {
            this.fragmentView.postDelayed(new rb1(this, (byte) 6), 450L);
        } else {
            e0();
        }
        a aVar3 = this.actionBar;
        if (b == 0) {
            int i = cyb.X5;
            ezb.h(i, null, aVar3);
            ezb.h(i, null, this.fragmentView);
        } else {
            aVar3.setBackgroundDrawable(null);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitleColor(-1);
            this.actionBar.L(-1, false);
            this.actionBar.K(587202559, false);
            wb1Var.setBackgroundColor(-16777216);
            wb1Var.addView(this.actionBar);
        }
        if (b == 2 || b == 3) {
            this.actionBar.setTitle(hi6.M0(2131753871, null));
        }
        Paint paint2 = new Paint(1);
        paint2.setPathEffect(vc6.c());
        paint2.setColor(hp2.o(-1, 40));
        xb1 xb1Var = new xb1(context, paint2);
        this.b = xb1Var;
        xb1Var.setGravity(1);
        this.b.setTextSize(1, 24.0f);
        wb1Var.addView(this.b);
        TextView textView = new TextView(context);
        this.c = textView;
        if (b == 3) {
            textView.setTextColor(cyb.v0(null, cyb.x6, false));
        } else {
            ezb.X(textView, cyb.x6, null);
        }
        this.c.setGravity(1);
        this.c.setTextSize(1, 16.0f);
        wb1Var.addView(this.c);
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextColor(-1);
        this.h.setGravity(81);
        this.h.setAlpha(0.0f);
        if (b == 0) {
            this.b.setText(hi6.M0(2131747112, null));
            this.c.setText(hi6.M0(2131747111, null));
            ezb.X(this.b, cyb.A6, null);
            this.h.setTypeface(Typeface.MONOSPACE);
        } else {
            if (b != 1 && b != 3) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hi6.M0(2131753874, null));
                String[] strArr = {hi6.M0(2131753879, null), hi6.M0(2131753869, null)};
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
                    spannableStringBuilder.setSpan(new kic(strArr[i2], 0), i4, indexOf2, 33);
                    spannableStringBuilder.setSpan(new dic(bm.o()), i4, indexOf2, 33);
                    i2++;
                }
                this.b.setLinkTextColor(-1);
                this.b.setTextSize(1, 16.0f);
                this.b.setLineSpacing(bm.M(2.0f), 1.0f);
                this.b.setPadding(0, 0, 0, 0);
                this.b.setText(spannableStringBuilder);
            } else {
                this.b.setText(hi6.M0(2131753871, null));
            }
            this.b.setTextColor(-1);
            if (b == 3) {
                this.c.setTextColor(-1711276033);
            }
            this.h.setTextSize(1, 16.0f);
            this.h.setPadding(bm.M(10.0f), 0, bm.M(10.0f), bm.M(10.0f));
            s28Var = null;
            this.h.setText(hi6.M0(2131753873, null));
            wb1Var.addView(this.h);
            ImageView imageView = new ImageView(context);
            this.w = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.w.setImageResource(2131232655);
            this.w.setBackgroundDrawable(cyb.H(bm.M(60.0f), 587202559));
            wb1Var.addView(this.w);
            this.w.setOnClickListener(new x81(this, (byte) 3));
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            s28Var = ((LaunchActivity) parentActivity).u1;
        }
        if (s28Var != null && this.a == null) {
            v64 v64Var = new v64(s28Var);
            s28Var.b.add(v64Var);
            s28Var.a();
            this.a = v64Var;
        }
        this.fragmentView.setKeepScreenOn(true);
        return this.fragmentView;
    }

    public final void e0() {
        TextView textView;
        if (this.fragmentView != null && CameraView.isCameraAllowed()) {
            CameraController.getInstance().initCamera(null);
            CameraView cameraView = new CameraView(this.fragmentView.getContext(), false);
            this.d = cameraView;
            cameraView.setUseMaxPreview(true);
            this.d.setOptimizeForBarcode(true);
            this.d.setDelegate(new mh0(this, (byte) 27));
            ((ViewGroup) this.fragmentView).addView(this.d, 0, h3f.c(-1.0f, -1));
            if (this.Y == 0 && (textView = this.h) != null) {
                this.d.addView(textView);
            }
        }
    }

    public final boolean g0() {
        byte b = this.Y;
        if (b == 1 || b == 2 || b == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        if (g0()) {
            return arrayList;
        }
        arrayList.add(new gzb(this.b, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.A6));
        arrayList.add(new gzb(this.c, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.x6));
        return arrayList;
    }

    public final void i0(android.graphics.Bitmap r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb1.i0(android.graphics.Bitmap):void");
    }

    public final v37 m0(Size size, int i, int i2, int i3, Bitmap bitmap) {
        v37 v37Var;
        RectF rectF;
        jg0 jg0Var;
        float f;
        float f2;
        int i4;
        v37 v37Var2;
        int i5;
        int i6;
        ep6 ep6Var;
        ?? r5;
        String str;
        lp3 lp3Var;
        v37 v37Var3 = null;
        try {
            rectF = new RectF();
            jg0Var = this.X;
            f = Float.MIN_VALUE;
            f2 = Float.MAX_VALUE;
            i4 = 0;
        } catch (Throwable unused) {
            v37Var = v37Var3;
        }
        try {
            if (jg0Var != null && jg0Var.b.k()) {
                if (bitmap != null) {
                    lp3Var = new lp3((byte) 4);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    lp3Var.d = bitmap;
                    ae0 ae0Var = (ae0) lp3Var.b;
                    ae0Var.a = width;
                    ae0Var.b = height;
                    i5 = bitmap.getWidth();
                    i6 = bitmap.getHeight();
                } else {
                    lp3Var = new lp3((byte) 4);
                    ByteBuffer wrap = ByteBuffer.wrap(null);
                    int width2 = size.getWidth();
                    int height2 = size.getHeight();
                    if (wrap != null) {
                        if (wrap.capacity() >= width2 * height2) {
                            lp3Var.c = wrap;
                            ae0 ae0Var2 = (ae0) lp3Var.b;
                            ae0Var2.a = width2;
                            ae0Var2.b = height2;
                            i5 = size.getWidth();
                            i6 = size.getWidth();
                        } else {
                            throw new IllegalArgumentException("Invalid image data size.");
                        }
                    } else {
                        throw new IllegalArgumentException("Null image data supplied.");
                    }
                }
                SparseArray h = this.X.h(lp3Var);
                if (h.size() > 0) {
                    ig0 ig0Var = (ig0) h.valueAt(0);
                    String str2 = ig0Var.b;
                    Point[] pointArr = ig0Var.e;
                    r5 = l0(pointArr, i5, i6);
                    if (pointArr.length == 0) {
                        rectF = null;
                        v37Var2 = null;
                        str = str2;
                    } else {
                        int length = pointArr.length;
                        float f3 = Float.MIN_VALUE;
                        float f4 = Float.MAX_VALUE;
                        while (i4 < length) {
                            Point point = pointArr[i4];
                            v37 v37Var4 = v37Var3;
                            f2 = Math.min(f2, point.x);
                            f = Math.max(f, point.x);
                            f4 = Math.min(f4, point.y);
                            f3 = Math.max(f3, point.y);
                            i4++;
                            v37Var3 = v37Var4;
                        }
                        v37Var2 = v37Var3;
                        rectF.set(f2, f4, f, f3);
                        str = str2;
                    }
                } else {
                    v37Var2 = null;
                    if (bitmap != null) {
                        Bitmap f0 = f0(bitmap);
                        bitmap.recycle();
                        lp3 lp3Var2 = new lp3((byte) 4);
                        int width3 = f0.getWidth();
                        int height3 = f0.getHeight();
                        lp3Var2.d = f0;
                        ae0 ae0Var3 = (ae0) lp3Var2.b;
                        ae0Var3.a = width3;
                        ae0Var3.b = height3;
                        i5 = f0.getWidth();
                        i6 = f0.getHeight();
                        SparseArray h2 = this.X.h(lp3Var2);
                        if (h2.size() > 0) {
                            ig0 ig0Var2 = (ig0) h2.valueAt(0);
                            String str3 = ig0Var2.b;
                            Point[] pointArr2 = ig0Var2.e;
                            r5 = l0(pointArr2, i5, i6);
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
                            Bitmap h0 = h0(f0);
                            f0.recycle();
                            lp3 lp3Var3 = new lp3((byte) 4);
                            int width4 = h0.getWidth();
                            int height4 = h0.getHeight();
                            lp3Var3.d = h0;
                            ae0 ae0Var4 = (ae0) lp3Var3.b;
                            ae0Var4.a = width4;
                            ae0Var4.b = height4;
                            int width5 = f0.getWidth();
                            int height5 = f0.getHeight();
                            SparseArray h3 = this.X.h(lp3Var3);
                            if (h3.size() > 0) {
                                ig0 ig0Var3 = (ig0) h3.valueAt(0);
                                String str4 = ig0Var3.b;
                                Point[] pointArr3 = ig0Var3.e;
                                r5 = l0(pointArr3, width5, height5);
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
                    v37 v37Var5 = v37Var2;
                    r5 = v37Var5;
                    str = v37Var5;
                }
            } else {
                v37Var2 = null;
                if (this.W != null) {
                    if (bitmap != null) {
                        int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
                        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                        ep6Var = new za9(bitmap.getWidth(), bitmap.getHeight(), iArr);
                        int width6 = bitmap.getWidth();
                        i6 = bitmap.getHeight();
                        i5 = width6;
                    } else {
                        yn8 yn8Var = new yn8(size.getWidth(), size.getHeight(), i, i2, i3, i3);
                        i5 = size.getWidth();
                        i6 = size.getHeight();
                        ep6Var = yn8Var;
                    }
                    bn9 c = this.W.c(new vj2(new v37(ep6Var), (byte) 9));
                    fn9[] fn9VarArr = (fn9[]) c.c;
                    String str5 = (String) c.b;
                    if (fn9VarArr.length == 0) {
                        r5 = null;
                        rectF = null;
                    } else {
                        float f9 = Float.MIN_VALUE;
                        float f10 = Float.MAX_VALUE;
                        for (fn9 fn9Var : fn9VarArr) {
                            float f11 = fn9Var.a;
                            float f12 = fn9Var.b;
                            f2 = Math.min(f2, f11);
                            f = Math.max(f, fn9Var.a);
                            f10 = Math.min(f10, f12);
                            f9 = Math.max(f9, f12);
                        }
                        rectF.set(f2, f10, f, f9);
                        if (fn9VarArr.length == 4) {
                            r5 = new PointF[4];
                            for (int i7 = 0; i7 < 4; i7++) {
                                fn9 fn9Var2 = fn9VarArr[i7];
                                r5[i7] = new PointF(fn9Var2.a / i5, fn9Var2.b / i6);
                            }
                        } else {
                            r5 = null;
                        }
                    }
                    str = str5;
                } else {
                    i5 = 1;
                    i6 = 1;
                    v37 v37Var52 = v37Var2;
                    r5 = v37Var52;
                    str = v37Var52;
                }
            }
            if (TextUtils.isEmpty(str)) {
                bm.f3(new rb1(this, (byte) 8));
                return v37Var2;
            } else if (this.Y == 2 && !str.startsWith("tg://login?token=")) {
                bm.f3(new rb1(this, (byte) 8));
                return v37Var2;
            } else {
                v37 v37Var6 = new v37((byte) 13);
                if (rectF != null) {
                    float M = bm.M(25.0f);
                    float M2 = bm.M(15.0f);
                    rectF.set(rectF.left - M, rectF.top - M2, rectF.right + M, rectF.bottom + M2);
                    float f13 = i5;
                    float f14 = i6;
                    rectF.set(rectF.left / f13, rectF.top / f14, rectF.right / f13, rectF.bottom / f14);
                }
                v37Var6.d = r5;
                v37Var6.c = rectF;
                v37Var6.b = str;
                return v37Var6;
            }
        } catch (Throwable unused2) {
            bm.f3(new rb1(this, (byte) 8));
            return v37Var;
        }
    }

    public final void n0() {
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
                Point e1 = bm.e1();
                v37 m0 = m0(null, 0, 0, 0, rt5.H(null, intent.getData(), e1.x, e1.y, true));
                if (m0 != null) {
                    yb1 yb1Var = this.O;
                    if (yb1Var != null) {
                        yb1Var.I((String) m0.b);
                    }
                    finishFragment();
                }
            } catch (Throwable th) {
                bg4.g(th, true);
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
        v64 v64Var = this.a;
        if (v64Var != null) {
            s28 s28Var = (s28) v64Var.a;
            if (s28Var.b.remove(v64Var)) {
                s28Var.a();
            }
            this.a = null;
        }
        jg0 jg0Var = this.X;
        if (jg0Var != null) {
            jg0Var.d();
        }
    }
}
