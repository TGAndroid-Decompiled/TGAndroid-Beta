package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
public final class whc implements TextWatcher {
    public final byte a;
    public final xhc b;

    public whc(xhc xhcVar, byte b) {
        this.a = b;
        this.b = xhcVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        gb9 gb9Var;
        byte b = this.a;
        xhc xhcVar = this.b;
        switch (b) {
            case 0:
                if (xhcVar.I) {
                    if (xhcVar.H.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        bm.W3(xhcVar.H, true, 0.1f, true, true);
                    } else if (xhcVar.H.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        bm.W3(xhcVar.H, false, 0.1f, true, true);
                    }
                }
                hva hvaVar = xhcVar.E;
                if (hvaVar != null && xhcVar.O != 2) {
                    hvaVar.a(!TextUtils.isEmpty(editable), true);
                    return;
                }
                return;
            default:
                if (!xhcVar.M) {
                    byte b2 = xhcVar.O;
                    if (b2 == 0) {
                        gb9 animatedDrawable = xhcVar.a.getAnimatedDrawable();
                        if (xhcVar.n.length() > 0) {
                            TransformationMethod transformationMethod = xhcVar.n.getTransformationMethod();
                            gb9[] gb9VarArr = xhcVar.c0;
                            if (transformationMethod == null) {
                                if (animatedDrawable != gb9VarArr[3] && animatedDrawable != (gb9Var = gb9VarArr[5])) {
                                    xhcVar.a.setAnimation(gb9Var);
                                    xhcVar.c0[5].P(false, 0.0f);
                                    xhcVar.a.d();
                                    return;
                                }
                                return;
                            } else if (animatedDrawable != gb9VarArr[3]) {
                                gb9 gb9Var2 = gb9VarArr[2];
                                if (animatedDrawable != gb9Var2) {
                                    xhcVar.a.setAnimation(gb9Var2);
                                    xhcVar.c0[2].L(49);
                                    xhcVar.c0[2].P(false, 0.0f);
                                    xhcVar.a.d();
                                    return;
                                } else if (gb9Var2.b0 < 49) {
                                    gb9Var2.L(49);
                                    return;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (animatedDrawable != xhcVar.c0[3] || xhcVar.n.getTransformationMethod() != null) {
                            gb9[] gb9VarArr2 = xhcVar.c0;
                            if (animatedDrawable != gb9VarArr2[5]) {
                                gb9VarArr2[2].L(-1);
                                gb9 gb9Var3 = xhcVar.c0[2];
                                if (animatedDrawable != gb9Var3) {
                                    xhcVar.a.setAnimation(gb9Var3);
                                    xhcVar.c0[2].J(49, false, false);
                                }
                                xhcVar.a.d();
                                return;
                            }
                        }
                        xhcVar.a.setAnimation(xhcVar.c0[4]);
                        xhcVar.c0[4].P(false, 0.0f);
                        xhcVar.a.d();
                        return;
                    } else if (b2 == 1) {
                        try {
                            xhcVar.c0[6].L((int) ((Math.min(1.0f, xhcVar.n.getLayout().getLineWidth(0) / xhcVar.n.getWidth()) * 142.0f) + 18.0f));
                            xhcVar.a.d();
                            return;
                        } catch (Exception e) {
                            cg4.g(e, true);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
