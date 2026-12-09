package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wbb extends FrameLayout implements zu7 {
    public volatile boolean E;
    public tbb F;
    public float G;
    public boolean H;
    public tbb[] I;
    public volatile Bitmap J;
    public int K;
    public Bitmap L;
    public boolean M;
    public final TextView N;
    public ValueAnimator O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public vvb T;
    public int U;
    public int V;
    public boolean W;
    public int a;
    public ubb a0;
    public final gn b;
    public final iwb b0;
    public final gn c;
    public gbb c0;
    public final Paint d;
    public String d0;
    public final Paint e;
    public ps3 e0;
    public final Paint f;
    public final Matrix f0;
    public float g0;
    public final Paint h;
    public float h0;
    public final b58 i0;
    public boolean j0;
    public final Matrix k0;
    private Path l0;
    private Path m0;
    public final PathMeasure n;
    public final RectF n0;
    public float o0;
    public float p0;
    public final ArrayList q0;
    private final Path r;
    public final Rect r0;
    private final Path s;
    private final Path w;
    private final Path x;
    public volatile boolean y;

    public wbb(ContextThemeWrapper contextThemeWrapper, iwb iwbVar) {
        super(contextThemeWrapper);
        this.a = -1;
        t63 t63Var = t63.h;
        this.b = new gn(0.0f, (View) null, 0L, 420L, t63Var);
        this.c = new gn(0.0f, (View) null, 0L, 420L, t63Var);
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        Paint paint4 = new Paint(1);
        this.h = paint4;
        this.n = new PathMeasure();
        this.r = new Path();
        this.s = new Path();
        this.w = new Path();
        this.x = new Path();
        this.G = 2.0f;
        this.f0 = new Matrix();
        this.k0 = new Matrix();
        this.n0 = new RectF();
        this.q0 = new ArrayList();
        this.r0 = new Rect();
        this.b0 = iwbVar;
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(bm.M(2.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setPathEffect(new DashPathEffect(new float[]{bm.M(5.0f), bm.M(10.0f)}, 0.5f));
        paint.setShadowLayer(bm.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint.setAlpha(140);
        TextView textView = new TextView(contextThemeWrapper);
        this.N = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setAlpha(0.0f);
        textView.setScaleX(0.3f);
        textView.setScaleY(0.3f);
        addView(textView, k1f.e(-2, -2, 17));
        paint3.setColor(-1);
        paint3.setStrokeWidth(bm.M(3.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setPathEffect(new CornerPathEffect(bm.M(20.0f)));
        BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
        paint3.setMaskFilter(new BlurMaskFilter(bm.M(4.0f), blur));
        paint4.setColor(-1);
        paint4.setStrokeWidth(bm.M(3.0f));
        paint4.setStyle(style);
        paint4.setStrokeCap(cap);
        paint4.setPathEffect(new CornerPathEffect(bm.M(20.0f)));
        paint4.setMaskFilter(new BlurMaskFilter(bm.M(4.0f), blur));
        paint2.setColor(1711276032);
        setLayerType(2, null);
        b58 b58Var = new b58(contextThemeWrapper);
        this.i0 = b58Var;
        b58Var.setAlpha(0.0f);
        b58Var.setTranslationX(-bm.M(18.0f));
        b58Var.b(0.33f, 10.0f);
        b58Var.setBrushWeight(this.G);
        b58Var.setValueOverride(new dk9(this, (byte) 11));
        b58Var.setTranslationX(-bm.M(18.0f));
        b58Var.setAlpha(0.0f);
        addView(b58Var, k1f.c(-1.0f, -1));
    }

    public static void d(tbb tbbVar, int i, int i2) {
        float f;
        boolean z;
        Bitmap bitmap;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        float f2;
        boolean z7;
        boolean z8;
        boolean z9;
        int width = tbbVar.e().getWidth();
        int height = tbbVar.e().getHeight();
        float max = Math.max(width, height);
        if (bna.o() == 2) {
            f = 512.0f;
        } else {
            f = 384.0f;
        }
        float f3 = max / f;
        if ((tbbVar.c / 90) % 2 != 0) {
            width = tbbVar.e().getHeight();
            height = tbbVar.e().getWidth();
        }
        float f4 = width;
        float f5 = height;
        Bitmap createBitmap = Bitmap.createBitmap((int) (f4 / f3), (int) (f5 / f3), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        float f6 = 2.0f;
        if (tbbVar.c != 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(tbbVar.c, tbbVar.e().getWidth() / 2.0f, tbbVar.d.getHeight() / 2.0f);
            if ((tbbVar.c / 90) % 2 != 0) {
                float height2 = (tbbVar.e().getHeight() - tbbVar.e().getWidth()) / 2.0f;
                matrix.postTranslate(height2, -height2);
            }
            matrix.postScale(rectF.width() / f4, rectF.height() / f5);
            canvas.drawBitmap(tbbVar.e(), matrix, new Paint(3));
        } else {
            canvas.drawBitmap(tbbVar.e(), (Rect) null, rectF, new Paint(3));
        }
        int height3 = createBitmap.getHeight() * createBitmap.getWidth();
        int[] iArr = new int[height3];
        createBitmap.getPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), createBitmap.getHeight());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f7 = i;
        float f8 = i2;
        float min = Math.min(f7 / createBitmap.getWidth(), f8 / createBitmap.getHeight());
        sbb sbbVar = null;
        sbb sbbVar2 = null;
        int i3 = 0;
        while (true) {
            boolean z10 = true;
            if (i3 >= height3) {
                break;
            }
            int width2 = i3 / createBitmap.getWidth();
            float f9 = f6;
            int width3 = i3 - (createBitmap.getWidth() * width2);
            int i4 = iArr[i3];
            if (i4 != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (i4 == 0) {
                int i5 = i3 - 1;
                if (i5 >= 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                f2 = f4;
                int i6 = i3 + 1;
                if (i6 < height3) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z8 && iArr[i5] != 0) {
                    sbbVar2 = new sbb(min, width3, width2);
                }
                if (sbbVar == null && z9 && iArr[i6] != 0) {
                    sbbVar = new sbb(min, width3, width2);
                }
            } else {
                f2 = f4;
            }
            if (width3 == createBitmap.getWidth() - 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (width3 != 0) {
                z10 = false;
            }
            if (z7) {
                if (z6) {
                    sbbVar2 = new sbb(min, width3, width2);
                }
                if (sbbVar != null) {
                    arrayList.add(sbbVar);
                }
                if (sbbVar2 != null) {
                    arrayList2.add(sbbVar2);
                }
                sbbVar = null;
                sbbVar2 = null;
            }
            if (z10 && z6) {
                sbbVar = new sbb(min, width3, width2);
            }
            i3++;
            f6 = f9;
            f4 = f2;
        }
        float f10 = f4;
        float f11 = f6;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        sbb sbbVar3 = null;
        sbb sbbVar4 = null;
        int i7 = 0;
        while (i7 < height3) {
            int height4 = i7 / createBitmap.getHeight();
            float f12 = f5;
            int height5 = i7 - (createBitmap.getHeight() * height4);
            if (iArr[(createBitmap.getWidth() * height5) + height4] != 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                int width4 = (createBitmap.getWidth() * (height5 - 1)) + height4;
                bitmap = createBitmap;
                int width5 = (createBitmap.getWidth() * (height5 + 1)) + height4;
                if (width4 >= 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (width5 < height3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z4 && iArr[width4] != 0) {
                    sbbVar4 = new sbb(min, height4, height5);
                }
                if (sbbVar3 == null && z5 && iArr[width5] != 0) {
                    sbbVar3 = new sbb(min, height4, height5);
                }
            } else {
                bitmap = createBitmap;
            }
            if (height5 == bitmap.getHeight() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (height5 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z2) {
                if (z) {
                    sbbVar4 = new sbb(min, height4, height5);
                }
                if (sbbVar3 != null) {
                    arrayList3.add(sbbVar3);
                }
                if (sbbVar4 != null) {
                    arrayList4.add(sbbVar4);
                }
                sbbVar3 = null;
                sbbVar4 = null;
            }
            if (z3 && z) {
                sbbVar3 = new sbb(min, height4, height5);
            }
            i7++;
            f5 = f12;
            createBitmap = bitmap;
        }
        float f13 = f5;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Collections.reverse(arrayList2);
        Collections.reverse(arrayList3);
        linkedHashSet2.addAll(arrayList);
        linkedHashSet2.addAll(arrayList2);
        linkedHashSet.addAll(arrayList4);
        linkedHashSet.addAll(arrayList3);
        List k = k(new ArrayList(linkedHashSet));
        List k2 = k(new ArrayList(linkedHashSet2));
        Path path = new Path();
        int i8 = 0;
        while (true) {
            ArrayList arrayList5 = (ArrayList) k2;
            if (i8 >= arrayList5.size()) {
                break;
            }
            sbb sbbVar5 = (sbb) arrayList5.get(i8);
            if (path.isEmpty()) {
                path.moveTo(((Point) sbbVar5).x, ((Point) sbbVar5).y);
            } else {
                path.lineTo(((Point) sbbVar5).x, ((Point) sbbVar5).y);
            }
            i8 += 2;
        }
        Path path2 = new Path();
        int i9 = 0;
        while (true) {
            ArrayList arrayList6 = (ArrayList) k;
            if (i9 < arrayList6.size()) {
                sbb sbbVar6 = (sbb) arrayList6.get(i9);
                if (path2.isEmpty()) {
                    path2.moveTo(((Point) sbbVar6).x, ((Point) sbbVar6).y);
                } else {
                    path2.lineTo(((Point) sbbVar6).x, ((Point) sbbVar6).y);
                }
                i9 += 2;
            } else {
                tbb.a(tbbVar).reset();
                tbb.a(tbbVar).op(path, path2, Path.Op.INTERSECT);
                float min2 = Math.min(f7 / f10, f8 / f13);
                tbbVar.j = f10 * min2;
                tbbVar.k = f13 * min2;
                tbb.a(tbbVar).offset((-tbbVar.j) / f11, (-tbbVar.k) / f11);
                tbbVar.f();
                return;
            }
        }
    }

    public static List k(ArrayList arrayList) {
        if (arrayList.size() < 3) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add((sbb) arrayList.get(0));
        int i = 1;
        while (i < arrayList.size() - 1) {
            sbb sbbVar = (sbb) arrayList.get(i - 1);
            sbb sbbVar2 = (sbb) arrayList.get(i);
            i++;
            sbb sbbVar3 = (sbb) arrayList.get(i);
            int i2 = ((Point) sbbVar2).x;
            int i3 = ((Point) sbbVar).x;
            int i4 = ((Point) sbbVar3).y;
            int i5 = ((Point) sbbVar).y;
            if (Math.abs((((i4 - i5) * (i2 - i3)) - ((((Point) sbbVar3).x - i3) * (((Point) sbbVar2).y - i5))) - (-1.0f)) >= 0.15f) {
                arrayList2.add(sbbVar2);
            }
        }
        arrayList2.add((sbb) k10.g(1, arrayList));
        return arrayList2;
    }

    public final void b() {
        final ubb ubbVar = this.a0;
        if (ubbVar != null) {
            final int i = njc.t0;
            ubbVar.o = true;
            if (ubbVar.m != null) {
                i();
                ubbVar.m.a(ubbVar.b, ubbVar.e.document);
                bm.g3(new mta((byte) 6), 250L);
            } else if (ubbVar.k != null) {
                TLRPC.TL_stickers_replaceSticker tL_stickers_replaceSticker = new TLRPC.TL_stickers_replaceSticker();
                tL_stickers_replaceSticker.sticker = dy6.c0(ubbVar.k, ubbVar.c).document;
                tL_stickers_replaceSticker.new_sticker = ubbVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_replaceSticker, new RequestDelegate(this) {
                    public final wbb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final wbb wbbVar = this.b;
                                final int i2 = i;
                                final ubb ubbVar2 = ubbVar;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final ubb ubbVar3 = ubbVar2;
                                        int i3 = i2;
                                        final wbb wbbVar2 = wbbVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    dy6.d0(i3).M1(tL_messages_stickerSet, true);
                                                    if (!dy6.d0(i3).D0(tL_messages_stickerSet.set.id, true)) {
                                                        dy6.d0(i3).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ps3 ps3Var = wbbVar2.e0;
                                                    if (ps3Var != null) {
                                                        ps3Var.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar4 = ubbVar3;
                                                            TLObject tLObject3 = tLObject2;
                                                            wbb wbbVar3 = wbbVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar4.f.document;
                                                                    String str = ubbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject3, document, str, bool);
                                                                    wbbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject3, ubbVar4.f.document, ubbVar4.l, Boolean.TRUE);
                                                                    wbbVar3.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar4.f.document;
                                                                    String str2 = ubbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject3, document2, str2, bool2);
                                                                    wbbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    wbbVar2.n(tL_error2);
                                                    wbbVar2.i();
                                                }
                                                xx1 xx1Var = ubbVar3.n;
                                                if (xx1Var != null) {
                                                    xx1Var.a(Boolean.valueOf(z));
                                                    ubbVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    dy6.d0(i3).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    dy6.d0(i3).i2(null, tLObject3, 2, null, false, false);
                                                    ps3 ps3Var2 = wbbVar2.e0;
                                                    if (ps3Var2 != null) {
                                                        ps3Var2.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar4 = ubbVar3;
                                                            TLObject tLObject32 = tLObject3;
                                                            wbb wbbVar3 = wbbVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar4.f.document;
                                                                    String str = ubbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar4.f.document, ubbVar4.l, Boolean.TRUE);
                                                                    wbbVar3.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar4.f.document;
                                                                    String str2 = ubbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    wbbVar2.n(tL_error2);
                                                    wbbVar2.i();
                                                }
                                                xx1 xx1Var2 = ubbVar3.n;
                                                if (xx1Var2 != null) {
                                                    xx1Var2.a(Boolean.valueOf(z));
                                                    ubbVar3.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    dy6.d0(i3).M1(tL_messages_stickerSet2, true);
                                                    if (!dy6.d0(i3).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        dy6.d0(i3).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ps3 ps3Var3 = wbbVar2.e0;
                                                    if (ps3Var3 != null) {
                                                        ps3Var3.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar4 = ubbVar3;
                                                            TLObject tLObject32 = tLObject4;
                                                            wbb wbbVar3 = wbbVar2;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar4.f.document;
                                                                    String str = ubbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar4.f.document, ubbVar4.l, Boolean.TRUE);
                                                                    wbbVar3.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar4.f.document;
                                                                    String str2 = ubbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    wbbVar2.n(tL_error2);
                                                    wbbVar2.i();
                                                }
                                                xx1 xx1Var3 = ubbVar3.n;
                                                if (xx1Var3 != null) {
                                                    xx1Var3.a(Boolean.valueOf(z));
                                                    ubbVar3.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final wbb wbbVar2 = this.b;
                                final int i3 = i;
                                final ubb ubbVar3 = ubbVar;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final ubb ubbVar32 = ubbVar3;
                                        int i32 = i3;
                                        final wbb wbbVar22 = wbbVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    dy6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!dy6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        dy6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ps3 ps3Var = wbbVar22.e0;
                                                    if (ps3Var != null) {
                                                        ps3Var.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar4 = ubbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            wbb wbbVar3 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar4.f.document;
                                                                    String str = ubbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar4.f.document, ubbVar4.l, Boolean.TRUE);
                                                                    wbbVar3.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar4.f.document;
                                                                    String str2 = ubbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var = ubbVar32.n;
                                                if (xx1Var != null) {
                                                    xx1Var.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    dy6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    dy6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ps3 ps3Var2 = wbbVar22.e0;
                                                    if (ps3Var2 != null) {
                                                        ps3Var2.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar4 = ubbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            wbb wbbVar3 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar4.f.document;
                                                                    String str = ubbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar4.f.document, ubbVar4.l, Boolean.TRUE);
                                                                    wbbVar3.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar4.f.document;
                                                                    String str2 = ubbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var2 = ubbVar32.n;
                                                if (xx1Var2 != null) {
                                                    xx1Var2.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    dy6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!dy6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        dy6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ps3 ps3Var3 = wbbVar22.e0;
                                                    if (ps3Var3 != null) {
                                                        ps3Var3.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar4 = ubbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            wbb wbbVar3 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar4.f.document;
                                                                    String str = ubbVar4.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar3.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar4.f.document, ubbVar4.l, Boolean.TRUE);
                                                                    wbbVar3.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar4.f.document;
                                                                    String str2 = ubbVar4.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar3.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var3 = ubbVar32.n;
                                                if (xx1Var3 != null) {
                                                    xx1Var3.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final wbb wbbVar3 = this.b;
                                final int i4 = i;
                                final ubb ubbVar4 = ubbVar;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final ubb ubbVar32 = ubbVar4;
                                        int i32 = i4;
                                        final wbb wbbVar22 = wbbVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    dy6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!dy6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        dy6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ps3 ps3Var = wbbVar22.e0;
                                                    if (ps3Var != null) {
                                                        ps3Var.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var = ubbVar32.n;
                                                if (xx1Var != null) {
                                                    xx1Var.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    dy6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    dy6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ps3 ps3Var2 = wbbVar22.e0;
                                                    if (ps3Var2 != null) {
                                                        ps3Var2.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var2 = ubbVar32.n;
                                                if (xx1Var2 != null) {
                                                    xx1Var2.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    dy6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!dy6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        dy6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ps3 ps3Var3 = wbbVar22.e0;
                                                    if (ps3Var3 != null) {
                                                        ps3Var3.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var3 = ubbVar32.n;
                                                if (xx1Var3 != null) {
                                                    xx1Var3.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            } else if (ubbVar.d != null) {
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = new TLRPC.TL_stickers_createStickerSet();
                tL_stickers_createStickerSet.user_id = new TLRPC.TL_inputUserSelf();
                tL_stickers_createStickerSet.title = ubbVar.d.toString();
                tL_stickers_createStickerSet.short_name = "";
                tL_stickers_createStickerSet.stickers.add(ubbVar.e);
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_createStickerSet, new RequestDelegate(this) {
                    public final wbb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final wbb wbbVar = this.b;
                                final int i2 = i;
                                final ubb ubbVar2 = ubbVar;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final ubb ubbVar32 = ubbVar2;
                                        int i32 = i2;
                                        final wbb wbbVar22 = wbbVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    dy6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!dy6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        dy6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ps3 ps3Var = wbbVar22.e0;
                                                    if (ps3Var != null) {
                                                        ps3Var.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var = ubbVar32.n;
                                                if (xx1Var != null) {
                                                    xx1Var.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    dy6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    dy6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ps3 ps3Var2 = wbbVar22.e0;
                                                    if (ps3Var2 != null) {
                                                        ps3Var2.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var2 = ubbVar32.n;
                                                if (xx1Var2 != null) {
                                                    xx1Var2.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    dy6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!dy6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        dy6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ps3 ps3Var3 = wbbVar22.e0;
                                                    if (ps3Var3 != null) {
                                                        ps3Var3.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var3 = ubbVar32.n;
                                                if (xx1Var3 != null) {
                                                    xx1Var3.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final wbb wbbVar2 = this.b;
                                final int i3 = i;
                                final ubb ubbVar3 = ubbVar;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final ubb ubbVar32 = ubbVar3;
                                        int i32 = i3;
                                        final wbb wbbVar22 = wbbVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    dy6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!dy6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        dy6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ps3 ps3Var = wbbVar22.e0;
                                                    if (ps3Var != null) {
                                                        ps3Var.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var = ubbVar32.n;
                                                if (xx1Var != null) {
                                                    xx1Var.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    dy6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    dy6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ps3 ps3Var2 = wbbVar22.e0;
                                                    if (ps3Var2 != null) {
                                                        ps3Var2.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var2 = ubbVar32.n;
                                                if (xx1Var2 != null) {
                                                    xx1Var2.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    dy6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!dy6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        dy6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ps3 ps3Var3 = wbbVar22.e0;
                                                    if (ps3Var3 != null) {
                                                        ps3Var3.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var3 = ubbVar32.n;
                                                if (xx1Var3 != null) {
                                                    xx1Var3.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final wbb wbbVar3 = this.b;
                                final int i4 = i;
                                final ubb ubbVar4 = ubbVar;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final ubb ubbVar32 = ubbVar4;
                                        int i32 = i4;
                                        final wbb wbbVar22 = wbbVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    dy6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!dy6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        dy6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ps3 ps3Var = wbbVar22.e0;
                                                    if (ps3Var != null) {
                                                        ps3Var.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var = ubbVar32.n;
                                                if (xx1Var != null) {
                                                    xx1Var.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    dy6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    dy6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ps3 ps3Var2 = wbbVar22.e0;
                                                    if (ps3Var2 != null) {
                                                        ps3Var2.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var2 = ubbVar32.n;
                                                if (xx1Var2 != null) {
                                                    xx1Var2.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    dy6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!dy6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        dy6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ps3 ps3Var3 = wbbVar22.e0;
                                                    if (ps3Var3 != null) {
                                                        ps3Var3.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var3 = ubbVar32.n;
                                                if (xx1Var3 != null) {
                                                    xx1Var3.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            } else if (ubbVar.h) {
                i();
                dv7.f(i).m(dv7.v3, Boolean.FALSE);
                bm.g3(new n7b(ubbVar, (byte) 5), 350L);
                xx1 xx1Var = ubbVar.n;
                if (xx1Var != null) {
                    xx1Var.a(Boolean.TRUE);
                }
            } else if (ubbVar.i != 0) {
                qfa.B(i).t0(ubbVar.f.document, null, ubbVar.i, null, null, null, null, null, true, 0, 0, false, null, null, 0L, 0L, null);
                ps3 ps3Var = this.e0;
                if (ps3Var != null) {
                    ps3Var.setProgress(1.0f);
                }
                bm.g3(new xh7(this, i, (byte) 25), 450L);
                xx1 xx1Var2 = ubbVar.n;
                if (xx1Var2 != null) {
                    xx1Var2.a(Boolean.TRUE);
                    ubbVar.n = null;
                }
            } else if (ubbVar.j != null) {
                TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
                tL_stickers_addStickerToSet.stickerset = dy6.b0(ubbVar.j);
                tL_stickers_addStickerToSet.sticker = ubbVar.e;
                ConnectionsManager.getInstance(i).sendRequest(tL_stickers_addStickerToSet, new RequestDelegate(this) {
                    public final wbb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (r4) {
                            case 0:
                                final wbb wbbVar = this.b;
                                final int i2 = i;
                                final ubb ubbVar2 = ubbVar;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final ubb ubbVar32 = ubbVar2;
                                        int i32 = i2;
                                        final wbb wbbVar22 = wbbVar;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    dy6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!dy6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        dy6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ps3 ps3Var2 = wbbVar22.e0;
                                                    if (ps3Var2 != null) {
                                                        ps3Var2.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var3 = ubbVar32.n;
                                                if (xx1Var3 != null) {
                                                    xx1Var3.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    dy6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    dy6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ps3 ps3Var22 = wbbVar22.e0;
                                                    if (ps3Var22 != null) {
                                                        ps3Var22.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var22 = ubbVar32.n;
                                                if (xx1Var22 != null) {
                                                    xx1Var22.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    dy6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!dy6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        dy6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ps3 ps3Var3 = wbbVar22.e0;
                                                    if (ps3Var3 != null) {
                                                        ps3Var3.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var32 = ubbVar32.n;
                                                if (xx1Var32 != null) {
                                                    xx1Var32.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            case 1:
                                final wbb wbbVar2 = this.b;
                                final int i3 = i;
                                final ubb ubbVar3 = ubbVar;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final ubb ubbVar32 = ubbVar3;
                                        int i32 = i3;
                                        final wbb wbbVar22 = wbbVar2;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    dy6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!dy6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        dy6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ps3 ps3Var2 = wbbVar22.e0;
                                                    if (ps3Var2 != null) {
                                                        ps3Var2.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var3 = ubbVar32.n;
                                                if (xx1Var3 != null) {
                                                    xx1Var3.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    dy6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    dy6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ps3 ps3Var22 = wbbVar22.e0;
                                                    if (ps3Var22 != null) {
                                                        ps3Var22.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var22 = ubbVar32.n;
                                                if (xx1Var22 != null) {
                                                    xx1Var22.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    dy6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!dy6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        dy6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ps3 ps3Var3 = wbbVar22.e0;
                                                    if (ps3Var3 != null) {
                                                        ps3Var3.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var32 = ubbVar32.n;
                                                if (xx1Var32 != null) {
                                                    xx1Var32.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                            default:
                                final wbb wbbVar3 = this.b;
                                final int i4 = i;
                                final ubb ubbVar4 = ubbVar;
                                bm.f3(new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b = r6;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        final ubb ubbVar32 = ubbVar4;
                                        int i32 = i4;
                                        final wbb wbbVar22 = wbbVar3;
                                        boolean z = false;
                                        switch (b) {
                                            case 0:
                                                final TLObject tLObject2 = tLObject;
                                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                                    dy6.d0(i32).M1(tL_messages_stickerSet, true);
                                                    if (!dy6.d0(i32).D0(tL_messages_stickerSet.set.id, true)) {
                                                        dy6.d0(i32).i2(null, tLObject2, 2, null, false, false);
                                                    }
                                                    ps3 ps3Var2 = wbbVar22.e0;
                                                    if (ps3Var2 != null) {
                                                        ps3Var2.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject2;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var3 = ubbVar32.n;
                                                if (xx1Var3 != null) {
                                                    xx1Var3.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            case 1:
                                                final TLObject tLObject3 = tLObject;
                                                if (tLObject3 instanceof TLRPC.TL_messages_stickerSet) {
                                                    dy6.d0(i32).M1((TLRPC.TL_messages_stickerSet) tLObject3, true);
                                                    dy6.d0(i32).i2(null, tLObject3, 2, null, false, false);
                                                    ps3 ps3Var22 = wbbVar22.e0;
                                                    if (ps3Var22 != null) {
                                                        ps3Var22.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject3;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 250L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var22 = ubbVar32.n;
                                                if (xx1Var22 != null) {
                                                    xx1Var22.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                            default:
                                                final TLObject tLObject4 = tLObject;
                                                if (tLObject4 instanceof TLRPC.TL_messages_stickerSet) {
                                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject4;
                                                    dy6.d0(i32).M1(tL_messages_stickerSet2, true);
                                                    if (!dy6.d0(i32).D0(tL_messages_stickerSet2.set.id, true)) {
                                                        dy6.d0(i32).i2(null, tLObject4, 2, null, false, false);
                                                    }
                                                    ps3 ps3Var3 = wbbVar22.e0;
                                                    if (ps3Var3 != null) {
                                                        ps3Var3.setProgress(1.0f);
                                                    }
                                                    bm.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b2 = r4;
                                                            ubb ubbVar42 = ubbVar32;
                                                            TLObject tLObject32 = tLObject4;
                                                            wbb wbbVar32 = wbbVar22;
                                                            switch (b2) {
                                                                case 0:
                                                                    dv7 f = dv7.f(njc.t0);
                                                                    TLRPC.Document document = ubbVar42.f.document;
                                                                    String str = ubbVar42.l;
                                                                    Boolean bool = Boolean.FALSE;
                                                                    f.m(219, bool, tLObject32, document, str, bool);
                                                                    wbbVar32.i();
                                                                    return;
                                                                case 1:
                                                                    dv7.f(njc.t0).m(219, Boolean.FALSE, tLObject32, ubbVar42.f.document, ubbVar42.l, Boolean.TRUE);
                                                                    wbbVar32.i();
                                                                    return;
                                                                default:
                                                                    dv7 f2 = dv7.f(njc.t0);
                                                                    TLRPC.Document document2 = ubbVar42.f.document;
                                                                    String str2 = ubbVar42.l;
                                                                    Boolean bool2 = Boolean.FALSE;
                                                                    f2.m(219, bool2, tLObject32, document2, str2, bool2);
                                                                    wbbVar32.i();
                                                                    return;
                                                            }
                                                        }
                                                    }, 450L);
                                                    z = true;
                                                } else {
                                                    wbbVar22.n(tL_error2);
                                                    wbbVar22.i();
                                                }
                                                xx1 xx1Var32 = ubbVar32.n;
                                                if (xx1Var32 != null) {
                                                    xx1Var32.a(Boolean.valueOf(z));
                                                    ubbVar32.n = null;
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                return;
                        }
                    }
                });
            }
        }
    }

    public final void c() {
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.O = null;
        }
        this.J = null;
        if (this.I != null) {
            int i = 0;
            while (true) {
                tbb[] tbbVarArr = this.I;
                if (i >= tbbVarArr.length) {
                    break;
                }
                tbb tbbVar = tbbVarArr[i];
                if (tbbVar != null) {
                    tbbVar.h();
                }
                i++;
            }
            this.I = null;
        }
        this.E = false;
        this.y = false;
        this.M = false;
        this.N.setAlpha(0.0f);
        this.N.setScaleX(0.3f);
        this.N.setScaleY(0.3f);
        ubb ubbVar = this.a0;
        if (ubbVar != null) {
            if (!ubbVar.o) {
                ubbVar.a();
            }
            this.a0 = null;
        }
        i();
        this.W = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ubb ubbVar;
        if (i == dv7.W1) {
            String str = (String) objArr[0];
            TLRPC.InputFile inputFile = (TLRPC.InputFile) objArr[1];
            ubb ubbVar2 = this.a0;
            if (ubbVar2 != null && str.equalsIgnoreCase(ubbVar2.b)) {
                ubb ubbVar3 = this.a0;
                ubbVar3.g = inputFile;
                TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                tL_messages_uploadMedia.peer = new TLRPC.TL_inputPeerSelf();
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = ubbVar3.g;
                if (ubbVar3.s != null) {
                    tL_inputMediaUploadedDocument.mime_type = "video/webm";
                } else {
                    tL_inputMediaUploadedDocument.mime_type = "image/webp";
                }
                TLRPC.TL_documentAttributeSticker tL_documentAttributeSticker = new TLRPC.TL_documentAttributeSticker();
                tL_documentAttributeSticker.alt = ubbVar3.c;
                tL_documentAttributeSticker.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                tL_messages_uploadMedia.media.attributes.add(tL_documentAttributeSticker);
                ConnectionsManager.getInstance(njc.t0).sendRequest(tL_messages_uploadMedia, new u0b(this, ubbVar3, (byte) 5), 2);
            }
        } else if (i == dv7.Y1) {
            String str2 = (String) objArr[0];
            ubb ubbVar4 = this.a0;
            if (ubbVar4 != null && str2.equalsIgnoreCase(ubbVar4.b)) {
                long longValue = ((Long) objArr[1]).longValue();
                long longValue2 = ((Long) objArr[2]).longValue();
                if (longValue2 > 0) {
                    ubb ubbVar5 = this.a0;
                    ubbVar5.u = Utilities.i(((float) longValue) / ((float) longValue2), 1.0f, ubbVar5.u);
                    ps3 ps3Var = this.e0;
                    if (ps3Var != null) {
                        ps3Var.setProgress(this.a0.b());
                    }
                }
            }
        } else if (i == dv7.X1) {
            String str3 = (String) objArr[0];
            ubb ubbVar6 = this.a0;
            if (ubbVar6 != null && str3.equalsIgnoreCase(ubbVar6.b)) {
                i();
            }
        } else if (i == dv7.c2) {
            ubb ubbVar7 = this.a0;
            if (ubbVar7 != null && objArr[0] == ubbVar7.r) {
                hf4.H(njc.t0).j0(false, 67108864, this.a0.b, true);
            }
        } else if (i == dv7.d2) {
            ubb ubbVar8 = this.a0;
            if (ubbVar8 != null && objArr[0] == ubbVar8.r) {
                String str4 = (String) objArr[1];
                long longValue3 = ((Long) objArr[2]).longValue();
                long longValue4 = ((Long) objArr[3]).longValue();
                Float f = (Float) objArr[4];
                float floatValue = f.floatValue();
                this.a0.r.r0.X = true;
                hf4.H(this.a).o(str4, false, Math.max(1L, longValue3), longValue4, f);
                ubb ubbVar9 = this.a0;
                ubbVar9.t = Math.max(ubbVar9.t, floatValue);
                ps3 ps3Var2 = this.e0;
                if (ps3Var2 != null) {
                    ps3Var2.setProgress(this.a0.b());
                }
            }
        } else if (i == dv7.e2 && (ubbVar = this.a0) != null && objArr[0] == ubbVar.r) {
            i();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.drawPath(this.w, this.e);
        canvas.drawPath(this.x, this.d);
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wbb.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final Bitmap e(int i, int i2, Bitmap bitmap, boolean z) {
        Bitmap sourceBitmap = getSourceBitmap();
        if (bitmap != null && !bitmap.isRecycled() && sourceBitmap != null) {
            Paint paint = new Paint(3);
            int width = sourceBitmap.getWidth();
            int height = sourceBitmap.getHeight();
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            Bitmap createBitmap = Bitmap.createBitmap(width, height, config);
            Canvas canvas = new Canvas(createBitmap);
            if (z) {
                canvas.scale(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                canvas.drawBitmap(bitmap, i, i2, paint);
            } else {
                canvas.drawBitmap(bitmap, i, i2, paint);
            }
            Utilities.stackBlurBitmap(createBitmap, 5);
            Bitmap createBitmap2 = Bitmap.createBitmap(sourceBitmap.getWidth(), sourceBitmap.getHeight(), config);
            Canvas canvas2 = new Canvas(createBitmap2);
            canvas2.drawBitmap(sourceBitmap, 0.0f, 0.0f, paint);
            Paint paint2 = new Paint(3);
            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas2.drawBitmap(createBitmap, 0.0f, 0.0f, paint2);
            createBitmap.recycle();
            return createBitmap2;
        }
        return null;
    }

    public final Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        tbb tbbVar = this.F;
        if (tbbVar != null) {
            this.L = bitmap;
            if (tbbVar.f != null && this.M) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                Paint paint2 = new Paint(3);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                Rect rect = new Rect();
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                tbb tbbVar2 = this.F;
                if (tbbVar2.c != 0) {
                    Matrix matrix = new Matrix();
                    tbb tbbVar3 = this.F;
                    matrix.postRotate(tbbVar3.c, tbbVar3.d().getWidth() / 2.0f, this.F.d().getHeight() / 2.0f);
                    tbb tbbVar4 = this.F;
                    if ((tbbVar4.c / 90) % 2 != 0) {
                        float height = (tbbVar4.e().getHeight() - this.F.e().getWidth()) / 2.0f;
                        matrix.postTranslate(height, -height);
                    }
                    matrix.postScale(bitmap.getWidth() / this.F.d().getHeight(), bitmap.getHeight() / this.F.d().getWidth());
                    canvas.drawBitmap(this.F.d(), matrix, paint);
                    return createBitmap;
                }
                canvas.drawBitmap(tbbVar2.d(), (Rect) null, rect, paint);
                return createBitmap;
            }
        }
        return bitmap;
    }

    public final void g() {
        this.b.e(false, 0.0f);
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.O = null;
        }
        setOnClickListener(null);
        setClickable(false);
        TextView textView = this.N;
        textView.animate().cancel();
        textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(240L).setInterpolator(t63.h).start();
    }

    public float getSegmentBorderImageHeight() {
        return this.Q;
    }

    public float getSegmentBorderImageWidth() {
        return this.P;
    }

    public Bitmap getSegmentedDarkMaskImage() {
        tbb tbbVar;
        if (this.M && (tbbVar = this.F) != null) {
            return tbbVar.d();
        }
        return null;
    }

    public Bitmap getSourceBitmap() {
        return this.J;
    }

    public vvb getThanosEffect() {
        if (!vvb.c()) {
            return null;
        }
        if (this.T == null) {
            vvb vvbVar = new vvb(getContext(), new nbb(this, (byte) 0));
            this.T = vvbVar;
            addView(vvbVar, k1f.c(-1.0f, -1));
        }
        return this.T;
    }

    public final void h(Canvas canvas, boolean z, ViewGroup viewGroup, boolean z2) {
        boolean z3;
        float d;
        gn gnVar = this.c;
        gnVar.a = viewGroup;
        boolean z4 = this.j0;
        if (z4 || gnVar.c > 0.0f) {
            if (viewGroup == null) {
                d = 1.0f;
            } else {
                if (z4 && !z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                d = gnVar.d(z3);
            }
            tbb[] tbbVarArr = this.I;
            if (tbbVarArr != null) {
                for (tbb tbbVar : tbbVarArr) {
                    if (tbbVar != null && tbbVar == this.F) {
                        float f = this.G;
                        if (f > 0.0f) {
                            tbbVar.c(f, d, canvas, z);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        ps3 ps3Var = this.e0;
        if (ps3Var != null) {
            ps3Var.a();
            this.e0 = null;
        }
    }

    public final tbb j(float f, float f2) {
        int width;
        int height;
        if (this.J != null) {
            int i = 0;
            while (true) {
                tbb[] tbbVarArr = this.I;
                if (i < tbbVarArr.length) {
                    tbb tbbVar = tbbVarArr[i];
                    if (tbbVar != null) {
                        int i2 = (tbbVar.c / 90) % 2;
                        Bitmap bitmap = this.J;
                        if (i2 != 0) {
                            width = bitmap.getHeight();
                            height = this.J.getWidth();
                        } else {
                            width = bitmap.getWidth();
                            height = this.J.getHeight();
                        }
                        RectF rectF = bm.P;
                        RectF rectF2 = this.I[i].i;
                        float f3 = width;
                        float f4 = this.g0;
                        float f5 = height;
                        float f6 = this.h0;
                        rectF.set((rectF2.left / f3) * f4, (rectF2.top / f5) * f6, (rectF2.right / f3) * f4, (rectF2.bottom / f5) * f6);
                        this.f0.mapRect(rectF);
                        if (rectF.contains(f, f2)) {
                            return tbbVar;
                        }
                    }
                    i++;
                } else {
                    return null;
                }
            }
        } else {
            return null;
        }
    }

    public final void l() {
        Bitmap bitmap;
        tbb[] tbbVarArr = this.I;
        if (tbbVarArr != null) {
            for (tbb tbbVar : tbbVarArr) {
                if (tbbVar != null && (bitmap = tbbVar.e) != null) {
                    bitmap.recycle();
                    tbbVar.e = null;
                    Bitmap bitmap2 = tbbVar.g;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        tbbVar.g = null;
                    }
                    d(tbbVar, this.U, this.V);
                }
            }
        }
    }

    public final void m(Bitmap bitmap, int i, int i2, int i3, zh8 zh8Var) {
        int i4;
        int i5;
        ro7 ro7Var;
        if (i2 <= 0) {
            i4 = bm.q.x;
        } else {
            i4 = i2;
        }
        if (i3 <= 0) {
            i5 = bm.q.y;
        } else {
            i5 = i3;
        }
        this.U = i4;
        this.V = i5;
        if (!this.E && !this.y && bitmap != null && Build.VERSION.SDK_INT >= 24) {
            this.J = bitmap;
            this.K = i;
            this.d0 = null;
            r71 r71Var = new r71(this, i, zh8Var, (byte) 5);
            this.y = true;
            s10 s10Var = new s10();
            s10Var.b = true;
            s10Var.c = true;
            h1e a = a9f.a(new rmb(s10Var));
            if (o54.l(getContext()).h()) {
                ArrayList arrayList = new ArrayList();
                Bitmap bitmap2 = this.J;
                ?? obj = new Object();
                int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.4f);
                obj.e = min;
                obj.d = min;
                obj.a = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                new Canvas(obj.a).drawRect(0.0f, 0.0f, obj.d, obj.e, nwb.Fm);
                obj.b = (bitmap2.getWidth() - obj.d) / 2;
                obj.c = (bitmap2.getHeight() - obj.e) / 2;
                arrayList.add(obj);
                r71Var.a(arrayList);
                return;
            }
            wv5 a2 = wv5.a(i, bitmap);
            a.c(a2).addOnSuccessListener(new hoa(r71Var, (byte) 13)).addOnFailureListener(new yg(this, bitmap, i, zh8Var, r71Var));
            if (this.d0 == null) {
                yr5 yr5Var = yr5.b;
                o5f.i(yr5Var, "options cannot be null");
                synchronized (ro7.class) {
                    ro7Var = (ro7) mm7.c().a(ro7.class);
                }
                g59 g59Var = (g59) ro7Var.a.get(yr5.class);
                o5f.h(g59Var);
                g1e g1eVar = (g1e) g59Var.get();
                g1eVar.getClass();
                whf whfVar = g1eVar.c;
                ?? obj2 = new Object();
                obj2.c = p6f.TYPE_THIN;
                kwb.c(1, new oe1(whfVar, new oy((dq) obj2, 1), a7f.ON_DEVICE_IMAGE_LABEL_CREATE, whfVar.b(), (byte) 4));
                new xr5((no6) g1eVar.a.c(yr5Var), (Executor) g1eVar.b.a.get(), new ib4("vision.ica", 1L)).c(a2).addOnSuccessListener(new hoa(this, (byte) 14)).addOnFailureListener(new zma((byte) 15));
            }
            ArrayList arrayList2 = dy6.d0(this.a).n;
            for (int i6 = 0; i6 < Math.min(arrayList2.size(), 9); i6++) {
                dy3.g(((TLRPC.TL_availableReaction) arrayList2.get(i6)).reaction);
            }
        }
    }

    public final void n(TLRPC.TL_error tL_error) {
        if (tL_error != null && !"PACK_TITLE_INVALID".equals(tL_error.text)) {
            new m41((FrameLayout) getParent(), this.b0).t(tL_error.text, null).j();
        }
    }

    public final void o() {
        Path path = this.l0;
        if (path == null) {
            this.l0 = new Path();
        } else {
            path.rewind();
        }
        if (this.m0 == null) {
            this.m0 = new Path();
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, 1.0f, 1.0f);
            this.m0.addRoundRect(rectF, rectF.width() * 0.12f, rectF.height() * 0.12f, Path.Direction.CW);
        }
        this.l0.addPath(this.m0, this.k0);
        this.l0.computeBounds(this.n0, true);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.a).b(this, dv7.W1);
        dv7.f(this.a).b(this, dv7.Y1);
        dv7.f(this.a).b(this, dv7.X1);
        dv7.f(this.a).b(this, dv7.e2);
        dv7.f(this.a).b(this, dv7.c2);
        dv7.f(this.a).b(this, dv7.d2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        if (i >= 0) {
            dv7.f(i).n(this, dv7.W1);
            dv7.f(this.a).n(this, dv7.Y1);
            dv7.f(this.a).n(this, dv7.X1);
            dv7.f(this.a).n(this, dv7.e2);
            dv7.f(this.a).n(this, dv7.c2);
            dv7.f(this.a).n(this, dv7.d2);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float M = bm.M(10.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        float f2 = measuredWidth / 8.0f;
        RectF rectF = bm.P;
        float f3 = measuredWidth + M;
        rectF.set(M, M, f3, f3);
        rectF.offset(0.0f, (measuredHeight - rectF.height()) / 2.0f);
        this.s.rewind();
        Path path = this.s;
        Path.Direction direction = Path.Direction.CW;
        path.addRoundRect(rectF, f2, f2, direction);
        this.r.rewind();
        this.r.addRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), direction);
        this.w.reset();
        this.w.op(this.r, this.s, Path.Op.DIFFERENCE);
        this.x.rewind();
        rectF.inset(bm.M(-1.0f), bm.M(-1.0f));
        this.x.addRoundRect(rectF, f2, f2, direction);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.N.setTranslationY(-((getMeasuredWidth() / 2.0f) + bm.M(10.0f)));
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.q0;
            arrayList.clear();
            if (this.j0) {
                Rect rect = this.r0;
                arrayList.add(rect);
                int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, bm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            }
            setSystemGestureExclusionRects(arrayList);
        }
    }

    public final void p(final String str, final gnc gncVar, final String str2, final CharSequence charSequence, final boolean z, final long j, final TLRPC.StickerSet stickerSet, final TLRPC.Document document, final TLRPC.Document document2, final String str3, final xx1 xx1Var, final c cVar) {
        bm.g3(new Runnable() {
            @Override
            public final void run() {
                boolean z2;
                ubb ubbVar;
                wbb wbbVar = wbb.this;
                xx1 xx1Var2 = xx1Var;
                if (xx1Var2 != null && (ubbVar = wbbVar.a0) != null && ubbVar.o) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    ubb ubbVar2 = wbbVar.a0;
                    if (ubbVar2 != null) {
                        ubbVar2.a();
                    }
                    ?? obj = new Object();
                    obj.p = new ArrayList();
                    obj.q = new ArrayList();
                    obj.t = 0.0f;
                    obj.u = 0.0f;
                    wbbVar.a0 = obj;
                }
                ubb ubbVar3 = wbbVar.a0;
                ubbVar3.c = str2;
                String str4 = str;
                ubbVar3.b = str4;
                ubbVar3.a = str4;
                ubbVar3.d = charSequence;
                ubbVar3.h = z;
                ubbVar3.i = j;
                ubbVar3.j = stickerSet;
                ubbVar3.k = document;
                gnc gncVar2 = gncVar;
                ubbVar3.s = gncVar2;
                ubbVar3.l = str3;
                ubbVar3.n = xx1Var2;
                ubbVar3.m = cVar;
                ArrayList arrayList = ubbVar3.q;
                if (!TextUtils.isEmpty(str4)) {
                    ubbVar3.p.add(new File(ubbVar3.b));
                }
                if (!TextUtils.isEmpty(ubbVar3.a) && !TextUtils.equals(ubbVar3.a, ubbVar3.b)) {
                    arrayList.add(new File(ubbVar3.a));
                }
                if (!TextUtils.isEmpty(ubbVar3.l)) {
                    arrayList.add(new File(ubbVar3.l));
                }
                if (!z2) {
                    wbbVar.b();
                } else {
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        ubb ubbVar4 = wbbVar.a0;
                        ubbVar4.e = dy6.c0(document3, ubbVar4.c);
                        wbbVar.a0.f = new TLRPC.TL_messageMediaDocument();
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = wbbVar.a0.f;
                        tL_messageMediaDocument.flags |= 1;
                        tL_messageMediaDocument.document = document3;
                        wbbVar.b();
                    } else if (gncVar2 != null) {
                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                        tL_message.id = 1;
                        ubb ubbVar5 = wbbVar.a0;
                        String absolutePath = pgb.w(njc.t0, "webm").getAbsolutePath();
                        tL_message.attachPath = absolutePath;
                        ubbVar5.b = absolutePath;
                        wbbVar.a0.r = new pa7(njc.t0, tL_message, null, false, false);
                        wbbVar.a0.r.r0 = gncVar2;
                        MediaController.z().j0(wbbVar.a0.r, false, false, false);
                    } else {
                        hf4.H(wbbVar.a).j0(false, 67108864, str4, true);
                    }
                }
                if (xx1Var2 == null) {
                    ps3 ps3Var = wbbVar.e0;
                    if (ps3Var == null) {
                        ps3Var = new ps3(wbbVar.getContext(), kh6.M0(2131746587, null));
                        wbbVar.e0 = ps3Var;
                    }
                    ps3Var.setOnCancelListener(new nbb(wbbVar, (byte) 1));
                    if (wbbVar.e0.getParent() == null) {
                        wbbVar.addView(wbbVar.e0, k1f.e(-1, -1, 17));
                    }
                    ps3 ps3Var2 = wbbVar.e0;
                    ps3Var2.F = true;
                    ps3Var2.invalidate();
                }
            }
        }, 300L);
    }

    public void setCurrentAccount(int i) {
        int i2 = this.a;
        if (i2 != i) {
            int i3 = dv7.d2;
            int i4 = dv7.c2;
            int i5 = dv7.e2;
            int i6 = dv7.X1;
            int i7 = dv7.Y1;
            int i8 = dv7.W1;
            if (i2 >= 0 && isAttachedToWindow()) {
                dv7.f(this.a).n(this, i8);
                dv7.f(this.a).n(this, i7);
                dv7.f(this.a).n(this, i6);
                dv7.f(this.a).n(this, i5);
                dv7.f(this.a).n(this, i4);
                dv7.f(this.a).n(this, i3);
            }
            this.a = i;
            if (i >= 0 && isAttachedToWindow()) {
                dv7.f(this.a).b(this, i8);
                dv7.f(this.a).b(this, i7);
                dv7.f(this.a).b(this, i6);
                dv7.f(this.a).b(this, i5);
                dv7.f(this.a).b(this, i4);
                dv7.f(this.a).b(this, i3);
            }
        }
    }

    public void setOutlineVisible(boolean z) {
        float f;
        if (this.j0 != z) {
            this.j0 = z;
            ViewPropertyAnimator animate = this.i0.animate();
            float f2 = 0.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (!z) {
                f2 = bm.M(-18.0f);
            }
            alpha.translationX(f2).setInterpolator(t63.h).setDuration(320L).start();
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                ArrayList arrayList = this.q0;
                arrayList.clear();
                if (this.j0) {
                    Rect rect = this.r0;
                    arrayList.add(rect);
                    int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
                    rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, bm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
                }
                setSystemGestureExclusionRects(arrayList);
            }
        }
    }

    public void setOutlineWidth(float f) {
        this.G = f;
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public void setStickerCutOutBtn(gbb gbbVar) {
        this.c0 = gbbVar;
    }
}
