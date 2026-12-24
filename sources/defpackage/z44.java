package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class z44 extends EditTextBoldCursor {
    public final byte N1;
    public final b54 O1;

    public z44(b54 b54Var, Context context, int i) {
        super(context);
        this.O1 = b54Var;
        this.N1 = i;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        b54 b54Var;
        View view;
        cc6 cc6Var;
        ?? r16;
        bi9 bi9Var;
        b54 b54Var2;
        int i3;
        boolean z;
        boolean z2;
        o44 o44Var;
        float f;
        b54 b54Var3 = this.O1;
        n54 n54Var = b54Var3.H;
        z44 z44Var = b54Var3.d;
        if (!z44Var.isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            int i4 = 2;
            if (!n54Var.u1.z()) {
                bi9 bi9Var2 = n54Var.E0;
                bi9 bi9Var3 = n54Var.Q;
                s44 s44Var = n54Var.k0;
                bi9 bi9Var4 = n54Var.i0;
                AnimatorSet animatorSet = n54Var.N0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    n54Var.N0 = null;
                }
                boolean z3 = false;
                n54Var.J0 = false;
                n54Var.r0 = false;
                n54Var.d0 = false;
                int i5 = 0;
                while (i5 < 3) {
                    if (i5 == 0) {
                        b54Var = n54Var.W;
                        view = n54Var.J;
                        cc6Var = n54Var.R;
                        r16 = z3;
                        bi9Var = bi9Var3;
                    } else if (i5 == 1) {
                        b54Var = n54Var.p0;
                        view = n54Var.q0;
                        cc6Var = n54Var.j0;
                        r16 = z3;
                        bi9Var = bi9Var4;
                    } else {
                        b54Var = n54Var.H0;
                        view = n54Var.C0;
                        cc6Var = n54Var.F0;
                        r16 = z3;
                        bi9Var = bi9Var2;
                    }
                    if (b54Var == null) {
                        b54Var2 = b54Var3;
                        i3 = i4;
                        z = r16;
                    } else if (b54Var3 == b54Var && (o44Var = n54Var.u1) != null && o44Var.A()) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        n54Var.N0 = animatorSet2;
                        Property property = View.TRANSLATION_Y;
                        if (view != null && i5 != i4) {
                            int i6 = i4;
                            b54Var2 = b54Var3;
                            float[] fArr = new float[1];
                            fArr[r16] = -bm.M(40.0f);
                            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property, fArr);
                            float[] fArr2 = new float[1];
                            fArr2[r16] = -bm.M(36.0f);
                            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(bi9Var, property, fArr2);
                            float[] fArr3 = new float[1];
                            fArr3[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(b54Var, property, fArr3);
                            Animator[] animatorArr = new Animator[3];
                            animatorArr[r16] = ofFloat;
                            animatorArr[1] = ofFloat2;
                            animatorArr[i6] = ofFloat3;
                            animatorSet2.playTogether(animatorArr);
                        } else {
                            b54Var2 = b54Var3;
                            if (i5 == i4) {
                                f = 0.0f;
                            } else {
                                f = -bm.M(36.0f);
                            }
                            float[] fArr4 = new float[1];
                            fArr4[r16] = f;
                            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(bi9Var, property, fArr4);
                            float[] fArr5 = new float[1];
                            fArr5[r16] = bm.M(0.0f);
                            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(b54Var, property, fArr5);
                            Animator[] animatorArr2 = new Animator[2];
                            animatorArr2[r16] = ofFloat4;
                            animatorArr2[1] = ofFloat5;
                            animatorSet2.playTogether(animatorArr2);
                        }
                        n54Var.N0.setDuration(220L);
                        n54Var.N0.setInterpolator(a73.f);
                        n54Var.N0.addListener(new v5(n54Var, bi9Var, (byte) 22));
                        n54Var.N0.start();
                        z = r16;
                        i3 = 2;
                    } else {
                        b54Var2 = b54Var3;
                        b54Var.setTranslationY(bm.M(0.0f));
                        i3 = 2;
                        if (view != null && i5 != 2) {
                            view.setTranslationY(-bm.M(40.0f));
                        }
                        if (bi9Var == bi9Var2) {
                            int i7 = r16;
                            bi9Var.setPadding(i7, i7, i7, n54Var.p2);
                        } else {
                            int i8 = r16;
                            if (bi9Var == bi9Var3) {
                                bi9Var.setPadding(bm.M(5.0f), i8, bm.M(5.0f), n54Var.p2);
                            } else if (bi9Var == bi9Var4) {
                                bi9Var.setPadding(i8, n54Var.c1, i8, n54Var.p2);
                            }
                        }
                        if (bi9Var == bi9Var4) {
                            if (n54Var.o0.y.size() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            s44Var.L = z2;
                            if (z2) {
                                s44Var.G("", true);
                                if (bi9Var4.getAdapter() != s44Var) {
                                    bi9Var4.setAdapter(s44Var);
                                }
                            }
                        }
                        z = false;
                        cc6Var.g1(0, 0);
                    }
                    i5++;
                    i4 = i3;
                    z3 = z;
                    b54Var3 = b54Var2;
                }
                i = i4;
                n54Var.L(z3);
            } else {
                i = 2;
            }
            o44 o44Var2 = n54Var.u1;
            if (this.N1 == 1) {
                i2 = i;
            } else {
                i2 = 1;
            }
            o44Var2.j(i2);
            z44Var.requestFocus();
            bm.I3(z44Var);
        }
        return super.onTouchEvent(motionEvent);
    }
}
