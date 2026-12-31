package org.telegram.ui.Stories;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
public class ProfileStoriesView extends View implements ss7 {
    public static final int w0 = 0;
    public f79 H;
    public boolean I;
    public boolean J;
    public float K;
    public float L;
    public float M;
    public int N;
    public s8b O;
    public final g9b P;
    public final t8b Q;
    public float R;
    public float S;
    public final RectF T;
    public final RectF U;
    public final RectF V;
    private final Path W;
    public final Paint a;
    public final un a0;
    public final Paint b;
    public final un b0;
    public final int c;
    public final un c0;
    public final long d;
    public float d0;
    public final boolean e;
    public ValueAnimator e0;
    public final ju5 f;
    private final Path f0;
    public final Matrix g0;
    public final ov8 h;
    public final PathMeasure h0;
    private final Path i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public final wo n;
    public float n0;
    public boolean o0;
    public final un p0;
    public final un q0;
    public int r;
    public final g88 r0;
    public int s;
    public final k09 s0;
    public long t0;
    public float u0;
    public float v0;
    public l09 w;
    public final ArrayList x;
    public boolean y;

    public ProfileStoriesView(Context context, int i, long j, boolean z, ju5 ju5Var, ov8 ov8Var, wue wueVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        wo woVar = new wo(false, true, true);
        this.n = woVar;
        Paint paint4 = new Paint(1);
        this.x = new ArrayList();
        Paint paint5 = new Paint(1);
        this.K = 1.0f;
        this.L = 1.0f;
        this.P = new g9b(this);
        this.T = new RectF();
        this.U = new RectF();
        this.V = new RectF();
        this.W = new Path();
        t43 t43Var = t43.h;
        this.a0 = new un(this, 0L, 480L, t43Var);
        this.b0 = new un(this, 0L, 240L, t43Var);
        this.c0 = new un(this, 0L, 150L, t43.f);
        this.d0 = 1.0f;
        this.f0 = new Path();
        this.g0 = new Matrix();
        this.h0 = new PathMeasure();
        this.i0 = new Path();
        this.p0 = new un(this, 0L, 350L, t43Var);
        this.q0 = new un(this, 0L, 350L, t43Var);
        qv8 qv8Var = (qv8) this;
        this.r0 = new g88(qv8Var, (byte) 9);
        this.s0 = new k09(qv8Var, (byte) 0);
        this.c = i;
        this.d = j;
        this.e = z;
        this.f = ju5Var;
        this.h = ov8Var;
        ov8Var.getImageReceiver().L1 = new k09(qv8Var, (byte) 1);
        this.Q = gg7.w1(i).S1();
        paint.setColor(1526726655);
        paint.getAlpha();
        paint.setStrokeWidth(pm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint2.setColor(ave.u0(ave.Wk, wueVar));
        paint2.setStrokeWidth(pm.O(1.5f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint3.setColor(ave.u0(ave.X5, wueVar));
        woVar.w(pm.M(18.0f));
        woVar.n(0.4f, 320L, t43Var);
        woVar.x(pm.o());
        woVar.u(-1);
        woVar.q(true);
        woVar.setCallback(this);
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint5.setStrokeWidth(pm.O(2.33f));
        paint5.setStyle(style);
        f(false, false);
    }

    public static l09 d(l09 l09Var, l09 l09Var2, l09 l09Var3) {
        if (l09Var3 != null) {
            RectF rectF = l09Var3.n;
            if (l09Var == null) {
                if (l09Var2 != null) {
                    return l09Var2;
                }
                return null;
            }
            RectF rectF2 = l09Var.n;
            if (l09Var2 != null) {
                RectF rectF3 = l09Var2.n;
                if (Math.min(Math.abs(rectF2.left - rectF.right), Math.abs(rectF2.right - rectF.left)) <= Math.min(Math.abs(rectF3.left - rectF.right), Math.abs(rectF3.right - rectF.left))) {
                    return l09Var2;
                }
            }
            return l09Var;
        }
        return null;
    }

    private float getExpandRight() {
        return this.m0 - (this.p0.e(this.o0) * pm.M(71.0f));
    }

    public final void a(Canvas canvas, l09 l09Var, l09 l09Var2) {
        if (l09Var2 == null) {
            return;
        }
        RectF rectF = l09Var2.m;
        RectF rectF2 = pm.P;
        rectF2.set(rectF);
        float f = -(pm.O(1.66f) * l09Var2.j);
        rectF2.inset(f, f);
        float centerX = rectF.centerX();
        float width = rectF.width() / 2.0f;
        RectF rectF3 = l09Var.m;
        float centerX2 = rectF3.centerX();
        float width2 = rectF3.width() / 2.0f;
        this.W.rewind();
        int i = (centerX > centerX2 ? 1 : (centerX == centerX2 ? 0 : -1));
        Path path = this.W;
        if (i > 0) {
            float degrees = (float) Math.toDegrees(Math.acos(Math.abs((((centerX2 + width2) + (centerX - width)) / 2.0f) - centerX2) / width2));
            path.arcTo(rectF2, 180.0f + degrees, (-degrees) * 2.0f);
            this.W.arcTo(rectF3, degrees, 360.0f - (2.0f * degrees));
        } else {
            float degrees2 = (float) Math.toDegrees(Math.acos(Math.abs((((centerX2 - width2) + (centerX + width)) / 2.0f) - centerX2) / width2));
            float f2 = 2.0f * degrees2;
            path.arcTo(rectF2, -degrees2, f2);
            this.W.arcTo(rectF3, 180.0f - degrees2, -(360.0f - f2));
        }
        this.W.close();
        canvas.save();
        canvas.clipPath(this.W);
    }

    public final void b(float f, float f2, Canvas canvas, Paint paint, RectF rectF) {
        if (gd2.b0(zhf.w0, this.d)) {
            float height = rectF.height() * 0.32f;
            if (Math.abs(f2) == 360.0f) {
                canvas.drawRoundRect(rectF, height, height, paint);
                return;
            }
            float f3 = f + f2;
            float f4 = (((int) f3) / 90) * 90;
            float f5 = (-199.0f) + f4;
            this.f0.rewind();
            this.f0.addRoundRect(rectF, height, height, Path.Direction.CW);
            Matrix matrix = this.g0;
            matrix.reset();
            matrix.postRotate(f4, rectF.centerX(), rectF.centerY());
            this.f0.transform(matrix);
            Path path = this.f0;
            PathMeasure pathMeasure = this.h0;
            pathMeasure.setPath(path, false);
            float length = pathMeasure.getLength();
            this.i0.reset();
            pathMeasure.getSegment(((f3 - f5) / 360.0f) * length, length * (((f3 - f2) - f5) / 360.0f), this.i0, true);
            this.i0.rLineTo(0.0f, 0.0f);
            canvas.drawPath(this.i0, paint);
            return;
        }
        canvas.drawArc(rectF, f, f2, false, paint);
    }

    public final void c(Canvas canvas, l09 l09Var, l09 l09Var2, l09 l09Var3, Paint paint) {
        boolean z;
        double degrees;
        double degrees2;
        float width;
        l09 l09Var4 = l09Var;
        RectF rectF = l09Var2.n;
        if (l09Var4 == null) {
            if (l09Var3 == null) {
                b(0.0f, 360.0f, canvas, paint, rectF);
                return;
            }
            l09Var4 = l09Var3;
        } else {
            RectF rectF2 = l09Var4.n;
            if (l09Var3 != null) {
                RectF rectF3 = l09Var3.n;
                float centerX = rectF2.centerX();
                float width2 = rectF2.width() / 2.0f;
                float centerX2 = rectF.centerX();
                float width3 = rectF.width() / 2.0f;
                float centerX3 = rectF3.centerX();
                float width4 = rectF3.width() / 2.0f;
                boolean z2 = false;
                if (centerX > centerX2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    degrees = Math.toDegrees(Math.acos(Math.abs((((centerX2 + width3) + (centerX - width2)) / 2.0f) - centerX2) / width3));
                } else {
                    degrees = Math.toDegrees(Math.acos(Math.abs((((centerX2 - width3) + (centerX + width2)) / 2.0f) - centerX2) / width3));
                }
                float f = (float) degrees;
                if (centerX3 > centerX2) {
                    z2 = true;
                }
                if (z2) {
                    degrees2 = Math.toDegrees(Math.acos(Math.abs((((centerX2 + width3) + (centerX3 - width4)) / 2.0f) - centerX2) / width3));
                } else {
                    degrees2 = Math.toDegrees(Math.acos(Math.abs((((centerX2 - width3) + (centerX3 + width4)) / 2.0f) - centerX2) / width3));
                }
                float f2 = (float) degrees2;
                if (z) {
                    if (z2) {
                        float max = Math.max(f, f2);
                        b(max, 360.0f - (2.0f * max), canvas, paint, rectF);
                        return;
                    }
                    b(f2 + 180.0f, 180.0f - (f + f2), canvas, paint, rectF);
                    b(f, (180.0f - f2) - f, canvas, paint, rectF);
                    return;
                } else if (z2) {
                    b(f + 180.0f, 180.0f - (f2 + f), canvas, paint, rectF);
                    b(f2, (180.0f - f2) - f, canvas, paint, rectF);
                    return;
                } else {
                    float max2 = Math.max(f, f2);
                    b(max2 + 180.0f, 360.0f - (max2 * 2.0f), canvas, paint, rectF);
                    return;
                }
            }
        }
        RectF rectF4 = l09Var4.n;
        float centerX4 = rectF4.centerX();
        float width5 = rectF4.width() / 2.0f;
        float centerX5 = rectF.centerX();
        if (Math.abs(centerX4 - centerX5) > width5 + (rectF.width() / 2.0f)) {
            b(0.0f, 360.0f, canvas, paint, rectF);
        } else if (centerX4 > centerX5) {
            float degrees3 = (float) Math.toDegrees(Math.acos(Math.abs((((centerX5 + width) + (centerX4 - width5)) / 2.0f) - centerX5) / width));
            b(degrees3, 360.0f - (2.0f * degrees3), canvas, paint, rectF);
        } else {
            float degrees4 = (float) Math.toDegrees(Math.acos(Math.abs((((centerX5 - width) + (centerX4 + width5)) / 2.0f) - centerX5) / width));
            b(degrees4 + 180.0f, 360.0f - (degrees4 * 2.0f), canvas, paint, rectF);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.E5) {
            f(true, true);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Stories.ProfileStoriesView.dispatchDraw(android.graphics.Canvas):void");
    }

    public final void f(boolean z, boolean z2) {
        boolean z3;
        qnc qncVar;
        int i;
        ArrayList<e0d> arrayList;
        int i2;
        int i3;
        ArrayList arrayList2;
        t8b t8bVar;
        int i4;
        int size;
        int i5;
        boolean z4;
        String str;
        int i6;
        wf7 g;
        dnc dncVar;
        int i7;
        wf7 g2;
        dnc dncVar2;
        boolean z5;
        e0d e0dVar;
        boolean z6;
        int i8;
        int i9;
        int i10;
        if (this.e) {
            return;
        }
        int i11 = this.c;
        long e = zhf.h(i11).e();
        long j = this.d;
        int i12 = 0;
        if (j == e) {
            z3 = true;
        } else {
            z3 = false;
        }
        int currentTime = ConnectionsManager.getInstance(i11).getCurrentTime();
        qnc y = gg7.w1(i11).S1().y(j);
        qnc x = gg7.w1(i11).S1().x(j);
        int i13 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i13 == 0) {
            qncVar = null;
        } else {
            qncVar = y;
        }
        if (y != null) {
            i = Math.max(0, y.max_read_id);
        } else {
            i = 0;
        }
        if (x != null) {
            i = Math.max(i, x.max_read_id);
        }
        if (qncVar == null || (arrayList = qncVar.stories) == null) {
            arrayList = new ArrayList<>();
        }
        ArrayList arrayList3 = new ArrayList();
        boolean z7 = true;
        int i14 = this.r;
        this.r = 0;
        boolean z8 = z3;
        int i15 = 0;
        while (i12 < arrayList.size()) {
            e0d e0dVar2 = arrayList.get(i12);
            int i16 = i12;
            if (!(e0dVar2 instanceof g0d)) {
                if (e0dVar2.id > i) {
                    this.r++;
                }
                i15++;
            }
            i12 = i16 + 1;
        }
        int i17 = 0;
        while (true) {
            i2 = i14;
            if (i17 < arrayList.size()) {
                e0d e0dVar3 = arrayList.get(i17);
                if (e0dVar3 instanceof g0d) {
                    i10 = i17;
                } else {
                    if (e0dVar3 instanceof h0d) {
                        int i18 = e0dVar3.id;
                        i10 = i17;
                        if (x != null) {
                            for (int i19 = 0; i19 < x.stories.size(); i19++) {
                                if (x.stories.get(i19).id == i18) {
                                    e0dVar3 = x.stories.get(i19);
                                    break;
                                }
                            }
                        }
                        e0dVar3 = e0dVar3;
                        boolean z9 = e0dVar3 instanceof h0d;
                        if (z9) {
                            if (y != null) {
                                int i20 = 0;
                                while (true) {
                                    if (i20 >= y.stories.size()) {
                                        break;
                                    } else if (y.stories.get(i20).id == i18) {
                                        y.stories.get(i20);
                                        break;
                                    } else {
                                        i20++;
                                    }
                                }
                            }
                        } else if (z9) {
                            continue;
                        }
                    } else {
                        i10 = i17;
                    }
                    int i21 = e0dVar3.expire_date;
                    if ((i21 == 0 || currentTime <= i21) && (z8 || e0dVar3.id > i)) {
                        arrayList3.add(e0dVar3);
                        i3 = 3;
                        if (arrayList3.size() >= 3) {
                            break;
                        }
                    }
                }
                i17 = i10 + 1;
                i14 = i2;
            } else {
                i3 = 3;
                break;
            }
        }
        if (arrayList3.size() < i3) {
            for (int i22 = 0; i22 < arrayList.size(); i22 = i8 + 1) {
                e0d e0dVar4 = arrayList.get(i22);
                if (e0dVar4 instanceof h0d) {
                    int i23 = e0dVar4.id;
                    i8 = i22;
                    if (x != null) {
                        int i24 = 0;
                        while (true) {
                            if (i24 >= x.stories.size()) {
                                break;
                            } else if (x.stories.get(i24).id == i23) {
                                e0dVar4 = x.stories.get(i24);
                                break;
                            } else {
                                i24++;
                            }
                        }
                    }
                    boolean z10 = e0dVar4 instanceof h0d;
                    if (z10) {
                        if (y != null) {
                            int i25 = 0;
                            while (true) {
                                if (i25 >= y.stories.size()) {
                                    break;
                                } else if (y.stories.get(i25).id == i23) {
                                    y.stories.get(i25);
                                    break;
                                } else {
                                    i25++;
                                }
                            }
                        }
                    } else if (z10) {
                        continue;
                    }
                } else {
                    i8 = i22;
                }
                if (!(e0dVar4 instanceof g0d) && (((i9 = e0dVar4.expire_date) == 0 || currentTime <= i9) && !arrayList3.contains(e0dVar4))) {
                    arrayList3.add(e0dVar4);
                    if (arrayList3.size() >= 3) {
                        break;
                    }
                }
            }
        }
        int i26 = 0;
        while (true) {
            arrayList2 = this.x;
            int size2 = arrayList2.size();
            t8bVar = this.Q;
            i4 = -1;
            if (i26 >= size2) {
                break;
            }
            l09 l09Var = (l09) arrayList2.get(i26);
            int i27 = 0;
            while (true) {
                if (i27 < arrayList3.size()) {
                    e0dVar = (e0d) arrayList3.get(i27);
                    if (e0dVar.id == l09Var.a) {
                        break;
                    }
                    i27++;
                } else {
                    i27 = -1;
                    e0dVar = null;
                    break;
                }
            }
            if (i27 == -1) {
                l09Var.e = 0.0f;
            } else {
                l09Var.c = i27;
                if (!z8 && (qncVar == null || e0dVar == null || e0dVar.id > t8bVar.w(j))) {
                    z6 = false;
                } else {
                    z6 = z7;
                }
                l09Var.d = z6;
            }
            if (!z) {
                boolean z11 = z7;
                l09Var.f.g(l09Var.d, z11);
                l09Var.g.f(z11, l09Var.c);
                l09Var.h.f(z11, l09Var.e);
            }
            i26++;
            z7 = true;
        }
        int i28 = 0;
        while (i28 < arrayList3.size()) {
            e0d e0dVar5 = (e0d) arrayList3.get(i28);
            int i29 = 0;
            while (true) {
                if (i29 < arrayList2.size()) {
                    if (((l09) arrayList2.get(i29)).a == e0dVar5.id) {
                        break;
                    }
                    i29++;
                } else {
                    i29 = i4;
                    break;
                }
            }
            if (i29 == i4) {
                e0dVar5.dialogId = j;
                l09 l09Var2 = new l09(this, e0dVar5);
                l09Var2.c = i28;
                l09Var2.e = 1.0f;
                un unVar = l09Var2.h;
                unVar.f(true, 0.0f);
                if (!z8 && (qncVar == null || e0dVar5.id > qncVar.max_read_id)) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                l09Var2.d = z5;
                if (!z) {
                    l09Var2.f.g(z5, true);
                    l09Var2.g.f(true, l09Var2.c);
                    unVar.f(true, l09Var2.e);
                }
                arrayList2.add(l09Var2);
            }
            i28++;
            i4 = -1;
        }
        this.w = null;
        int i30 = 0;
        while (true) {
            if (i30 >= arrayList2.size()) {
                break;
            }
            l09 l09Var3 = (l09) arrayList2.get(i30);
            if (l09Var3.e > 0.0f) {
                this.w = l09Var3;
                break;
            }
            i30++;
        }
        ArrayList E = t8bVar.E(j);
        if (E == null) {
            size = 0;
        } else {
            size = E.size();
        }
        this.N = size;
        int max = Math.max(arrayList3.size(), i15);
        if (max == 0 && this.N != 0) {
            i5 = 1;
        } else {
            i5 = max;
        }
        if (z2 && z && i5 == this.s + 1 && this.r == i2 + 1) {
            ValueAnimator valueAnimator = this.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            boolean[] zArr = {false};
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.e0 = ofFloat;
            ofFloat.addUpdateListener(new tl(this, zArr, (byte) 24));
            this.e0.addListener(new j68(this, zArr, (byte) 6));
            c50.p(3.0f, this.e0);
            this.e0.setDuration(400L);
            this.e0.setStartDelay(120L);
            this.e0.start();
        }
        this.s = i5;
        if (i5 > 0) {
            z4 = false;
            str = rf6.G(i5, "Stories", new Object[0]);
        } else {
            z4 = false;
            str = "";
        }
        if (z && !rf6.a0) {
            z4 = true;
        }
        this.n.t(str, z4, true);
        g9b g9bVar = this.P;
        if (i13 >= 0) {
            s8d b2 = gg7.w1(i11).b2(Long.valueOf(j));
            if (b2 != null) {
                rwb rwbVar = b2.emoji_status;
                if (rwbVar instanceof twb) {
                    g9bVar.c(wf7.a(rwbVar), z);
                }
            }
            g9bVar.getClass();
            if (b2 != null && (dncVar2 = b2.profile_color) != null) {
                i7 = dncVar2.color;
            } else {
                i7 = -1;
            }
            a01 a01Var = gg7.w1(g9bVar.a).L3;
            if (a01Var == null) {
                g2 = null;
            } else {
                g2 = a01Var.g(i7);
            }
            g9bVar.c(g2, z);
        } else {
            iqb O0 = gg7.w1(i11).O0(Long.valueOf(-j));
            if (O0 != null) {
                rwb rwbVar2 = O0.emoji_status;
                if (rwbVar2 instanceof twb) {
                    g9bVar.c(wf7.a(rwbVar2), z);
                }
            }
            g9bVar.getClass();
            if (O0 != null && (dncVar = O0.profile_color) != null) {
                i6 = dncVar.color;
            } else {
                i6 = -1;
            }
            a01 a01Var2 = gg7.w1(g9bVar.a).L3;
            if (a01Var2 == null) {
                g = null;
            } else {
                g = a01Var2.g(i6);
            }
            g9bVar.c(g, z);
        }
        invalidate();
    }

    public float getFragmentTransitionProgress() {
        return this.M;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = true;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.x;
            if (i < arrayList.size()) {
                ((l09) arrayList.get(i)).b.H();
                i++;
            } else {
                ws7.f(this.c).b(this, ws7.E5);
                return;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        this.y = false;
        while (true) {
            ArrayList arrayList = this.x;
            if (i < arrayList.size()) {
                ((l09) arrayList.get(i)).b.J();
                i++;
            } else {
                ws7.f(this.c).n(this, ws7.E5);
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.R < 0.9f) {
            z = this.U.contains(motionEvent.getX(), motionEvent.getY());
        } else if (motionEvent.getX() >= this.j0 && motionEvent.getX() <= this.k0 && Math.abs(motionEvent.getY() - this.l0) < pm.M(32.0f)) {
            z = true;
        } else {
            z = false;
        }
        k09 k09Var = this.s0;
        if (z && motionEvent.getAction() == 0) {
            this.t0 = System.currentTimeMillis();
            this.u0 = motionEvent.getX();
            this.v0 = motionEvent.getY();
            pm.r(k09Var);
            pm.i3(k09Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (motionEvent.getAction() == 1) {
            pm.r(k09Var);
            if (z && System.currentTimeMillis() - this.t0 <= ViewConfiguration.getTapTimeout() && n3i.a(this.u0, this.v0, motionEvent.getX(), motionEvent.getY()) <= pm.M(12.0f)) {
                t8b t8bVar = this.Q;
                long j = this.d;
                if (t8bVar.L(j) || t8bVar.J(j) || !this.x.isEmpty()) {
                    e(this.r0);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 3) {
            this.t0 = -1L;
            pm.r(k09Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBarActionMode(float f) {
        if (ave.I.o()) {
            return;
        }
        this.S = f;
        invalidate();
    }

    public void setExpandProgress(float f) {
        if (this.R != f) {
            this.R = f;
            invalidate();
        }
    }

    public void setFragmentTransitionProgress(float f) {
        if (this.M == f) {
            return;
        }
        this.M = f;
        invalidate();
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.L == f) {
            return;
        }
        this.L = f;
        invalidate();
    }

    public void setStories(qnc qncVar) {
        f(true, false);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.n && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public void e(g88 g88Var) {
    }
}
