package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Layout;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class ywa extends aq2 {
    public gn E;
    public final float F;
    public ky2 G;
    public int H;
    public int I;
    public final Paint J;
    public int K;
    public byte L;
    private final Path c;
    public final RectF d;
    public final m2b e;
    public final short f;
    public final View h;
    public final ImageReceiver n;
    public final tl r;
    public RadialGradient s;
    public final Matrix w;
    public final enb x;
    public final enb y;

    public ywa(View view, TL_stars.StarGift starGift, int i, float f) {
        super(view);
        float f2;
        String G;
        int i2;
        float f3;
        int i3;
        float f4;
        l6d l6dVar;
        int i4;
        PointF pointF;
        this.c = new Path();
        this.d = new RectF();
        this.w = new Matrix();
        this.J = new Paint(1);
        this.K = gl.M(16.0f);
        this.L = (byte) 0;
        this.h = view;
        this.F = f;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.n = imageReceiver;
        if (i > 180) {
            f2 = 24.0f;
        } else {
            f2 = 18.0f;
        }
        tl tlVar = new tl(gl.M(f2), view, false);
        this.r = tlVar;
        this.f = i;
        if (starGift instanceof TL_stars.TL_starGift) {
            float f5 = i;
            b2b.d1(imageReceiver, starGift.sticker, (int) (0.75f * f5));
            String str = starGift.title;
            enb enbVar = new enb(str == null ? "Gift" : str, 16.0f, gl.o());
            this.x = enbVar;
            enbVar.m(-1);
            float f6 = i - 30;
            enbVar.o(gl.M(f6));
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            enbVar.a();
            enbVar.l(1);
            if (starGift.sold_out) {
                G = sc6.M0(2131749905, null);
            } else {
                G = sc6.G(starGift.availability_total, "Gift2SoldAuctionPreviewGifts", new Object[0]);
            }
            enb enbVar2 = new enb(G, 13.0f, null);
            this.y = enbVar2;
            enbVar2.o(gl.M(f6));
            enbVar2.a();
            enbVar2.l(1);
            m2b m2bVar = new m2b(1, 40);
            this.e = m2bVar;
            float f7 = 0.45f * f5;
            m2bVar.f(-gl.M(f7), -gl.M(f7), gl.M(f7), gl.M(f5 * 0.25f));
            float M = gl.M(30.0f);
            RectF rectF = m2bVar.c;
            int width = (int) rectF.width();
            int height = (int) rectF.height();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            l6d l6dVar2 = Utilities.c;
            PointF pointF2 = new PointF(gl.V1(l6dVar2.nextFloat(), 0, width), gl.V1(l6dVar2.nextFloat(), 0, height));
            float floor = (float) Math.floor(M / 1.4142135623730951d);
            int i5 = 0;
            int ceil = (int) Math.ceil(width / floor);
            int i6 = ceil + 1;
            int ceil2 = (int) Math.ceil(height / floor);
            int i7 = ceil2 + 1;
            PointF[][] pointFArr = (PointF[][]) Array.newInstance(PointF.class, i6, i7);
            for (int i8 = 0; i8 < i6; i8++) {
                for (int i9 = 0; i9 < i7; i9++) {
                    pointFArr[i8][i9] = null;
                }
            }
            pointFArr[(int) Math.floor(pointF2.x / floor)][(int) Math.floor(pointF2.y / floor)] = pointF2;
            arrayList.add(pointF2);
            arrayList2.add(pointF2);
            while (!arrayList2.isEmpty()) {
                if (arrayList2.size() > 1) {
                    i2 = Utilities.c.nextInt(arrayList2.size() - 1);
                } else {
                    i2 = i5;
                }
                PointF pointF3 = (PointF) arrayList2.get(i2);
                int i10 = i5;
                while (true) {
                    if (i10 < 15) {
                        f4 = floor;
                        int i11 = i10;
                        double V1 = gl.V1(l6dVar.nextFloat(), 1, 2) * M;
                        double V12 = gl.V1(Utilities.c.nextFloat(), i5, 360);
                        PointF pointF4 = new PointF((float) ((Math.cos(Math.toRadians(V12)) * V1) + pointF3.x), (float) ((Math.sin(Math.toRadians(V12)) * V1) + pointF3.y));
                        int M2 = gl.M(15.0f) / 2;
                        float f8 = pointF4.x;
                        float f9 = M2;
                        if (f8 >= f9 && f8 < width - M2) {
                            float f10 = pointF4.y;
                            if (f10 >= f9 && f10 < height - M2) {
                                int floor2 = (int) Math.floor(f8 / f4);
                                int floor3 = (int) Math.floor(pointF4.y / f4);
                                int min = Math.min(floor2 + 1, ceil);
                                f3 = M;
                                int max = Math.max(floor3 - 1, 0);
                                int min2 = Math.min(floor3 + 1, ceil2);
                                for (int max2 = Math.max(floor2 - 1, 0); max2 <= min; max2++) {
                                    int i12 = max;
                                    while (i12 <= min2) {
                                        int i13 = min;
                                        PointF pointF5 = pointFArr[max2][i12];
                                        int i14 = max;
                                        if (pointF5 != null) {
                                            i4 = ceil;
                                            pointF = pointF3;
                                            if (awe.a(pointF5.x, pointF5.y, pointF4.x, pointF4.y) < f3) {
                                                break;
                                            }
                                        } else {
                                            i4 = ceil;
                                            pointF = pointF3;
                                        }
                                        i12++;
                                        max = i14;
                                        min = i13;
                                        ceil = i4;
                                        pointF3 = pointF;
                                    }
                                }
                                i3 = ceil;
                                arrayList.add(pointF4);
                                pointFArr[(int) Math.floor(pointF4.x / f4)][(int) Math.floor(pointF4.y / f4)] = pointF4;
                                arrayList2.add(pointF4);
                                break;
                            }
                        }
                        f3 = M;
                        i4 = ceil;
                        pointF = pointF3;
                        i10 = i11 + 1;
                        floor = f4;
                        M = f3;
                        ceil = i4;
                        pointF3 = pointF;
                        i5 = 0;
                    } else {
                        f3 = M;
                        i3 = ceil;
                        f4 = floor;
                        arrayList2.remove(i2);
                        break;
                    }
                }
                floor = f4;
                M = f3;
                ceil = i3;
                i5 = 0;
            }
            int size = arrayList.size();
            ArrayList arrayList3 = m2bVar.b;
            int size2 = size - arrayList3.size();
            for (int i15 = 0; i15 < size2; i15++) {
                arrayList3.add(new l2b(m2bVar));
            }
            int size3 = arrayList.size();
            m2bVar.j = size3;
            if (m2bVar.l != null) {
                u4c u4cVar = new u4c(size3);
                m2bVar.l = u4cVar;
                Bitmap bitmap = m2bVar.d;
                float width2 = bitmap.getWidth();
                float height2 = bitmap.getHeight();
                int i16 = 0;
                while (i16 < u4cVar.b) {
                    int i17 = i16;
                    u4c.d((float[]) u4cVar.d, i17, 0.0f, 0.0f, width2, height2);
                    i16 = i17 + 1;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            for (int i18 = 0; i18 < m2bVar.j; i18++) {
                l2b l2bVar = (l2b) arrayList3.get(i18);
                PointF pointF6 = (PointF) arrayList.get(i18);
                m2bVar.c(l2bVar, currentTimeMillis, true);
                l2bVar.a = pointF6.x + rectF.left;
                l2bVar.b = pointF6.y + rectF.top;
                l2bVar.h = gl.S1(0.4f, 1.0f, Utilities.c.nextFloat());
                l2bVar.e *= 1.25f;
            }
        } else if (starGift != null) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) wza.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) wza.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) wza.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
            if (stargiftattributepattern != null) {
                tlVar.i(stargiftattributepattern.document, false);
            }
            if (stargiftattributebackdrop != null) {
                this.s = new RadialGradient(0.0f, 0.0f, gl.O(i) / 2.0f, new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                tlVar.k(Integer.valueOf(stargiftattributebackdrop.pattern_color | (-16777216)));
            }
            if (stargiftattributemodel != null) {
                b2b.d1(imageReceiver, stargiftattributemodel.document, (int) (i * 0.75f));
            }
        }
        ((Paint) this.b).setShader(this.s);
        if (view.isAttachedToWindow()) {
            a();
        }
    }

    @Override
    public final void a() {
        this.r.a();
        this.n.I();
        if (this.G != null) {
            int currentTime = ConnectionsManager.getInstance(pdc.t0).getCurrentTime();
            int i = this.I;
            if (currentTime >= i) {
                i = this.H;
            }
            this.G.a(i - currentTime);
        }
    }

    @Override
    public final void b() {
        this.r.b();
        this.n.K();
        ky2 ky2Var = this.G;
        if (ky2Var != null) {
            ky2Var.b();
        }
    }

    public final void c(int i) {
        enb enbVar = this.y;
        if (enbVar != null) {
            enbVar.m(i | (-16777216));
        }
    }

    public final void d(int i, int i2) {
        int i3;
        this.I = i;
        this.H = i2;
        if (this.G == null) {
            this.G = new ky2(new qia(this, (byte) 5));
        }
        int currentTime = ConnectionsManager.getInstance(pdc.t0).getCurrentTime();
        if (currentTime < i) {
            i3 = i - currentTime;
        } else {
            i3 = i2 - currentTime;
        }
        this.G.a(i3);
        if (this.E == null) {
            gn gnVar = new gn(false, false, false);
            this.E = gnVar;
            gnVar.u(-1);
            this.E.w(gl.M(12.0f));
            this.E.setCallback(new in(this, (byte) 11));
        }
        f();
    }

    @Override
    public final void draw(Canvas canvas) {
        enb enbVar;
        Paint paint = (Paint) this.b;
        Rect bounds = getBounds();
        RectF rectF = this.d;
        rectF.set(bounds);
        canvas.save();
        this.c.rewind();
        Path path = this.c;
        float f = this.K;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.c);
        if (this.s != null) {
            Matrix matrix = this.w;
            matrix.reset();
            matrix.postTranslate(rectF.centerX(), rectF.centerY());
            this.s.setLocalMatrix(matrix);
            paint.setShader(this.s);
        }
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(rectF.centerX(), rectF.centerY());
        jta.a(canvas, this.L, this.r, rectF.width(), rectF.height(), 1.0f, this.F);
        m2b m2bVar = this.e;
        if (m2bVar != null) {
            m2bVar.b(canvas, -1, 1.0f);
        }
        canvas.restore();
        enb enbVar2 = this.x;
        ImageReceiver imageReceiver = this.n;
        if (enbVar2 != null && (enbVar = this.y) != null) {
            if (this.E != null) {
                Paint paint2 = this.J;
                paint2.setColor(1342177280);
                canvas.drawRoundRect(rectF.left + gl.M(6.0f), gl.M(6.0f) + rectF.top, rectF.left + gl.M(20.0f) + Math.max(this.E.c(), gl.M(3.0f)), rectF.top + gl.M(23.0f), gl.M(8.5f), gl.M(8.5f), paint2);
                canvas.save();
                canvas.translate(rectF.left + gl.M(13.0f), rectF.top + gl.M(14.0f));
                this.E.draw(canvas);
                canvas.restore();
            }
            float min = Math.min(rectF.width(), rectF.height()) * 0.6f;
            imageReceiver.i0(rectF.centerX() - (min / 2.0f), (rectF.height() * 0.12f) + rectF.top, min, min);
            imageReceiver.h(canvas, null);
            enbVar2.e(canvas, rectF.centerX() - (enbVar2.j() / 2.0f), rectF.bottom - gl.M(50.0f));
            enbVar.e(canvas, rectF.centerX() - (enbVar.j() / 2.0f), rectF.bottom - gl.M(30.0f));
        } else {
            float min2 = Math.min(rectF.width(), rectF.height()) * 0.75f;
            float f2 = min2 / 2.0f;
            imageReceiver.i0(rectF.centerX() - f2, rectF.centerY() - f2, min2, min2);
            imageReceiver.h(canvas, null);
        }
        canvas.restore();
    }

    public final void e(int i, int i2) {
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, gl.O(this.f) / 2.0f, new int[]{i | (-16777216), i2 | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.s = radialGradient;
        ((Paint) this.b).setShader(radialGradient);
    }

    public final void f() {
        enb enbVar;
        int currentTime = ConnectionsManager.getInstance(pdc.t0).getCurrentTime();
        int i = this.H;
        if (currentTime > i) {
            this.E.t(sc6.M0(2131750319, null), true, true);
        } else {
            int i2 = this.I;
            gn gnVar = this.E;
            if (currentTime < i2) {
                gnVar.t(sc6.a0(null, null, 2131750318, gl.h0(i2 - currentTime, true, false)), true, true);
            } else {
                gnVar.t(gl.h0(i - currentTime, true, false), true, true);
            }
        }
        if (currentTime > this.H && (enbVar = this.y) != null) {
            enbVar.p(sc6.M0(2131749905, null));
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        return gl.M(this.f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return gl.M(this.f);
    }
}
