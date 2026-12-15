package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class y44 extends EditTextBoldCursor {
    public final byte N1;
    public final a54 O1;

    public y44(a54 a54Var, Context context, int i) {
        super(context);
        this.O1 = a54Var;
        this.N1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        a54 a54Var;
        View view;
        lb6 lb6Var;
        ?? r16;
        ag9 ag9Var;
        a54 a54Var2;
        int i3;
        boolean z;
        boolean z2;
        n44 n44Var;
        float f;
        a54 a54Var3 = this.O1;
        m54 m54Var = a54Var3.H;
        y44 y44Var = a54Var3.d;
        if (!y44Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!m54Var.u1.z()) {
                ag9 ag9Var2 = m54Var.E0;
                ag9 ag9Var3 = m54Var.Q;
                r44 r44Var = m54Var.k0;
                ag9 ag9Var4 = m54Var.i0;
                AnimatorSet animatorSet = m54Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    m54Var.N0 = null;
                }
                boolean z3 = false;
                m54Var.J0 = false;
                m54Var.r0 = false;
                m54Var.d0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        a54Var = m54Var.W;
                        view = m54Var.J;
                        lb6Var = m54Var.R;
                        r16 = z3;
                        ag9Var = ag9Var3;
                    } else if (i5 == 1) {
                        a54Var = m54Var.p0;
                        view = m54Var.q0;
                        lb6Var = m54Var.j0;
                        r16 = z3;
                        ag9Var = ag9Var4;
                    } else {
                        a54Var = m54Var.H0;
                        view = m54Var.C0;
                        lb6Var = m54Var.F0;
                        r16 = z3;
                        ag9Var = ag9Var2;
                    }
                    if (a54Var == null) {
                        a54Var2 = a54Var3;
                        i3 = i4;
                        z = r16;
                    } else if (a54Var3 == a54Var && (n44Var = m54Var.u1) != null && n44Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        m54Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            a54Var2 = a54Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -bm.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -bm.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ag9Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(a54Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            a54Var2 = a54Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -bm.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ag9Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(a54Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        m54Var.N0.setDuration(220L);
                        m54Var.N0.setInterpolator(f73.f);
                        m54Var.N0.addListener(new v5(m54Var, ag9Var, (byte) 22));
                        m54Var.N0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        a54Var2 = a54Var3;
                        a54Var.setTranslationY(bm.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-bm.M(40.0f));
                        }
                        if (ag9Var == ag9Var2) {
                            int i7 = r16;
                            ag9Var.setPadding(i7, i7, i7, m54Var.q2);
                        } else {
                            int i8 = r16;
                            if (ag9Var == ag9Var3) {
                                ag9Var.setPadding(bm.M(5.0f), i8, bm.M(5.0f), m54Var.q2);
                            } else if (ag9Var == ag9Var4) {
                                ag9Var.setPadding(i8, m54Var.c1, i8, m54Var.q2);
                            }
                        }
                        if (ag9Var == ag9Var4) {
                            if (m54Var.o0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            r44Var.L = z2;
                            if (z2) {
                                r44Var.G("", true);
                                if (ag9Var4.getAdapter() != r44Var) {
                                    ag9Var4.setAdapter(r44Var);
                                }
                            }
                        }
                        z = false;
                        lb6Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    a54Var3 = a54Var2;
                }
                i = i4;
                m54Var.M(z3);
            } else {
                i = 2;
            }
            n44 n44Var2 = m54Var.u1;
            if (this.N1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            n44Var2.j(i2);
            y44Var.requestFocus();
            bm.H3(y44Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
