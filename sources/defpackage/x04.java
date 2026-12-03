package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class x04 extends ViewGroup implements otb {
    public boolean E;
    public Boolean F;
    public float G;
    public float H;
    public boolean I;
    public ValueAnimator J;
    public int K;
    public int L;
    public int M;
    public float N;
    public final a14 O;
    public Long a;
    public boolean b;
    public final boolean c;
    public final af0 d;
    public final k79 e;
    public final hq8 f;
    public final boolean h;
    public final boolean n;
    public Long r;
    public TLRPC.Document s;
    public f34 w;
    public dm x;
    public boolean y;

    public x04(a14 a14Var, Context context, int i) {
        super(context);
        this.O = a14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = true;
        this.n = false;
        setBackground(wtb.N(a14Var.k(), 0, 0));
        k79 k79Var = new k79(i, ol.M(24.0f), ol.M(24.0f), false, null);
        this.e = k79Var;
        k79Var.setBounds(ol.M(3.0f), ol.M(3.0f), ol.M(27.0f), ol.M(27.0f));
        k79Var.N(this);
        k79Var.F(true);
        k79Var.start();
        d();
    }

    private void setColor(int i) {
        a14 a14Var = this.O;
        int i2 = a14Var.T;
        if (i2 == 5 || i2 == 7) {
            i = a14Var.Q;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        af0 af0Var = this.d;
        if (af0Var != null && !this.c) {
            af0Var.setColorFilter(porterDuffColorFilter);
            af0Var.invalidate();
        }
        k79 k79Var = this.e;
        if (k79Var != null) {
            k79Var.setColorFilter(porterDuffColorFilter);
            invalidate();
        }
    }

    public final void a(Boolean bool) {
        hq8 hq8Var = this.f;
        if (hq8Var == null) {
            return;
        }
        this.F = bool;
        if (bool == null) {
            e(false);
            return;
        }
        e(true);
        if (bool.booleanValue()) {
            hq8Var.setImageResource(2131232252);
            return;
        }
        Drawable mutate = getResources().getDrawable(2131232234).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        hq8Var.setImageDrawable(mutate);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Ef));
        hashSet.add(Integer.valueOf(wtb.Gf));
        hashSet.add(Integer.valueOf(wtb.Nl));
    }

    public final void b() {
        ul ulVar;
        dm dmVar = this.x;
        if (dmVar != null && (ulVar = dmVar.k) != null) {
            if (ulVar.y() != null) {
                ulVar.y().I(0);
                ulVar.y().stop();
            } else if (ulVar.m() != null) {
                ulVar.m().stop();
            }
        }
    }

    public final void c() {
        cr5 cr5Var;
        TLRPC.PhotoSize x;
        TLRPC.InputStickerSet tL_inputStickerSetShortName;
        dm m;
        af0 af0Var = this.d;
        if (af0Var == null) {
            return;
        }
        if (this.y && this.E) {
            dm dmVar = this.x;
            if (dmVar == null) {
                if (this.s != null || this.r != null) {
                    af0Var.b();
                    TLRPC.Document document = this.s;
                    int i = xgc.t0;
                    a14 a14Var = this.O;
                    if (document != null) {
                        m = dm.l(i, a14Var.S, document);
                        this.x = m;
                    } else {
                        m = dm.m(i, this.r.longValue(), null, a14Var.S);
                        this.x = m;
                    }
                    m.b(af0Var);
                    af0Var.setImageDrawable(this.x);
                }
            } else {
                dmVar.o(af0Var);
                this.x = null;
            }
            af0Var.b();
            f34 f34Var = this.w;
            if (f34Var != null) {
                TLRPC.StickerSet stickerSet = f34Var.b;
                if (stickerSet == null || (x = pe4.x(stickerSet.thumbs, 90, false, null, false)) == null) {
                    cr5Var = null;
                } else {
                    if (stickerSet.access_hash != 0) {
                        tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetShortName.id = stickerSet.id;
                        tL_inputStickerSetShortName.access_hash = stickerSet.access_hash;
                    } else {
                        tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                        tL_inputStickerSetShortName.short_name = stickerSet.short_name;
                    }
                    TLRPC.InputStickerSet inputStickerSet = tL_inputStickerSetShortName;
                    TLRPC.FileLocation fileLocation = x.location;
                    cr5Var = cr5.h(fileLocation, x.size, null, null, null, 1, fileLocation.dc_id, inputStickerSet, x.type);
                }
                this.d.o(cr5Var, "24_24", null, null, this.w);
                if (this.w.d != null) {
                    gw6.d0(xgc.t0).n0(this.w.d, false);
                    this.w.d = null;
                }
            }
        } else {
            dm dmVar2 = this.x;
            if (dmVar2 != null) {
                dmVar2.o(af0Var);
                this.x = null;
            }
            af0Var.b();
        }
        if (this.y && this.E) {
            af0Var.onAttachedToWindow();
        } else {
            af0Var.onDetachedFromWindow();
        }
        f();
    }

    public final void d() {
        Drawable background = getBackground();
        a14 a14Var = this.O;
        int k = a14Var.k();
        rtb rtbVar = a14Var.s;
        wtb.F1(background, k, false);
        if (a14Var.P) {
            setColor(lo2.o(wtb.v0(wtb.Nl, rtbVar), (int) (ol.S1(0.4f, 0.8f, this.H) * 255.0f)));
            return;
        }
        setColor(lo2.f(this.H, wtb.v0(wtb.Ef, rtbVar), wtb.v0(wtb.Gf, rtbVar)));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        k79 k79Var = this.e;
        if (k79Var != null && this.E) {
            k79Var.draw(canvas);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (!this.E) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean z) {
        float f;
        int i;
        float f2 = this.G;
        float f3 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (Math.abs(f2 - f) < 0.01f) {
            return;
        }
        if (z) {
            f3 = 1.0f;
        }
        this.G = f3;
        hq8 hq8Var = this.f;
        hq8Var.setScaleX(f3);
        hq8Var.setScaleY(this.G);
        hq8Var.setAlpha(this.G);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        hq8Var.setVisibility(i);
    }

    public final void f() {
        hq8 hq8Var = this.f;
        if (hq8Var != null && !hq8Var.h && (getDrawable() instanceof dm)) {
            if (((dm) getDrawable()).c()) {
                hq8Var.setImageReceiver(null);
                hq8Var.setColor(this.O.Q);
                return;
            }
            ul ulVar = ((dm) getDrawable()).k;
            if (ulVar != null) {
                hq8Var.setImageReceiver(ulVar);
                hq8Var.invalidate();
            }
        }
    }

    public final void g(boolean z, boolean z2) {
        long j;
        af0 af0Var = this.d;
        if ((af0Var != null && af0Var.getImageReceiver().T == null && !this.O.P) || this.I == z) {
            return;
        }
        this.I = z;
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.J = null;
        }
        if (!z) {
            b();
        }
        float f = 0.0f;
        if (z2) {
            float f2 = this.H;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.J = ofFloat;
            ofFloat.addUpdateListener(new gt1(this, (byte) 25));
            this.J.addListener(new y7((byte) 29, this, z));
            ValueAnimator valueAnimator2 = this.J;
            if (lm5.d()) {
                j = 0;
            } else {
                j = 350;
            }
            valueAnimator2.setDuration(j);
            this.J.setInterpolator(j63.h);
            this.J.start();
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.H = f;
        d();
    }

    public Drawable getDrawable() {
        af0 af0Var = this.d;
        if (af0Var != null) {
            return af0Var.getImageReceiver().T;
        }
        return null;
    }

    @Override
    public final void invalidate() {
        if (lm5.b(this)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = true;
        c();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        c();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (!this.E) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        TLRPC.Document e;
        TLRPC.StickerSet stickerSet;
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription == null) {
            f34 f34Var = this.w;
            if (f34Var != null && (stickerSet = f34Var.b) != null && (str = stickerSet.title) != null) {
                contentDescription = str;
            } else {
                TLRPC.Document document = this.s;
                if (document != null) {
                    contentDescription = s87.V(document, null, null);
                } else {
                    Long l = this.r;
                    if (l != null && (e = dm.e(xgc.t0, l.longValue())) != null) {
                        contentDescription = s87.V(e, null, null);
                    }
                }
            }
        }
        Boolean bool = this.F;
        if (bool != null && !bool.booleanValue()) {
            String M0 = of6.M0(2131750788, null);
            if (contentDescription == null) {
                contentDescription = M0;
            } else {
                contentDescription = ((Object) contentDescription) + ", " + M0;
            }
        }
        if (contentDescription != null) {
            accessibilityNodeInfo.setContentDescription(contentDescription);
        }
        accessibilityNodeInfo.setSelected(this.I);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        af0 af0Var = this.d;
        if (af0Var != null) {
            int i5 = (i3 - i) / 2;
            int i6 = (i4 - i2) / 2;
            af0Var.layout(i5 - (af0Var.getMeasuredWidth() / 2), i6 - (af0Var.getMeasuredHeight() / 2), (af0Var.getMeasuredWidth() / 2) + i5, (af0Var.getMeasuredHeight() / 2) + i6);
        }
        hq8 hq8Var = this.f;
        if (hq8Var != null) {
            int i7 = i3 - i;
            int i8 = i4 - i2;
            hq8Var.layout(i7 - hq8Var.getMeasuredWidth(), i8 - hq8Var.getMeasuredHeight(), i7, i8);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(ol.M(30.0f), ol.M(30.0f));
        af0 af0Var = this.d;
        if (af0Var != null) {
            af0Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(24.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(24.0f), 1073741824));
        }
        hq8 hq8Var = this.f;
        if (hq8Var != null) {
            hq8Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(12.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(12.0f), 1073741824));
        }
    }

    @Override
    public final boolean performClick() {
        ul ulVar;
        dm dmVar = this.x;
        if (dmVar != null && (ulVar = dmVar.k) != null) {
            if (ulVar.m() != null) {
                ulVar.m().y(0L, true, false);
            }
            ulVar.w0(false);
        }
        return super.performClick();
    }

    public void setAnimatedEmojiDocument(TLRPC.Document document) {
        long j;
        TLRPC.Document document2 = this.s;
        if ((document2 != null || this.r != null) && document != null) {
            Long l = this.r;
            if (l != null) {
                j = l.longValue();
            } else {
                j = document2.id;
            }
            if (j == document.id) {
                return;
            }
        }
        dm dmVar = this.x;
        af0 af0Var = this.d;
        if (dmVar != null) {
            dmVar.o(af0Var);
            this.x = null;
        }
        af0Var.b();
        this.s = document;
        this.r = null;
        c();
    }

    public void setAnimatedEmojiDocumentId(long j) {
        long j2;
        TLRPC.Document document = this.s;
        if ((document != null || this.r != null) && j != 0) {
            Long l = this.r;
            if (l != null) {
                j2 = l.longValue();
            } else {
                j2 = document.id;
            }
            if (j2 == j) {
                return;
            }
        }
        dm dmVar = this.x;
        af0 af0Var = this.d;
        Long l2 = null;
        if (dmVar != null) {
            dmVar.o(af0Var);
            this.x = null;
        }
        af0Var.b();
        this.s = null;
        if (j != 0) {
            l2 = Long.valueOf(j);
        }
        this.r = l2;
        c();
    }

    public void setDrawable(Drawable drawable) {
        setAnimatedEmojiDocument(null);
        setStickerThumb(null);
        this.d.setImageDrawable(drawable);
    }

    public void setStickerThumb(f34 f34Var) {
        if (f34Var != null && f34Var.b == null) {
            f34Var = null;
        }
        f34 f34Var2 = this.w;
        if (f34Var2 != null && f34Var != null && f34Var2.b.id == f34Var.b.id) {
            return;
        }
        dm dmVar = this.x;
        af0 af0Var = this.d;
        if (dmVar != null && this.s == null && this.r == null) {
            dmVar.o(af0Var);
            this.x = null;
        }
        af0Var.b();
        this.w = f34Var;
        c();
    }

    @Override
    public final void updateColors() {
        a14 a14Var = this.O;
        try {
            int v0 = wtb.v0(wtb.Ef, a14Var.s);
            int v02 = wtb.v0(wtb.Gf, a14Var.s);
            int k = a14Var.k();
            if (v0 == this.K && v02 == this.L && k == this.M && this.N == this.H) {
                return;
            }
            this.K = v0;
            this.L = v02;
            this.M = k;
            this.N = this.H;
            d();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (lm5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }

    public x04(a14 a14Var, Context context, int i, boolean z) {
        super(context);
        this.O = a14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.h = false;
        this.n = z;
        if (z) {
            setBackground(wtb.Y(a14Var.k(), 8, 8));
        }
        af0 af0Var = new af0(context);
        this.d = af0Var;
        af0Var.x = false;
        af0Var.setImageDrawable(context.getResources().getDrawable(i).mutate());
        d();
        addView(af0Var);
    }

    public x04(a14 a14Var, Context context, TLRPC.Document document) {
        super(context);
        this.O = a14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        u04 u04Var = new u04(this, context);
        this.d = u04Var;
        u04Var.x = false;
        this.s = document;
        this.c = true;
        u04Var.setColorFilter(a14Var.getEmojiColorFilter());
        addView(u04Var);
        int i = hq8.M;
        hq8 hq8Var = new hq8(1, a14Var.s, context);
        this.f = hq8Var;
        hq8Var.setAlpha(0.0f);
        hq8Var.setScaleX(0.0f);
        hq8Var.setScaleY(0.0f);
        f();
        addView(hq8Var);
        d();
    }

    public x04(a14 a14Var, Context context, long j) {
        super(context);
        this.O = a14Var;
        setFocusable(true);
        this.N = -1.0f;
        this.b = true;
        this.h = false;
        this.n = false;
        jc0 jc0Var = new jc0((byte) 4, context, this);
        this.d = jc0Var;
        jc0Var.x = false;
        this.r = Long.valueOf(j);
        this.c = true;
        jc0Var.setColorFilter(a14Var.getEmojiColorFilter());
        addView(jc0Var);
        int i = hq8.M;
        hq8 hq8Var = new hq8(1, a14Var.s, context);
        this.f = hq8Var;
        hq8Var.setAlpha(0.0f);
        hq8Var.setScaleX(0.0f);
        hq8Var.setScaleY(0.0f);
        f();
        addView(hq8Var);
        d();
    }
}
