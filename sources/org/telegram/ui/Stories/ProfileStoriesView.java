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
public class ProfileStoriesView extends View implements a38 {
    public static final int w0 = 0;
    public vj9 H;
    public boolean I;
    public boolean J;
    public float K;
    public float L;
    public float M;
    public int N;
    public mpb O;
    public final bqb P;
    public final npb Q;
    public float R;
    public float S;
    public final RectF T;
    public final RectF U;
    public final RectF V;
    private final Path W;
    public final Paint a;
    public final go a0;
    public final Paint b;
    public final go b0;
    public final int c;
    public final go c0;
    public final long d;
    public float d0;
    public final boolean e;
    public ValueAnimator e0;
    public final af6 f;
    private final Path f0;
    public final Matrix g0;
    public final n79 h;
    public final PathMeasure h0;
    private final Path i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public final hp n;
    public float n0;
    public boolean o0;
    public final go p0;
    public final go q0;
    public int r;
    public final c89 r0;
    public int s;
    public final uc9 s0;
    public long t0;
    public float u0;
    public float v0;
    public vc9 w;
    public final ArrayList x;
    public boolean y;

    public ProfileStoriesView(Context context, int i, long j, boolean z, af6 af6Var, n79 n79Var, krd krdVar) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        hp hpVar = new hp(false, true, true);
        this.n = hpVar;
        Paint paint4 = new Paint(1);
        this.x = new ArrayList();
        Paint paint5 = new Paint(1);
        this.K = 1.0f;
        this.L = 1.0f;
        this.P = new bqb(this);
        this.T = new RectF();
        this.U = new RectF();
        this.V = new RectF();
        this.W = new Path();
        d93 d93Var = d93.h;
        this.a0 = new go(this, 0L, 480L, d93Var);
        this.b0 = new go(this, 0L, 240L, d93Var);
        this.c0 = new go(this, 0L, 150L, d93.f);
        this.d0 = 1.0f;
        this.f0 = new Path();
        this.g0 = new Matrix();
        this.h0 = new PathMeasure();
        this.i0 = new Path();
        this.p0 = new go(this, 0L, 350L, d93Var);
        this.q0 = new go(this, 0L, 350L, d93Var);
        q79 q79Var = (q79) this;
        this.r0 = new c89(q79Var, (byte) 1);
        this.s0 = new uc9(q79Var, (byte) 0);
        this.c = i;
        this.d = j;
        this.e = z;
        this.f = af6Var;
        this.h = n79Var;
        n79Var.getImageReceiver().L1 = new uc9(q79Var, (byte) 1);
        this.Q = kq7.w1(i).S1();
        paint.setColor(1526726655);
        paint.getAlpha();
        paint.setStrokeWidth(an.O(1.5f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint2.setColor(ord.u0(ord.Wk, krdVar));
        paint2.setStrokeWidth(an.O(1.5f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint3.setColor(ord.u0(ord.X5, krdVar));
        hpVar.w(an.M(18.0f));
        hpVar.n(0.4f, 320L, d93Var);
        hpVar.x(an.o());
        hpVar.u(-1);
        hpVar.q(true);
        hpVar.setCallback(this);
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint5.setStrokeWidth(an.O(2.33f));
        paint5.setStyle(style);
        f(false, false);
    }

    public static vc9 d(vc9 vc9Var, vc9 vc9Var2, vc9 vc9Var3) {
        if (vc9Var3 != null) {
            RectF rectF = vc9Var3.n;
            if (vc9Var == null) {
                if (vc9Var2 != null) {
                    return vc9Var2;
                }
                return null;
            }
            RectF rectF2 = vc9Var.n;
            if (vc9Var2 != null) {
                RectF rectF3 = vc9Var2.n;
                if (Math.min(Math.abs(rectF2.left - rectF.right), Math.abs(rectF2.right - rectF.left)) <= Math.min(Math.abs(rectF3.left - rectF.right), Math.abs(rectF3.right - rectF.left))) {
                    return vc9Var2;
                }
            }
            return vc9Var;
        }
        return null;
    }

    private float getExpandRight() {
        return this.m0 - (this.p0.e(this.o0) * an.M(71.0f));
    }

    public final void a(Canvas canvas, vc9 vc9Var, vc9 vc9Var2) {
        if (vc9Var2 == null) {
            return;
        }
        RectF rectF = vc9Var2.m;
        RectF rectF2 = an.P;
        rectF2.set(rectF);
        float f = -(an.O(1.66f) * vc9Var2.j);
        rectF2.inset(f, f);
        float centerX = rectF.centerX();
        float width = rectF.width() / 2.0f;
        RectF rectF3 = vc9Var.m;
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
        if (yg2.b0(mfe.w0, this.d)) {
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

    public final void c(Canvas canvas, vc9 vc9Var, vc9 vc9Var2, vc9 vc9Var3, Paint paint) {
        boolean z;
        double degrees;
        double degrees2;
        float width;
        vc9 vc9Var4 = vc9Var;
        RectF rectF = vc9Var2.n;
        if (vc9Var4 == null) {
            if (vc9Var3 == null) {
                b(0.0f, 360.0f, canvas, paint, rectF);
                return;
            }
            vc9Var4 = vc9Var3;
        } else {
            RectF rectF2 = vc9Var4.n;
            if (vc9Var3 != null) {
                RectF rectF3 = vc9Var3.n;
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
        RectF rectF4 = vc9Var4.n;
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
        if (i == e38.E5) {
            f(true, true);
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r43) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Stories.ProfileStoriesView.dispatchDraw(android.graphics.Canvas):void");
    }

    public final void f(boolean z, boolean z2) {
        boolean z3;
        TL_stories.PeerStories peerStories;
        int i;
        ArrayList<TL_stories.StoryItem> arrayList;
        int i2;
        int i3;
        ArrayList arrayList2;
        npb npbVar;
        int i4;
        int size;
        int i5;
        boolean z4;
        String str;
        int i6;
        aq7 d;
        TLRPC.PeerColor peerColor;
        int i7;
        aq7 d2;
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
        long e = mfe.h(i11).e();
        long j = this.d;
        int i12 = 0;
        if (j == e) {
            z3 = true;
        } else {
            z3 = false;
        }
        int currentTime = ConnectionsManager.getInstance(i11).getCurrentTime();
        TL_stories.PeerStories y = kq7.w1(i11).S1().y(j);
        TL_stories.PeerStories x = kq7.w1(i11).S1().x(j);
        int i13 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i13 == 0) {
            peerStories = null;
        } else {
            peerStories = y;
        }
        if (y != null) {
            i = Math.max(0, y.max_read_id);
        } else {
            i = 0;
        }
        if (x != null) {
            i = Math.max(i, x.max_read_id);
        }
        if (peerStories == null || (arrayList = peerStories.stories) == null) {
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
            npbVar = this.Q;
            i4 = -1;
            if (i26 >= size2) {
                break;
            }
            vc9 vc9Var = (vc9) arrayList2.get(i26);
            int i27 = 0;
            while (true) {
                if (i27 < arrayList3.size()) {
                    storyItem = (TL_stories.StoryItem) arrayList3.get(i27);
                    if (storyItem.id == vc9Var.a) {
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
                vc9Var.e = 0.0f;
            } else {
                vc9Var.c = i27;
                if (!z8 && (peerStories == null || storyItem == null || storyItem.id > npbVar.w(j))) {
                    z6 = false;
                } else {
                    z6 = z7;
                }
                vc9Var.d = z6;
            }
            if (!z) {
                boolean z11 = z7;
                vc9Var.f.g(vc9Var.d, z11);
                vc9Var.g.f(z11, vc9Var.c);
                vc9Var.h.f(z11, vc9Var.e);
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
                    if (((vc9) arrayList2.get(i29)).a == storyItem5.id) {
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
                vc9 vc9Var2 = new vc9(this, storyItem5);
                vc9Var2.c = i28;
                vc9Var2.e = 1.0f;
                go goVar = vc9Var2.h;
                goVar.f(true, 0.0f);
                if (!z8 && (peerStories == null || storyItem5.id > peerStories.max_read_id)) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                vc9Var2.d = z5;
                if (!z) {
                    vc9Var2.f.g(z5, true);
                    vc9Var2.g.f(true, vc9Var2.c);
                    goVar.f(true, vc9Var2.e);
                }
                arrayList2.add(vc9Var2);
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
            vc9 vc9Var3 = (vc9) arrayList2.get(i30);
            if (vc9Var3.e > 0.0f) {
                this.w = vc9Var3;
                break;
            }
            i30++;
        }
        ArrayList E = npbVar.E(j);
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
            ofFloat.addUpdateListener(new em(this, zArr, (byte) 24));
            this.e0.addListener(new ah8(this, zArr, (byte) 6));
            w50.p(3.0f, this.e0);
            this.e0.setDuration(400L);
            this.e0.setStartDelay(120L);
            this.e0.start();
        }
        this.s = i5;
        if (i5 > 0) {
            z4 = false;
            str = qo6.G(i5, "Stories", new Object[0]);
        } else {
            z4 = false;
            str = "";
        }
        if (z && !qo6.a0) {
            z4 = true;
        }
        this.n.t(str, z4, true);
        bqb bqbVar = this.P;
        if (i13 >= 0) {
            TLRPC.User b2 = kq7.w1(i11).b2(Long.valueOf(j));
            if (b2 != null) {
                TLRPC.EmojiStatus emojiStatus = b2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    bqbVar.c(aq7.a(emojiStatus), z);
                }
            }
            bqbVar.getClass();
            if (b2 != null && (peerColor2 = b2.profile_color) != null) {
                i7 = peerColor2.color;
            } else {
                i7 = -1;
            }
            bq7 bq7Var = kq7.w1(bqbVar.a).L3;
            if (bq7Var == null) {
                d2 = null;
            } else {
                d2 = bq7Var.d(i7);
            }
            bqbVar.c(d2, z);
        } else {
            TLRPC.Chat O0 = kq7.w1(i11).O0(Long.valueOf(-j));
            if (O0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                    bqbVar.c(aq7.a(emojiStatus2), z);
                }
            }
            bqbVar.getClass();
            if (O0 != null && (peerColor = O0.profile_color) != null) {
                i6 = peerColor.color;
            } else {
                i6 = -1;
            }
            bq7 bq7Var2 = kq7.w1(bqbVar.a).L3;
            if (bq7Var2 == null) {
                d = null;
            } else {
                d = bq7Var2.d(i6);
            }
            bqbVar.c(d, z);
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
                ((vc9) arrayList.get(i)).b.H();
                i++;
            } else {
                e38.f(this.c).b(this, e38.E5);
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
                ((vc9) arrayList.get(i)).b.J();
                i++;
            } else {
                e38.f(this.c).n(this, e38.E5);
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.R < 0.9f) {
            z = this.U.contains(motionEvent.getX(), motionEvent.getY());
        } else if (motionEvent.getX() >= this.j0 && motionEvent.getX() <= this.k0 && Math.abs(motionEvent.getY() - this.l0) < an.M(32.0f)) {
            z = true;
        } else {
            z = false;
        }
        uc9 uc9Var = this.s0;
        if (z && motionEvent.getAction() == 0) {
            this.t0 = System.currentTimeMillis();
            this.u0 = motionEvent.getX();
            this.v0 = motionEvent.getY();
            an.r(uc9Var);
            an.i3(uc9Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (motionEvent.getAction() == 1) {
            an.r(uc9Var);
            if (z && System.currentTimeMillis() - this.t0 <= ViewConfiguration.getTapTimeout() && w0h.a(this.u0, this.v0, motionEvent.getX(), motionEvent.getY()) <= an.M(12.0f)) {
                npb npbVar = this.Q;
                long j = this.d;
                if (npbVar.L(j) || npbVar.J(j) || !this.x.isEmpty()) {
                    e(this.r0);
                    return true;
                }
            }
        } else if (motionEvent.getAction() == 3) {
            this.t0 = -1L;
            an.r(uc9Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBarActionMode(float f) {
        if (ord.I.o()) {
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

    public void setStories(TL_stories.PeerStories peerStories) {
        f(true, false);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.n && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public void e(c89 c89Var) {
    }
}
