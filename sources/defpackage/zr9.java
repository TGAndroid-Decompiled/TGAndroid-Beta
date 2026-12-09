package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class zr9 extends xr9 {
    public final yr9[] Z;
    public final int a0;
    public int b0;
    public yr9 c0;
    public yr9 d0;
    public final bl2 e0;

    public zr9(bt9 bt9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(bt9Var, rect, i);
        this.b0 = -1;
        this.e0 = new bl2(new n19(this, (byte) 7));
        this.Z = new yr9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            yr9[] yr9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            yr9VarArr[i2] = new yr9(bt9Var, i, bt9Var.l(pageButton.text, bt9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, rpb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new o39(this, (byte) 25));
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
        int d;
        yr9[] yr9VarArr = this.Z;
        if (yr9VarArr.length == 0) {
            d = bm.M(this.a.M + 18);
        } else {
            d = yr9VarArr[0].d();
        }
        Rect rect = this.b;
        return bm.M(4.333f) + rect.top + d + rect.bottom;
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
        for (yr9 yr9Var : this.Z) {
            yr9Var.a(this.Y);
        }
    }

    @Override
    public final void W() {
        yr9[] yr9VarArr;
        for (yr9 yr9Var : this.Z) {
            yr9Var.a.h(this.Y);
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

    public final yr9 j0(float f, float f2) {
        int d;
        int i;
        n0();
        yr9[] yr9VarArr = this.Z;
        if (yr9VarArr.length == 0) {
            d = bm.M(this.a.M + 18);
        } else {
            d = yr9VarArr[0].d();
        }
        float J = (J() - d) / 2.0f;
        if (f2 >= J && f2 <= J + d) {
            for (yr9 yr9Var : yr9VarArr) {
                if (f >= yr9Var.d && f <= i + yr9Var.e) {
                    return yr9Var;
                }
            }
            return null;
        }
        return null;
    }

    public final int k0() {
        yr9[] yr9VarArr = this.Z;
        int length = yr9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * bm.M(7.0f);
        for (yr9 yr9Var : yr9VarArr) {
            M += yr9Var.i();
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
        yr9[] yr9VarArr = this.Z;
        int length = yr9VarArr.length;
        if (length != 0) {
            int M = bm.M(7.0f);
            int i7 = (length - 1) * M;
            int max = Math.max(0, i - i7);
            int i8 = 0;
            for (yr9 yr9Var : yr9VarArr) {
                int i9 = yr9Var.i();
                yr9Var.e = i9;
                i8 += i9;
            }
            int i10 = this.a0;
            if (i8 > max) {
                int i11 = 0;
                for (yr9 yr9Var2 : yr9VarArr) {
                    i11 += yr9Var2.e - yr9Var2.f();
                }
                if (i11 <= 0) {
                    for (yr9 yr9Var3 : yr9VarArr) {
                        yr9Var3.e = yr9Var3.f();
                    }
                } else {
                    int min = Math.min(i8 - max, i11);
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < yr9VarArr.length) {
                        yr9 yr9Var4 = yr9VarArr[i12];
                        int f = yr9Var4.e - yr9Var4.f();
                        if (i12 == yr9VarArr.length - 1) {
                            i6 = min - i13;
                            i5 = i12;
                        } else {
                            i5 = i12;
                            i6 = (int) ((min * f) / i11);
                        }
                        int min2 = Math.min(i6, f);
                        yr9Var4.e -= min2;
                        i13 += min2;
                        i12 = i5 + 1;
                    }
                }
            } else if (i10 == 4) {
                boolean[] zArr = new boolean[yr9VarArr.length];
                int length2 = yr9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i14 = max / length2;
                    z = false;
                    for (int i15 = 0; i15 < yr9VarArr.length; i15++) {
                        if (!zArr[i15] && (i3 = yr9VarArr[i15].e) > i14) {
                            zArr[i15] = true;
                            max -= i3;
                            length2--;
                            z = true;
                        }
                    }
                }
                if (length2 > 0) {
                    int i16 = max / length2;
                    int i17 = max - (length2 * i16);
                    for (int i18 = 0; i18 < yr9VarArr.length; i18++) {
                        if (!zArr[i18]) {
                            yr9 yr9Var5 = yr9VarArr[i18];
                            int i19 = i17 - 1;
                            if (i17 > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            yr9Var5.e = i2 + i16;
                            i17 = i19;
                        }
                    }
                }
            }
            for (yr9 yr9Var6 : yr9VarArr) {
                i7 += yr9Var6.e;
            }
            int F = js8.F(i10);
            if (F != 1) {
                if (F != 2) {
                    i4 = 0;
                } else {
                    i4 = (i - i7) / 2;
                }
            } else {
                i4 = i - i7;
            }
            for (yr9 yr9Var7 : yr9VarArr) {
                yr9Var7.d = i4;
                i4 += yr9Var7.e + M;
            }
        }
    }

    public final void m0(yr9 yr9Var) {
        yr9 yr9Var2 = this.c0;
        if (yr9Var2 != yr9Var) {
            if (yr9Var2 != null) {
                yr9Var2.n(false);
            }
            this.c0 = yr9Var;
            if (yr9Var != null) {
                yr9Var.n(true);
            }
        }
    }

    public final void n0() {
        bt9 bt9Var = this.a;
        int i = bt9Var.C;
        int i2 = bt9Var.S;
        Rect rect = this.b;
        int max = Math.max(0, ((((i + i2) + bt9Var.T) - (i2 << 1)) - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override
    public final void r(Canvas canvas) {
        yr9[] yr9VarArr;
        n0();
        for (yr9 yr9Var : this.Z) {
            canvas.save();
            canvas.translate(yr9Var.d, Math.round((J() - yr9Var.d()) / 2.0f));
            yr9Var.b(canvas);
            canvas.restore();
        }
    }
}
