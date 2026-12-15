package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.tl.TL_stories;
public final class y8b implements Runnable {
    public final byte a;
    public final Object b;

    public y8b(tz3 tz3Var, int i) {
        this.a = (byte) 4;
        this.b = tz3Var;
    }

    @Override
    public final void run() {
        int i;
        oy3[] oy3VarArr;
        bn[] bnVarArr;
        String[] G0;
        ArrayList arrayList;
        ArrayList arrayList2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                v11.u(((z8b) obj).getContext(), ii6.M0(2131744526, null));
                return;
            case 1:
                v11.u(((a9b) obj).getContext(), ii6.M0(2131744526, null));
                return;
            case 2:
                tbb tbbVar = (tbb) obj;
                tbbVar.n0.a(tbbVar.k0.f0, tbbVar.l0.isAttachedToWindow());
                return;
            case 3:
                ccb ccbVar = (ccb) obj;
                if (ccbVar.isShowing()) {
                    ccbVar.z0(true);
                    return;
                }
                return;
            case 4:
                ((tz3) obj).p0(0);
                return;
            case 5:
                ncb ncbVar = (ncb) obj;
                if (!ncbVar.x) {
                    ncbVar.E = 0.0f;
                    return;
                }
                return;
            case 6:
                qy6.d0(glc.t0).d(2, null, ((hdb) obj).f.document, (int) (System.currentTimeMillis() / 1000), false);
                return;
            case 7:
                ((bfb) obj).b();
                return;
            case 8:
                au3 au3Var = (au3) obj;
                au3Var.c(au3Var.b);
                au3Var.c = false;
                return;
            case 9:
                ((mjb) obj).run();
                return;
            case 10:
                nn9 nn9Var = (nn9) obj;
                nn9Var.c();
                nn9Var.a(true);
                return;
            case 11:
                ((hfb) obj).a(null);
                return;
            case 12:
                ((ogb) obj).K();
                return;
            case 13:
                vgb vgbVar = (vgb) obj;
                ArrayList arrayList3 = vgbVar.c;
                if (arrayList3 != null) {
                    vgbVar.a.a1 = arrayList3;
                }
                ff8 ff8Var = vgbVar.a;
                long j = vgbVar.b;
                if (ff8Var.c1 != j || ff8Var.a1 != null) {
                    ff8Var.c1 = j;
                    ff8Var.b1();
                    ff8Var.Z0();
                    ff8Var.W0(true);
                    TL_stories.PeerStories peerStories = ff8Var.k0.Q0;
                    cgb cgbVar = ff8Var.t1;
                    if (peerStories != null) {
                        cgbVar.U(peerStories, true);
                        return;
                    }
                    TL_stories.PeerStories x = cgbVar.x(j);
                    if (x == null) {
                        x = cgbVar.y(j);
                        z = true;
                    }
                    cgbVar.U(x, z);
                    return;
                }
                return;
            case 14:
                ((dd6) obj).e(true);
                return;
            case 15:
                ((yhb) obj).requestLayout();
                return;
            case 16:
                yib yibVar = (yib) obj;
                vm5 vm5Var = yibVar.c;
                if (vm5Var != null) {
                    vm5Var.f(true);
                    yibVar.c = null;
                }
                yibVar.b(false);
                return;
            case 17:
                wib wibVar = (wib) obj;
                if (wibVar.w) {
                    wibVar.F = true;
                    wibVar.G = System.currentTimeMillis();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    wibVar.e = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 771751935, 771751935, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    wibVar.f = new LinearGradient(0.0f, 0.0f, 40.0f, 0.0f, new int[]{16777215, 553648127, 553648127, 16777215}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, tileMode);
                    wibVar.invalidate();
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
                ((yjb) ((zba) obj).n).fullScroll(130);
                return;
            case 20:
                wlb wlbVar = (wlb) obj;
                wlbVar.V.onTouchEvent(bm.S());
                wlbVar.U.y(bm.S());
                return;
            case 21:
                xlb xlbVar = (xlb) ((iy4) obj).o0;
                xlbVar.u(true);
                xlbVar.B0.setCameraThumb(xlbVar.z());
                return;
            case 22:
                clb clbVar = (clb) obj;
                xlb xlbVar2 = clbVar.c0;
                if (!xlbVar2.R1 && !xlbVar2.Q1 && xlbVar2.C0 != null && xlbVar2.g0 == 0 && xlbVar2.n1 != null) {
                    if (clbVar.isFrontface()) {
                        i = 2131744270;
                    } else {
                        i = 2131744269;
                    }
                    String M0 = ii6.M0(i, null);
                    vm5 vm5Var2 = xlbVar2.n1;
                    vm5Var2.h = vm5.a(M0, vm5Var2.getTextPaint());
                    xlbVar2.n1.u(M0);
                    xlbVar2.n1.w();
                    mj7.e1().edit().putInt("storysvddualhint", mj7.e1().getInt("storysvddualhint", 0) + 1).apply();
                    return;
                }
                return;
            case 23:
                ((mf0) obj).setVisibility(8);
                return;
            case 24:
                qmb qmbVar = ((zlb) obj).b;
                try {
                    emb embVar = qmbVar.s;
                    if (embVar != null) {
                        if (qmbVar.b) {
                            bm.E2(embVar);
                        } else {
                            qmbVar.n.removeView(embVar);
                        }
                        qmbVar.s = null;
                        qmbVar.q();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 25:
                ((emb) obj).j0.O(true);
                return;
            case 26:
                fpb fpbVar = (fpb) obj;
                int i2 = fpbVar.a;
                fpbVar.I = null;
                dpb dpbVar = fpbVar.c;
                if (dpbVar != null && dpbVar.getEditField() != null && fpbVar.c.getFieldText() != null) {
                    if (fpbVar.c.a()) {
                        fpbVar.s = false;
                        lib libVar = fpbVar.d;
                        if (libVar != null) {
                            libVar.invalidate();
                            return;
                        }
                        return;
                    }
                    int selectionStart = fpbVar.c.getEditField().getSelectionStart();
                    int selectionEnd = fpbVar.c.getEditField().getSelectionEnd();
                    if (selectionStart != selectionEnd) {
                        fpbVar.s = false;
                        lib libVar2 = fpbVar.d;
                        if (libVar2 != null) {
                            libVar2.invalidate();
                            return;
                        }
                        return;
                    }
                    CharSequence fieldText = fpbVar.c.getFieldText();
                    boolean z2 = fieldText instanceof Spanned;
                    if (z2) {
                        oy3VarArr = (oy3[]) ((Spanned) fieldText).getSpans(Math.max(0, selectionEnd - 24), selectionEnd, oy3.class);
                    } else {
                        oy3VarArr = null;
                    }
                    if (oy3VarArr != null && oy3VarArr.length > 0 && hoa.E && glc.h(i2).p()) {
                        oy3 oy3Var = oy3VarArr[oy3VarArr.length - 1];
                        if (oy3Var != null) {
                            Spanned spanned = (Spanned) fieldText;
                            int spanStart = spanned.getSpanStart(oy3Var);
                            int spanEnd = spanned.getSpanEnd(oy3Var);
                            if (selectionStart == spanEnd) {
                                String substring = fieldText.toString().substring(spanStart, spanEnd);
                                fpbVar.s = true;
                                fpbVar.b();
                                fpbVar.W = oy3Var;
                                fpbVar.c0 = null;
                                fpbVar.b0 = null;
                                String str = fpbVar.K;
                                if (str != null && fpbVar.J == 2 && str.equals(substring) && !fpbVar.y && (arrayList2 = fpbVar.x) != null && !arrayList2.isEmpty()) {
                                    fpbVar.w = false;
                                    fpbVar.b();
                                    lib libVar3 = fpbVar.d;
                                    if (libVar3 != null) {
                                        libVar3.setVisibility(0);
                                        fpbVar.d.invalidate();
                                    }
                                } else {
                                    int i3 = fpbVar.L + 1;
                                    fpbVar.L = i3;
                                    Runnable runnable = fpbVar.N;
                                    if (runnable != null) {
                                        bm.r(runnable);
                                    }
                                    fpbVar.N = new jy8(fpbVar, substring, i3, (byte) 26);
                                    ArrayList arrayList4 = fpbVar.x;
                                    if (arrayList4 != null && !arrayList4.isEmpty()) {
                                        fpbVar.N.run();
                                    } else {
                                        bm.g3(fpbVar.N, 600L);
                                    }
                                }
                                lib libVar4 = fpbVar.d;
                                if (libVar4 != null) {
                                    libVar4.invalidate();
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
                            fpbVar.s = true;
                            fpbVar.b();
                            fpbVar.W = null;
                            String substring2 = fieldText.toString().substring(0, selectionEnd);
                            String str2 = fpbVar.K;
                            if (str2 != null && fpbVar.J == 1 && str2.equals(substring2) && !fpbVar.y && (arrayList = fpbVar.x) != null && !arrayList.isEmpty()) {
                                fpbVar.w = false;
                                fpbVar.b();
                                fpbVar.d.setVisibility(0);
                                fpbVar.a0 = bm.M(10.0f);
                                fpbVar.d.invalidate();
                            } else {
                                int i4 = fpbVar.L + 1;
                                fpbVar.L = i4;
                                long currentTimeMillis = System.currentTimeMillis();
                                if (fpbVar.M != null && Math.abs(currentTimeMillis - fpbVar.O) <= 360) {
                                    fpbVar.O = currentTimeMillis;
                                    G0 = fpbVar.M;
                                } else {
                                    fpbVar.O = currentTimeMillis;
                                    G0 = bm.G0();
                                }
                                String[] strArr = G0;
                                String[] strArr2 = fpbVar.M;
                                if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                                    qy6.d0(i2).O(strArr, false);
                                }
                                fpbVar.M = strArr;
                                Runnable runnable2 = fpbVar.N;
                                if (runnable2 != null) {
                                    bm.r(runnable2);
                                    fpbVar.N = null;
                                }
                                fpbVar.N = new qla(fpbVar, strArr, substring2, i4, (byte) 11);
                                ArrayList arrayList5 = fpbVar.x;
                                if (arrayList5 != null && !arrayList5.isEmpty()) {
                                    fpbVar.N.run();
                                } else {
                                    bm.g3(fpbVar.N, 600L);
                                }
                            }
                            lib libVar5 = fpbVar.d;
                            if (libVar5 != null) {
                                libVar5.invalidate();
                                return;
                            }
                            return;
                        }
                    }
                    Runnable runnable3 = fpbVar.N;
                    if (runnable3 != null) {
                        bm.r(runnable3);
                        fpbVar.N = null;
                    }
                    fpbVar.s = false;
                    lib libVar6 = fpbVar.d;
                    if (libVar6 != null) {
                        libVar6.invalidate();
                        return;
                    }
                    return;
                }
                fpbVar.s = false;
                fpbVar.w = true;
                lib libVar7 = fpbVar.d;
                if (libVar7 != null) {
                    libVar7.invalidate();
                    return;
                }
                return;
            case 27:
                qqb qqbVar = (qqb) obj;
                qqbVar.L = null;
                qqbVar.b();
                return;
            case 28:
                TLParseException.lambda$doThrowOrLog$0((TLParseException) obj);
                return;
            default:
                yrb yrbVar = (yrb) obj;
                iua iuaVar = yrbVar.V;
                if (iuaVar != null && yrbVar.b0 != -1) {
                    iuaVar.a();
                    return;
                }
                return;
        }
    }

    public y8b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
