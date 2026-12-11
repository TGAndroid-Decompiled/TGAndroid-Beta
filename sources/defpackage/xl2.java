package defpackage;

import android.content.Context;
import android.view.KeyEvent;
public final class xl2 extends nm2 {
    public final int i2;
    public final int j2;
    public final zl2 k2;

    public xl2(zl2 zl2Var, Context context, int i, int i2) {
        super(context);
        this.k2 = zl2Var;
        this.i2 = i;
        this.j2 = i2;
        this.Q1 = 1.0f;
        this.R1 = new zxa(this, nm2.e2);
        this.S1 = new zxa(this, nm2.f2);
        this.T1 = new zxa(this, nm2.g2);
        this.U1 = new zxa(this, nm2.h2);
        this.V1 = true;
        this.W1 = 1.0f;
        this.X1 = 1.0f;
        this.d2 = false;
        setBackground(null);
        hxb.X(this, jwb.G6, null);
        setMovementMethod(null);
        addTextChangedListener(new d7(this, (byte) 13));
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            int keyCode = keyEvent.getKeyCode();
            zl2 zl2Var = this.k2;
            int length = zl2Var.f.length;
            int i = this.i2;
            if (i < length) {
                if (keyEvent.getAction() == 1) {
                    if (keyCode == 67) {
                        int length2 = zl2Var.f[i].length();
                        nm2[] nm2VarArr = zl2Var.f;
                        if (length2 == 1) {
                            nm2VarArr[i].F();
                            zl2Var.f[i].setText("");
                            return true;
                        } else if (nm2VarArr[i].length() == 0 && i > 0) {
                            int i2 = i - 1;
                            nm2 nm2Var = zl2Var.f[i2];
                            nm2Var.setSelection(nm2Var.length());
                            for (int i3 = 0; i3 < i; i3++) {
                                nm2[] nm2VarArr2 = zl2Var.f;
                                if (i3 == i2) {
                                    nm2VarArr2[i2].requestFocus();
                                } else {
                                    nm2VarArr2[i3].clearFocus();
                                }
                            }
                            zl2Var.f[i2].F();
                            zl2Var.f[i2].setText("");
                            return true;
                        }
                    }
                    if (keyCode >= 7 && keyCode <= 16) {
                        String num = Integer.toString(keyCode - 7);
                        if (zl2Var.f[i].getText() != null && num.equals(zl2Var.f[i].getText().toString())) {
                            if (i >= this.j2 - 1) {
                                zl2Var.a();
                                return true;
                            }
                            zl2Var.f[i + 1].requestFocus();
                            return true;
                        }
                        if (zl2Var.f[i].length() > 0) {
                            zl2Var.f[i].F();
                        }
                        zl2Var.f[i].setText(num);
                    }
                    return true;
                }
                return isFocused();
            }
        }
        return false;
    }
}
