package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
public final class xd2 {
    public final vd2 a;
    public boolean b;
    public dtb c;
    public dtb d;
    public e61 e;
    public e61 f;
    public StaticLayout g;
    public StaticLayout h;
    public fc6 i;
    public jc6 j;
    public boolean k;
    public Drawable l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public dj9 t;
    public boolean u;
    public boolean v;

    public xd2(vd2 vd2Var) {
        this.a = vd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        float f;
        int i;
        int M;
        int extraTextX;
        int i2;
        boolean z;
        boolean z2;
        pd2 pd2Var;
        vd2 vd2Var = this.a;
        ce2 ce2Var = vd2Var.xb;
        if (!this.b || this.c == null || this.d == null) {
            return false;
        }
        if (this.e == null) {
            this.e = new e61(vd2Var);
        }
        if (this.f == null) {
            e61 e61Var = new e61(vd2Var);
            this.f = e61Var;
            e61Var.f = new fd2(vd2Var, (byte) 0);
        }
        float backgroundDrawableRight = vd2Var.getBackgroundDrawableRight();
        if (ce2Var != null) {
            f = ce2Var.i0;
        } else {
            f = 0.0f;
        }
        float f2 = backgroundDrawableRight + f;
        if (vd2Var.S5.P3() && !vd2Var.E6 && !vd2Var.J) {
            i = 6;
        } else {
            i = 0;
        }
        float M2 = (f2 - bm.M(10 + i)) - vd2Var.getExtraTextX();
        ka7 ka7Var = vd2Var.K;
        if (ka7Var != null && !ka7Var.i) {
            i2 = (int) vd2Var.u3;
        } else {
            float f3 = 12.0f;
            if (vd2Var.S5.P3()) {
                i2 = vd2Var.getExtraTextX() + bm.M(12.0f) + vd2Var.P6;
                if (vd2Var.S5.D == 19) {
                    i2 -= Math.max(0, (bm.M(14.0f) + (Math.max(vd2Var.Z7, vd2Var.b8) + i2)) - bm.q.x);
                }
            } else {
                boolean z3 = vd2Var.E6;
                int i3 = vd2Var.P6;
                if (z3) {
                    M = bm.M(12.0f) + i3;
                    extraTextX = vd2Var.getExtraTextX();
                } else {
                    if (!vd2Var.J) {
                        f3 = 18.0f;
                    }
                    M = bm.M(f3) + i3;
                    extraTextX = vd2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
        }
        int M3 = ((int) (i2 + ce2Var.h0)) - bm.M(1.33f);
        int i4 = vd2Var.q0;
        float f4 = M3;
        int i5 = (int) (M2 - f4);
        int x = (int) motionEvent.getX();
        int O1 = (int) vd2Var.O1(motionEvent);
        int M4 = (int) (bm.M(10.0f) + M3 + this.c.c + bm.M(4.0f));
        int M5 = bm.M(4.33f) + i4;
        RectF rectF = bm.P;
        float f5 = M4;
        rectF.set(f5, M5, this.d.c + f5 + bm.M(4.0f), bm.M(17.33f) + M5);
        boolean contains = rectF.contains(motionEvent.getX(), vd2Var.O1(motionEvent));
        rectF.set(f4, i4, M3 + i5, this.r + i4);
        if (!contains && !vd2Var.Pc && this.j == null && rectF.contains(motionEvent.getX(), vd2Var.O1(motionEvent))) {
            z = true;
        } else {
            z = false;
        }
        if (((z && !vd2Var.Pc) || this.j != null) && this.g != null) {
            if (this.i == null) {
                fc6 fc6Var = new fc6(vd2Var);
                this.i = fc6Var;
                fc6Var.d = new fd2(vd2Var, (byte) 0);
            }
            int M6 = (bm.M(10.0f) + M3) - this.o;
            int M7 = bm.M(22.0f) + i4;
            if (motionEvent.getAction() == 0 || (motionEvent.getAction() == 1 && this.j != null)) {
                if (x >= M6 && O1 >= M7 && x <= M6 + i5 && O1 <= this.g.getHeight() + M7) {
                    try {
                        int i6 = O1 - M7;
                        int lineForVertical = this.g.getLineForVertical(i6);
                        float f6 = x - M6;
                        int offsetForHorizontal = this.g.getOffsetForHorizontal(lineForVertical, f6);
                        float lineLeft = this.g.getLineLeft(lineForVertical);
                        if (lineLeft <= f6 && lineLeft + this.g.getLineWidth(lineForVertical) >= f6) {
                            Spannable spannable = (Spannable) this.g.getText();
                            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (characterStyleArr == null || characterStyleArr.length == 0) {
                                characterStyleArr = (CharacterStyle[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, vgc.class);
                            }
                            if (characterStyleArr.length != 0 && ((!(characterStyleArr[0] instanceof tgc) || tgc.h) && !bm.D1())) {
                                int action = motionEvent.getAction();
                                jc6 jc6Var = this.j;
                                if (action == 0) {
                                    if (jc6Var == null || jc6Var.i != characterStyleArr[0]) {
                                        this.i.l(jc6Var, true);
                                        CharacterStyle characterStyle = characterStyleArr[0];
                                        iwb iwbVar = vd2Var.fc;
                                        float f7 = i6;
                                        float[] fArr = vd2.Kd;
                                        jc6 jc6Var2 = new jc6(characterStyle, iwbVar, f6, f7, 0);
                                        this.j = jc6Var2;
                                        dj9 dj9Var = this.t;
                                        if (dj9Var != null) {
                                            jc6Var2.d(nwb.r1(0.1f, dj9Var.h()));
                                        }
                                        try {
                                            yb6 b = this.j.b();
                                            int[] Y1 = vd2.Y1(spannable, this.j.i);
                                            b.d(this.g, Y1[0], 0.0f);
                                            this.g.getSelectionPath(Y1[0], Y1[1], b);
                                        } catch (Exception e) {
                                            mf4.g(e, true);
                                        }
                                        this.i.a(this.j, 1);
                                        z = false;
                                    }
                                    vd2Var.invalidate();
                                } else if (jc6Var != null) {
                                    CharacterStyle characterStyle2 = characterStyleArr[0];
                                    CharacterStyle characterStyle3 = jc6Var.i;
                                    if (characterStyle2 == characterStyle3) {
                                        vd2Var.hb.L(vd2Var, characterStyle3, false);
                                        vd2Var.f3(1);
                                        this.u = false;
                                        this.v = false;
                                        this.j = null;
                                    }
                                }
                            }
                        }
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                    }
                } else {
                    vd2Var.f3(1);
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
                pd2 pd2Var2 = vd2Var.hb;
                if (pd2Var2 != null) {
                    pd2Var2.n0(vd2Var, (int) ((this.d.c / 2.0f) + bm.M(4.0f) + M4), M5);
                }
            } else if (this.v && !ce2Var.a3 && (pd2Var = vd2Var.hb) != null) {
                pd2Var.K0(vd2Var);
            }
            this.u = false;
            this.v = false;
        } else if (motionEvent.getAction() == 3) {
            this.u = false;
            this.v = false;
            fc6 fc6Var2 = this.i;
            if (fc6Var2 != null) {
                fc6Var2.e(true);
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
        vd2 vd2Var = this.a;
        ce2 ce2Var = vd2Var.xb;
        ha7 ha7Var = vd2Var.L;
        if (ha7Var == null || ha7Var.h) {
            float f5 = 1.0f;
            if (this.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (ce2Var.S2) {
                f = bm.U1(1.0f - f, f, ce2Var.L1);
            }
            float f6 = f * 1.0f;
            if (f6 <= 0.0f) {
                return;
            }
            float backgroundDrawableRight = vd2Var.getBackgroundDrawableRight();
            if (ce2Var != null) {
                f2 = ce2Var.i0;
            } else {
                f2 = 0.0f;
            }
            float f7 = backgroundDrawableRight + f2;
            if (vd2Var.S5.P3() && !vd2Var.E6 && !vd2Var.J) {
                i = 6;
            } else {
                i = 0;
            }
            float M3 = (f7 - bm.M(10 + i)) - vd2Var.getExtraTextX();
            ka7 ka7Var = vd2Var.K;
            if (ka7Var != null && !ka7Var.i) {
                i2 = (int) vd2Var.u3;
            } else if (vd2Var.S5.P3()) {
                i2 = vd2Var.getExtraTextX() + bm.M(12.0f) + vd2Var.P6;
                if (vd2Var.S5.D == 19) {
                    i2 -= Math.max(0, (bm.M(14.0f) + (Math.max(vd2Var.Z7, vd2Var.b8) + i2)) - bm.q.x);
                }
            } else {
                boolean z = vd2Var.E6;
                int i3 = vd2Var.P6;
                if (z) {
                    M = bm.M(12.0f) + i3;
                    extraTextX = vd2Var.getExtraTextX();
                } else {
                    if (vd2Var.J) {
                        f3 = 12.0f;
                    } else {
                        f3 = 18.0f;
                    }
                    M = bm.M(f3) + i3;
                    extraTextX = vd2Var.getExtraTextX();
                }
                i2 = M + extraTextX;
            }
            int M4 = ((int) (i2 + ce2Var.h0)) - bm.M(1.33f);
            int i4 = vd2Var.q0;
            float f8 = M4;
            int i5 = (int) (M3 - f8);
            int i6 = this.r;
            if (ce2Var.Y2) {
                i6 = bm.X1(ce2Var.L1, ce2Var.U2, i6);
            }
            if (this.n && vd2Var.getPrimaryMessageObject() != null) {
                boolean z2 = vd2Var.getPrimaryMessageObject().c3;
            }
            boolean z3 = ce2Var.a3;
            dj9 dj9Var = this.t;
            if (dj9Var == null) {
                dj9Var = new dj9(vd2Var);
                this.t = dj9Var;
            }
            int n = dj9Var.n(vd2Var.fc);
            canvas.save();
            canvas.translate(f8, i4);
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, i5, i6);
            e61 e61Var = this.f;
            if (e61Var != null) {
                f4 = e61Var.a(0.01f);
            } else {
                f4 = 1.0f;
            }
            canvas.scale(f4, f4, rectF.centerX(), rectF.centerY());
            this.t.d(canvas, rectF, 5.0f, 5.0f, 5.0f, f6, false, false);
            this.t.f(canvas, rectF, f6);
            dtb dtbVar = this.c;
            if (dtbVar != null) {
                dtbVar.c(bm.M(10.0f), bm.M(12.0f), f6, n, canvas);
                if (this.d != null) {
                    rectF.set((int) (bm.M(10.0f) + this.c.c + bm.M(4.0f)), bm.M(4.33f), bm.M(10.0f) + M2 + this.d.c, bm.M(21.66f));
                    e61 e61Var2 = this.e;
                    if (e61Var2 != null) {
                        f5 = e61Var2.a(0.1f);
                    }
                    canvas.save();
                    canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
                    canvas.drawRoundRect(rectF, bm.M(17.0f), bm.M(17.0f), this.t.g);
                    this.d.c(bm.M(5.0f) + M2, bm.M(12.0f), f6, n, canvas);
                    canvas.restore();
                }
            }
            canvas.restore();
        }
    }

    public final void c(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd2.c(android.graphics.Canvas):void");
    }
}
