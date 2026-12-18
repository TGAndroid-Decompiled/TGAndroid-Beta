package defpackage;

import android.text.SpannableStringBuilder;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.g0;
import org.telegram.ui.Components.i0;
import org.telegram.ui.LaunchActivity;
public final class wya implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public wya(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        e Q;
        boc bocVar;
        long a;
        TLRPC.Chat chat;
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                e eVar = ((xya) obj).f.i1;
                if (eVar != null && eVar.getParentLayout() != null) {
                    ((ActionBarLayout) eVar.getParentLayout()).o();
                    return;
                }
                return;
            case 1:
                ((cla) obj).run();
                return;
            case 2:
                q0b q0bVar = (q0b) obj;
                if (q0bVar.d != null) {
                    int intValue = ((Integer) view.getTag()).intValue();
                    o0b o0bVar = q0bVar.d;
                    int i2 = q0bVar.c[intValue];
                    ug7 ug7Var = q0bVar.b[intValue];
                    po4 po4Var = ((no4) ((ha5) o0bVar).a).d;
                    SpannableStringBuilder[] spannableStringBuilderArr = po4.w0;
                    po4Var.e(i2, q0bVar, ug7Var, intValue);
                    return;
                }
                return;
            case 3:
                c3b c3bVar = (c3b) obj;
                if (!c3bVar.y.f && c3bVar.H.f) {
                    if (c3bVar.x.f) {
                        z2b z2bVar = c3bVar.a;
                        int i3 = c3bVar.b;
                        d6 d6Var = z2bVar.n0;
                        if (d6Var != null) {
                            d6Var.b(i3);
                            return;
                        }
                        return;
                    } else if (c3bVar.c == b3b.b) {
                        cm.D3(4.0f, c3bVar, null);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                ((t8b) obj).dismiss();
                return;
            case 5:
                ((TableRow) obj).performClick();
                return;
            case 6:
                ((bab) obj).run();
                return;
            case 7:
                ((bab) obj).run();
                return;
            case 8:
                ubb ubbVar = (ubb) obj;
                new vgb(ubbVar.b, ubbVar.g).show();
                return;
            case 9:
                ((ncb) obj).dismiss();
                return;
            case 10:
                ((hfb) obj).run();
                return;
            case 11:
                if (((tgb) ((at0) obj).d).e > 0 && (Q = LaunchActivity.Q()) != 0) {
                    ?? obj2 = new Object();
                    obj2.a = true;
                    Q.showAsSheet(new fhb(), obj2);
                    return;
                }
                return;
            case 12:
                ((xjb) obj).dismiss();
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    Q2.showDialog(new m09(Q2, 14, false));
                    return;
                }
                return;
            case 13:
                ((rkb) obj).b.getImageReceiver().v0(false);
                return;
            case 14:
                cm.g3((w0a) obj, 100L);
                return;
            case 15:
                ilb ilbVar = (ilb) obj;
                TextView textView = ilbVar.I;
                TextView textView2 = ilbVar.H;
                d09 d09Var = ilbVar.J;
                if (d09Var.getVisibility() == 0 && d09Var.y.isEnabled()) {
                    d09Var.performClick();
                    return;
                } else if (textView2.getVisibility() == 0 && textView2.isEnabled()) {
                    textView2.performClick();
                    return;
                } else if (textView.getVisibility() == 0 && textView.isEnabled()) {
                    textView.performClick();
                    return;
                } else {
                    return;
                }
            case 16:
                smb smbVar = (smb) obj;
                LongSparseArray longSparseArray = smbVar.n;
                sf4 sf4Var = (sf4) view.getParent();
                TLRPC.StickerSetCovered stickerSet = sf4Var.getStickerSet();
                if (stickerSet != null && smbVar.h.indexOfKey(stickerSet.set.id) < 0 && longSparseArray.indexOfKey(stickerSet.set.id) < 0) {
                    if (sf4Var.r) {
                        longSparseArray.put(stickerSet.set.id, stickerSet);
                        smbVar.e.a.h(sf4Var.getStickerSet());
                        return;
                    }
                    smbVar.F(stickerSet, sf4Var);
                    return;
                }
                return;
            case 17:
                ((iqb) obj).onBackPressed();
                return;
            case 18:
                rqb rqbVar = (rqb) obj;
                rqbVar.onClick(rqbVar.b);
                return;
            case 19:
                frb frbVar = (frb) ((he8) obj).h;
                if (frbVar != null) {
                    frbVar.run();
                    return;
                }
                return;
            case 20:
                ttb ttbVar = (ttb) obj;
                ttbVar.b.x1.animate().alpha(0.0f).setDuration(150L).setListener(new dub(ttbVar, (byte) 0)).start();
                return;
            case 21:
                ((b0c) obj).dismiss();
                return;
            case 22:
                g0 g0Var = ((i0) obj).b;
                g0Var.setText("");
                cm.H3(g0Var);
                return;
            case 23:
                ((ecc) obj).b(true);
                return;
            case 24:
                ((ecc) ((ap0) obj).c).b(true);
                return;
            case 25:
                ufc ufcVar = (ufc) obj;
                ArrayList arrayList = ufcVar.f;
                HashSet hashSet = ufcVar.x;
                if (!hashSet.isEmpty()) {
                    TLRPC.User X1 = ufcVar.getMessagesController().X1(Long.valueOf(ufcVar.getUserConfig().e()));
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        if (hashSet.contains(Long.valueOf(((TLRPC.Chat) arrayList.get(i4)).id))) {
                            arrayList2.add((TLRPC.Chat) arrayList.get(i4));
                        }
                    }
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList2.get(i5);
                        ufcVar.getMessagesController().b4(chat2, false);
                        ufcVar.getMessagesController().d0(chat2.id, X1);
                    }
                    ufcVar.finishFragment();
                    return;
                }
                return;
            case 26:
                ((jgc) obj).b.getImageReceiver().v0(false);
                return;
            case 27:
                ((rmc) obj).dismiss();
                return;
            case 28:
                zw1 zw1Var = ((au1) obj).H;
                if (!zw1Var.getUserConfig().p() && ((chat = zw1Var.e) == null || !chat.autotranslation)) {
                    i = ((e) zw1Var).currentAccount;
                    ep7.s1(i).c4.edit().putInt("dialog_show_translate_count" + zw1Var.a(), 14).commit();
                    zw1Var.showDialog(new m09((e) zw1Var, 13, false));
                } else {
                    zw1Var.getMessagesController().o4.L(zw1Var.a(), !bocVar.B(a));
                }
                zw1Var.Hd(true);
                return;
            default:
                ((wsc) obj).dismiss();
                return;
        }
    }
}
