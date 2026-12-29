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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class ProfileStoriesView extends View implements ax7 {
    public static final int w0 = 0;
    public nc9 H;
    public boolean I;
    public boolean J;
    public float K;
    public float L;
    public float M;
    public int N;
    public wfb O;
    public final kgb P;
    public final xfb Q;
    public float R;
    public float S;
    public final RectF T;
    public final RectF U;
    public final RectF V;
    private final Path W;
    public final Paint a;
    public final sn a0;
    public final Paint b;
    public final sn b0;
    public final int c;
    public final sn c0;
    public final long d;
    public float d0;
    public final boolean e;
    public ValueAnimator e0;
    public final tx5 f;
    private final Path f0;
    public final Matrix g0;
    public final p09 h;
    public final PathMeasure h0;
    private final Path i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public final uo n;
    public float n0;
    public boolean o0;
    public final sn p0;
    public final sn q0;
    public int r;
    public final v87 r0;
    public int s;
    public final q59 s0;
    public long t0;
    public float u0;
    public float v0;
    public r59 w;
    public final ArrayList x;
    public boolean y;

    public ProfileStoriesView(Context context, int i, long j, boolean z, tx5 tx5Var, p09 p09Var, ule uleVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        uo uoVar = new uo(false, true, true);
        this.n = uoVar;
        Paint paint4 = new Paint(1);
        this.x = new ArrayList();
        Paint paint5 = new Paint(1);
        this.K = 1.0f;
        this.L = 1.0f;
        this.P = new kgb(this);
        this.T = new RectF();
        this.U = new RectF();
        this.V = new RectF();
        this.W = new Path();
        i63 i63Var = i63.h;
        this.a0 = new sn(this, 0L, 480L, i63Var);
        this.b0 = new sn(this, 0L, 240L, i63Var);
        this.c0 = new sn(this, 0L, 150L, i63.f);
        this.d0 = 1.0f;
        this.f0 = new Path();
        this.g0 = new Matrix();
        this.h0 = new PathMeasure();
        this.i0 = new Path();
        this.p0 = new sn(this, 0L, 350L, i63Var);
        this.q0 = new sn(this, 0L, 350L, i63Var);
        r09 r09Var = (r09) this;
        this.r0 = new v87(r09Var, (byte) 12);
        this.s0 = new q59(r09Var, (byte) 0);
        this.c = i;
        this.d = j;
        this.e = z;
        this.f = tx5Var;
        this.h = p09Var;
        p09Var.getImageReceiver().L1 = new q59(r09Var, (byte) 1);
        this.Q = mk7.w1(i).S1();
        paint.setColor(1526726655);
        paint.getAlpha();
        paint.setStrokeWidth(nm.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint2.setColor(yle.u0(yle.Wk, uleVar));
        paint2.setStrokeWidth(nm.O(1.5f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint3.setColor(yle.u0(yle.X5, uleVar));
        uoVar.w(nm.M(18.0f));
        uoVar.n(0.4f, 320L, i63Var);
        uoVar.x(nm.o());
        uoVar.u(-1);
        uoVar.q(true);
        uoVar.setCallback(this);
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint5.setStrokeWidth(nm.O(2.33f));
        paint5.setStyle(style);
        f(false, false);
    }

    public static r59 d(r59 r59Var, r59 r59Var2, r59 r59Var3) {
        if (r59Var3 != null) {
            RectF rectF = r59Var3.n;
            if (r59Var == null) {
                if (r59Var2 != null) {
                    return r59Var2;
                }
                return null;
            }
            RectF rectF2 = r59Var.n;
            if (r59Var2 != null) {
                RectF rectF3 = r59Var2.n;
                if (Math.min(Math.abs(rectF2.left - rectF.right), Math.abs(rectF2.right - rectF.left)) <= Math.min(Math.abs(rectF3.left - rectF.right), Math.abs(rectF3.right - rectF.left))) {
                    return r59Var2;
                }
            }
            return r59Var;
        }
        return null;
    }

    private float getExpandRight() {
        return this.m0 - (this.p0.e(this.o0) * nm.M(71.0f));
    }

    public final void a(Canvas canvas, r59 r59Var, r59 r59Var2) {
        if (r59Var2 == null) {
            return;
        }
        RectF rectF = r59Var2.m;
        RectF rectF2 = nm.P;
        rectF2.set(rectF);
        float f = -(nm.O(1.66f) * r59Var2.j);
        rectF2.inset(f, f);
        float centerX = rectF.centerX();
        float width = rectF.width() / 2.0f;
        RectF rectF3 = r59Var.m;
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
        if (qe2.b0(t9f.w0, this.d)) {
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

    public final void c(Canvas canvas, r59 r59Var, r59 r59Var2, r59 r59Var3, Paint paint) {
        boolean z;
        double degrees;
        double degrees2;
        float width;
        r59 r59Var4 = r59Var;
        RectF rectF = r59Var2.n;
        if (r59Var4 == null) {
            if (r59Var3 == null) {
                b(0.0f, 360.0f, canvas, paint, rectF);
                return;
            }
            r59Var4 = r59Var3;
        } else {
            RectF rectF2 = r59Var4.n;
            if (r59Var3 != null) {
                RectF rectF3 = r59Var3.n;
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
        RectF rectF4 = r59Var4.n;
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
        if (i == ex7.E5) {
            f(true, true);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Stories.ProfileStoriesView.dispatchDraw(android.graphics.Canvas):void");
    }

    public final void f(boolean z, boolean z2) {
        boolean z3;
        flc flcVar;
        int i;
        ArrayList<TL_stories.StoryItem> arrayList;
        int i2;
        int i3;
        ArrayList arrayList2;
        xfb xfbVar;
        int i4;
        int size;
        int i5;
        boolean z4;
        String str;
        int i6;
        ck7 g;
        TLRPC.PeerColor peerColor;
        int i7;
        ck7 g2;
        TLRPC.PeerColor peerColor2;
        boolean z5;
        TL_stories.StoryItem storyItem;
        boolean z6;
        int i8;
        int i9;
        int i10;
        if (this.e) {
            return;
        }
        int i11 = this.c;
        long e = t9f.h(i11).e();
        long j = this.d;
        int i12 = 0;
        if (j == e) {
            z3 = true;
        } else {
            z3 = false;
        }
        int currentTime = ConnectionsManager.getInstance(i11).getCurrentTime();
        flc y = mk7.w1(i11).S1().y(j);
        flc x = mk7.w1(i11).S1().x(j);
        int i13 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i13 == 0) {
            flcVar = null;
        } else {
            flcVar = y;
        }
        if (y != null) {
            i = Math.max(0, y.max_read_id);
        } else {
            i = 0;
        }
        if (x != null) {
            i = Math.max(i, x.max_read_id);
        }
        if (flcVar == null || (arrayList = flcVar.stories) == null) {
            arrayList = new ArrayList<>();
        }
        ArrayList arrayList3 = new ArrayList();
        boolean z7 = true;
        int i14 = this.r;
        this.r = 0;
        boolean z8 = z3;
        int i15 = 0;
        while (i12 < arrayList.size()) {
            TL_stories.StoryItem storyItem2 = arrayList.get(i12);
            int i16 = i12;
            if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                if (storyItem2.id > i) {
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
                TL_stories.StoryItem storyItem3 = arrayList.get(i17);
                if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                    i10 = i17;
                } else {
                    if (storyItem3 instanceof TL_stories.TL_storyItemSkipped) {
                        int i18 = storyItem3.id;
                        i10 = i17;
                        if (x != null) {
                            for (int i19 = 0; i19 < x.stories.size(); i19++) {
                                if (x.stories.get(i19).id == i18) {
                                    storyItem3 = x.stories.get(i19);
                                    break;
                                }
                            }
                        }
                        storyItem3 = storyItem3;
                        boolean z9 = storyItem3 instanceof TL_stories.TL_storyItemSkipped;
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
                    int i21 = storyItem3.expire_date;
                    if ((i21 == 0 || currentTime <= i21) && (z8 || storyItem3.id > i)) {
                        arrayList3.add(storyItem3);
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
                TL_stories.StoryItem storyItem4 = arrayList.get(i22);
                if (storyItem4 instanceof TL_stories.TL_storyItemSkipped) {
                    int i23 = storyItem4.id;
                    i8 = i22;
                    if (x != null) {
                        int i24 = 0;
                        while (true) {
                            if (i24 >= x.stories.size()) {
                                break;
                            } else if (x.stories.get(i24).id == i23) {
                                storyItem4 = x.stories.get(i24);
                                break;
                            } else {
                                i24++;
                            }
                        }
                    }
                    boolean z10 = storyItem4 instanceof TL_stories.TL_storyItemSkipped;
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
                if (!(storyItem4 instanceof TL_stories.TL_storyItemDeleted) && (((i9 = storyItem4.expire_date) == 0 || currentTime <= i9) && !arrayList3.contains(storyItem4))) {
                    arrayList3.add(storyItem4);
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
            xfbVar = this.Q;
            i4 = -1;
            if (i26 >= size2) {
                break;
            }
            r59 r59Var = (r59) arrayList2.get(i26);
            int i27 = 0;
            while (true) {
                if (i27 < arrayList3.size()) {
                    storyItem = (TL_stories.StoryItem) arrayList3.get(i27);
                    if (storyItem.id == r59Var.a) {
                        break;
                    }
                    i27++;
                } else {
                    i27 = -1;
                    storyItem = null;
                    break;
                }
            }
            if (i27 == -1) {
                r59Var.e = 0.0f;
            } else {
                r59Var.c = i27;
                if (!z8 && (flcVar == null || storyItem == null || storyItem.id > xfbVar.w(j))) {
                    z6 = false;
                } else {
                    z6 = z7;
                }
                r59Var.d = z6;
            }
            if (!z) {
                boolean z11 = z7;
                r59Var.f.g(r59Var.d, z11);
                r59Var.g.f(z11, r59Var.c);
                r59Var.h.f(z11, r59Var.e);
            }
            i26++;
            z7 = true;
        }
        int i28 = 0;
        while (i28 < arrayList3.size()) {
            TL_stories.StoryItem storyItem5 = (TL_stories.StoryItem) arrayList3.get(i28);
            int i29 = 0;
            while (true) {
                if (i29 < arrayList2.size()) {
                    if (((r59) arrayList2.get(i29)).a == storyItem5.id) {
                        break;
                    }
                    i29++;
                } else {
                    i29 = i4;
                    break;
                }
            }
            if (i29 == i4) {
                storyItem5.dialogId = j;
                r59 r59Var2 = new r59(this, storyItem5);
                r59Var2.c = i28;
                r59Var2.e = 1.0f;
                sn snVar = r59Var2.h;
                snVar.f(true, 0.0f);
                if (!z8 && (flcVar == null || storyItem5.id > flcVar.max_read_id)) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                r59Var2.d = z5;
                if (!z) {
                    r59Var2.f.g(z5, true);
                    r59Var2.g.f(true, r59Var2.c);
                    snVar.f(true, r59Var2.e);
                }
                arrayList2.add(r59Var2);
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
            r59 r59Var3 = (r59) arrayList2.get(i30);
            if (r59Var3.e > 0.0f) {
                this.w = r59Var3;
                break;
            }
            i30++;
        }
        ArrayList E = xfbVar.E(j);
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
            ofFloat.addUpdateListener(new rl(this, zArr, (byte) 24));
            this.e0.addListener(new wa8(this, zArr, (byte) 6));
            h50.p(3.0f, this.e0);
            this.e0.setDuration(400L);
            this.e0.setStartDelay(120L);
            this.e0.start();
        }
        this.s = i5;
        if (i5 > 0) {
            z4 = false;
            str = fj6.G(i5, "Stories", new Object[0]);
        } else {
            z4 = false;
            str = "";
        }
        if (z && !fj6.a0) {
            z4 = true;
        }
        this.n.t(str, z4, true);
        kgb kgbVar = this.P;
        if (i13 >= 0) {
            k2d b2 = mk7.w1(i11).b2(Long.valueOf(j));
            if (b2 != null) {
                TLRPC.EmojiStatus emojiStatus = b2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    kgbVar.c(ck7.a(emojiStatus), z);
                }
            }
            kgbVar.getClass();
            if (b2 != null && (peerColor2 = b2.profile_color) != null) {
                i7 = peerColor2.color;
            } else {
                i7 = -1;
            }
            l01 l01Var = mk7.w1(kgbVar.a).L3;
            if (l01Var == null) {
                g2 = null;
            } else {
                g2 = l01Var.g(i7);
            }
            kgbVar.c(g2, z);
        } else {
            bxb O0 = mk7.w1(i11).O0(Long.valueOf(-j));
            if (O0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                    kgbVar.c(ck7.a(emojiStatus2), z);
                }
            }
            kgbVar.getClass();
            if (O0 != null && (peerColor = O0.profile_color) != null) {
                i6 = peerColor.color;
            } else {
                i6 = -1;
            }
            l01 l01Var2 = mk7.w1(kgbVar.a).L3;
            if (l01Var2 == null) {
                g = null;
            } else {
                g = l01Var2.g(i6);
            }
            kgbVar.c(g, z);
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
                ((r59) arrayList.get(i)).b.H();
                i++;
            } else {
                ex7.f(this.c).b(this, ex7.E5);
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
                ((r59) arrayList.get(i)).b.J();
                i++;
            } else {
                ex7.f(this.c).n(this, ex7.E5);
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.R < 0.9f) {
            z = this.U.contains(motionEvent.getX(), motionEvent.getY());
        } else if (motionEvent.getX() >= this.j0 && motionEvent.getX() <= this.k0 && Math.abs(motionEvent.getY() - this.l0) < nm.M(32.0f)) {
            z = true;
        } else {
            z = false;
        }
        q59 q59Var = this.s0;
        if (z && motionEvent.getAction() == 0) {
            this.t0 = System.currentTimeMillis();
            this.u0 = motionEvent.getX();
            this.v0 = motionEvent.getY();
            nm.r(q59Var);
            nm.i3(q59Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (motionEvent.getAction() == 1) {
            nm.r(q59Var);
            if (z && System.currentTimeMillis() - this.t0 <= ViewConfiguration.getTapTimeout() && lvh.a(this.u0, this.v0, motionEvent.getX(), motionEvent.getY()) <= nm.M(12.0f)) {
                xfb xfbVar = this.Q;
                long j = this.d;
                if (xfbVar.L(j) || xfbVar.J(j) || !this.x.isEmpty()) {
                    e(this.r0);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 3) {
            this.t0 = -1L;
            nm.r(q59Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBarActionMode(float f) {
        if (yle.I.o()) {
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

    public void setStories(flc flcVar) {
        f(true, false);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.n && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public void e(v87 v87Var) {
    }
}
