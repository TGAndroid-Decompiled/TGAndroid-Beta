package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class y85 implements jb9, uv7, NativeInstance.AudioLevelsCallback, k8, m7 {
    public final byte a;
    public final jc5 b;

    public y85(jc5 jc5Var, byte b) {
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
                if (view instanceof rc5) {
                    return jc5Var.v1(view);
                }
                if (!(view instanceof af5)) {
                    return false;
                }
                jc5Var.z1();
                u69 u69Var = ((af5) view).f;
                if (!u69Var.isEnabled()) {
                    return false;
                }
                u69Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void m(int i) {
        this.b.D1.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        jc5 jc5Var;
        nb5 nb5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (nb5Var = (jc5Var = this.b).Q4) != null && nb5Var.isShowing()) {
            jc5Var.Q4.dismiss();
        }
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        int keyboardHeight;
        b8d b8dVar = e8dVar.a;
        lt5 f = b8dVar.f(647);
        lt5 f2 = b8dVar.f(8);
        jc5 jc5Var = this.b;
        pa5 pa5Var = jc5Var.w1;
        if (!pa5Var.N && !pa5Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = pa5Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = jc5Var.Q3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (pa5Var.getEmojiView() != null) {
            pa5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = jc5Var.b;
        int i = jc5Var.s0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        jc5Var.b.requestLayout();
        if (max == 0 && !pa5Var.N && !pa5Var.e && !pa5Var.O) {
            pa5Var.k();
        }
        if (max > 0) {
            y89 y89Var = jc5Var.z1;
            if (y89Var == null) {
                e Q = LaunchActivity.Q();
                y89Var = null;
                if (Q != null) {
                    y89 y89Var2 = new y89(1, jc5Var.a, jc5Var.H0, jc5Var.getContext(), Q);
                    jc5Var.z1 = y89Var2;
                    y89Var2.setDelegate(new pb5(jc5Var));
                    jc5Var.b.addView(jc5Var.z1, uxe.e(-2, 52, 81));
                    jc5Var.z1.m(null, null, false);
                    jc5Var.v1.bringToFront();
                    jc5Var.u1.bringToFront();
                    y89Var = jc5Var.z1;
                }
            }
            jc5Var.z1 = y89Var;
        }
        pa5Var.L(f2.d, false);
        jc5Var.s3.j(e8dVar);
        return e8d.b;
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        yc9 L;
        jc5 jc5Var = this.b;
        ba5 ba5Var = jc5Var.a4;
        fa5 fa5Var = jc5Var.P3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) jc5Var.P2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (!fa5Var.b) {
                    if (jc5Var.h2) {
                        arrayList = jc5Var.t2;
                    } else {
                        arrayList = jc5Var.P2.g;
                    }
                    int indexOf = arrayList.indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (L = jc5Var.F1.L(indexOf + jc5Var.E1.d)) != null) {
                        View view = L.a;
                        if (view instanceof af5) {
                            ((af5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == jc5Var.I4 && !jc5Var.Z3) {
                                jc5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < ba5Var.getChildCount(); i2++) {
                        pc5 pc5Var = (pc5) ba5Var.getChildAt(i2);
                        if (a87.B1(pc5Var.getParticipant().peer) == a87.B1(groupCallParticipant.peer)) {
                            pc5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                fa5Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}
