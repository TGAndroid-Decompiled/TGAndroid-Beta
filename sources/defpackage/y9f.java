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
public final class y9f implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;

    public y9f(int i, yjf[] yjfVarArr) {
        this.a = (byte) 3;
        this.b = i;
        this.c = yjfVarArr;
    }

    @Override
    public final void run() {
        ywf ywfVar;
        CharSequence text;
        byte b = this.a;
        int i = -1;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                paf pafVar = (paf) obj;
                if (i2 == pafVar.R1) {
                    if (pafVar.N1) {
                        pafVar.dismiss();
                        return;
                    }
                    iaf iafVar = pafVar.v1.f;
                    String str = pafVar.u1;
                    pafVar.t1 = str;
                    iafVar.setText(paf.H0(str, null, null));
                    return;
                }
                return;
            case 1:
                zaf zafVar = (zaf) obj;
                zafVar.V0();
                zafVar.a2 = i2;
                paf.P0(zafVar.Z1);
                zafVar.W0();
                return;
            case 2:
                hcf hcfVar = (hcf) obj;
                za zaVar = hcfVar.a;
                if (zaVar != null) {
                    zaVar.k1(new qi(hcfVar, i2, (byte) 24));
                    return;
                }
                return;
            case 3:
                Utilities.v(i2 + 1, (yjf[]) obj);
                return;
            case 4:
                ((trf) obj).w.E0(i2);
                return;
            case 5:
                mtf mtfVar = (mtf) obj;
                mtfVar.J.setSignalBarCount(i2);
                wvf wvfVar = mtfVar.w;
                if (i2 <= 1) {
                    if (wvfVar.c0 != 3) {
                        wvfVar.c0 = 3;
                        ValueAnimator ofInt = ValueAnimator.ofInt(wvfVar.L, 255);
                        wvfVar.S = ofInt;
                        ofInt.addUpdateListener(new uvf(wvfVar, (byte) 2));
                        wvfVar.S.setDuration(500L);
                        wvfVar.S.start();
                    }
                    mtfVar.J.c(true);
                    return;
                }
                if (wvfVar.c0 != 2) {
                    wvfVar.c0 = 2;
                    wvfVar.c();
                    ValueAnimator valueAnimator = wvfVar.S;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllUpdateListeners();
                        wvfVar.S.cancel();
                    }
                    ValueAnimator ofInt2 = ValueAnimator.ofInt(wvfVar.L, 0);
                    wvfVar.S = ofInt2;
                    ofInt2.addUpdateListener(new uvf(wvfVar, (byte) 0));
                    wvfVar.S.setDuration(500L);
                    wvfVar.S.start();
                }
                mtfVar.J.c(false);
                return;
            case 6:
                ywf ywfVar2 = (ywf) obj;
                vwf vwfVar = ywfVar2.a;
                if (ywfVar2.v0) {
                    if (i2 == 0) {
                        String trim = vwfVar.n.trim();
                        if (!trim.isEmpty()) {
                            qe4.b("VoiceLive: Edit: " + trim.length() + " chars → field");
                            c cVar = vwfVar.b;
                            vwfVar.j("edit", true);
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            chatActivityEnterView.r3(trim, null);
                            return;
                        }
                        return;
                    } else if (i2 == 1) {
                        String trim2 = vwfVar.n.trim();
                        if (!trim2.isEmpty()) {
                            qe4.b("VoiceLive: Send: " + trim2.length() + " chars as text");
                            c cVar2 = vwfVar.b;
                            vwfVar.j("send", true);
                            ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                            float f2 = ChatActivityEnterView.s9;
                            chatActivityEnterView2.r3(trim2, new jv1(chatActivityEnterView2, (byte) 24));
                            return;
                        }
                        return;
                    } else if (i2 == 3) {
                        if (vwfVar.c == 3 && vwfVar.h != null && vwfVar.N != null) {
                            qe4.b("VoiceLive: review: back to the text before the style");
                            vwfVar.n = vwfVar.N;
                            vwfVar.N = null;
                            vwfVar.h.setStyleIcon(null);
                            vwfVar.h.setStyleLabel(null);
                            vwfVar.h.r(vwfVar.n);
                            return;
                        }
                        return;
                    } else if (i2 == 4) {
                        if (vwfVar.h != null && vwfVar.c == 2) {
                            String[] c0 = DictationAsr.c0();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(rf6.M0(2131744754, null));
                            boolean M = DictationAsr.M();
                            if (M) {
                                i = 0;
                            }
                            int i3 = i;
                            for (int i4 = 0; i4 < c0.length; i4++) {
                                arrayList.add(xo3.u(c0[i4]));
                                if (!M && i3 < 0 && DictationAsr.Q(c0[i4])) {
                                    i3 = i4 + 1;
                                }
                            }
                            owf owfVar = new owf(vwfVar, c0, (byte) 1);
                            c cVar3 = vwfVar.b;
                            ywf ywfVar3 = vwfVar.h;
                            ArrayList z = vwf.z(c0, M, owfVar);
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            if (chatActivityEnterView3.H3 != null) {
                                RectF rectF = new RectF();
                                rectF.set(ywfVar3.W);
                                if (!rectF.isEmpty()) {
                                    wwf wwfVar = new wwf(ywfVar3, ywfVar3.getContext(), (byte) 0);
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) rectF.width(), (int) rectF.height());
                                    layoutParams.gravity = 51;
                                    layoutParams.leftMargin = (int) (rectF.left + ywfVar3.getLeft());
                                    layoutParams.topMargin = (int) (rectF.top + ywfVar3.getTop());
                                    wwfVar.setAlpha(0.0f);
                                    chatActivityEnterView3.e2.addView(wwfVar, layoutParams);
                                    wwfVar.post(new cv(cVar3, wwfVar, new dig(ywfVar3), arrayList, z, i3, owfVar));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (i2 == 5) {
                        c cVar4 = vwfVar.b;
                        if (vwfVar.c == 2) {
                            cVar4.e();
                            wu1 wu1Var = cVar4.a.H3;
                            if (wu1Var != null) {
                                wu1Var.presentFragment(new asa());
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        RectF rectF2 = ywfVar2.l1;
                        float f3 = rectF2.left;
                        float f4 = rectF2.top;
                        float f5 = ywfVar2.p1;
                        new RectF(f3, f4 + f5, rectF2.right, rectF2.bottom + f5);
                        if (!vwfVar.n.trim().isEmpty() && (ywfVar = vwfVar.h) != null) {
                            c cVar5 = vwfVar.b;
                            nwf nwfVar = new nwf(vwfVar, (byte) 1);
                            ChatActivityEnterView chatActivityEnterView4 = cVar5.a;
                            if (chatActivityEnterView4.H3 != null) {
                                RectF rectF3 = new RectF();
                                ywfVar.l(rectF3);
                                wwf wwfVar2 = new wwf(ywfVar, ywfVar.getContext(), (byte) 1);
                                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) rectF3.width(), (int) rectF3.height());
                                layoutParams2.gravity = 51;
                                layoutParams2.leftMargin = (int) (rectF3.left + ywfVar.getLeft());
                                layoutParams2.topMargin = (int) (rectF3.top + ywfVar.getTop());
                                wwfVar2.setAlpha(0.0f);
                                chatActivityEnterView4.e2.addView(wwfVar2, layoutParams2);
                                wwfVar2.post(new vd7(cVar5, wwfVar2, new tm6(ywfVar, (byte) 16), nwfVar, ywfVar, (byte) 21));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            case 7:
                yzf yzfVar = (yzf) obj;
                pm.h3(new i0f(yzfVar, i2, yzf.k(yzfVar.R, i2), (byte) 8));
                return;
            case 8:
                b1g b1gVar = (b1g) obj;
                if (b1gVar.r && !b1gVar.y && i2 == b1gVar.o0) {
                    b1gVar.postDelayed(b1gVar.p0, 500L);
                    return;
                }
                return;
            case 9:
                c2g c2gVar = (c2g) obj;
                ArrayList arrayList2 = c2gVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) c2gVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i5 = 0; i2 < arrayList2.size() && i5 < split.length; i5++) {
                            ((d4g) arrayList2.get(i2)).setText(split[i5]);
                            i2++;
                        }
                        c2gVar.k0();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 10:
                m3g m3gVar = (m3g) obj;
                if (!m3gVar.r && i2 == m3gVar.N) {
                    m3gVar.P = false;
                    m3gVar.a.j3.O(true);
                    return;
                }
                return;
            case 11:
                n7g n7gVar = (n7g) obj;
                bof bofVar = n7gVar.a;
                if (i2 == -1) {
                    if (bofVar.c0()) {
                        bofVar.f0();
                        n7gVar.n();
                    }
                    n7gVar.N = false;
                    return;
                } else if (i2 == 1) {
                    if (n7gVar.O) {
                        n7gVar.O = false;
                        bofVar.g0();
                        return;
                    }
                    return;
                } else if (i2 != -3 && i2 == -2 && bofVar.c0()) {
                    n7gVar.O = true;
                    bofVar.f0();
                    n7gVar.n();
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

    public y9f(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
