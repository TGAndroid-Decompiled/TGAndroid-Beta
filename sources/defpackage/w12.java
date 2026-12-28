package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;
public final class w12 implements TextWatcher {
    public final byte a;
    public boolean b;
    public boolean c;
    public final KeyEvent.Callback d;

    public w12(KeyEvent.Callback callback, byte b) {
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
                v22 v22Var = (v22) callback;
                wie wieVar = v22Var.a;
                vo voVar = v22Var.E0;
                v12 v12Var = v22Var.Q1;
                vo voVar2 = v22Var.D0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    j22 j22Var = v22Var.K1;
                    if (j22Var != null) {
                        j22Var.O(j22Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    nz3.l(editable, v12Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                v22Var.P0 = codePointCount;
                fo0 fo0Var = v22Var.y0;
                if (codePointCount > 0) {
                    z = true;
                } else {
                    z = false;
                }
                fo0Var.a(z, true);
                int i2 = v22Var.O0;
                if (i2 > 0 && (i = i2 - v22Var.P0) <= 100) {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    String E = ki6.E(j, ',');
                    if (voVar2.getVisibility() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    voVar2.c(E, z3, true);
                    if (voVar2.getVisibility() != 0) {
                        voVar2.setVisibility(0);
                        voVar2.setAlpha(0.0f);
                        voVar2.setScaleX(0.5f);
                        voVar2.setScaleY(0.5f);
                    }
                    voVar2.animate().setListener(null).cancel();
                    voVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        cke.U(voVar2, aje.j7, wieVar);
                        z2 = false;
                    } else {
                        cke.U(voVar2, aje.s6, wieVar);
                        z2 = true;
                    }
                    voVar.c(ki6.E(j, ','), false, true);
                    voVar.setAlpha(1.0f);
                } else {
                    voVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new sz0(this, (byte) 15));
                    voVar.setAlpha(0.0f);
                    z2 = true;
                }
                if (v22Var.g2 != z2) {
                    v22Var.g2 = z2;
                    v22Var.U1.invalidate();
                }
                if (!v22Var.k1) {
                    if (v12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(v12Var.getText().toString().trim())) {
                        z4 = true;
                    }
                    v22Var.Z0(z4);
                }
                v22Var.O(true);
                return;
            default:
                mrf mrfVar = (mrf) callback;
                if (this.b) {
                    this.b = false;
                    this.c = true;
                    try {
                        editable.append('.');
                        this.c = false;
                        mrfVar.c.setSelection(editable.length());
                        return;
                    } catch (Throwable th) {
                        this.c = false;
                        throw th;
                    }
                }
                mrfVar.f(editable);
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                return;
            default:
                mrf mrfVar = (mrf) this.d;
                irf irfVar = mrfVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && irfVar.getLayout() != null) {
                    mrfVar.R = irfVar.getLayout().getLineLeft(0) - irfVar.getScrollX();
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
                v22 v22Var = (v22) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (v22Var.J4 == null) {
                    v22Var.T();
                }
                if (v22Var.J4.getAdapter() != null) {
                    v22Var.J4.setReversed(false);
                    v22Var.J4.getAdapter().U(charSequence, v22Var.Q1.getEditText().getSelectionStart(), null, false, false);
                    v22Var.l1();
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
                mrf mrfVar = (mrf) callback;
                if (!mrfVar.V && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        hpf hpfVar = mrfVar.d;
                        if (i3 <= 0 || i3 < i2) {
                            z2 = false;
                        }
                        if (hpfVar.y && hpfVar.r && hpfVar.H == -1) {
                            sa9 sa9Var = hpfVar.h;
                            if (sa9Var != null) {
                                if (!sa9Var.b()) {
                                    hpfVar.h.setProgress(0.0f);
                                    hpfVar.h.d();
                                    return;
                                }
                                return;
                            }
                            float f2 = hpfVar.h0;
                            if (z2) {
                                f = -160.0f;
                            } else {
                                f = 160.0f;
                            }
                            hpfVar.h0 = emb.y(f2, f, 360.0f, -360.0f);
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
