package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
public final class x5f extends FrameLayout implements tie {
    public final wie a;
    public final cg0 b;
    public final eh0 c;
    public final hua d;
    public final ImageView e;
    public final sd0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public x5f(Context context, wie wieVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        float f3;
        float f4;
        int i4;
        int i5;
        float f5;
        float f6;
        float f7;
        float f8;
        this.r = b6f.w0;
        this.x = true;
        this.a = wieVar;
        this.s = aje.u0(aje.s6, wieVar);
        this.w = aje.u0(aje.h6, wieVar);
        this.f = new sd0((wie) null);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setRoundRadius(nm.M(24.0f));
        boolean z = ki6.a0;
        if (z) {
            i = 5;
        } else {
            i = 3;
        }
        int i6 = i | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 11.0f;
        }
        if (z) {
            f2 = 11.0f;
        } else {
            f2 = 0.0f;
        }
        addView(cg0Var, nqh.d(48, 48.0f, i6, f, 11.0f, f2, 0.0f));
        eh0 eh0Var = new eh0(context, (byte) 6);
        this.c = eh0Var;
        yv7.i(eh0Var);
        cke.W(eh0Var, aje.A6, wieVar);
        eh0Var.setTextSize(17);
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        eh0Var.setGravity(i2 | 48);
        boolean z2 = ki6.a0;
        if (z2) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i7 = i3 | 48;
        if (z2) {
            f3 = 28.0f;
        } else {
            f3 = 72.0f;
        }
        if (z2) {
            f4 = 72.0f;
        } else {
            f4 = 28.0f;
        }
        addView(eh0Var, nqh.d(-1, 20.0f, i7, f3, 14.5f, f4, 0.0f));
        hua huaVar = new hua(context);
        this.d = huaVar;
        huaVar.setTextSize(14);
        if (ki6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        huaVar.setGravity(i4 | 48);
        boolean z3 = ki6.a0;
        if (z3) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        int i8 = i5 | 48;
        if (z3) {
            f5 = 28.0f;
        } else {
            f5 = 72.0f;
        }
        if (z3) {
            f6 = 72.0f;
        } else {
            f6 = 28.0f;
        }
        addView(huaVar, nqh.d(-1, 20.0f, i8, f5, 37.5f, f6, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cke.s(imageView, aje.g6, wieVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = ki6.a0;
        int i9 = (z4 ? 5 : 3) | 16;
        if (z4) {
            f7 = 0.0f;
        } else {
            f7 = 16.0f;
        }
        if (z4) {
            f8 = 16.0f;
        } else {
            f8 = 0.0f;
        }
        addView(imageView, nqh.d(-2, -2.0f, i9, f7, 0.0f, f8, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        tub tubVar;
        qzc qzcVar;
        String str2;
        n0d n0dVar;
        float f;
        cg0 cg0Var = this.b;
        hua huaVar = this.d;
        eh0 eh0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            eh0Var.k("");
            huaVar.l("", false);
            cg0Var.setImageDrawable(null);
            return;
        }
        this.h = str;
        if (tLObject instanceof qzc) {
            qzcVar = (qzc) tLObject;
            tubVar = null;
        } else if (tLObject instanceof tub) {
            tubVar = (tub) tLObject;
            qzcVar = null;
        } else {
            tubVar = null;
            qzcVar = null;
        }
        sd0 sd0Var = this.f;
        if (qzcVar != null) {
            sd0Var.p(qzcVar);
        } else if (tubVar != null) {
            sd0Var.o(tubVar);
        } else {
            sd0Var.j(this.n, "#", null, null);
        }
        if (qzcVar != null) {
            str2 = n6f.r(qzcVar);
        } else {
            str2 = tubVar.title;
        }
        eh0Var.k(str2);
        if (this.h != null) {
            huaVar.setTextColor(this.s);
            huaVar.l(this.h, false);
            if (cg0Var != null) {
                cg0Var.g(qzcVar, sd0Var);
            }
        } else if (qzcVar != null) {
            if (qzcVar.bot) {
                huaVar.setTextColor(this.s);
                if (qzcVar.bot_chat_history) {
                    huaVar.l(ki6.M0(2131752889, null), false);
                } else {
                    huaVar.l(ki6.M0(2131752890, null), false);
                }
            } else {
                long j = qzcVar.id;
                int i = this.r;
                if (j != b6f.h(i).e() && (((n0dVar = qzcVar.status) == null || n0dVar.expires <= ConnectionsManager.getInstance(i).getCurrentTime()) && !gj7.w1(i).f0.containsKey(Long.valueOf(qzcVar.id)))) {
                    huaVar.setTextColor(this.s);
                    huaVar.l(ki6.d0(i, qzcVar, null, null), false);
                } else {
                    huaVar.setTextColor(this.w);
                    huaVar.l(ki6.M0(2131747391, null), false);
                }
            }
            cg0Var.g(qzcVar, sd0Var);
        } else if (tubVar != null) {
            huaVar.setTextColor(this.s);
            if (pe2.T(tubVar) && !tubVar.megagroup) {
                int i2 = tubVar.participants_count;
                if (i2 != 0) {
                    huaVar.l(ki6.G(i2, "Subscribers", new Object[0]), false);
                } else if (!pe2.t0(tubVar)) {
                    huaVar.l(ki6.M0(2131752258, null), false);
                } else {
                    huaVar.l(ki6.M0(2131752247, null), false);
                }
            } else {
                int i3 = tubVar.participants_count;
                if (i3 != 0) {
                    huaVar.l(ki6.G(i3, "Members", new Object[0]), false);
                } else if (tubVar.has_geo) {
                    huaVar.l(ki6.M0(2131748281, null), false);
                } else if (!pe2.t0(tubVar)) {
                    huaVar.l(ki6.M0(2131748280, null), false);
                } else {
                    huaVar.l(ki6.M0(2131748277, null), false);
                }
            }
            cg0Var.g(tubVar, sd0Var);
        } else {
            cg0Var.setImageDrawable(sd0Var);
        }
        if (tubVar != null && tubVar.forum) {
            f = 14.0f;
        } else {
            f = 24.0f;
        }
        cg0Var.setRoundRadius(nm.M(f));
        ImageView imageView = this.e;
        if (imageView.getVisibility() == 0) {
            imageView.setVisibility(8);
            imageView.setImageResource(0);
            return;
        }
        imageView.getVisibility();
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(70.0f), 1073741824));
    }

    public void setCurrentId(int i) {
        this.n = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.c.setTypeface(typeface);
    }

    @Override
    public final void updateColors() {
        int i;
        int i2;
        try {
            int i3 = this.s;
            int i4 = this.w;
            wie wieVar = this.a;
            if (this.x) {
                this.s = aje.u0(aje.s6, wieVar);
                this.w = aje.u0(aje.h6, wieVar);
            }
            hua huaVar = this.d;
            if (huaVar != null) {
                int textColor = huaVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    huaVar.setTextColor(i2);
                } else if (textColor == i3 && i3 != (i = this.s)) {
                    huaVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
