package defpackage;

import android.animation.ValueAnimator;
import android.content.ClipboardManager;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.utils.twidget.z;
public final class xkc implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public xkc(int i, glc[] glcVarArr) {
        this.a = (byte) 0;
        this.b = i;
        this.c = glcVarArr;
    }

    @Override
    public final void run() {
        pwc pwcVar;
        CharSequence text;
        byte b = this.a;
        int i = -1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                Utilities.u(i2 + 1, (glc[]) obj);
                return;
            case 1:
                ((lrc) obj).w.C0(i2);
                return;
            case 2:
                etc etcVar = (etc) obj;
                etcVar.G.setSignalBarCount(i2);
                ovc ovcVar = etcVar.w;
                if (i2 <= 1) {
                    if (ovcVar.W != 3) {
                        ovcVar.W = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(ovcVar.I, 255);
                        ovcVar.P = ofInt;
                        ofInt.addUpdateListener(new lvc(ovcVar, (byte) 2));
                        ovcVar.P.setDuration(500L);
                        ovcVar.P.start();
                    }
                    etcVar.G.c(true);
                    return;
                }
                if (ovcVar.W != 2) {
                    ovcVar.W = 2;
                    ovcVar.c();
                    ValueAnimator valueAnimator = ovcVar.P;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        ovcVar.P.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(ovcVar.I, 0);
                    ovcVar.P = ofInt2;
                    ofInt2.addUpdateListener(new lvc(ovcVar, (byte) 0));
                    ovcVar.P.setDuration(500L);
                    ovcVar.P.start();
                }
                etcVar.G.c(false);
                return;
            case 3:
                pwc pwcVar2 = (pwc) obj;
                mwc mwcVar = pwcVar2.a;
                if (pwcVar2.s0) {
                    if (i2 == 0) {
                        String trim = mwcVar.n.trim();
                        if (!trim.isEmpty()) {
                            mf4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = mwcVar.b;
                            mwcVar.k("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i3 = ChatActivityEnterView.W7;
                            chatActivityEnterView.K2(trim, null);
                            return;
                        }
                        return;
                    } else if (i2 == 1) {
                        String trim2 = mwcVar.n.trim();
                        if (!trim2.isEmpty()) {
                            mf4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = mwcVar.b;
                            mwcVar.k("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            int i4 = ChatActivityEnterView.W7;
                            chatActivityEnterView2.K2(trim2, new xw1(chatActivityEnterView2, (byte) 21));
                            return;
                        }
                        return;
                    } else if (i2 == 3) {
                        if (mwcVar.c == 3 && mwcVar.h != null && mwcVar.H != null) {
                            mf4.b("VoiceLive: review: back to the text before the style");
                            mwcVar.n = mwcVar.H;
                            mwcVar.H = null;
                            mwcVar.h.setStyleIcon(null);
                            mwcVar.h.setStyleLabel(null);
                            mwcVar.h.r(mwcVar.n);
                            return;
                        }
                        return;
                    } else if (i2 == 4) {
                        if (mwcVar.h != null && mwcVar.c == 2) {
                            String[] P = DictationAsr.P();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(kh6.M0(2131744926, null));
                            boolean A = DictationAsr.A();
                            if (A) {
                                i = 0;
                            }
                            int i5 = i;
                            for (int i6 = 0; i6 < P.length; i6++) {
                                arrayList.add(lp3.t(P[i6]));
                                if (!A && i5 < 0 && DictationAsr.E(P[i6])) {
                                    i5 = i6 + 1;
                                }
                            }
                            hwc hwcVar = new hwc(mwcVar, P, (byte) 1);
                            c cVar3 = mwcVar.b;
                            pwc pwcVar3 = mwcVar.h;
                            ArrayList w = mwc.w(P, A, hwcVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.E3 != null) {
                                RectF rectF = new RectF();
                                rectF.set(pwcVar3.T);
                                if (!rectF.isEmpty()) {
                                    nwc nwcVar = new nwc(pwcVar3, pwcVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF.left + pwcVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF.top + pwcVar3.getTop());
                                    nwcVar.setAlpha(0.0f);
                                    chatActivityEnterView3.b2.addView(nwcVar, layoutParams);
                                    nwcVar.post(new ou(cVar3, nwcVar, new xu9(pwcVar3, (byte) 14), arrayList, w, i5, hwcVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i2 == 5) {
                        c cVar4 = mwcVar.b;
                        if (mwcVar.c == 2) {
                            cVar4.e();
                            kw1 kw1Var = cVar4.a.E3;
                            if (kw1Var != null) {
                                kw1Var.presentFragment(new fxa());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF2 = pwcVar2.i1;
                        float f = rectF2.left;
                        float f2 = rectF2.top;
                        float f3 = pwcVar2.m1;
                        new RectF(f, f2 + f3, rectF2.right, rectF2.bottom + f3);
                        if (!mwcVar.n.trim().isEmpty() && (pwcVar = mwcVar.h) != null) {
                            c cVar5 = mwcVar.b;
                            fwc fwcVar = new fwc(mwcVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.E3 != null) {
                                RectF rectF3 = new RectF();
                                pwcVar.l(rectF3);
                                nwc nwcVar2 = new nwc(pwcVar, pwcVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF3.left + pwcVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF3.top + pwcVar.getTop());
                                nwcVar2.setAlpha(0.0f);
                                chatActivityEnterView4.b2.addView(nwcVar2, layoutParams2);
                                nwcVar2.post(new ig7(cVar5, nwcVar2, new fid(pwcVar, (byte) 19), fwcVar, pwcVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4:
                qzc qzcVar = (qzc) obj;
                bm.f3(new u1c(qzcVar, i2, qzc.k(qzcVar.R, i2), (byte) 5));
                return;
            case 5:
                v0d v0dVar = (v0d) obj;
                if (v0dVar.r && !v0dVar.y && i2 == v0dVar.l0) {
                    v0dVar.postDelayed(v0dVar.m0, 500L);
                    return;
                }
                return;
            case 6:
                w1d w1dVar = (w1d) obj;
                ArrayList arrayList2 = w1dVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) w1dVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i7 = 0; i2 < arrayList2.size() && i7 < split.length; i7++) {
                            ((d4d) arrayList2.get(i2)).setText(split[i7]);
                            i2++;
                        }
                        w1dVar.d0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 7:
                i3d i3dVar = (i3d) obj;
                if (!i3dVar.r && i2 == i3dVar.K) {
                    i3dVar.M = false;
                    i3dVar.a.h3.O(true);
                    return;
                }
                return;
            case 8:
                p7d p7dVar = (p7d) obj;
                doc docVar = p7dVar.a;
                if (i2 == -1) {
                    if (docVar.c0()) {
                        docVar.f0();
                        p7dVar.n();
                    }
                    p7dVar.K = false;
                    return;
                } else if (i2 == 1) {
                    if (p7dVar.L) {
                        p7dVar.L = false;
                        docVar.g0();
                        return;
                    }
                    return;
                } else if (i2 != -3 && i2 == -2 && docVar.c0()) {
                    p7dVar.L = true;
                    docVar.f0();
                    p7dVar.n();
                    return;
                } else {
                    return;
                }
            default:
                try {
                    ((z) obj).h(i2);
                    return;
                } catch (Exception unused2) {
                    return;
                }
        }
    }

    public xkc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
