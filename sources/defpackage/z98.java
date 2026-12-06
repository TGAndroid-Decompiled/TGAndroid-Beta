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
public final class z98 extends View implements kvb {
    public boolean E;
    public int F;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final nvb d;
    public final Drawable e;
    public final hsb f;
    public final rc h;
    public final Paint n;
    public hsb r;
    public int s;
    public boolean w;
    public qa8 x;
    public qa8 y;

    public z98(int i, long j, nvb nvbVar, Context context) {
        super(context);
        boolean z;
        boolean z2;
        int i2;
        int i3;
        this.n = new Paint(1);
        this.s = -1;
        qh7 s1 = qh7.s1(i);
        yr yrVar = s1.n4;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        this.a = i;
        if (j < 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (z && !se2.V(M0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
        this.d = nvbVar;
        Drawable e = f10.e(context, 2131231797);
        this.e = e;
        qwb.x(this, e, svb.q6, nvbVar, PorterDuff.Mode.SRC_IN);
        if (z) {
            if (z2) {
                i2 = 2131752520;
            } else {
                i2 = 2131752525;
            }
        } else {
            i2 = 2131752504;
        }
        String M02 = fg6.M0(i2, null);
        if (z && !z2 && qh7.s1(i).a4.getInt("boostingappearance", 0) < 3) {
            hh7 hh7Var = s1.H3;
            int i4 = Integer.MAX_VALUE;
            if (hh7Var != null) {
                int min = Math.min(Integer.MAX_VALUE, hh7Var.e(false));
                int max = Math.max(0, s1.H3.e(false));
                int min2 = Math.min(min, s1.H3.f());
                int max2 = Math.max(max, s1.H3.f());
                i4 = min2;
                i3 = max2;
            } else {
                i3 = 0;
            }
            cu2 cu2Var = yrVar.g2;
            cu2 cu2Var2 = yrVar.r2;
            cu2 cu2Var3 = yrVar.q2;
            cu2 cu2Var4 = yrVar.i2;
            cu2 cu2Var5 = yrVar.h2;
            int min3 = Math.min(i4, cu2Var.f());
            int min4 = Math.min(i3, yrVar.g2.f());
            hh7 hh7Var2 = s1.I3;
            if (hh7Var2 != null) {
                int min5 = Math.min(min3, hh7Var2.e(false));
                int max3 = Math.max(min4, s1.I3.e(false));
                min3 = Math.min(min5, s1.I3.f());
                min4 = Math.max(max3, s1.I3.f());
            }
            int min6 = Math.min(min3, cu2Var5.f());
            int max4 = Math.max(min4, cu2Var5.f());
            int min7 = Math.min(min6, cu2Var4.f());
            int max5 = Math.max(max4, cu2Var4.f());
            int min8 = Math.min(min7, cu2Var3.f());
            int max6 = Math.max(max5, cu2Var3.f());
            int min9 = Math.min(min8, cu2Var2.f());
            int max7 = Math.max(max6, cu2Var2.f());
            int i5 = M0 != null ? M0.level : 0;
            if (i5 < max7) {
                this.h = new rc(Math.max(i5, min9), nvbVar, context, true);
            }
        }
        setContentDescription(M02);
        this.f = new hsb(M02, 16.0f, null);
        updateColors();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        float M;
        int M2;
        int x;
        int measuredWidth;
        int x2;
        int measuredWidth2;
        Paint paint;
        float M3;
        int measuredWidth3;
        int M4 = ul.M(64.0f) / 2;
        if (fg6.a0) {
            M4 = getMeasuredWidth() - M4;
        }
        Drawable drawable = this.e;
        it3.d(drawable, M4, getMeasuredHeight() / 2.0f, 17);
        drawable.draw(canvas);
        int measuredWidth4 = getMeasuredWidth() - ul.M(171.0f);
        int i2 = 0;
        rc rcVar = this.h;
        if (rcVar != null) {
            i = ul.M(8.0f) + rcVar.getIntrinsicWidth();
        } else {
            i = 0;
        }
        hsb hsbVar = this.f;
        hsbVar.p = measuredWidth4 - i;
        if (fg6.a0) {
            M = (getMeasuredWidth() - hsbVar.j()) - ul.M(71.0f);
        } else {
            M = ul.M(71.0f);
        }
        hsbVar.e(canvas, M, getMeasuredHeight() / 2.0f);
        if (rcVar != null) {
            int j = (int) (hsbVar.j() + M + ul.M(6.0f));
            rcVar.setBounds(j, 0, j, getHeight());
            rcVar.draw(canvas);
        }
        nvb nvbVar = this.d;
        boolean z = this.c;
        if (z && this.y != null) {
            if (fg6.a0) {
                measuredWidth3 = ul.M(58.0f);
            } else {
                measuredWidth3 = getMeasuredWidth() - ul.M(24.0f);
            }
            this.y.setBounds(measuredWidth3 - ul.M(11.0f), er8.E(11.0f, getMeasuredHeight(), 2), measuredWidth3, (ul.M(11.0f) + getMeasuredHeight()) / 2);
            this.y.f(ul.O(3.0f), svb.w0(svb.d6, nvbVar));
            this.y.draw(canvas);
        } else if (this.x != null && this.y != null) {
            if (fg6.a0) {
                measuredWidth2 = ul.M(58.0f);
            } else {
                measuredWidth2 = getMeasuredWidth() - ul.M(24.0f);
            }
            this.y.setBounds(measuredWidth2 - ul.M(11.0f), er8.E(11.0f, getMeasuredHeight(), 2), measuredWidth2, (ul.M(11.0f) + getMeasuredHeight()) / 2);
            qa8 qa8Var = this.y;
            float O = ul.O(3.0f);
            int i3 = svb.d6;
            qa8Var.f(O, svb.w0(i3, nvbVar));
            this.y.draw(canvas);
            int M5 = measuredWidth2 - ul.M(18.0f);
            this.x.setBounds(M5 - ul.M(11.0f), er8.E(11.0f, getMeasuredHeight(), 2), M5, (ul.M(11.0f) + getMeasuredHeight()) / 2);
            this.x.f(ul.O(3.0f), svb.w0(i3, nvbVar));
            this.x.draw(canvas);
        } else if (this.r != null && !z) {
            float measuredWidth5 = getMeasuredWidth() - ul.M(116.0f);
            float j2 = hsbVar.j();
            if (rcVar == null) {
                M2 = 0;
            } else {
                M2 = ul.M(12.0f) + rcVar.getIntrinsicWidth();
            }
            float min = (int) (measuredWidth5 - Math.min(j2 + M2, getMeasuredWidth() - ul.M(164.0f)));
            int min2 = (int) Math.min(this.r.j(), min);
            RectF rectF = ul.P;
            if (fg6.a0) {
                x = ul.M(15.0f);
            } else {
                x = ez6.x(33.0f, getMeasuredWidth(), min2);
            }
            float f = x;
            float measuredHeight = (getMeasuredHeight() - ul.M(22.0f)) / 2.0f;
            if (fg6.a0) {
                measuredWidth = ul.M(33.0f) + min2;
            } else {
                measuredWidth = getMeasuredWidth() - ul.M(15.0f);
            }
            rectF.set(f, measuredHeight, measuredWidth, (ul.M(22.0f) + getMeasuredHeight()) / 2.0f);
            canvas.drawRoundRect(rectF, ul.M(12.0f), ul.M(12.0f), this.n);
            hsb hsbVar2 = this.r;
            hsbVar2.p = min;
            if (fg6.a0) {
                x2 = ul.M(24.0f);
            } else {
                x2 = ez6.x(24.0f, getMeasuredWidth(), min2);
            }
            hsbVar2.e(canvas, x2, getMeasuredHeight() / 2.0f);
        }
        if (this.w) {
            if (nvbVar != null) {
                paint = nvbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = svb.j0;
            }
            Paint paint2 = paint;
            if (fg6.a0) {
                M3 = 0.0f;
            } else {
                M3 = ul.M(71.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth6 = getMeasuredWidth();
            if (fg6.a0) {
                i2 = ul.M(71.0f);
            }
            canvas.drawLine(M3, measuredHeight2, measuredWidth6 - i2, getMeasuredHeight() - 1, paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(50.0f) + (this.w ? 1 : 0), 1073741824));
    }

    public void set(TLRPC.User user) {
        String trim;
        qa8 qa8Var;
        int w0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        if (user == null) {
            return;
        }
        String str = user.first_name;
        if (str == null) {
            trim = "";
        } else {
            trim = str.trim();
        }
        int indexOf = trim.indexOf(" ");
        if (indexOf > 0) {
            trim = trim.substring(0, indexOf);
        }
        gh7 gh7Var = null;
        this.r = new hsb(yx3.m(trim, svb.o2.getFontMetricsInt(), false, null, 0), 13.0f, ul.o());
        qa8 qa8Var2 = this.x;
        if (qa8Var2 != null) {
            qa8Var2.e(null);
        }
        TLRPC.EmojiStatus emojiStatus = user.emoji_status;
        boolean z = emojiStatus instanceof TLRPC.TL_emojiStatusCollectible;
        int i4 = this.a;
        if (z) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
            int i5 = qa8.j;
            int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
            qa8Var = new qa8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
            this.x = qa8Var;
        } else {
            if (ijc.n(user) >= 0) {
                qa8 c = qa8.c(i4, ijc.n(user));
                c.a = ul.M(11.0f);
                c.d();
                qa8Var = c;
            } else {
                qa8Var = null;
            }
            this.x = qa8Var;
        }
        if (qa8Var != null) {
            qa8Var.e(this);
        }
        TLRPC.PeerColor peerColor = user.color;
        boolean z2 = peerColor instanceof TLRPC.TL_peerColorCollectible;
        Paint paint = this.n;
        nvb nvbVar = this.d;
        if (z2) {
            TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
            if (nvbVar != null) {
                o = nvbVar.b();
            } else {
                o = svb.I.o();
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
            paint.setColor(svb.r1(0.1f, i));
            qa8 qa8Var3 = new qa8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
            qa8Var3.a = ul.M(11.0f);
            qa8Var3.d();
            this.y = qa8Var3;
            qa8Var3.e(this);
            return;
        }
        int f = ijc.f(user);
        if (f < 7) {
            int i7 = svb.r8[f];
            this.s = i7;
            w0 = svb.w0(i7, nvbVar);
        } else {
            hh7 hh7Var = qh7.s1(uic.t0).H3;
            if (hh7Var != null) {
                gh7Var = hh7Var.d(f);
            }
            if (gh7Var != null) {
                this.s = -1;
                w0 = gh7Var.f();
            } else {
                int i8 = svb.r8[0];
                this.s = i8;
                w0 = svb.w0(i8, nvbVar);
            }
        }
        this.r.m(w0);
        paint.setColor(svb.r1(0.1f, w0));
        qa8 a = qa8.a(i4, f);
        a.a = ul.M(11.0f);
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
            i = svb.m6;
        } else {
            i = svb.q6;
        }
        nvb nvbVar = this.d;
        int w0 = svb.w0(i, nvbVar);
        if (!this.E || this.F != w0) {
            this.E = true;
            this.F = w0;
            this.e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        }
        if (z) {
            i2 = svb.G6;
        } else {
            i2 = svb.q6;
        }
        this.f.m(svb.w0(i2, nvbVar));
        if (this.r != null && (paint = this.n) != null && (i3 = this.s) != -1) {
            int w02 = svb.w0(i3, nvbVar);
            this.r.m(w02);
            paint.setColor(svb.r1(0.1f, w02));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
