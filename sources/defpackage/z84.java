package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class z84 extends EditTextBoldCursor {
    public final byte Q1;
    public final b94 R1;

    public z84(b94 b94Var, Context context, int i) {
        super(context);
        this.R1 = b94Var;
        this.Q1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        b94 b94Var;
        View view;
        bi6 bi6Var;
        ?? r16;
        un9 un9Var;
        b94 b94Var2;
        int i3;
        boolean z;
        boolean z2;
        o84 o84Var;
        float f;
        b94 b94Var3 = this.R1;
        n94 n94Var = b94Var3.K;
        z84 z84Var = b94Var3.d;
        if (!z84Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!n94Var.x1.z()) {
                un9 un9Var2 = n94Var.H0;
                un9 un9Var3 = n94Var.T;
                s84 s84Var = n94Var.n0;
                un9 un9Var4 = n94Var.l0;
                AnimatorSet animatorSet = n94Var.Q0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    n94Var.Q0 = null;
                }
                boolean z3 = false;
                n94Var.M0 = false;
                n94Var.u0 = false;
                n94Var.g0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        b94Var = n94Var.c0;
                        view = n94Var.M;
                        bi6Var = n94Var.U;
                        r16 = z3;
                        un9Var = un9Var3;
                    } else if (i5 == 1) {
                        b94Var = n94Var.s0;
                        view = n94Var.t0;
                        bi6Var = n94Var.m0;
                        r16 = z3;
                        un9Var = un9Var4;
                    } else {
                        b94Var = n94Var.K0;
                        view = n94Var.F0;
                        bi6Var = n94Var.I0;
                        r16 = z3;
                        un9Var = un9Var2;
                    }
                    if (b94Var == null) {
                        b94Var2 = b94Var3;
                        i3 = i4;
                        z = r16;
                    } else if (b94Var3 == b94Var && (o84Var = n94Var.x1) != null && o84Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        n94Var.Q0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            b94Var2 = b94Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -cn.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -cn.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(un9Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = cn.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(b94Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            b94Var2 = b94Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -cn.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(un9Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = cn.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(b94Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        n94Var.Q0.setDuration(220L);
                        n94Var.Q0.setInterpolator(k93.f);
                        n94Var.Q0.addListener(new v5(n94Var, un9Var, (byte) 22));
                        n94Var.Q0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        b94Var2 = b94Var3;
                        b94Var.setTranslationY(cn.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-cn.M(40.0f));
                        }
                        if (un9Var == un9Var2) {
                            int i7 = r16;
                            un9Var.setPadding(i7, i7, i7, n94Var.s2);
                        } else {
                            int i8 = r16;
                            if (un9Var == un9Var3) {
                                un9Var.setPadding(cn.M(5.0f), i8, cn.M(5.0f), n94Var.s2);
                            } else if (un9Var == un9Var4) {
                                un9Var.setPadding(i8, n94Var.f1, i8, n94Var.s2);
                            }
                        }
                        if (un9Var == un9Var4) {
                            if (n94Var.r0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            s84Var.O = z2;
                            if (z2) {
                                s84Var.G("", true);
                                if (un9Var4.getAdapter() != s84Var) {
                                    un9Var4.setAdapter(s84Var);
                                }
                            }
                        }
                        z = false;
                        bi6Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    b94Var3 = b94Var2;
                }
                i = i4;
                n94Var.L(z3);
            } else {
                i = 2;
            }
            o84 o84Var2 = n94Var.x1;
            if (this.Q1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            o84Var2.j(i2);
            z84Var.requestFocus();
            cn.I3(z84Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
