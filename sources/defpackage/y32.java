package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;
public final class y32 implements TextWatcher {
    public final byte a;
    public boolean b;
    public boolean c;
    public final KeyEvent.Callback d;

    public y32(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.d = callback;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        boolean z2;
        int i;
        boolean z3;
        byte b = this.a;
        boolean z4 = false;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                a52 a52Var = (a52) callback;
                h8c h8cVar = a52Var.a;
                kp kpVar = a52Var.E0;
                x32 x32Var = a52Var.Q1;
                kp kpVar2 = a52Var.D0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    o42 o42Var = a52Var.K1;
                    if (o42Var != null) {
                        o42Var.O(o42Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    u24.l(editable, x32Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                a52Var.P0 = codePointCount;
                fp0 fp0Var = a52Var.y0;
                if (codePointCount > 0) {
                    z = true;
                } else {
                    z = false;
                }
                fp0Var.a(z, true);
                int i2 = a52Var.O0;
                if (i2 > 0 && (i = i2 - a52Var.P0) <= 100) {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    String E = xo6.E(j, ',');
                    if (kpVar2.getVisibility() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    kpVar2.c(E, z3, true);
                    if (kpVar2.getVisibility() != 0) {
                        kpVar2.setVisibility(0);
                        kpVar2.setAlpha(0.0f);
                        kpVar2.setScaleX(0.5f);
                        kpVar2.setScaleY(0.5f);
                    }
                    kpVar2.animate().setListener(null).cancel();
                    kpVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        n9c.U(kpVar2, l8c.j7, h8cVar);
                        z2 = false;
                    } else {
                        n9c.U(kpVar2, l8c.s6, h8cVar);
                        z2 = true;
                    }
                    kpVar.c(xo6.E(j, ','), false, true);
                    kpVar.setAlpha(1.0f);
                } else {
                    kpVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new q01(this, (byte) 16));
                    kpVar.setAlpha(0.0f);
                    z2 = true;
                }
                if (a52Var.g2 != z2) {
                    a52Var.g2 = z2;
                    a52Var.U1.invalidate();
                }
                if (!a52Var.k1) {
                    if (x32Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(x32Var.getText().toString().trim())) {
                        z4 = true;
                    }
                    a52Var.Z0(z4);
                }
                a52Var.O(true);
                return;
            default:
                shd shdVar = (shd) callback;
                if (this.b) {
                    this.b = false;
                    this.c = true;
                    try {
                        editable.append('.');
                        this.c = false;
                        shdVar.c.setSelection(editable.length());
                        return;
                    } catch (Throwable th) {
                        this.c = false;
                        throw th;
                    }
                }
                shdVar.f(editable);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                return;
            default:
                shd shdVar = (shd) this.d;
                ohd ohdVar = shdVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && ohdVar.getLayout() != null) {
                    shdVar.R = ohdVar.getLayout().getLineLeft(0) - ohdVar.getScrollX();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        boolean z;
        float f;
        byte b = this.a;
        KeyEvent.Callback callback = this.d;
        boolean z2 = true;
        switch (b) {
            case 0:
                a52 a52Var = (a52) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (a52Var.J4 == null) {
                    a52Var.T();
                }
                if (a52Var.J4.getAdapter() != null) {
                    a52Var.J4.setReversed(false);
                    a52Var.J4.getAdapter().U(charSequence, a52Var.Q1.getEditText().getSelectionStart(), null, false, false);
                    a52Var.l1();
                    return;
                }
                return;
            default:
                if (i3 > 0 && TextUtils.equals(charSequence, "0")) {
                    z = true;
                } else {
                    z = false;
                }
                this.b = z;
                shd shdVar = (shd) callback;
                if (!shdVar.V && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        ofd ofdVar = shdVar.d;
                        if (i3 <= 0 || i3 < i2) {
                            z2 = false;
                        }
                        if (ofdVar.y && ofdVar.r && ofdVar.H == -1) {
                            yj9 yj9Var = ofdVar.h;
                            if (yj9Var != null) {
                                if (!yj9Var.b()) {
                                    ofdVar.h.setProgress(0.0f);
                                    ofdVar.h.d();
                                    return;
                                }
                                return;
                            }
                            float f2 = ofdVar.h0;
                            if (z2) {
                                f = -160.0f;
                            } else {
                                f = 160.0f;
                            }
                            ofdVar.h0 = xyb.y(f2, f, 360.0f, -360.0f);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }
}
