package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xc5 implements rh9, l18, NativeInstance.AudioLevelsCallback, m8, o7 {
    public final byte a;
    public final jg5 b;

    public xc5(jg5 jg5Var, byte b) {
        this.a = b;
        this.b = jg5Var;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        int keyboardHeight;
        ygd ygdVar = bhdVar.a;
        hx5 f = ygdVar.f(647);
        hx5 f2 = ygdVar.f(8);
        jg5 jg5Var = this.b;
        ne5 ne5Var = jg5Var.w1;
        if (!ne5Var.N && !ne5Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = ne5Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = jg5Var.Q3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (ne5Var.getEmojiView() != null) {
            ne5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = jg5Var.b;
        int i = jg5Var.s0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        jg5Var.b.requestLayout();
        if (max == 0 && !ne5Var.N && !ne5Var.e && !ne5Var.O) {
            ne5Var.k();
        }
        if (max > 0) {
            hf9 hf9Var = jg5Var.z1;
            if (hf9Var == null) {
                e R = LaunchActivity.R();
                hf9Var = null;
                if (R != null) {
                    hf9 hf9Var2 = new hf9(1, jg5Var.a, jg5Var.H0, jg5Var.getContext(), R);
                    jg5Var.z1 = hf9Var2;
                    hf9Var2.setDelegate(new of5(jg5Var));
                    jg5Var.b.addView(jg5Var.z1, o6f.e(-2, 52, 81));
                    jg5Var.z1.m(null, null, false);
                    jg5Var.v1.bringToFront();
                    jg5Var.u1.bringToFront();
                    hf9Var = jg5Var.z1;
                }
            }
            jg5Var.z1 = hf9Var;
        }
        ne5Var.L(f2.d, false);
        jg5Var.s3.j(bhdVar);
        return bhd.b;
    }

    @Override
    public final boolean e(int i, View view) {
        byte b = this.a;
        jg5 jg5Var = this.b;
        switch (b) {
            case 0:
                if (jg5Var.w1(view)) {
                    try {
                        jg5Var.F1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof qg5) {
                    return jg5Var.w1(view);
                }
                if (!(view instanceof xi5)) {
                    return false;
                }
                jg5Var.A1();
                fd9 fd9Var = ((xi5) view).f;
                if (!fd9Var.isEnabled()) {
                    return false;
                }
                fd9Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void k(int i) {
        this.b.D1.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        jg5 jg5Var;
        mf5 mf5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (mf5Var = (jg5Var = this.b).Q4) != null && mf5Var.isShowing()) {
            jg5Var.Q4.dismiss();
        }
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        cj9 N;
        jg5 jg5Var = this.b;
        zd5 zd5Var = jg5Var.a4;
        de5 de5Var = jg5Var.P3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) jg5Var.P2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (!de5Var.b) {
                    if (jg5Var.h2) {
                        arrayList = jg5Var.t2;
                    } else {
                        arrayList = jg5Var.P2.g;
                    }
                    int indexOf = arrayList.indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (N = jg5Var.F1.N(indexOf + jg5Var.E1.d)) != null) {
                        View view = N.a;
                        if (view instanceof xi5) {
                            ((xi5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == jg5Var.I4 && !jg5Var.Z3) {
                                jg5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < zd5Var.getChildCount(); i2++) {
                        og5 og5Var = (og5) zd5Var.getChildAt(i2);
                        if (fc7.F1(og5Var.getParticipant().peer) == fc7.F1(groupCallParticipant.peer)) {
                            og5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                de5Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}
