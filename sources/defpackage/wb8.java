package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class wb8 extends View implements tie {
    public boolean H;
    public int I;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final wie d;
    public final Drawable e;
    public final qfe f;
    public final qd h;
    public final Paint n;
    public qfe r;
    public int s;
    public boolean w;
    public nc8 x;
    public nc8 y;

    public wb8(int i, long j, wie wieVar, Context context) {
        super(context);
        boolean z;
        boolean z2;
        int i2;
        int i3;
        this.n = new Paint(1);
        this.s = -1;
        gj7 w1 = gj7.w1(i);
        ss ssVar = w1.r4;
        tub O0 = w1.O0(Long.valueOf(-j));
        this.a = i;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (z && !pe2.V(O0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = wieVar;
        Drawable e = h50.e(context, 2131231803);
        this.e = e;
        cke.x(this, e, aje.k6, wieVar, PorterDuff.Mode.SRC_IN);
        if (z) {
            if (z2) {
                i2 = 2131752489;
            } else {
                i2 = 2131752494;
            }
        } else {
            i2 = 2131752473;
        }
        String M0 = ki6.M0(i2, null);
        if (z && !z2 && gj7.w1(i).d4.getInt("boostingappearance", 0) < 3) {
            l01 l01Var = w1.K3;
            int i4 = Integer.MAX_VALUE;
            if (l01Var != null) {
                int min = Math.min(Integer.MAX_VALUE, l01Var.i(false));
                int max = Math.max(0, w1.K3.i(false));
                int min2 = Math.min(min, w1.K3.j());
                int max2 = Math.max(max, w1.K3.j());
                i4 = min2;
                i3 = max2;
            } else {
                i3 = 0;
            }
            int min3 = Math.min(i4, ssVar.l2.f());
            int min4 = Math.min(i3, ssVar.l2.f());
            l01 l01Var2 = w1.L3;
            if (l01Var2 != null) {
                int min5 = Math.min(min3, l01Var2.i(false));
                int max3 = Math.max(min4, w1.L3.i(false));
                min3 = Math.min(min5, w1.L3.j());
                min4 = Math.max(max3, w1.L3.j());
            }
            int min6 = Math.min(min3, ssVar.m2.f());
            int max4 = Math.max(min4, ssVar.m2.f());
            int min7 = Math.min(min6, ssVar.n2.f());
            int max5 = Math.max(max4, ssVar.n2.f());
            int min8 = Math.min(min7, ssVar.v2.f());
            int max6 = Math.max(max5, ssVar.v2.f());
            int min9 = Math.min(min8, ssVar.w2.f());
            int max7 = Math.max(max6, ssVar.w2.f());
            int i5 = O0 != null ? O0.level : 0;
            if (i5 < max7) {
                this.h = new qd(Math.max(i5, min9), wieVar, context, true);
            }
        }
        setContentDescription(M0);
        this.f = new qfe(M0, 16.0f, null);
        updateColors();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float M;
        int M2;
        int A;
        int measuredWidth;
        int A2;
        int measuredWidth2;
        Paint paint;
        float M3;
        int measuredWidth3;
        int M4 = nm.M(64.0f) / 2;
        if (ki6.a0) {
            M4 = getMeasuredWidth() - M4;
        }
        Drawable drawable = this.e;
        ru3.d(drawable, M4, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth4 = getMeasuredWidth() - nm.M(171.0f);
        int i2 = 0;
        qd qdVar = this.h;
        if (qdVar != null) {
            i = nm.M(8.0f) + qdVar.getIntrinsicWidth();
        } else {
            i = 0;
        }
        qfe qfeVar = this.f;
        qfeVar.p = measuredWidth4 - i;
        if (ki6.a0) {
            M = (getMeasuredWidth() - qfeVar.j()) - nm.M(71.0f);
        } else {
            M = nm.M(71.0f);
        }
        qfeVar.e(canvas, M, getMeasuredHeight() / 2.0f);
        if (qdVar != null) {
            int j = (int) (qfeVar.j() + M + nm.M(6.0f));
            qdVar.setBounds(j, 0, j, getHeight());
            qdVar.draw(canvas);
        }
        wie wieVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            if (ki6.a0) {
                measuredWidth3 = nm.M(58.0f);
            } else {
                measuredWidth3 = getMeasuredWidth() - nm.M(24.0f);
            }
            this.y.setBounds(measuredWidth3 - nm.M(11.0f), vs8.E(11.0f, getMeasuredHeight(), 2), measuredWidth3, (nm.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(nm.O(3.0f), aje.u0(aje.X5, wieVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            if (ki6.a0) {
                measuredWidth2 = nm.M(58.0f);
            } else {
                measuredWidth2 = getMeasuredWidth() - nm.M(24.0f);
            }
            this.y.setBounds(measuredWidth2 - nm.M(11.0f), vs8.E(11.0f, getMeasuredHeight(), 2), measuredWidth2, (nm.M(11.0f) + getMeasuredHeight()) / 2);
            nc8 nc8Var = this.y;
            float O = nm.O(3.0f);
            int i3 = aje.X5;
            nc8Var.f(O, aje.u0(i3, wieVar));
            this.y.draw(canvas);
            int M5 = measuredWidth2 - nm.M(18.0f);
            this.x.setBounds(M5 - nm.M(11.0f), vs8.E(11.0f, getMeasuredHeight(), 2), M5, (nm.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(nm.O(3.0f), aje.u0(i3, wieVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth5 = getMeasuredWidth() - nm.M(116.0f);
            float j2 = qfeVar.j();
            if (qdVar == null) {
                M2 = 0;
            } else {
                M2 = nm.M(12.0f) + qdVar.getIntrinsicWidth();
            }
            float min = (int) (measuredWidth5 - Math.min(j2 + M2, getMeasuredWidth() - nm.M(164.0f)));
            int min2 = (int) Math.min(this.r.j(), min);
            RectF rectF = nm.P;
            if (ki6.a0) {
                A = nm.M(15.0f);
            } else {
                A = ss6.A(33.0f, getMeasuredWidth(), min2);
            }
            float f = A;
            float measuredHeight = (getMeasuredHeight() - nm.M(22.0f)) / 2.0f;
            if (ki6.a0) {
                measuredWidth = nm.M(33.0f) + min2;
            } else {
                measuredWidth = getMeasuredWidth() - nm.M(15.0f);
            }
            rectF.set(f, measuredHeight, measuredWidth, (nm.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), this.n);
            qfe qfeVar2 = this.r;
            qfeVar2.p = min;
            if (ki6.a0) {
                A2 = nm.M(24.0f);
            } else {
                A2 = ss6.A(24.0f, getMeasuredWidth(), min2);
            }
            qfeVar2.e(canvas, A2, getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            if (wieVar != null) {
                paint = wieVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = aje.h0;
            }
            Paint paint2 = paint;
            if (ki6.a0) {
                M3 = 0.0f;
            } else {
                M3 = nm.M(71.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth6 = getMeasuredWidth();
            if (ki6.a0) {
                i2 = nm.M(71.0f);
            }
            canvas.drawLine(M3, measuredHeight2, measuredWidth6 - i2, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(50.0f) + (this.w ? 1 : 0), 1073741824));
    }

    public void set(qzc qzcVar) {
        String trim;
        nc8 nc8Var;
        int u0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        if (qzcVar == null) {
            return;
        }
        String str = qzcVar.first_name;
        if (str == null) {
            trim = "";
        } else {
            trim = str.trim();
        }
        int indexOf = trim.indexOf(" ");
        if (indexOf > 0) {
            trim = trim.substring(0, indexOf);
        }
        xi7 xi7Var = null;
        this.r = new qfe(nz3.m(trim, aje.i2.getFontMetricsInt(), false, null, 0), 13.0f, nm.o());
        nc8 nc8Var2 = this.x;
        if (nc8Var2 != null) {
            nc8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = qzcVar.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i4 = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i5 = nc8.j;
            int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
            nc8Var = new nc8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
            this.x = nc8Var;
        } else {
            if (n6f.n(qzcVar) >= 0) {
                nc8 c = nc8.c(i4, n6f.n(qzcVar));
                c.a = nm.M(11.0f);
                c.d();
                nc8Var = c;
            } else {
                nc8Var = null;
            }
            this.x = nc8Var;
        }
        if (nc8Var != null) {
            nc8Var.e(this);
        }
        TLRPC.PeerColor peerColor = qzcVar.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        wie wieVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            if (wieVar != null) {
                o = wieVar.a();
            } else {
                o = aje.I.o();
            }
            if (o && (tL_peerColorCollectible.flags & 1) != 0) {
                i = tL_peerColorCollectible.dark_accent_color;
            } else {
                i = tL_peerColorCollectible.accent_color;
            }
            if (!o || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                arrayList = tL_peerColorCollectible.colors;
            }
            int intValue = arrayList.get(0).intValue() | (-16777216);
            if (arrayList.size() >= 2) {
                i2 = arrayList.get(1).intValue() | (-16777216);
            } else {
                i2 = intValue;
            }
            if (arrayList.size() >= 3) {
                i3 = arrayList.get(2).intValue() | (-16777216);
            } else {
                i3 = intValue;
            }
            this.r.m(i);
            paint.setColor(aje.q1(0.1f, i));
            nc8 nc8Var3 = new nc8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
            nc8Var3.a = nm.M(11.0f);
            nc8Var3.d();
            this.y = nc8Var3;
            nc8Var3.e(this);
            return;
        }
        int f = n6f.f(qzcVar);
        if (f < 7) {
            int i7 = aje.l8[f];
            this.s = i7;
            u0 = aje.u0(i7, wieVar);
        } else {
            l01 l01Var = gj7.w1(b6f.w0).K3;
            if (l01Var != null) {
                xi7Var = l01Var.g(f);
            }
            if (xi7Var != null) {
                this.s = -1;
                u0 = xi7Var.f();
            } else {
                int i8 = aje.l8[0];
                this.s = i8;
                u0 = aje.u0(i8, wieVar);
            }
        }
        this.r.m(u0);
        paint.setColor(aje.q1(0.1f, u0));
        nc8 a = nc8.a(i4, f);
        a.a = nm.M(11.0f);
        a.d();
        this.y = a;
    }

    @Override
    public final void updateColors() {
        int i;
        int i2;
        Paint paint;
        int i3;
        boolean z = this.b;
        if (z) {
            i = aje.g6;
        } else {
            i = aje.k6;
        }
        wie wieVar = this.d;
        int u0 = aje.u0(i, wieVar);
        if (!this.H || this.I != u0) {
            this.H = true;
            this.I = u0;
            this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            i2 = aje.A6;
        } else {
            i2 = aje.k6;
        }
        this.f.m(aje.u0(i2, wieVar));
        if (this.r != null && (paint = this.n) != null && (i3 = this.s) != -1) {
            int u02 = aje.u0(i3, wieVar);
            this.r.m(u02);
            paint.setColor(aje.q1(0.1f, u02));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
