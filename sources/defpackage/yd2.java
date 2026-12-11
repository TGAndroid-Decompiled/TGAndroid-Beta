package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.tgnet.TLRPC;
public final class yd2 {
    public final td2 a;
    public qd0 b;
    public ysb c;
    public int d;
    public Drawable e;

    public yd2(td2 td2Var) {
        this.a = td2Var;
    }

    public final void a(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        String str;
        int i;
        int M;
        int i2;
        StaticLayout staticLayout;
        float f;
        int i3;
        int i4;
        int i5;
        td2 td2Var = this.a;
        boolean J4 = td2Var.S5.J4();
        ca7 ca7Var = td2Var.S5;
        if (ca7Var.k.action instanceof TLRPC.TL_messageActionConferenceCall) {
            if (ca7Var.P3()) {
                drawable = jwb.O4;
            } else {
                drawable = jwb.P4;
            }
            if (this.e == null) {
                Resources resources = td2Var.getContext().getResources();
                if (td2Var.S5.J4()) {
                    i5 = 2131231189;
                } else {
                    i5 = 2131231096;
                }
                this.e = resources.getDrawable(i5).mutate();
            }
            if (td2Var.S5.P3()) {
                i4 = jwb.Mb;
            } else {
                i4 = jwb.ud;
            }
            int w0 = jwb.w0(i4, td2Var.fc);
            if (this.d != w0) {
                Drawable drawable3 = this.e;
                this.d = w0;
                drawable3.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            drawable2 = this.e;
        } else if (ca7Var.P3()) {
            drawable = jwb.O4;
            if (td2Var.S5.J4()) {
                td2Var.B2();
                drawable2 = td2Var.d2("drawableMsgOutCallVideo");
            } else {
                if (td2Var.B2()) {
                    str = "drawableMsgOutCallAudioSelected";
                } else {
                    str = "drawableMsgOutCallAudio";
                }
                drawable2 = td2Var.d2(str);
            }
        } else {
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = td2Var.S5.k.action.reason;
            if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) {
                drawable = jwb.Q4;
            } else {
                drawable = jwb.P4;
            }
            if (td2Var.B2()) {
                drawable2 = jwb.H4[J4 ? 1 : 0];
            } else {
                drawable2 = jwb.G4[J4 ? 1 : 0];
            }
        }
        Drawable drawable4 = drawable;
        Drawable drawable5 = drawable2;
        if (td2Var.S5.P3()) {
            jwb.O2.setColor(jwb.w0(jwb.Wc, td2Var.fc));
            TextPaint textPaint = jwb.S2;
            if (td2Var.B2()) {
                i3 = jwb.ec;
            } else {
                i3 = jwb.jc;
            }
            textPaint.setColor(jwb.w0(i3, td2Var.fc));
        } else {
            jwb.O2.setColor(jwb.w0(jwb.Vc, td2Var.fc));
            TextPaint textPaint2 = jwb.S2;
            if (td2Var.B2()) {
                i = jwb.fe;
            } else {
                i = jwb.ee;
            }
            textPaint2.setColor(jwb.w0(i, td2Var.fc));
        }
        td2Var.V9 = true;
        if (td2Var.S5.P3()) {
            M = am.M(16.0f) + (td2Var.f7 - td2Var.d7);
        } else if (td2Var.d3()) {
            M = am.M(74.0f);
        } else {
            M = am.M(25.0f);
        }
        td2Var.U3 = M;
        if (jh6.a0) {
            M = gp9.w(12.0f, drawable5.getIntrinsicWidth(), M);
        }
        int i6 = M;
        if (td2Var.n2 != null) {
            canvas.save();
            canvas.translate(i6, am.M(12.0f) + td2Var.jb);
            td2Var.n2.draw(canvas);
            canvas.restore();
        }
        float f2 = -19.0f;
        if (td2Var.g3 != null) {
            canvas.save();
            if (jh6.a0) {
                f = -19.0f;
            } else {
                f = 19.0f;
            }
            canvas.translate(am.M(f) + i6, am.M(37.0f) + td2Var.jb);
            td2Var.g3.draw(canvas);
            canvas.restore();
        }
        if (this.c != null && this.b != null) {
            canvas.save();
            if (!jh6.a0) {
                f2 = 19.0f;
            }
            canvas.translate(am.M(6.0f) + am.M(f2) + i6 + td2Var.h3, am.M(36.0f) + td2Var.jb);
            this.b.g(canvas);
            canvas.translate(this.b.A + am.M(5.0f), am.M(8.0f));
            this.c.c(0.0f, 0.0f, 1.0f, jwb.S2.getColor(), canvas);
            canvas.restore();
        }
        int i7 = 0;
        if (jh6.a0 && (staticLayout = td2Var.g3) != null) {
            i2 = staticLayout.getWidth() - drawable4.getIntrinsicWidth();
        } else {
            i2 = 0;
        }
        rg0.s((i6 + i2) - am.M(1.0f), am.M(37.0f) + td2Var.jb, drawable4);
        drawable4.draw(canvas);
        Drawable drawable6 = td2Var.I2[0];
        if (drawable6 != null && td2Var.K2[0] == 4) {
            drawable6.draw(canvas);
        }
        boolean z = td2Var.F;
        boolean z2 = td2Var.E;
        if (!z) {
            if (!z2) {
                td2Var.V3 = am.M(18.5f);
            } else {
                td2Var.V3 = am.M(17.0f);
            }
        } else if (z2) {
            td2Var.V3 = am.M(18.0f);
        } else {
            td2Var.V3 = am.M(19.0f);
        }
        int i8 = td2Var.U3;
        if (!jh6.a0) {
            i7 = td2Var.d7 - am.M(70.0f);
        }
        rg0.s(am.M(!J4 ? 1 : 0) + i8 + i7, td2Var.V3, drawable5);
        drawable5.draw(canvas);
    }

    public final void b(defpackage.ca7 r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.b(ca7, boolean):void");
    }
}
