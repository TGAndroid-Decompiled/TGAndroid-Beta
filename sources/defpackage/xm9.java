package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class xm9 extends vm9 {
    public final wm9[] X;
    public final int Y;
    public int Z;
    public wm9 a0;
    public wm9 b0;
    public final kk2 c0;

    public xm9(zn9 zn9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(zn9Var, rect, i);
        this.Z = -1;
        this.c0 = new kk2(new e29(this, (byte) 6));
        this.X = new wm9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            wm9[] wm9VarArr = this.X;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            wm9VarArr[i2] = new wm9(zn9Var, i, zn9Var.l(pageButton.text, zn9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, ekb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new j89(this, (byte) 12));
        }
        if (pageblockbuttonrow.align_left) {
            this.Y = 1;
        } else if (pageblockbuttonrow.align_center) {
            this.Y = 3;
        } else if (pageblockbuttonrow.align_right) {
            this.Y = 2;
        } else {
            this.Y = 4;
        }
        j0(i0());
    }

    @Override
    public final int H() {
        int d;
        wm9[] wm9VarArr = this.X;
        if (wm9VarArr.length == 0) {
            d = hm.L(this.a.M + 18);
        } else {
            d = wm9VarArr[0].d();
        }
        Rect rect = this.b;
        return hm.L(4.333f) + rect.top + d + rect.bottom;
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return i0() + rect.left + rect.right;
    }

    @Override
    public final boolean P() {
        if (this.b0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void S() {
        for (wm9 wm9Var : this.X) {
            wm9Var.a(this.W);
        }
    }

    @Override
    public final void U() {
        wm9[] wm9VarArr;
        for (wm9 wm9Var : this.X) {
            wm9Var.a.f(this.W);
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent) {
        View view = this.W;
        if (view == null) {
            return false;
        }
        return this.c0.a(view, motionEvent);
    }

    public final wm9 h0(float f, float f2) {
        int d;
        int i;
        l0();
        wm9[] wm9VarArr = this.X;
        if (wm9VarArr.length == 0) {
            d = hm.L(this.a.M + 18);
        } else {
            d = wm9VarArr[0].d();
        }
        float H = (H() - d) / 2.0f;
        if (f2 >= H && f2 <= H + d) {
            for (wm9 wm9Var : wm9VarArr) {
                if (f >= wm9Var.d && f <= i + wm9Var.e) {
                    return wm9Var;
                }
            }
            return null;
        }
        return null;
    }

    public final int i0() {
        wm9[] wm9VarArr = this.X;
        int length = wm9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int L = (length - 1) * hm.L(7.0f);
        for (wm9 wm9Var : wm9VarArr) {
            L += wm9Var.i();
        }
        return Math.min(this.c, L);
    }

    public final void j0(int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        this.Z = i;
        wm9[] wm9VarArr = this.X;
        int length = wm9VarArr.length;
        if (length != 0) {
            int L = hm.L(7.0f);
            int i7 = (length - 1) * L;
            int max = Math.max(0, i - i7);
            int i8 = 0;
            for (wm9 wm9Var : wm9VarArr) {
                int i9 = wm9Var.i();
                wm9Var.e = i9;
                i8 += i9;
            }
            int i10 = this.Y;
            if (i8 > max) {
                int i11 = 0;
                for (wm9 wm9Var2 : wm9VarArr) {
                    i11 += wm9Var2.e - wm9Var2.f();
                }
                if (i11 <= 0) {
                    for (wm9 wm9Var3 : wm9VarArr) {
                        wm9Var3.e = wm9Var3.f();
                    }
                } else {
                    int min = Math.min(i8 - max, i11);
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < wm9VarArr.length) {
                        wm9 wm9Var4 = wm9VarArr[i12];
                        int f = wm9Var4.e - wm9Var4.f();
                        if (i12 == wm9VarArr.length - 1) {
                            i6 = min - i13;
                            i5 = i12;
                        } else {
                            i5 = i12;
                            i6 = (int) ((min * f) / i11);
                        }
                        int min2 = Math.min(i6, f);
                        wm9Var4.e -= min2;
                        i13 += min2;
                        i12 = i5 + 1;
                    }
                }
            } else if (i10 == 4) {
                boolean[] zArr = new boolean[wm9VarArr.length];
                int length2 = wm9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i14 = max / length2;
                    z = false;
                    for (int i15 = 0; i15 < wm9VarArr.length; i15++) {
                        if (!zArr[i15] && (i3 = wm9VarArr[i15].e) > i14) {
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
                    for (int i18 = 0; i18 < wm9VarArr.length; i18++) {
                        if (!zArr[i18]) {
                            wm9 wm9Var5 = wm9VarArr[i18];
                            int i19 = i17 - 1;
                            if (i17 > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            wm9Var5.e = i2 + i16;
                            i17 = i19;
                        }
                    }
                }
            }
            for (wm9 wm9Var6 : wm9VarArr) {
                i7 += wm9Var6.e;
            }
            int F = um8.F(i10);
            if (F != 1) {
                if (F != 2) {
                    i4 = 0;
                } else {
                    i4 = (i - i7) / 2;
                }
            } else {
                i4 = i - i7;
            }
            for (wm9 wm9Var7 : wm9VarArr) {
                wm9Var7.d = i4;
                i4 += wm9Var7.e + L;
            }
        }
    }

    public final void k0(wm9 wm9Var) {
        wm9 wm9Var2 = this.a0;
        if (wm9Var2 != wm9Var) {
            if (wm9Var2 != null) {
                wm9Var2.n(false);
            }
            this.a0 = wm9Var;
            if (wm9Var != null) {
                wm9Var.n(true);
            }
        }
    }

    public final void l0() {
        zn9 zn9Var = this.a;
        int i = zn9Var.C;
        int i2 = zn9Var.S;
        Rect rect = this.b;
        int max = Math.max(0, ((((i + i2) + zn9Var.T) - (i2 << 1)) - rect.left) - rect.right);
        if (this.Z != max) {
            j0(max);
        }
    }

    @Override
    public final void p(Canvas canvas) {
        wm9[] wm9VarArr;
        l0();
        for (wm9 wm9Var : this.X) {
            canvas.save();
            canvas.translate(wm9Var.d, Math.round((H() - wm9Var.d()) / 2.0f));
            wm9Var.b(canvas);
            canvas.restore();
        }
    }
}
