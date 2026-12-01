package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class x85 implements kb9, vv7, NativeInstance.AudioLevelsCallback, k8, m7 {
    public final byte a;
    public final jc5 b;

    public x85(jc5 jc5Var, byte b) {
        this.a = b;
        this.b = jc5Var;
    }

    @Override
    public final boolean c(int i, View view) {
        byte b = this.a;
        jc5 jc5Var = this.b;
        switch (b) {
            case 0:
                if (jc5Var.v1(view)) {
                    try {
                        jc5Var.F1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof qc5) {
                    return jc5Var.v1(view);
                }
                if (!(view instanceof ze5)) {
                    return false;
                }
                jc5Var.z1();
                w69 w69Var = ((ze5) view).f;
                if (!w69Var.isEnabled()) {
                    return false;
                }
                w69Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void k(int i) {
        this.b.D1.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        jc5 jc5Var;
        mb5 mb5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (mb5Var = (jc5Var = this.b).Q4) != null && mb5Var.isShowing()) {
            jc5Var.Q4.dismiss();
        }
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        int keyboardHeight;
        c8d c8dVar = f8dVar.a;
        kt5 f = c8dVar.f(647);
        kt5 f2 = c8dVar.f(8);
        jc5 jc5Var = this.b;
        oa5 oa5Var = jc5Var.w1;
        if (!oa5Var.N && !oa5Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = oa5Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = jc5Var.Q3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (oa5Var.getEmojiView() != null) {
            oa5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = jc5Var.b;
        int i = jc5Var.s0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        jc5Var.b.requestLayout();
        if (max == 0 && !oa5Var.N && !oa5Var.e && !oa5Var.O) {
            oa5Var.k();
        }
        if (max > 0) {
            a99 a99Var = jc5Var.z1;
            if (a99Var == null) {
                e Q = LaunchActivity.Q();
                a99Var = null;
                if (Q != null) {
                    a99 a99Var2 = new a99(1, jc5Var.a, jc5Var.H0, jc5Var.getContext(), Q);
                    jc5Var.z1 = a99Var2;
                    a99Var2.setDelegate(new ob5(jc5Var));
                    jc5Var.b.addView(jc5Var.z1, vxe.e(-2, 52, 81));
                    jc5Var.z1.m(null, null, false);
                    jc5Var.v1.bringToFront();
                    jc5Var.u1.bringToFront();
                    a99Var = jc5Var.z1;
                }
            }
            jc5Var.z1 = a99Var;
        }
        oa5Var.M(f2.d, false);
        jc5Var.s3.j(f8dVar);
        return f8d.b;
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        zc9 L;
        jc5 jc5Var = this.b;
        aa5 aa5Var = jc5Var.a4;
        ea5 ea5Var = jc5Var.P3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) jc5Var.P2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (!ea5Var.b) {
                    if (jc5Var.h2) {
                        arrayList = jc5Var.t2;
                    } else {
                        arrayList = jc5Var.P2.g;
                    }
                    int indexOf = arrayList.indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (L = jc5Var.F1.L(indexOf + jc5Var.E1.d)) != null) {
                        View view = L.a;
                        if (view instanceof ze5) {
                            ((ze5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == jc5Var.I4 && !jc5Var.Z3) {
                                jc5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < aa5Var.getChildCount(); i2++) {
                        oc5 oc5Var = (oc5) aa5Var.getChildAt(i2);
                        if (z77.B1(oc5Var.getParticipant().peer) == z77.B1(groupCallParticipant.peer)) {
                            oc5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                ea5Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}
