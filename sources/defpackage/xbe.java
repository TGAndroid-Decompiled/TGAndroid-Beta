package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.TransformationMethod;
public final class xbe implements TextWatcher {
    public final byte a;
    public final ybe b;

    public xbe(ybe ybeVar, byte b) {
        this.a = b;
        this.b = ybeVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        qj9 qj9Var;
        byte b = this.a;
        ybe ybeVar = this.b;
        switch (b) {
            case 0:
                if (ybeVar.L) {
                    if (ybeVar.K.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        an.Y3(ybeVar.K, true, 0.1f, true, true);
                    } else if (ybeVar.K.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        an.Y3(ybeVar.K, false, 0.1f, true, true);
                    }
                }
                q4b q4bVar = ybeVar.H;
                if (q4bVar != null && ybeVar.R != 2) {
                    q4bVar.a(!TextUtils.isEmpty(editable), true);
                    return;
                }
                return;
            default:
                if (!ybeVar.P) {
                    byte b2 = ybeVar.R;
                    if (b2 == 0) {
                        qj9 animatedDrawable = ybeVar.a.getAnimatedDrawable();
                        if (ybeVar.n.length() > 0) {
                            TransformationMethod transformationMethod = ybeVar.n.getTransformationMethod();
                            qj9[] qj9VarArr = ybeVar.f0;
                            if (transformationMethod == null) {
                                if (animatedDrawable != qj9VarArr[3] && animatedDrawable != (qj9Var = qj9VarArr[5])) {
                                    ybeVar.a.setAnimation(qj9Var);
                                    ybeVar.f0[5].P(false, 0.0f);
                                    ybeVar.a.d();
                                    return;
                                }
                                return;
                            } else if (animatedDrawable != qj9VarArr[3]) {
                                qj9 qj9Var2 = qj9VarArr[2];
                                if (animatedDrawable != qj9Var2) {
                                    ybeVar.a.setAnimation(qj9Var2);
                                    ybeVar.f0[2].L(49);
                                    ybeVar.f0[2].P(false, 0.0f);
                                    ybeVar.a.d();
                                    return;
                                } else if (qj9Var2.e0 < 49) {
                                    qj9Var2.L(49);
                                    return;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (animatedDrawable != ybeVar.f0[3] || ybeVar.n.getTransformationMethod() != null) {
                            qj9[] qj9VarArr2 = ybeVar.f0;
                            if (animatedDrawable != qj9VarArr2[5]) {
                                qj9VarArr2[2].L(-1);
                                qj9 qj9Var3 = ybeVar.f0[2];
                                if (animatedDrawable != qj9Var3) {
                                    ybeVar.a.setAnimation(qj9Var3);
                                    ybeVar.f0[2].J(49, false, false);
                                }
                                ybeVar.a.d();
                                return;
                            }
                        }
                        ybeVar.a.setAnimation(ybeVar.f0[4]);
                        ybeVar.f0[4].P(false, 0.0f);
                        ybeVar.a.d();
                        return;
                    } else if (b2 == 1) {
                        try {
                            ybeVar.f0[6].L((int) ((Math.min(1.0f, ybeVar.n.getLayout().getLineWidth(0) / ybeVar.n.getWidth()) * 142.0f) + 18.0f));
                            ybeVar.a.d();
                            return;
                        } catch (Exception e) {
                            mk4.g(e, true);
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
