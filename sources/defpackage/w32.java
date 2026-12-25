package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;
public final class w32 implements TextWatcher {
    public final byte a;
    public boolean b;
    public boolean c;
    public final KeyEvent.Callback d;

    public w32(KeyEvent.Callback callback, byte b) {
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
                y42 y42Var = (y42) callback;
                z6c z6cVar = y42Var.a;
                kp kpVar = y42Var.E0;
                v32 v32Var = y42Var.Q1;
                kp kpVar2 = y42Var.D0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    m42 m42Var = y42Var.K1;
                    if (m42Var != null) {
                        m42Var.O(m42Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    s24.l(editable, v32Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                y42Var.P0 = codePointCount;
                ep0 ep0Var = y42Var.y0;
                if (codePointCount > 0) {
                    z = true;
                } else {
                    z = false;
                }
                ep0Var.a(z, true);
                int i2 = y42Var.O0;
                if (i2 > 0 && (i = i2 - y42Var.P0) <= 100) {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    String E = uo6.E(j, ',');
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
                        f8c.U(kpVar2, d7c.j7, z6cVar);
                        z2 = false;
                    } else {
                        f8c.U(kpVar2, d7c.s6, z6cVar);
                        z2 = true;
                    }
                    kpVar.c(uo6.E(j, ','), false, true);
                    kpVar.setAlpha(1.0f);
                } else {
                    kpVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new p01(this, (byte) 16));
                    kpVar.setAlpha(0.0f);
                    z2 = true;
                }
                if (y42Var.g2 != z2) {
                    y42Var.g2 = z2;
                    y42Var.U1.invalidate();
                }
                if (!y42Var.k1) {
                    if (v32Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(v32Var.getText().toString().trim())) {
                        z4 = true;
                    }
                    y42Var.Z0(z4);
                }
                y42Var.O(true);
                return;
            default:
                jgd jgdVar = (jgd) callback;
                if (this.b) {
                    this.b = false;
                    this.c = true;
                    try {
                        editable.append('.');
                        this.c = false;
                        jgdVar.c.setSelection(editable.length());
                        return;
                    } catch (Throwable th) {
                        this.c = false;
                        throw th;
                    }
                }
                jgdVar.f(editable);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                return;
            default:
                jgd jgdVar = (jgd) this.d;
                fgd fgdVar = jgdVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && fgdVar.getLayout() != null) {
                    jgdVar.R = fgdVar.getLayout().getLineLeft(0) - fgdVar.getScrollX();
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
                y42 y42Var = (y42) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (y42Var.J4 == null) {
                    y42Var.T();
                }
                if (y42Var.J4.getAdapter() != null) {
                    y42Var.J4.setReversed(false);
                    y42Var.J4.getAdapter().U(charSequence, y42Var.Q1.getEditText().getSelectionStart(), null, false, false);
                    y42Var.l1();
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
                jgd jgdVar = (jgd) callback;
                if (!jgdVar.V && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        ded dedVar = jgdVar.d;
                        if (i3 <= 0 || i3 < i2) {
                            z2 = false;
                        }
                        if (dedVar.y && dedVar.r && dedVar.H == -1) {
                            yi9 yi9Var = dedVar.h;
                            if (yi9Var != null) {
                                if (!yi9Var.b()) {
                                    dedVar.h.setProgress(0.0f);
                                    dedVar.h.d();
                                    return;
                                }
                                return;
                            }
                            float f2 = dedVar.h0;
                            if (z2) {
                                f = -160.0f;
                            } else {
                                f = 160.0f;
                            }
                            dedVar.h0 = bxb.y(f2, f, 360.0f, -360.0f);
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
