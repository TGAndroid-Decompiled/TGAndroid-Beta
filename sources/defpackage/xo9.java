package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class xo9 extends vo9 {
    public final wo9[] Z;
    public final int a0;
    public int b0;
    public wo9 c0;
    public wo9 d0;
    public final fk2 e0;

    public xo9(zp9 zp9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(zp9Var, rect, i);
        this.b0 = -1;
        this.e0 = new fk2(new qu8(this, (byte) 8));
        this.Z = new wo9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            wo9[] wo9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            wo9VarArr[i2] = new wo9(zp9Var, i, zp9Var.l(pageButton.text, zp9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, gmb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new ba9(this, (byte) 13));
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
        wo9[] wo9VarArr = this.Z;
        if (wo9VarArr.length == 0) {
            d = gl.M(this.a.M + 18);
        } else {
            d = wo9VarArr[0].d();
        }
        Rect rect = this.b;
        return gl.M(4.333f) + rect.top + d + rect.bottom;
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
        for (wo9 wo9Var : this.Z) {
            wo9Var.a(this.Y);
        }
    }

    @Override
    public final void W() {
        wo9[] wo9VarArr;
        for (wo9 wo9Var : this.Z) {
            wo9Var.a.h(this.Y);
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

    public final wo9 j0(float f, float f2) {
        int d;
        int i;
        n0();
        wo9[] wo9VarArr = this.Z;
        if (wo9VarArr.length == 0) {
            d = gl.M(this.a.M + 18);
        } else {
            d = wo9VarArr[0].d();
        }
        float J = (J() - d) / 2.0f;
        if (f2 >= J && f2 <= J + d) {
            for (wo9 wo9Var : wo9VarArr) {
                if (f >= wo9Var.d && f <= i + wo9Var.e) {
                    return wo9Var;
                }
            }
            return null;
        }
        return null;
    }

    public final int k0() {
        wo9[] wo9VarArr = this.Z;
        int length = wo9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * gl.M(7.0f);
        for (wo9 wo9Var : wo9VarArr) {
            M += wo9Var.i();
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
        wo9[] wo9VarArr = this.Z;
        int length = wo9VarArr.length;
        if (length != 0) {
            int M = gl.M(7.0f);
            int i7 = (length - 1) * M;
            int max = Math.max(0, i - i7);
            int i8 = 0;
            for (wo9 wo9Var : wo9VarArr) {
                int i9 = wo9Var.i();
                wo9Var.e = i9;
                i8 += i9;
            }
            int i10 = this.a0;
            if (i8 > max) {
                int i11 = 0;
                for (wo9 wo9Var2 : wo9VarArr) {
                    i11 += wo9Var2.e - wo9Var2.f();
                }
                if (i11 <= 0) {
                    for (wo9 wo9Var3 : wo9VarArr) {
                        wo9Var3.e = wo9Var3.f();
                    }
                } else {
                    int min = Math.min(i8 - max, i11);
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < wo9VarArr.length) {
                        wo9 wo9Var4 = wo9VarArr[i12];
                        int f = wo9Var4.e - wo9Var4.f();
                        if (i12 == wo9VarArr.length - 1) {
                            i6 = min - i13;
                            i5 = i12;
                        } else {
                            i5 = i12;
                            i6 = (int) ((min * f) / i11);
                        }
                        int min2 = Math.min(i6, f);
                        wo9Var4.e -= min2;
                        i13 += min2;
                        i12 = i5 + 1;
                    }
                }
            } else if (i10 == 4) {
                boolean[] zArr = new boolean[wo9VarArr.length];
                int length2 = wo9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i14 = max / length2;
                    z = false;
                    for (int i15 = 0; i15 < wo9VarArr.length; i15++) {
                        if (!zArr[i15] && (i3 = wo9VarArr[i15].e) > i14) {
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
                    for (int i18 = 0; i18 < wo9VarArr.length; i18++) {
                        if (!zArr[i18]) {
                            wo9 wo9Var5 = wo9VarArr[i18];
                            int i19 = i17 - 1;
                            if (i17 > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            wo9Var5.e = i2 + i16;
                            i17 = i19;
                        }
                    }
                }
            }
            for (wo9 wo9Var6 : wo9VarArr) {
                i7 += wo9Var6.e;
            }
            int F = yo8.F(i10);
            if (F != 1) {
                if (F != 2) {
                    i4 = 0;
                } else {
                    i4 = (i - i7) / 2;
                }
            } else {
                i4 = i - i7;
            }
            for (wo9 wo9Var7 : wo9VarArr) {
                wo9Var7.d = i4;
                i4 += wo9Var7.e + M;
            }
        }
    }

    public final void m0(wo9 wo9Var) {
        wo9 wo9Var2 = this.c0;
        if (wo9Var2 != wo9Var) {
            if (wo9Var2 != null) {
                wo9Var2.n(false);
            }
            this.c0 = wo9Var;
            if (wo9Var != null) {
                wo9Var.n(true);
            }
        }
    }

    public final void n0() {
        zp9 zp9Var = this.a;
        int i = zp9Var.C;
        int i2 = zp9Var.S;
        Rect rect = this.b;
        int max = Math.max(0, ((((i + i2) + zp9Var.T) - (i2 << 1)) - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override
    public final void r(Canvas canvas) {
        wo9[] wo9VarArr;
        n0();
        for (wo9 wo9Var : this.Z) {
            canvas.save();
            canvas.translate(wo9Var.d, Math.round((J() - wo9Var.d()) / 2.0f));
            wo9Var.b(canvas);
            canvas.restore();
        }
    }
}
