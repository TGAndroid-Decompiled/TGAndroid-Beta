package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class z64 implements View.OnClickListener {
    public final byte a;
    public final a74 b;

    public z64(a74 a74Var, byte b) {
        this.a = b;
        this.b = a74Var;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        Integer num;
        View view2;
        int U;
        int i;
        TLRPC.StickerSet stickerSet3;
        byte b = this.a;
        a74 a74Var = this.b;
        switch (b) {
            case 0:
                w64 w64Var = a74Var.x;
                if (w64Var != null && (stickerSet = w64Var.b) != null) {
                    i84 i84Var = a74Var.K;
                    if (!i84Var.y2) {
                        i84Var.y2 = true;
                        ArrayList arrayList = new ArrayList(1);
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        arrayList.add(tL_inputStickerSetID);
                        new d64(i84Var, i84Var.c2, i84Var.getContext(), i84Var.d2, arrayList, stickerSet).show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                d09 d09Var = a74Var.r;
                TextView textView = a74Var.n;
                TextView textView2 = a74Var.h;
                if (textView2 != null && textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView != null && textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else if (d09Var != null && d09Var.getVisibility() == 0 && d09Var.y.isEnabled()) {
                    d09Var.performClick();
                    return;
                } else {
                    return;
                }
            case 2:
                i84 i84Var2 = a74Var.K;
                ArrayList arrayList2 = i84Var2.t1;
                w64 w64Var2 = a74Var.x;
                if (w64Var2 != null && (stickerSet2 = w64Var2.b) != null) {
                    w64Var2.f = true;
                    t64 t64Var = i84Var2.V;
                    int i2 = i84Var2.g1;
                    ArrayList arrayList3 = i84Var2.u1;
                    v64 v64Var = i84Var2.T;
                    if (!arrayList2.contains(Long.valueOf(stickerSet2.id))) {
                        arrayList2.add(Long.valueOf(a74Var.x.b.id));
                    }
                    a74Var.a(true);
                    int i3 = 0;
                    while (true) {
                        if (i3 < v64Var.getChildCount()) {
                            if ((v64Var.getChildAt(i3) instanceof y64) && (U = RecyclerView.U((view2 = v64Var.getChildAt(i3)))) >= 0 && (i = t64Var.x.get(U)) >= 0 && i < arrayList3.size() && arrayList3.get(i) != null && a74Var.x != null && ((w64) arrayList3.get(i)).b.id == a74Var.x.b.id) {
                                num = Integer.valueOf(U);
                            } else {
                                i3++;
                            }
                        } else {
                            num = null;
                            view2 = null;
                        }
                    }
                    if (num != null) {
                        t64Var.E(num.intValue(), view2);
                    }
                    if (a74Var.s == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet4 = a74Var.x.b;
                        tL_inputStickerSetID2.id = stickerSet4.id;
                        tL_inputStickerSetID2.access_hash = stickerSet4.access_hash;
                        TLRPC.TL_messages_stickerSet n0 = l47.d0(i2).n0(tL_inputStickerSetID2, true);
                        if (n0 != null && n0.set != null) {
                            e eVar = i84Var2.c2;
                            if (eVar == null) {
                                eVar = new nw0(a74Var, (byte) 5);
                            }
                            h44.y0(eVar, n0, true, null, new b24(a74Var, (byte) 7));
                            return;
                        }
                        v18.f(i2).b(a74Var, 67);
                        l47 d0 = l47.d0(i2);
                        a74Var.s = tL_inputStickerSetID2;
                        d0.n0(tL_inputStickerSetID2, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                i84 i84Var3 = a74Var.K;
                w64 w64Var3 = a74Var.x;
                if (w64Var3 != null && (stickerSet3 = w64Var3.b) != null) {
                    w64Var3.f = false;
                    ArrayList arrayList4 = i84Var3.t1;
                    int i4 = i84Var3.g1;
                    arrayList4.remove(Long.valueOf(stickerSet3.id));
                    a74Var.a(true);
                    o64 o64Var = i84Var3.M;
                    if (o64Var != null) {
                        o64Var.p(i84Var3.getEmojipacks());
                    }
                    i84Var3.U(i84Var3.U.H0());
                    if (a74Var.w == null) {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID3 = new TLRPC.TL_inputStickerSetID();
                        TLRPC.StickerSet stickerSet5 = a74Var.x.b;
                        tL_inputStickerSetID3.id = stickerSet5.id;
                        tL_inputStickerSetID3.access_hash = stickerSet5.access_hash;
                        TLRPC.TL_messages_stickerSet n02 = l47.d0(i4).n0(tL_inputStickerSetID3, true);
                        if (n02 != null && n02.set != null) {
                            e eVar2 = i84Var3.c2;
                            if (eVar2 == null) {
                                eVar2 = new nw0(a74Var, (byte) 5);
                            }
                            e eVar3 = eVar2;
                            s34 s34Var = new s34(a74Var, n02, (byte) 3);
                            Pattern pattern = h44.O1;
                            if (eVar3.getFragmentView() != null) {
                                l47.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), n02, null, 0, eVar3, null, true, true, s34Var, false);
                                return;
                            }
                            return;
                        }
                        v18.f(i4).b(a74Var, 67);
                        l47 d02 = l47.d0(i4);
                        a74Var.w = tL_inputStickerSetID3;
                        d02.n0(tL_inputStickerSetID3, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                j74 j74Var = a74Var.K.x1;
                if (j74Var != null) {
                    j74Var.p();
                    return;
                }
                return;
            case 5:
                j74 j74Var2 = a74Var.K.x1;
                if (j74Var2 != null) {
                    j74Var2.p();
                    return;
                }
                return;
            default:
                j74 j74Var3 = a74Var.K.x1;
                if (j74Var3 != null) {
                    j74Var3.p();
                    return;
                }
                return;
        }
    }
}
