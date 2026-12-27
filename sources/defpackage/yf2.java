package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
public final class yf2 {
    public final wf2 a;
    public boolean b;
    public eod c;
    public eod d;
    public p71 e;
    public p71 f;
    public StaticLayout g;
    public StaticLayout h;
    public mj6 i;
    public qj6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public ms9 t;
    public boolean u;
    public boolean v;

    public yf2(wf2 wf2Var) {
        this.a = wf2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        float f;
        int i;
        int M;
        int extraTextX;
        int i2;
        boolean z;
        boolean z2;
        pf2 pf2Var;
        wf2 wf2Var = this.a;
        dg2 dg2Var = wf2Var.Hb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new p71(wf2Var);
        }
        if (this.f == null) {
            p71 p71Var = new p71(wf2Var);
            this.f = p71Var;
            p71Var.f = new ef2(wf2Var, (byte) 0);
        }
        float backgroundDrawableRight = wf2Var.getBackgroundDrawableRight();
        if (dg2Var != null) {
            f = dg2Var.i0;
        } else {
            f = 0.0f;
        }
        float f2 = backgroundDrawableRight + f;
        if (wf2Var.W5.a4() && !wf2Var.I6 && !wf2Var.M) {
            i = 6;
        } else {
            i = 0;
        }
        float M2 = (f2 - an.M(10 + i)) - wf2Var.getExtraTextX();
        qh7 qh7Var = wf2Var.N;
        if (qh7Var != null && !qh7Var.i) {
            i2 = (int) wf2Var.y3;
        } else {
            float f3 = 12.0f;
            if (wf2Var.W5.a4()) {
                i2 = wf2Var.getExtraTextX() + an.M(12.0f) + wf2Var.V6;
                if (wf2Var.W5.D == 19) {
                    i2 -= Math.max(0, (an.M(14.0f) + (Math.max(wf2Var.f8, wf2Var.h8) + i2)) - an.q.x);
                }
            } else {
                boolean z3 = wf2Var.I6;
                int i3 = wf2Var.V6;
                if (z3) {
                    M = an.M(12.0f) + i3;
                    extraTextX = wf2Var.getExtraTextX();
                } else {
                    if (!wf2Var.M) {
                        f3 = 18.0f;
                    }
                    M = an.M(f3) + i3;
                    extraTextX = wf2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
        }
        int M3 = ((int) (i2 + dg2Var.h0)) - an.M(1.33f);
        int i4 = wf2Var.u0;
        float f4 = M3;
        int i5 = (int) (M2 - f4);
        int x = (int) motionEvent.getX();
        int T1 = (int) wf2Var.T1(motionEvent);
        int M4 = (int) (an.M(10.0f) + M3 + this.c.c + an.M(4.0f));
        int M5 = an.M(4.33f) + i4;
        RectF rectF = an.P;
        float f5 = M4;
        rectF.set(f5, M5, this.d.c + f5 + an.M(4.0f), an.M(17.33f) + M5);
        boolean contains = rectF.contains(motionEvent.getX(), wf2Var.T1(motionEvent));
        rectF.set(f4, i4, M3 + i5, this.r + i4);
        if (!contains && !wf2Var.ld && this.j == null && rectF.contains(motionEvent.getX(), wf2Var.T1(motionEvent))) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !wf2Var.ld) || this.j != null) && this.g != null) {
            if (this.i == null) {
                mj6 mj6Var = new mj6(wf2Var);
                this.i = mj6Var;
                mj6Var.d = new ef2(wf2Var, (byte) 0);
            }
            int M6 = (an.M(10.0f) + M3) - this.o;
            int M7 = an.M(22.0f) + i4;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x >= M6 && T1 >= M7 && x <= M6 + i5 && T1 <= this.g.getHeight() + M7) {
                    try {
                        int i6 = T1 - M7;
                        int lineForVertical = this.g.getLineForVertical(i6);
                        float f6 = x - M6;
                        int offsetForHorizontal = this.g.getOffsetForHorizontal(lineForVertical, f6);
                        float lineLeft = this.g.getLineLeft(lineForVertical);
                        if (lineLeft <= f6 && lineLeft + this.g.getLineWidth(lineForVertical) >= f6) {
                            Spannable spannable = (Spannable) this.g.getText();
                            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (characterStyleArr == null || characterStyleArr.length == 0) {
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, oce.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof mce) || mce.h) && !an.E1())) {
                                int action = motionEvent.getAction();
                                qj6 qj6Var = this.j;
                                if (action == 0) {
                                    if (qj6Var == null || qj6Var.i != characterStyleArr[0]) {
                                        this.i.l(qj6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        krd krdVar = wf2Var.pc;
                                        float f7 = i6;
                                        float[] fArr = wf2.Ee;
                                        qj6 qj6Var2 = new qj6(characterStyle, krdVar, f6, f7, 0);
                                        this.j = qj6Var2;
                                        ms9 ms9Var = this.t;
                                        if (ms9Var != null) {
                                            qj6Var2.d(ord.q1(0.1f, ms9Var.h()));
                                        }
                                        try {
                                            fj6 b = this.j.b();
                                            int[] d2 = wf2.d2(spannable, this.j.i);
                                            b.d(this.g, d2[0], 0.0f);
                                            this.g.getSelectionPath(d2[0], d2[1], b);
                                        } catch (Exception e) {
                                            mk4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z = false;
                                    }
                                    wf2Var.invalidate();
                                } else if (qj6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = qj6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        wf2Var.rb.K(wf2Var, characterStyle3, false);
                                        wf2Var.v3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                    }
                } else {
                    wf2Var.v3(1);
                }
            }
        }
        if (this.n && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (motionEvent.getAction() == 0) {
            this.u = contains;
            this.v = z2;
        } else if (motionEvent.getAction() == 2) {
            this.u = contains;
            this.v = z2;
        } else if (motionEvent.getAction() == 1) {
            if (this.u) {
                pf2 pf2Var2 = wf2Var.rb;
                if (pf2Var2 != null) {
                    pf2Var2.n0(wf2Var, (int) ((this.d.c / 2.0f) + an.M(4.0f) + M4), M5);
                }
            } else if (this.v && !dg2Var.c3 && (pf2Var = wf2Var.rb) != null) {
                pf2Var.L0(wf2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            mj6 mj6Var2 = this.i;
            if (mj6Var2 != null) {
                mj6Var2.e(true);
            }
            this.j = null;
        }
        this.e.c(this.u);
        this.f.c(this.v);
        if (this.u || this.v || this.j != null) {
            return true;
        }
        return false;
    }

    public final void b(Canvas canvas) {
        float f;
        float f2;
        int i;
        float f3;
        int M;
        int extraTextX;
        int i2;
        float f4;
        int M2;
        wf2 wf2Var = this.a;
        dg2 dg2Var = wf2Var.Hb;
        nh7 nh7Var = wf2Var.O;
        if (nh7Var == null || nh7Var.h) {
            float f5 = 1.0f;
            if (this.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (dg2Var.U2) {
                f = an.V1(1.0f - f, f, dg2Var.N1);
            }
            float f6 = f * 1.0f;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = wf2Var.getBackgroundDrawableRight();
            if (dg2Var != null) {
                f2 = dg2Var.i0;
            } else {
                f2 = 0.0f;
            }
            float f7 = backgroundDrawableRight + f2;
            if (wf2Var.W5.a4() && !wf2Var.I6 && !wf2Var.M) {
                i = 6;
            } else {
                i = 0;
            }
            float M3 = (f7 - an.M(10 + i)) - wf2Var.getExtraTextX();
            qh7 qh7Var = wf2Var.N;
            if (qh7Var != null && !qh7Var.i) {
                i2 = (int) wf2Var.y3;
            } else if (wf2Var.W5.a4()) {
                i2 = wf2Var.getExtraTextX() + an.M(12.0f) + wf2Var.V6;
                if (wf2Var.W5.D == 19) {
                    i2 -= Math.max(0, (an.M(14.0f) + (Math.max(wf2Var.f8, wf2Var.h8) + i2)) - an.q.x);
                }
            } else {
                boolean z = wf2Var.I6;
                int i3 = wf2Var.V6;
                if (z) {
                    M = an.M(12.0f) + i3;
                    extraTextX = wf2Var.getExtraTextX();
                } else {
                    if (wf2Var.M) {
                        f3 = 12.0f;
                    } else {
                        f3 = 18.0f;
                    }
                    M = an.M(f3) + i3;
                    extraTextX = wf2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
            int M4 = ((int) (i2 + dg2Var.h0)) - an.M(1.33f);
            int i4 = wf2Var.u0;
            float f8 = M4;
            int i5 = (int) (M3 - f8);
            int i6 = this.r;
            if (dg2Var.a3) {
                i6 = an.Y1(dg2Var.N1, dg2Var.W2, i6);
            }
            if (this.n && wf2Var.getPrimaryMessageObject() != null) {
                boolean z2 = wf2Var.getPrimaryMessageObject().k3;
            }
            boolean z3 = dg2Var.c3;
            ms9 ms9Var = this.t;
            if (ms9Var == null) {
                ms9Var = new ms9(wf2Var);
                this.t = ms9Var;
            }
            int n = ms9Var.n(wf2Var.pc);
            canvas.save();
            canvas.translate(f8, i4);
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, i5, i6);
            p71 p71Var = this.f;
            if (p71Var != null) {
                f4 = p71Var.a(0.01f);
            } else {
                f4 = 1.0f;
            }
            canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f6, false, false);
            this.t.f(canvas, rectF, f6);
            eod eodVar = this.c;
            if (eodVar != null) {
                eodVar.c(an.M(10.0f), an.M(12.0f), f6, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (an.M(10.0f) + this.c.c + an.M(4.0f)), an.M(4.33f), an.M(10.0f) + M2 + this.d.c, an.M(21.66f));
                    p71 p71Var2 = this.e;
                    if (p71Var2 != null) {
                        f5 = p71Var2.a(0.1f);
                    }
                    canvas.save();
                    canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, an.M(17.0f), an.M(17.0f), this.t.g);
                    this.d.c(an.M(5.0f) + M2, an.M(12.0f), f6, n, canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    public final void c(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf2.c(android.graphics.Canvas):void");
    }
}
