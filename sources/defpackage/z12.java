package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;
public final class z12 implements TextWatcher {
    public final byte a;
    public boolean b;
    public boolean c;
    public final KeyEvent.Callback d;

    public z12(KeyEvent.Callback callback, byte b) {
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
                b32 b32Var = (b32) callback;
                yxb yxbVar = b32Var.a;
                jo joVar = b32Var.B0;
                y12 y12Var = b32Var.N1;
                jo joVar2 = b32Var.A0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    p22 p22Var = b32Var.H1;
                    if (p22Var != null) {
                        p22Var.Q(p22Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    qy3.l(editable, y12Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                b32Var.M0 = codePointCount;
                on0 on0Var = b32Var.v0;
                if (codePointCount > 0) {
                    z = true;
                } else {
                    z = false;
                }
                on0Var.a(z, true);
                int i2 = b32Var.L0;
                if (i2 > 0 && (i = i2 - b32Var.M0) <= 100) {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    String E = hi6.E(j, ',');
                    if (joVar2.getVisibility() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    joVar2.c(E, z3, true);
                    if (joVar2.getVisibility() != 0) {
                        joVar2.setVisibility(0);
                        joVar2.setAlpha(0.0f);
                        joVar2.setScaleX(0.5f);
                        joVar2.setScaleY(0.5f);
                    }
                    joVar2.animate().setListener(null).cancel();
                    joVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        ezb.U(joVar2, cyb.j7, yxbVar);
                        z2 = false;
                    } else {
                        ezb.U(joVar2, cyb.s6, yxbVar);
                        z2 = true;
                    }
                    joVar.c(hi6.E(j, ','), false, true);
                    joVar.setAlpha(1.0f);
                } else {
                    joVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new o91(this, (byte) 13));
                    joVar.setAlpha(0.0f);
                    z2 = true;
                }
                if (b32Var.d2 != z2) {
                    b32Var.d2 = z2;
                    b32Var.R1.invalidate();
                }
                if (!b32Var.h1) {
                    if (y12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(y12Var.getText().toString().trim())) {
                        z4 = true;
                    }
                    b32Var.Z0(z4);
                }
                b32Var.P(true);
                return;
            default:
                s4d s4dVar = (s4d) callback;
                if (this.b) {
                    this.b = false;
                    this.c = true;
                    try {
                        editable.append('.');
                        this.c = false;
                        s4dVar.c.setSelection(editable.length());
                        return;
                    } catch (Throwable th) {
                        this.c = false;
                        throw th;
                    }
                }
                s4dVar.f(editable);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                return;
            default:
                s4d s4dVar = (s4d) this.d;
                o4d o4dVar = s4dVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && o4dVar.getLayout() != null) {
                    s4dVar.O = o4dVar.getLayout().getLineLeft(0) - o4dVar.getScrollX();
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
                b32 b32Var = (b32) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (b32Var.G4 == null) {
                    b32Var.U();
                }
                if (b32Var.G4.getAdapter() != null) {
                    b32Var.G4.setReversed(false);
                    b32Var.G4.getAdapter().U(charSequence, b32Var.N1.getEditText().getSelectionStart(), null, false, false);
                    b32Var.l1();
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
                s4d s4dVar = (s4d) callback;
                if (!s4dVar.S && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        o2d o2dVar = s4dVar.d;
                        if (i3 <= 0 || i3 < i2) {
                            z2 = false;
                        }
                        if (o2dVar.y && o2dVar.r && o2dVar.E == -1) {
                            gb9 gb9Var = o2dVar.h;
                            if (gb9Var != null) {
                                if (!gb9Var.b()) {
                                    o2dVar.h.setProgress(0.0f);
                                    o2dVar.h.d();
                                    return;
                                }
                                return;
                            }
                            float f2 = o2dVar.e0;
                            if (z2) {
                                f = -160.0f;
                            } else {
                                f = 160.0f;
                            }
                            o2dVar.e0 = ps9.y(f2, f, 360.0f, -360.0f);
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
