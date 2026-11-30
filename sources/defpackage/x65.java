package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class x65 implements b99, it7, NativeInstance.AudioLevelsCallback, k8, m7 {
    public final byte a;
    public final ha5 b;

    public x65(ha5 ha5Var, byte b) {
        this.a = b;
        this.b = ha5Var;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        int keyboardHeight;
        f5d f5dVar = i5dVar.a;
        lr5 f = f5dVar.f(647);
        lr5 f2 = f5dVar.f(8);
        ha5 ha5Var = this.b;
        n85 n85Var = ha5Var.A1;
        if (!n85Var.O && !n85Var.e) {
            keyboardHeight = 0;
        } else {
            keyboardHeight = n85Var.getKeyboardHeight();
        }
        int max = Math.max(f2.d, keyboardHeight);
        ViewGroup.LayoutParams layoutParams = ha5Var.U3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (n85Var.getEmojiView() != null) {
            n85Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = ha5Var.b;
        int i = ha5Var.u0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        ha5Var.b.requestLayout();
        if (max == 0 && !n85Var.O && !n85Var.e && !n85Var.P) {
            n85Var.j();
        }
        if (max > 0) {
            q69 q69Var = ha5Var.D1;
            if (q69Var == null) {
                e Q = LaunchActivity.Q();
                q69Var = null;
                if (Q != null) {
                    q69 q69Var2 = new q69(1, ha5Var.a, ha5Var.J0, ha5Var.getContext(), Q);
                    ha5Var.D1 = q69Var2;
                    q69Var2.setDelegate(new n95(ha5Var));
                    ha5Var.b.addView(ha5Var.D1, que.e(-2, 52, 81));
                    ha5Var.D1.m(null, null, false);
                    ha5Var.z1.bringToFront();
                    ha5Var.y1.bringToFront();
                    q69Var = ha5Var.D1;
                }
            }
            ha5Var.D1 = q69Var;
        }
        n85Var.K(f2.d, false);
        ha5Var.w3.j(i5dVar);
        return i5d.b;
    }

    @Override
    public final boolean e(int i, View view) {
        byte b = this.a;
        ha5 ha5Var = this.b;
        switch (b) {
            case 0:
                if (ha5Var.B1(view)) {
                    try {
                        ha5Var.J1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof oa5) {
                    return ha5Var.B1(view);
                }
                if (!(view instanceof xc5)) {
                    return false;
                }
                ha5Var.F1();
                m49 m49Var = ((xc5) view).f;
                if (!m49Var.isEnabled()) {
                    return false;
                }
                m49Var.callOnClick();
                return true;
        }
    }

    @Override
    public final void g(int i) {
        this.b.H1.getActionBarMenuOnItemClick().b(i);
    }

    @Override
    public final void o(KeyEvent keyEvent) {
        ha5 ha5Var;
        l95 l95Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (l95Var = (ha5Var = this.b).U4) != null && l95Var.isShowing()) {
            ha5Var.U4.dismiss();
        }
    }

    @Override
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        ArrayList arrayList;
        na9 L;
        ha5 ha5Var = this.b;
        z75 z75Var = ha5Var.e4;
        d85 d85Var = ha5Var.T3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ha5Var.T2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (!d85Var.b) {
                    if (ha5Var.l2) {
                        arrayList = ha5Var.x2;
                    } else {
                        arrayList = ha5Var.T2.g;
                    }
                    int indexOf = arrayList.indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (L = ha5Var.J1.L(indexOf + ha5Var.I1.d)) != null) {
                        View view = L.a;
                        if (view instanceof xc5) {
                            ((xc5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == ha5Var.M4 && !ha5Var.d4) {
                                ha5Var.b.invalidate();
                            }
                        }
                    }
                } else {
                    for (int i2 = 0; i2 < z75Var.getChildCount(); i2++) {
                        ma5 ma5Var = (ma5) z75Var.getChildAt(i2);
                        if (y57.B1(ma5Var.getParticipant().peer) == y57.B1(groupCallParticipant.peer)) {
                            ma5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                }
                d85Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}
