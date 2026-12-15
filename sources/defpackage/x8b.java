package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.tl.TL_stories;
public final class x8b implements Runnable {
    public final byte a;
    public final Object b;

    public x8b(sz3 sz3Var, int i) {
        this.a = (byte) 4;
        this.b = sz3Var;
    }

    @Override
    public final void run() {
        int i;
        ny3[] ny3VarArr;
        bn[] bnVarArr;
        String[] G0;
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                v11.u(((y8b) obj).getContext(), hi6.M0(2131744526, null));
                return;
            case 1:
                v11.u(((z8b) obj).getContext(), hi6.M0(2131744526, null));
                return;
            case 2:
                sbb sbbVar = (sbb) obj;
                sbbVar.n0.a(sbbVar.k0.f0, sbbVar.l0.isAttachedToWindow());
                return;
            case 3:
                bcb bcbVar = (bcb) obj;
                if (bcbVar.isShowing()) {
                    bcbVar.z0(true);
                    return;
                }
                return;
            case 4:
                ((sz3) obj).p0(0);
                return;
            case 5:
                mcb mcbVar = (mcb) obj;
                if (!mcbVar.x) {
                    mcbVar.E = 0.0f;
                    return;
                }
                return;
            case 6:
                py6.d0(dlc.t0).d(2, null, ((gdb) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                return;
            case 7:
                ((afb) obj).b();
                return;
            case 8:
                zt3 zt3Var = (zt3) obj;
                zt3Var.c(zt3Var.b);
                zt3Var.c = false;
                return;
            case 9:
                ((jjb) obj).run();
                return;
            case 10:
                mn9 mn9Var = (mn9) obj;
                mn9Var.c();
                mn9Var.a(true);
                return;
            case 11:
                ((gfb) obj).a(null);
                return;
            case 12:
                ((ngb) obj).K();
                return;
            case 13:
                ugb ugbVar = (ugb) obj;
                ArrayList arrayList3 = ugbVar.c;
                if (arrayList3 != null) {
                    ugbVar.a.a1 = arrayList3;
                }
                ef8 ef8Var = ugbVar.a;
                long j = ugbVar.b;
                if (ef8Var.c1 != j || ef8Var.a1 != null) {
                    ef8Var.c1 = j;
                    ef8Var.b1();
                    ef8Var.Z0();
                    ef8Var.W0(true);
                    TL_stories.PeerStories peerStories = ef8Var.k0.Q0;
                    bgb bgbVar = ef8Var.t1;
                    if (peerStories != null) {
                        bgbVar.U(peerStories, true);
                        return;
                    }
                    TL_stories.PeerStories x = bgbVar.x(j);
                    if (x == null) {
                        x = bgbVar.y(j);
                        z = true;
                    }
                    bgbVar.U(x, z);
                    return;
                }
                return;
            case 14:
                ((cd6) obj).e(true);
                return;
            case 15:
                ((vhb) obj).requestLayout();
                return;
            case 16:
                vib vibVar = (vib) obj;
                um5 um5Var = vibVar.c;
                if (um5Var != null) {
                    um5Var.f(true);
                    vibVar.c = null;
                }
                vibVar.b(false);
                return;
            case 17:
                tib tibVar = (tib) obj;
                if (tibVar.w) {
                    tibVar.F = true;
                    tibVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    tibVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    tibVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    tibVar.invalidate();
                    return;
                }
                return;
            case 18:
                o61 o61Var = (o61) obj;
                if (o61Var != null) {
                    o61Var.setLoading(false);
                    return;
                }
                return;
            case 19:
                ((vjb) ((yba) obj).n).fullScroll(130);
                return;
            case 20:
                tlb tlbVar = (tlb) obj;
                tlbVar.V.onTouchEvent(bm.S());
                tlbVar.U.y(bm.S());
                return;
            case 21:
                ulb ulbVar = (ulb) ((hy4) obj).o0;
                ulbVar.u(true);
                ulbVar.B0.setCameraThumb(ulbVar.z());
                return;
            case 22:
                zkb zkbVar = (zkb) obj;
                ulb ulbVar2 = zkbVar.c0;
                if (!ulbVar2.R1 && !ulbVar2.Q1 && ulbVar2.C0 != null && ulbVar2.g0 == 0 && ulbVar2.n1 != null) {
                    if (zkbVar.isFrontface()) {
                        i = 2131744270;
                    } else {
                        i = 2131744269;
                    }
                    String M0 = hi6.M0(i, null);
                    um5 um5Var2 = ulbVar2.n1;
                    um5Var2.h = um5.a(M0, um5Var2.getTextPaint());
                    ulbVar2.n1.u(M0);
                    ulbVar2.n1.w();
                    lj7.e1().edit().putInt("storysvddualhint", lj7.e1().getInt("storysvddualhint", 0) + 1).apply();
                    return;
                }
                return;
            case 23:
                ((mf0) obj).setVisibility(8);
                return;
            case 24:
                nmb nmbVar = ((wlb) obj).b;
                try {
                    bmb bmbVar = nmbVar.s;
                    if (bmbVar != null) {
                        if (nmbVar.b) {
                            bm.E2(bmbVar);
                        } else {
                            nmbVar.n.removeView(bmbVar);
                        }
                        nmbVar.s = null;
                        nmbVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 25:
                ((bmb) obj).j0.O(true);
                return;
            case 26:
                bpb bpbVar = (bpb) obj;
                int i2 = bpbVar.a;
                bpbVar.I = null;
                zob zobVar = bpbVar.c;
                if (zobVar != null && zobVar.getEditField() != null && bpbVar.c.getFieldText() != null) {
                    if (bpbVar.c.a()) {
                        bpbVar.s = false;
                        iib iibVar = bpbVar.d;
                        if (iibVar != null) {
                            iibVar.invalidate();
                            return;
                        }
                        return;
                    }
                    int selectionStart = bpbVar.c.getEditField().getSelectionStart();
                    int selectionEnd = bpbVar.c.getEditField().getSelectionEnd();
                    if (selectionStart != selectionEnd) {
                        bpbVar.s = false;
                        iib iibVar2 = bpbVar.d;
                        if (iibVar2 != null) {
                            iibVar2.invalidate();
                            return;
                        }
                        return;
                    }
                    CharSequence fieldText = bpbVar.c.getFieldText();
                    boolean z2 = fieldText instanceof Spanned;
                    if (z2) {
                        ny3VarArr = (ny3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, ny3.class);
                    } else {
                        ny3VarArr = null;
                    }
                    if (ny3VarArr != null && ny3VarArr.length > 0 && goa.E && dlc.h(i2).p()) {
                        ny3 ny3Var = ny3VarArr[ny3VarArr.length - 1];
                        if (ny3Var != null) {
                            Spanned spanned = (Spanned) fieldText;
                            int spanStart = spanned.getSpanStart(ny3Var);
                            int spanEnd = spanned.getSpanEnd(ny3Var);
                            if (selectionStart == spanEnd) {
                                String substring = fieldText.toString().substring(spanStart, spanEnd);
                                bpbVar.s = true;
                                bpbVar.b();
                                bpbVar.W = ny3Var;
                                bpbVar.c0 = null;
                                bpbVar.b0 = null;
                                String str = bpbVar.K;
                                if (str != null && bpbVar.J == 2 && str.equals(substring) && !bpbVar.y && (arrayList2 = bpbVar.x) != null && !arrayList2.isEmpty()) {
                                    bpbVar.w = false;
                                    bpbVar.b();
                                    iib iibVar3 = bpbVar.d;
                                    if (iibVar3 != null) {
                                        iibVar3.setVisibility(0);
                                        bpbVar.d.invalidate();
                                    }
                                } else {
                                    int i3 = bpbVar.L + 1;
                                    bpbVar.L = i3;
                                    Runnable runnable = bpbVar.N;
                                    if (runnable != null) {
                                        bm.r(runnable);
                                    }
                                    bpbVar.N = new iy8(bpbVar, substring, i3, (byte) 26);
                                    ArrayList arrayList4 = bpbVar.x;
                                    if (arrayList4 != null && !arrayList4.isEmpty()) {
                                        bpbVar.N.run();
                                    } else {
                                        bm.g3(bpbVar.N, 600L);
                                    }
                                }
                                iib iibVar4 = bpbVar.d;
                                if (iibVar4 != null) {
                                    iibVar4.invalidate();
                                    return;
                                }
                                return;
                            }
                        }
                    } else {
                        if (z2) {
                            bnVarArr = (bn[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd), selectionEnd, bn.class);
                        } else {
                            bnVarArr = null;
                        }
                        if ((bnVarArr == null || bnVarArr.length == 0) && selectionEnd < 52) {
                            bpbVar.s = true;
                            bpbVar.b();
                            bpbVar.W = null;
                            String substring2 = fieldText.toString().substring(0, selectionEnd);
                            String str2 = bpbVar.K;
                            if (str2 != null && bpbVar.J == 1 && str2.equals(substring2) && !bpbVar.y && (arrayList = bpbVar.x) != null && !arrayList.isEmpty()) {
                                bpbVar.w = false;
                                bpbVar.b();
                                bpbVar.d.setVisibility(0);
                                bpbVar.a0 = bm.M(10.0f);
                                bpbVar.d.invalidate();
                            } else {
                                int i4 = bpbVar.L + 1;
                                bpbVar.L = i4;
                                long currentTimeMillis = System.currentTimeMillis();
                                if (bpbVar.M != null && Math.abs(currentTimeMillis - bpbVar.O) <= 360) {
                                    bpbVar.O = currentTimeMillis;
                                    G0 = bpbVar.M;
                                } else {
                                    bpbVar.O = currentTimeMillis;
                                    G0 = bm.G0();
                                }
                                String[] strArr = G0;
                                String[] strArr2 = bpbVar.M;
                                if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                    py6.d0(i2).O(strArr, false);
                                }
                                bpbVar.M = strArr;
                                Runnable runnable2 = bpbVar.N;
                                if (runnable2 != null) {
                                    bm.r(runnable2);
                                    bpbVar.N = null;
                                }
                                bpbVar.N = new pla(bpbVar, strArr, substring2, i4, (byte) 10);
                                ArrayList arrayList5 = bpbVar.x;
                                if (arrayList5 != null && !arrayList5.isEmpty()) {
                                    bpbVar.N.run();
                                } else {
                                    bm.g3(bpbVar.N, 600L);
                                }
                            }
                            iib iibVar5 = bpbVar.d;
                            if (iibVar5 != null) {
                                iibVar5.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                    Runnable runnable3 = bpbVar.N;
                    if (runnable3 != null) {
                        bm.r(runnable3);
                        bpbVar.N = null;
                    }
                    bpbVar.s = false;
                    iib iibVar6 = bpbVar.d;
                    if (iibVar6 != null) {
                        iibVar6.invalidate();
                        return;
                    }
                    return;
                }
                bpbVar.s = false;
                bpbVar.w = true;
                iib iibVar7 = bpbVar.d;
                if (iibVar7 != null) {
                    iibVar7.invalidate();
                    return;
                }
                return;
            case 27:
                mqb mqbVar = (mqb) obj;
                mqbVar.L = null;
                mqbVar.b();
                return;
            case 28:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) obj);
                return;
            default:
                urb urbVar = (urb) obj;
                hua huaVar = urbVar.V;
                if (huaVar != null && urbVar.b0 != -1) {
                    huaVar.a();
                    return;
                }
                return;
        }
    }

    public x8b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
