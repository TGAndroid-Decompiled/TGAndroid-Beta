package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class yu9 extends wu9 {
    public final xu9[] Z;
    public final int a0;
    public int b0;
    public xu9 c0;
    public xu9 d0;
    public final nl2 e0;

    public yu9(aw9 aw9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(aw9Var, rect, i);
        this.b0 = -1;
        this.e0 = new nl2(new oq9(this, (byte) 2));
        this.Z = new xu9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            xu9[] xu9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            xu9VarArr[i2] = new xu9(aw9Var, i, aw9Var.l(pageButton.text, aw9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, rtb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new j69(this, (byte) 26));
        }
        if (pageblockbuttonrow.align_left) {
            this.a0 = 1;
        } else if (pageblockbuttonrow.align_center) {
            this.a0 = 3;
        } else if (pageblockbuttonrow.align_right) {
            this.a0 = 2;
        } else {
            this.a0 = 4;
        }
        l0(k0());
    }

    @Override
    public final int J() {
        int c;
        xu9[] xu9VarArr = this.Z;
        if (xu9VarArr.length == 0) {
            c = bm.M(this.a.M + 18);
        } else {
            c = xu9VarArr[0].c();
        }
        Rect rect = this.b;
        return bm.M(4.333f) + rect.top + c + rect.bottom;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override
    public final boolean R() {
        if (this.d0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void U() {
        xu9[] xu9VarArr;
        for (xu9 xu9Var : this.Z) {
            xu9Var.a.k(this.Y);
        }
    }

    @Override
    public final void W() {
        xu9[] xu9VarArr;
        for (xu9 xu9Var : this.Z) {
            xu9Var.a.h(this.Y);
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.Y;
        if (view == null) {
            return false;
        }
        return this.e0.a(view, motionEvent);
    }

    public final xu9 j0(float f, float f2) {
        int c;
        int i;
        n0();
        xu9[] xu9VarArr = this.Z;
        if (xu9VarArr.length == 0) {
            c = bm.M(this.a.M + 18);
        } else {
            c = xu9VarArr[0].c();
        }
        float J = (J() - c) / 2.0f;
        if (f2 >= J && f2 <= J + c) {
            for (xu9 xu9Var : xu9VarArr) {
                if (f >= xu9Var.d && f <= i + xu9Var.e) {
                    return xu9Var;
                }
            }
            return null;
        }
        return null;
    }

    public final int k0() {
        xu9[] xu9VarArr = this.Z;
        int length = xu9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * bm.M(7.0f);
        for (xu9 xu9Var : xu9VarArr) {
            M += xu9Var.h();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        this.b0 = i;
        xu9[] xu9VarArr = this.Z;
        int length = xu9VarArr.length;
        if (length != 0) {
            int M = bm.M(7.0f);
            int i7 = (length - 1) * M;
            int max = Math.max(0, i - i7);
            int i8 = 0;
            for (xu9 xu9Var : xu9VarArr) {
                int h = xu9Var.h();
                xu9Var.e = h;
                i8 += h;
            }
            int i9 = this.a0;
            if (i8 > max) {
                int i10 = 0;
                for (xu9 xu9Var2 : xu9VarArr) {
                    i10 += xu9Var2.e - xu9Var2.e();
                }
                if (i10 <= 0) {
                    for (xu9 xu9Var3 : xu9VarArr) {
                        xu9Var3.e = xu9Var3.e();
                    }
                } else {
                    int min = Math.min(i8 - max, i10);
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < xu9VarArr.length) {
                        xu9 xu9Var4 = xu9VarArr[i11];
                        int e = xu9Var4.e - xu9Var4.e();
                        if (i11 == xu9VarArr.length - 1) {
                            i6 = min - i12;
                            i5 = i11;
                        } else {
                            i5 = i11;
                            i6 = (int) ((min * e) / i10);
                        }
                        int min2 = Math.min(i6, e);
                        xu9Var4.e -= min2;
                        i12 += min2;
                        i11 = i5 + 1;
                    }
                }
            } else if (i9 == 4) {
                boolean[] zArr = new boolean[xu9VarArr.length];
                int length2 = xu9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i13 = max / length2;
                    z = false;
                    for (int i14 = 0; i14 < xu9VarArr.length; i14++) {
                        if (!zArr[i14] && (i3 = xu9VarArr[i14].e) > i13) {
                            zArr[i14] = true;
                            max -= i3;
                            length2--;
                            z = true;
                        }
                    }
                }
                if (length2 > 0) {
                    int i15 = max / length2;
                    int i16 = max - (length2 * i15);
                    for (int i17 = 0; i17 < xu9VarArr.length; i17++) {
                        if (!zArr[i17]) {
                            xu9 xu9Var5 = xu9VarArr[i17];
                            int i18 = i16 - 1;
                            if (i16 > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            xu9Var5.e = i2 + i15;
                            i16 = i18;
                        }
                    }
                }
            }
            for (xu9 xu9Var6 : xu9VarArr) {
                i7 += xu9Var6.e;
            }
            int F = vu8.F(i9);
            if (F != 1) {
                if (F != 2) {
                    i4 = 0;
                } else {
                    i4 = (i - i7) / 2;
                }
            } else {
                i4 = i - i7;
            }
            for (xu9 xu9Var7 : xu9VarArr) {
                xu9Var7.d = i4;
                i4 += xu9Var7.e + M;
            }
        }
    }

    public final void m0(xu9 xu9Var) {
        xu9 xu9Var2 = this.c0;
        if (xu9Var2 != xu9Var) {
            if (xu9Var2 != null) {
                xu9Var2.m(false);
            }
            this.c0 = xu9Var;
            if (xu9Var != null) {
                xu9Var.m(true);
            }
        }
    }

    public final void n0() {
        aw9 aw9Var = this.a;
        int i = aw9Var.C;
        int i2 = aw9Var.S;
        Rect rect = this.b;
        int max = Math.max(0, ((((i + i2) + aw9Var.T) - (i2 << 1)) - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override
    public final void r(Canvas canvas) {
        xu9[] xu9VarArr;
        n0();
        for (xu9 xu9Var : this.Z) {
            canvas.save();
            canvas.translate(xu9Var.d, Math.round((J() - xu9Var.c()) / 2.0f));
            xu9Var.a(canvas);
            canvas.restore();
        }
    }
}
